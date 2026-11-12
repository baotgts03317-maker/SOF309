
import { getProducts } from "./data.js";
import { formatPrice } from "./utils.js";

const detailContainer = document.getElementById("product-detail");

function loadProductDetail() {
    if (!detailContainer) return;

    // Lấy id từ địa chỉ trang
    const params = new URLSearchParams(window.location.search);
    const productId = Number(params.get("id"));

    const products = getProducts();

    const product = products.find(item => item.id === productId);

    if (!product) {
        detailContainer.innerHTML = "<p>Không tìm thấy sản phẩm.</p>";
        return;
    }

    detailContainer.innerHTML = `
        <div class="detail-image">
            <img src="${product.image}" alt="${product.name}">
        </div>

        <div class="detail-info">
            <h2>${product.name}</h2>

            <p>Danh mục: ${product.category}</p>

            <p class="price">${formatPrice(product.price)}</p>

            <p>${product.description}</p>

            <button onclick="addToCart(${product.id})">
                Thêm vào giỏ hàng
            </button>
        </div>
    `;
}

loadProductDetail();
