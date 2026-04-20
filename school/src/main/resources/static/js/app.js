// ===== 现代化JavaScript增强 =====

// 页面加载完成后初始化
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
});

function initializeApp() {
    // 初始化各种功能
    initPageLoader();
    initAnimations();
    initNotifications();
    initTooltips();
    initTableEnhancements();
    initFormEnhancements();
    initSearchEnhancements();
}

// 页面加载器
function initPageLoader() {
    const loader = document.createElement('div');
    loader.className = 'page-loader';
    loader.innerHTML = '<div class="loader-spinner"></div>';
    document.body.appendChild(loader);
    
    window.addEventListener('load', function() {
        setTimeout(() => {
            loader.classList.add('fade-out');
            setTimeout(() => loader.remove(), 500);
        }, 300);
    });
}

// 动画增强
function initAnimations() {
    // 为所有按钮添加点击效果
    document.querySelectorAll('.btn').forEach(btn => {
        btn.classList.add('btn-click');
    });
    
    // 为卡片添加悬停效果
    document.querySelectorAll('.menu-card, .table-container, .form-container').forEach(card => {
        card.classList.add('hover-lift');
    });
    
    // 观察器用于动画触发
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('fade-in');
            }
        });
    }, { threshold: 0.1 });
    
    // 观察需要动画的元素
    document.querySelectorAll('.menu-card, .table-container, .form-container').forEach(el => {
        observer.observe(el);
    });
}

// 通知系统
function showNotification(message, type = 'success') {
    const notification = document.createElement('div');
    notification.className = `notification ${type}`;
    notification.textContent = message;
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.style.transform = 'translateX(100%)';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

function initNotifications() {
    // 拦截表单提交成功/失败消息
    window.showSuccess = (message) => showNotification(message, 'success');
    window.showError = (message) => showNotification(message, 'error');
}

// 工具提示
function initTooltips() {
    document.querySelectorAll('[data-tooltip]').forEach(el => {
        el.classList.add('tooltip');
    });
}

// 表格增强
function initTableEnhancements() {
    // 为表格行添加进入动画
    document.querySelectorAll('.data-table tbody tr').forEach((row, index) => {
        row.style.animationDelay = `${index * 0.05}s`;
        row.classList.add('table-row-enter');
    });
    
    // 表格排序功能
    document.querySelectorAll('.data-table th').forEach(th => {
        if (th.dataset.sortable !== 'false') {
            th.style.cursor = 'pointer';
            th.addEventListener('click', () => sortTable(th));
        }
    });
}

// 表格排序
function sortTable(header) {
    const table = header.closest('table');
    const tbody = table.querySelector('tbody');
    const rows = Array.from(tbody.querySelectorAll('tr'));
    const columnIndex = Array.from(header.parentNode.children).indexOf(header);
    const isAscending = header.classList.contains('sort-asc');
    
    // 清除所有排序类
    header.parentNode.querySelectorAll('th').forEach(th => {
        th.classList.remove('sort-asc', 'sort-desc');
    });
    
    // 添加新的排序类
    header.classList.add(isAscending ? 'sort-desc' : 'sort-asc');
    
    // 排序行
    rows.sort((a, b) => {
        const aText = a.children[columnIndex].textContent.trim();
        const bText = b.children[columnIndex].textContent.trim();
        
        // 尝试数字排序
        const aNum = parseFloat(aText);
        const bNum = parseFloat(bText);
        
        if (!isNaN(aNum) && !isNaN(bNum)) {
            return isAscending ? bNum - aNum : aNum - bNum;
        }
        
        // 文本排序
        return isAscending ? 
            bText.localeCompare(aText) : 
            aText.localeCompare(bText);
    });
    
    // 重新插入排序后的行
    rows.forEach(row => tbody.appendChild(row));
}

// 表单增强
function initFormEnhancements() {
    // 自动聚焦第一个输入框
    const firstInput = document.querySelector('.form-container input:not([type="hidden"])');
    if (firstInput) {
        firstInput.focus();
    }
    
    // 表单验证增强
    document.querySelectorAll('form').forEach(form => {
        form.addEventListener('submit', function(e) {
            if (!validateForm(form)) {
                e.preventDefault();
            }
        });
    });
    
    // 实时验证
    document.querySelectorAll('input[required], select[required], textarea[required]').forEach(input => {
        input.addEventListener('blur', () => validateField(input));
        input.addEventListener('input', () => clearFieldError(input));
    });
}

// 表单验证
function validateForm(form) {
    let isValid = true;
    const requiredFields = form.querySelectorAll('[required]');
    
    requiredFields.forEach(field => {
        if (!validateField(field)) {
            isValid = false;
        }
    });
    
    return isValid;
}

function validateField(field) {
    const value = field.value.trim();
    const fieldName = field.previousElementSibling?.textContent || field.name;
    
    clearFieldError(field);
    
    if (!value) {
        showFieldError(field, `${fieldName}不能为空`);
        return false;
    }
    
    // 邮箱验证
    if (field.type === 'email' && value) {
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(value)) {
            showFieldError(field, '请输入有效的邮箱地址');
            return false;
        }
    }
    
    // 电话验证
    if (field.name === 'phone' && value) {
        const phoneRegex = /^1[3-9]\d{9}$/;
        if (!phoneRegex.test(value)) {
            showFieldError(field, '请输入有效的手机号码');
            return false;
        }
    }
    
    return true;
}

