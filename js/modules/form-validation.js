
const forms = document.querySelectorAll(".check-form");

function showResult(form, message, color) {
    const result = form.querySelector(".form-result");
    if (result) {
        result.textContent = message;
        result.style.color = color;
    }
}

function handleAccountForm(form) {
    const page = window.location.pathname.split("/").pop();
    if (page !== "login.html" && page !== "register.html") return false;

    const email = form.querySelector('[data-check="email"]').value.trim().toLowerCase();
    const password = form.querySelector('[data-check="password"]').value;
    const users = JSON.parse(localStorage.getItem("snacky_users") || "[]");

    if (page === "register.html") {
        if (users.some(user => user.email === email)) {
            showResult(form, "Email này đã được đăng ký.", "red");
            return true;
        }
        users.push({
            name: form.querySelector('[data-check="name"]').value.trim(),
            email,
            password
        });
        localStorage.setItem("snacky_users", JSON.stringify(users));
        showResult(form, "Đăng ký thành công. Bạn có thể đăng nhập.", "green");
        form.reset();
        return true;
    }

    const user = users.find(item => item.email === email && item.password === password);
    if (!user) {
        showResult(form, "Email hoặc mật khẩu không chính xác.", "red");
        return true;
    }
    localStorage.setItem("snacky_session", JSON.stringify({ name: user.name, email: user.email }));
    showResult(form, `Xin chào ${user.name}, đăng nhập thành công.`, "green");
    form.reset();
    return true;
}

forms.forEach(function (form) {
    form.addEventListener("submit", function (event) {
        event.preventDefault();

        const inputs = form.querySelectorAll(
            "input[data-check], textarea[data-check]"
        );

        let isValid = true;
        const errors = [];

        // Kiểm tra từng ô nhập
        inputs.forEach(function (input) {
            const value = input.value.trim();
            const type = input.dataset.check;
            let message = "";

            // Kiểm tra dữ liệu trống
            if (value === "") {
                message = "Vui lòng nhập " + input.dataset.label + ".";
            }

            // Kiểm tra họ tên
            else if (
                type === "name" &&
                (value.length < 2 || value.length > 30)
            ) {
                message = "Họ tên phải từ 2 đến 30 ký tự.";
            }

            // Kiểm tra email
            else if (type === "email") {
                const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

                if (!emailPattern.test(value)) {
                    message = "Email không đúng định dạng.";
                } else if (value.length > 100) {
                    message = "Email không được dài quá 100 ký tự.";
                }
            }

            // Kiểm tra mật khẩu
            else if (
                type === "password" &&
                (input.value.length < 6 || input.value.length > 20)
            ) {
                message = "Mật khẩu phải từ 6 đến 20 ký tự.";
            }

            // Kiểm tra xác nhận mật khẩu
            else if (type === "confirm-password") {
                const password = form.querySelector(
                    '[data-check="password"]'
                );

                if (password && input.value !== password.value) {
                    message = "Mật khẩu xác nhận không trùng khớp.";
                }
            }

            // Kiểm tra nội dung liên hệ
            else if (
                type === "message" &&
                (value.length < 10 || value.length > 500)
            ) {
                message = "Nội dung phải từ 10 đến 500 ký tự.";
            }

            // Hiển thị lỗi
            const errorElement = input.nextElementSibling;

            if (errorElement) {
                errorElement.textContent = message;
            }

            if (message !== "") {
                isValid = false;
                errors.push(input.dataset.label);
            }
        });

        const result = form.querySelector(".form-result");

        if (isValid) {
            if (!handleAccountForm(form)) {
                showResult(form, "Đã gửi thông tin thành công.", "green");
                form.reset();
            }
        } else {
            showResult(form, "Vui lòng kiểm tra lại thông tin.", "red");
        }
    });

    // Xóa thông báo lỗi khi người dùng sửa dữ liệu
    form.querySelectorAll("input, textarea").forEach(function (input) {
        input.addEventListener("input", function () {
            if (input.nextElementSibling) {
                input.nextElementSibling.textContent = "";
            }

            const result = form.querySelector(".form-result");

            if (result) {
                result.textContent = "";
            }
        });
    });
});
