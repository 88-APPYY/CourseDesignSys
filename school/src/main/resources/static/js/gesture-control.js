class GestureController {
    constructor({ handsBaseUrl } = {}) {
        this.videoElement = null;
        this.canvasElement = null;
        this.canvasCtx = null;
        this.hands = null;
        this.cameraStream = null;
        this.handsBaseUrl = handsBaseUrl || 'https://npm.elemecdn.com/@mediapipe/hands/';
        
        // 性能监控
        this.fps = 0;
        this.frameCount = 0;
        this.lastFpsTime = Date.now();
        this.confidence = 0;
        
        // 交互状态
        this.zoomLevel = 1.0;
        this.targetZoom = 1.0;
        this.gestureHistory = [];
        this.activeGesture = 'NONE';
        this.lastFrameTs = 0;
        this.handPresent = false;
        this.warmupFrames = 0;
        this.requiredWarmupFrames = 15;
        
        // 配置
        this.config = {
            minZoom: 0.5,
            maxZoom: 3.0,
            zoomRate: 0.25,
            zoomEasing: 14,
            stableWindow: 12,
            stableThreshold: 0.75
        };

        // 骨骼连接定义
        this.connections = [
            [0, 1], [1, 2], [2, 3], [3, 4],   // 拇指
            [0, 5], [5, 6], [6, 7], [7, 8],   // 食指
            [0, 9], [9, 10], [10, 11], [11, 12], // 中指
            [0, 13], [13, 14], [14, 15], [15, 16], // 无名指
            [0, 17], [17, 18], [18, 19], [19, 20], // 小指
            [5, 9], [9, 13], [13, 17] // 手掌连接
        ];

        this.init();
    }

    async init() {
        this.initUI();
        this.updateStatus("启动摄像头", "#ffaa00");
        await this.startCamera();
        this.updateStatus("加载模型", "#ffaa00");
        this.initMediaPipe().catch((e) => {
            console.error("Failed to init MediaPipe Hands:", e);
            this.updateStatus("初始化失败", "#ff0055");
        });
        this.startFpsLoop();
    }

    initUI() {
        // 创建内容容器，用于缩放（不影响手势监控器）
        this.contentWrapper = document.createElement('div');
        this.contentWrapper.id = 'gesture-content-wrapper';
        // 使用 top left 作为变换原点，配合 width 调整来实现正确的滚动
        this.contentWrapper.style.transformOrigin = 'top left';
        this.contentWrapper.style.width = '100%';
        this.contentWrapper.style.minHeight = '100%';
        this.contentWrapper.style.boxSizing = 'border-box';
        
        // 将 body 中现有的所有子元素移动到内容容器中
        while (document.body.firstChild) {
            this.contentWrapper.appendChild(document.body.firstChild);
        }
        
        // 将内容容器添加回 body
        document.body.appendChild(this.contentWrapper);
        
        // 确保 body 允许内容滚动
        document.body.style.overflow = 'auto';
        document.body.style.minHeight = '100vh';
        
        // 创建主容器（手势监控器）
        const container = document.createElement('div');
        container.className = 'gesture-monitor-container';
        
        // 摄像头与Canvas区域
        const viewWrapper = document.createElement('div');
        viewWrapper.className = 'view-wrapper';
        
        this.videoElement = document.createElement('video');
        this.videoElement.className = 'input_video';
        this.videoElement.autoplay = true;
        this.videoElement.playsInline = true;
        this.videoElement.muted = true;
        // 保持视频可见，样式由CSS控制
        
        this.canvasElement = document.createElement('canvas');
        this.canvasElement.className = 'output_canvas';
        this.canvasCtx = this.canvasElement.getContext('2d');
        
        viewWrapper.appendChild(this.videoElement);
        viewWrapper.appendChild(this.canvasElement);
        
        // 属性面板
        const statsPanel = document.createElement('div');
        statsPanel.className = 'stats-panel';
        statsPanel.innerHTML = `
            <div class="stat-item">
                <span class="label">FPS</span>
                <span class="value" id="fps-value">0</span>
            </div>
            <div class="stat-item">
                <span class="label">缩放</span>
                <span class="value" id="zoom-value">100%</span>
            </div>
            <div class="stat-item">
                <span class="label">动作</span>
                <span class="value" id="action-value">待机</span>
            </div>
        `;
        
        container.appendChild(viewWrapper);
        container.appendChild(statsPanel);
        document.body.appendChild(container);

        this.fpsEl = document.getElementById('fps-value');
        this.zoomEl = document.getElementById('zoom-value');
        this.actionEl = document.getElementById('action-value');
    }

    async startCamera() {
        try {
            const stream = await navigator.mediaDevices.getUserMedia({
                video: {
                    width: 640,
                    height: 480,
                    facingMode: 'user'
                }
            });

            this.cameraStream = stream;
            this.videoElement.srcObject = stream;

            await new Promise((resolve) => {
                this.videoElement.onloadedmetadata = () => resolve();
            });

            await this.videoElement.play();

            const loader = document.getElementById('gesture-loading');
            if (loader) loader.textContent = '摄像头已启动，正在加载 AI 模型...';
        } catch (e) {
            console.error("Failed to start camera:", e);
            this.updateStatus("摄像头失败", "#ff0055");
            alert("无法启动摄像头，请检查权限设置。错误信息: " + e.message);
            throw e;
        }
    }

    async initMediaPipe() {
        // 仅检查 Hands，不检查 Camera
        if (typeof Hands === 'undefined') {
            throw new Error("MediaPipe Hands 库未加载完成");
        }

        this.hands = new Hands({
            locateFile: (file) => {
                return `${this.handsBaseUrl}${file}`;
            }
        });

        this.hands.setOptions({
            maxNumHands: 1,
            modelComplexity: 1,
            minDetectionConfidence: 0.5,
            minTrackingConfidence: 0.5
        });

        this.hands.onResults(this.onResults.bind(this));

        await this.startGestureControl();
    }

    async startGestureControl() {
        if (!this.hands) {
            console.error('Hands instance not initialized');
            return;
        }

        // 检查安全上下文 (HTTPS 或 localhost)
        if (location.protocol !== 'https:' && location.hostname !== 'localhost' && location.hostname !== '127.0.0.1') {
            alert('手势控制需要 HTTPS 环境或 Localhost。当前环境可能无法打开摄像头。');
        }

        if (!this.cameraStream || !this.videoElement.srcObject) {
            await this.startCamera();
        }

        this.startDetectionLoop();
        const loader = document.getElementById('gesture-loading');
        if (loader) loader.remove();
    }

    startDetectionLoop() {
        const detect = async () => {
            if (this.videoElement.paused || this.videoElement.ended) {
                requestAnimationFrame(detect);
                return;
            }
            
            try {
                await this.hands.send({image: this.videoElement});
            } catch (e) {
                console.warn("Detection error (ignoring):", e);
            }
            
            requestAnimationFrame(detect);
        };
        detect();
    }

    startFpsLoop() {
        setInterval(() => {
            this.fps = this.frameCount;
            this.frameCount = 0;
            if (this.fpsEl) this.fpsEl.textContent = this.fps;
        }, 1000);
    }

    onResults(results) {
        this.frameCount++;

        const now = performance.now();
        const dt = this.lastFrameTs ? Math.min(0.05, (now - this.lastFrameTs) / 1000) : 0;
        this.lastFrameTs = now;
        
        // 更新Canvas尺寸
        this.canvasElement.width = this.videoElement.videoWidth;
        this.canvasElement.height = this.videoElement.videoHeight;
        
        const w = this.canvasElement.width;
        const h = this.canvasElement.height;
        
        // 清空画布
        this.canvasCtx.save();
        this.canvasCtx.clearRect(0, 0, w, h);
        
        // 移除背景填充，以便显示底层视频

        if (results.multiHandLandmarks && results.multiHandLandmarks.length > 0) {
            const landmarks = results.multiHandLandmarks[0];
            
            // 绘制骨骼
            this.drawSkeleton(landmarks, w, h);
            
            // 预热期处理：手部刚出现时，等待几帧让检测稳定
            if (!this.handPresent) {
                this.handPresent = true;
                this.warmupFrames = 0;
                this.updateStatus("检测中...", "#ffaa00");
            }
            
            if (this.warmupFrames < this.requiredWarmupFrames) {
                this.warmupFrames++;
                // 预热期内不进行手势判定
                this.activeGesture = 'NONE';
            } else {
                // 预热期结束后，正常处理手势逻辑
                this.processGestures(landmarks, dt);
            }
            
        } else {
            // 手部消失，重置所有状态
            this.handPresent = false;
            this.warmupFrames = 0;
            this.updateStatus("待机", "#ffffff");
            this.gestureHistory.length = 0;
            this.activeGesture = 'NONE';
        }

        this.tickZoom(dt);
        
        this.canvasCtx.restore();
    }

    processGestures(landmarks, dt) {
        const candidate = this.detectHandState(landmarks);
        const stableGesture = this.stabilizeGesture(candidate);
        this.activeGesture = stableGesture;

        if (stableGesture === 'OPEN') {
            this.updateStatus("放大", "#22c55e");
        } else if (stableGesture === 'FIST') {
            this.updateStatus("缩小", "#ff0055");
        } else {
            this.updateStatus("待机", "#ffffff");
        }

        this.updateZoomTarget(dt);
    }

    detectHandState(landmarks) {
        const dist = (a, b) => Math.hypot(a.x - b.x, a.y - b.y);

        const wrist = landmarks[0];
        const middleMcp = landmarks[9];
        const indexMcp = landmarks[5];
        const pinkyMcp = landmarks[17];

        const palmWidth = dist(indexMcp, pinkyMcp);
        const palmHeight = dist(wrist, middleMcp);
        const scale = Math.max(0.001, (palmWidth + palmHeight) / 2);

        const tipIds = [8, 12, 16, 20];
        const mcpIds = [5, 9, 13, 17];

        let openVotes = 0;
        let fistVotes = 0;
        let sumTipToPalm = 0;

        for (let i = 0; i < tipIds.length; i++) {
            const tip = landmarks[tipIds[i]];
            const mcp = landmarks[mcpIds[i]];

            const tipToPalm = dist(tip, middleMcp) / scale;
            const tipToWrist = dist(tip, wrist) / scale;
            const tipToMcp = dist(tip, mcp) / scale;

            sumTipToPalm += tipToPalm;

            if (tipToPalm > 1.2 && tipToWrist > 1.8 && tipToMcp > 1.0) openVotes++;
            if (tipToPalm < 1.05 && tipToWrist < 1.7 && tipToMcp < 1.1) fistVotes++;
        }

        const avgTipToPalm = sumTipToPalm / tipIds.length;
        const spread = dist(landmarks[8], landmarks[20]) / scale;
        const thumbSpread = dist(landmarks[4], landmarks[8]) / scale;

        const openLikely =
            openVotes >= 2 &&
            avgTipToPalm > 1.35 &&
            spread > 1.25 &&
            thumbSpread > 0.55;

        const fistLikely =
            fistVotes >= 2 &&
            avgTipToPalm < 1.15 &&
            spread < 1.25 &&
            thumbSpread < 0.75;

        if (openLikely && !fistLikely) return 'OPEN';
        if (fistLikely && !openLikely) return 'FIST';
        return 'NONE';
    }

    stabilizeGesture(candidate) {
        this.gestureHistory.push(candidate);
        if (this.gestureHistory.length > this.config.stableWindow) {
            this.gestureHistory.shift();
        }

        if (this.gestureHistory.length < this.config.stableWindow) return 'NONE';

        const counts = { OPEN: 0, FIST: 0, NONE: 0 };
        for (const g of this.gestureHistory) counts[g] = (counts[g] || 0) + 1;

        const best = Object.entries(counts).sort((a, b) => b[1] - a[1])[0];
        const gesture = best[0];
        const ratio = best[1] / this.gestureHistory.length;

        if (gesture === 'OPEN' || gesture === 'FIST') {
            if (ratio >= this.config.stableThreshold) return gesture;
        }
        return 'NONE';
    }

    updateZoomTarget(dt) {
        if (!dt) return;

        const direction = this.activeGesture === 'OPEN' ? 1 : this.activeGesture === 'FIST' ? -1 : 0;
        if (!direction) return;

        const next = this.targetZoom + (direction * this.config.zoomRate * dt);
        this.targetZoom = Math.max(this.config.minZoom, Math.min(this.config.maxZoom, next));
    }

    tickZoom(dt) {
        if (!dt) return;

        const diff = this.targetZoom - this.zoomLevel;
        if (Math.abs(diff) < 0.0005) return;

        const alpha = 1 - Math.exp(-this.config.zoomEasing * dt);
        this.zoomLevel += diff * alpha;
        this.zoomLevel = Math.max(this.config.minZoom, Math.min(this.config.maxZoom, this.zoomLevel));

        // 使用 transform: scale() 替代非标准的 zoom 属性
        // 这样不会影响 CSS Grid、Flexbox 等布局计算
        if (this.contentWrapper) {
            this.contentWrapper.style.transform = `scale(${this.zoomLevel})`;
            // 调整容器宽度以补偿缩放，确保滚动条正确工作
            // 当缩放比例不是 1 时，需要调整宽度以便滚动能正确反映内容大小
            if (this.zoomLevel !== 1) {
                this.contentWrapper.style.width = `${100 * this.zoomLevel}%`;
            } else {
                this.contentWrapper.style.width = '100%';
            }
        }

        if (this.zoomEl) {
            this.zoomEl.textContent = `${Math.round(this.zoomLevel * 100)}%`;
        }
    }

    updateStatus(text, color) {
        if (this.actionEl) {
            this.actionEl.textContent = text;
            this.actionEl.style.color = color;
        }
    }

    drawSkeleton(landmarks, w, h) {
        const ctx = this.canvasCtx;

        const base = Math.max(2, Math.min(6, w / 120));

        ctx.globalCompositeOperation = 'lighter';
        ctx.lineWidth = base;
        ctx.strokeStyle = 'rgba(34, 211, 238, 0.95)';
        ctx.lineCap = 'round';
        ctx.lineJoin = 'round';
        
        ctx.shadowColor = 'rgba(34, 211, 238, 1)';
        ctx.shadowBlur = base * 2.5;

        const palm = [0, 5, 9, 13, 17].map((i) => landmarks[i]);
        ctx.beginPath();
        ctx.moveTo(palm[0].x * w, palm[0].y * h);
        for (let i = 1; i < palm.length; i++) {
            ctx.lineTo(palm[i].x * w, palm[i].y * h);
        }
        ctx.closePath();
        ctx.fillStyle = 'rgba(34, 211, 238, 0.10)';
        ctx.fill();
        ctx.lineWidth = base * 1.1;
        ctx.strokeStyle = 'rgba(34, 211, 238, 0.65)';
        ctx.stroke();

        ctx.lineWidth = base;
        ctx.strokeStyle = 'rgba(34, 211, 238, 0.95)';

        for (const [start, end] of this.connections) {
            const p1 = landmarks[start];
            const p2 = landmarks[end];
            
            ctx.beginPath();
            ctx.moveTo(p1.x * w, p1.y * h);
            ctx.lineTo(p2.x * w, p2.y * h);
            ctx.stroke();
        }

        ctx.shadowColor = 'rgba(255, 0, 85, 1)';
        ctx.shadowBlur = base * 2;

        const tipSet = new Set([4, 8, 12, 16, 20]);

        for (let i = 0; i < landmarks.length; i++) {
            const lm = landmarks[i];
            const x = lm.x * w;
            const y = lm.y * h;

            const isTip = tipSet.has(i);
            const radius = isTip ? base * 1.5 : base * 1.1;

            ctx.beginPath();
            ctx.arc(x, y, radius, 0, Math.PI * 2);
            
            ctx.fillStyle = isTip ? 'rgba(255, 0, 85, 0.95)' : 'rgba(255, 255, 255, 0.92)';
            ctx.fill();
            
            ctx.shadowBlur = isTip ? base * 2.5 : base * 1.5;
            ctx.lineWidth = Math.max(1.5, base * 0.6);
            ctx.strokeStyle = isTip ? 'rgba(255, 255, 255, 0.92)' : 'rgba(255, 0, 85, 0.85)';
            ctx.stroke();
        }

        ctx.shadowBlur = 0;
        ctx.globalCompositeOperation = 'source-over';
    }
}

