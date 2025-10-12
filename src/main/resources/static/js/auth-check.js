document.addEventListener("DOMContentLoaded", () => {
    const token = localStorage.getItem("authToken");
    const currentPage = window.location.pathname;

    // Разрешаем всегда доступ к странице регистрации
    if (!token && currentPage !== "/register.html") {
        window.location.href = "/login.html";
        return;
    }

    // Универсальная функция fetch с токеном и проверкой 403
    window.fetchWithAuth = async function(url, options = {}) {
        if (!options.headers) options.headers = {};
        if (token) options.headers["Authorization"] = "Bearer " + token;

        const res = await fetch(url, options);

        if (res.status === 403) {
            localStorage.removeItem("authToken");
            alert("Сессия истекла или нет прав. Пожалуйста, войдите снова.");
            window.location.href = "/login.html";
            return null;
        }

        return res;
    }
});