function showFieldError(field, message) {
    field.classList.add('error');
    field.style.borderColor = '#f56565';
    
    let errorDiv = field.parentNode.querySelector('.field-error');
    if (!errorDiv) {
        errorDiv = document.createElement('div');
        errorDiv.className = 'field-error';
        errorDiv.style.cssText = 'color: #f56565; font-size: 0.75rem; margin-top: 0.25rem;';
        field.parentNode.appendChild(errorDiv);
    }
    errorDiv.textContent = message;
}

function clearFieldError(field) {
    field.classList.remove('error');
    field.style.borderColor = '';
    
    const errorDiv = field.parentNode.querySelector('.field-error');
    if (errorDiv) {
        errorDiv.remove();
    }
}

// 搜索增强
function initSearchEnhancements() {
    document.querySelectorAll('.search-box input').forEach(input => {
        input.parentNode.classList.add('search-focus');
        
        // 搜索建议（如果需要的话）
        input.addEventListener('input', debounce(() => {
            // 这里可以添加搜索建议功能
        }, 300));
    });
}

// 防抖函数
function debounce(func, wait) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

// AJAX请求增强
function fetchWithLoading(url, options = {}) {
    // 显示加载状态
    const loadingEl = document.createElement('div');
    loadingEl.className = 'loading';
    loadingEl.style.cssText = 'position: fixed; top: 50%; left: 50%; transform: translate(-50%, -50%); z-index: 9999;';
    document.body.appendChild(loadingEl);
    
    return fetch(url, {
        ...options,
        headers: {
            'Content-Type': 'application/json',
            ...options.headers
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        return response.json();
    })
    .finally(() => {
        loadingEl.remove();
    });
}

// 确认对话框增强
function confirmAction(message, callback) {
    const modal = document.createElement('div');
    modal.className = 'modal-backdrop';
    modal.innerHTML = `
        <div class="modal">
            <h3 style="margin-bottom: 1rem; color: #374151;">确认操作</h3>
            <p style="margin-bottom: 2rem; color: #6b7280;">${message}</p>
            <div style="display: flex; gap: 1rem; justify-content: flex-end;">
                <button class="btn btn-secondary" onclick="this.closest('.modal-backdrop').remove()">取消</button>
                <button class="btn btn-danger" onclick="confirmCallback(); this.closest('.modal-backdrop').remove()">确认</button>
            </div>
        </div>
    `;
    
    document.body.appendChild(modal);
    
    window.confirmCallback = callback;
    
    // 点击背景关闭
    modal.addEventListener('click', (e) => {
        if (e.target === modal) {
            modal.remove();
        }
    });
}

// 导出全局函数
window.showNotification = showNotification;
window.fetchWithLoading = fetchWithLoading;
window.confirmAction = confirmAction;