(() => {
    if (window.__gestureHandsBootstrapped) return;
    window.__gestureHandsBootstrapped = true;

    const ensureLoader = () => {
        let loader = document.getElementById('gesture-loading');
        if (loader) return loader;

        loader = document.createElement('div');
        loader.id = 'gesture-loading';
        loader.style.position = 'fixed';
        loader.style.top = '20px';
        loader.style.left = '20px';
        loader.style.background = 'rgba(0,0,0,0.8)';
        loader.style.color = 'white';
        loader.style.padding = '10px';
        loader.style.borderRadius = '5px';
        loader.style.zIndex = '10001';
        loader.textContent = '正在加载手势识别模块...';
        document.body.appendChild(loader);
        return loader;
    };

    const setLoaderText = (text) => {
        const loader = ensureLoader();
        loader.textContent = text;
    };

    const normalizeBaseUrl = (handsJsUrl) => {
        if (!handsJsUrl) return null;
        if (handsJsUrl.endsWith('/hands.js')) return handsJsUrl.slice(0, -'hands.js'.length);
        if (handsJsUrl.endsWith('hands.js')) return handsJsUrl.slice(0, -'hands.js'.length);
        return handsJsUrl.endsWith('/') ? handsJsUrl : `${handsJsUrl}/`;
    };

    const loadScript = (src, timeoutMs) => {
        return new Promise((resolve, reject) => {
            const existing = document.querySelector(`script[data-gesture-hands-src="${src}"]`);
            if (existing) {
                if (typeof Hands !== 'undefined') resolve();
                else reject(new Error('Hands not available after existing script'));
                return;
            }

            const script = document.createElement('script');
            script.src = src;
            script.defer = true;
            script.crossOrigin = 'anonymous';
            script.dataset.gestureHandsSrc = src;

            const timer = setTimeout(() => {
                script.onload = null;
                script.onerror = null;
                reject(new Error(`Load timeout: ${src}`));
            }, timeoutMs);

            script.onload = () => {
                clearTimeout(timer);
                resolve();
            };
            script.onerror = () => {
                clearTimeout(timer);
                reject(new Error(`Load failed: ${src}`));
            };

            document.head.appendChild(script);
        });
    };

    const boot = async () => {
        ensureLoader();

        if (typeof Hands !== 'undefined') {
            const baseUrl = window.__gestureHandsBaseUrl || 'https://npm.elemecdn.com/@mediapipe/hands/';
            new GestureController({ handsBaseUrl: baseUrl });
            return;
        }

        const candidates = [
            'https://npm.elemecdn.com/@mediapipe/hands/hands.js',
            'https://cdn.jsdelivr.net/npm/@mediapipe/hands/hands.js',
            'https://unpkg.com/@mediapipe/hands/hands.js'
        ];

        for (let i = 0; i < candidates.length; i++) {
            const src = candidates[i];
            setLoaderText(i === 0 ? '正在加载手势识别模块...' : '正在切换备用资源...');
            try {
                await loadScript(src, 8000);
                if (typeof Hands === 'undefined') continue;

                const baseUrl = normalizeBaseUrl(src);
                window.__gestureHandsBaseUrl = baseUrl;
                new GestureController({ handsBaseUrl: baseUrl });
                return;
            } catch (e) {
                console.warn(e);
            }
        }

        setLoaderText('手势模块加载失败，请检查网络或刷新重试');
    };

    boot();
})();
