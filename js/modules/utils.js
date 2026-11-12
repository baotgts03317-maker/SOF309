
import { getProducts } from "./data.js";

// Định dạng giá tiền Việt Nam
export function formatPrice(price) {
    return Number(price).toLocaleString("vi-VN") + "đ";
}

// Tạo HTML cho một sản phẩm
export function createProductCard(product) {
    return `
        <div class="product-card">
            <img src="${product.image}" alt="${product.name}">

            <h3>${product.name}</h3>

            <p class="price">${formatPrice(product.price)}</p>

            <p>${product.category}</p>

            <a href="product-detail.html?id=${product.id}">
                Xem chi tiết
            </a>

            <button onclick="addToCart(${product.id})">
                Thêm vào giỏ
            </button>
        </div>
    `;
}

// Hiển thị danh sách sản phẩm
export function renderProducts(element, products) {
    if (!element) return;

    if (products.length === 0) {
        element.innerHTML = "<p>Không tìm thấy sản phẩm.</p>";
        return;
    }

    element.innerHTML = products.map(createProductCard).join("");
}
