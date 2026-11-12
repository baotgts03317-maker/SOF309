
import {
    getProducts,
    getCart,
    saveCart
} from "./data.js";

import { formatPrice } from "./utils.js";

// Chỉ chạy chức năng này trên trang giỏ hàng
const cartItems = document.getElementById("cart-items");

if (cartItems) {
    const cartTotal = document.getElementById("cart-total");
    const cartCount = document.getElementById("cart-count");

    // Hiển thị giỏ hàng
    function renderCart() {
        const cart = getCart();
        const products = getProducts();

        cartItems.innerHTML = "";

        let total = 0;
        let totalQuantity = 0;

        cart.forEach(function (item) {
            const product = products.find(function (p) {
                return p.id === item.id;
            });

            // Bỏ qua sản phẩm không còn tồn tại
            if (!product) {
                return;
            }

            const quantity = Number(item.quantity) || 1;
            const price = Number(product.price) || 0;
            const subtotal = price * quantity;

            total += subtotal;
            totalQuantity += quantity;

            cartItems.innerHTML += `
                <div class="cart-item">
                    <img
                        src="${product.image || "https://placehold.co/300x200?text=Snacky"}"
                        alt="${product.name}"
                    >

                    <div class="cart-item-info">
                        <h3>${product.name}</h3>

                        <p class="cart-item-price">
                            ${formatPrice(price)}
                        </p>

                        <div class="cart-quantity">
                            <button
                                data-action="decrease"
                                data-id="${item.id}"
                            >-</button>

                            <span>${quantity}</span>

                            <button
                                data-action="increase"
                                data-id="${item.id}"
                            >+</button>
                        </div>

                        <p>
                            Thành tiền: <strong>${formatPrice(subtotal)}</strong>
                        </p>
                    </div>

                    <button
                        class="remove-item"
                        data-action="remove"
                        data-id="${item.id}"
                    >
                        Xóa
                    </button>
                </div>
            `;
        });

        if (cartItems.innerHTML === "") {
            cartItems.innerHTML = `
                <div class="empty-cart">
                    <p>Giỏ hàng của bạn đang trống.</p>
                    <a href="products.html" class="continue-shopping">
                        Mua hàng ngay
                    </a>
                </div>
            `;
        }

        cartTotal.textContent = formatPrice(total);
        cartCount.textContent = totalQuantity;
    }

    // Xử lý nút tăng, giảm và xóa
    cartItems.addEventListener("click", function (event) {
        const button = event.target.closest("button");

        if (!button) {
            return;
        }

        const action = button.dataset.action;
        const id = Number(button.dataset.id);
        let cart = getCart();

        const item = cart.find(function (p) {
            return p.id === id;
        });

        if (action === "increase" && item) {
            item.quantity = (Number(item.quantity) || 1) + 1;
        }

        if (action === "decrease" && item) {
            item.quantity = (Number(item.quantity) || 1) - 1;

            if (item.quantity <= 0) {
                cart = cart.filter(function (p) {
                    return p.id !== id;
                });
            }
        }

        if (action === "remove") {
            cart = cart.filter(function (p) {
                return p.id !== id;
            });
        }

        saveCart(cart);
        renderCart();
    });

    // Hiển thị lần đầu
    renderCart();
}
