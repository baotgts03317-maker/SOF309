
import { getProducts, getCart, saveCart } from "./data.js";

// Cập nhật số lượng sản phẩm trên giao diện
export function updateCartCount() {
    const cartCount = document.getElementById("cart-count");

    if (!cartCount) return;

    const cart = getCart();

    const total = cart.reduce((sum, item) => sum + item.quantity, 0);

    cartCount.textContent = total;
}

// Thêm sản phẩm vào giỏ hàng
export function addToCart(productId) {
    const products = getProducts();
    const product = products.find(item => item.id === productId);

    if (!product) {
        alert("Không tìm thấy sản phẩm!");
        return;
    }

    const cart = getCart();

    // Kiểm tra sản phẩm đã có trong giỏ chưa
    const existingProduct = cart.find(item => item.id === productId);

    if (existingProduct) {
        existingProduct.quantity++;
    } else {
        cart.push({
            id: product.id,
            name: product.name,
            price: product.price,
            image: product.image,
            quantity: 1
        });
    }

    saveCart(cart);
    updateCartCount();

    alert("Đã thêm sản phẩm vào giỏ hàng!");
}

// Cho phép nút onclick trong HTML gọi hàm này
window.addToCart = addToCart;

// Cập nhật số lượng khi mở trang
updateCartCount();
