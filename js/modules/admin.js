
import { getProducts, saveProducts } from "./data.js";
import { formatPrice } from "./utils.js";

const productForm = document.getElementById("product-form");
const adminProductList = document.getElementById("admin-product-list");
const submitButton = document.getElementById("product-submit");
const cancelEditButton = document.getElementById("product-cancel-edit");
let editingProductId = null;

// Hiển thị sản phẩm trong trang quản trị
function loadAdminProducts() {
    if (!adminProductList) return;

    const products = getProducts();

    adminProductList.innerHTML = products.map(product => `
        <div class="admin-product" data-product-id="${product.id}">
            <span>${product.name}</span>
            <span>${formatPrice(product.price)}</span>
            <button type="button" data-action="edit" onclick="editProduct(${product.id})">Sửa</button>
            <button type="button" data-action="delete" onclick="deleteProduct(${product.id})">Xóa</button>
        </div>
    `).join("");
}

// Thêm sản phẩm mới
function addProduct(event) {
    event.preventDefault();

    const name = document.getElementById("product-name").value.trim();
    const price = Number(document.getElementById("product-price").value);
    const category = document.getElementById("product-category").value;
    const image = document.getElementById("product-image").value.trim();
    const description = document.getElementById("product-description").value.trim();

    if (!name || price <= 0 || !category) {
        alert("Vui lòng nhập đầy đủ thông tin hợp lệ!");
        return;
    }

    const products = getProducts();

    const wasEditing = editingProductId !== null;
    const newProduct = {
        id: editingProductId ?? Date.now(),
        name,
        price,
        category,
        image: image || "https://placehold.co/300x200?text=Snacky",
        description
    };

    if (editingProductId === null) {
        products.push(newProduct);
    } else {
        const index = products.findIndex(product => product.id === editingProductId);
        if (index === -1) return;
        products[index] = newProduct;
    }

    saveProducts(products);

    productForm.reset();
    editingProductId = null;
    submitButton.textContent = "Thêm sản phẩm";
    cancelEditButton.hidden = true;
    loadAdminProducts();

    alert(wasEditing ? "Đã cập nhật sản phẩm!" : "Đã thêm sản phẩm!");
}

function editProduct(productId) {
    const product = getProducts().find(item => item.id === productId);
    if (!product) return;
    editingProductId = productId;
    document.getElementById("product-name").value = product.name;
    document.getElementById("product-price").value = product.price;
    document.getElementById("product-category").value = product.category;
    document.getElementById("product-image").value = product.image || "";
    document.getElementById("product-description").value = product.description || "";
    submitButton.textContent = "Lưu thay đổi";
    cancelEditButton.hidden = false;
    productForm.scrollIntoView({ behavior: "smooth", block: "start" });
}

function cancelEdit() {
    editingProductId = null;
    productForm.reset();
    submitButton.textContent = "Thêm sản phẩm";
    cancelEditButton.hidden = true;
}

// Xóa sản phẩm
function deleteProduct(productId) {
    const confirmDelete = confirm("Bạn có chắc muốn xóa sản phẩm này?");

    if (!confirmDelete) return;

    const products = getProducts().filter(product => product.id !== productId);

    saveProducts(products);
    loadAdminProducts();
}

// Cho phép HTML gọi hàm xóa
window.deleteProduct = deleteProduct;
window.editProduct = editProduct;

// Gắn sự kiện gửi biểu mẫu
if (productForm) {
    productForm.addEventListener("submit", addProduct);
}
if (cancelEditButton) cancelEditButton.addEventListener("click", cancelEdit);

// Hiển thị danh sách khi mở trang quản trị
loadAdminProducts();
