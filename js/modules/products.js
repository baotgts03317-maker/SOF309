
import { getProducts } from "./data.js";
import { renderProducts } from "./utils.js";

// Lấy các phần tử HTML
const productList = document.getElementById("product-list");
const searchInput = document.getElementById("search-input");
const categoryFilter = document.getElementById("category-filter");
const sortSelect = document.getElementById("sort-select");

// Lọc và sắp xếp sản phẩm
function loadProducts() {
    let products = getProducts();

    // Tìm kiếm theo tên
    if (searchInput && searchInput.value.trim() !== "") {
        const keyword = searchInput.value.toLowerCase();

        products = products.filter(product =>
            product.name.toLowerCase().includes(keyword)
        );
    }

    // Lọc theo danh mục
    if (categoryFilter && categoryFilter.value !== "all") {
        products = products.filter(product =>
            product.category === categoryFilter.value
        );
    }

    // Sắp xếp theo giá
    if (sortSelect) {
        if (sortSelect.value === "low-high") {
            products.sort((a, b) => a.price - b.price);
        } else if (sortSelect.value === "high-low") {
            products.sort((a, b) => b.price - a.price);
        }
    }

    renderProducts(productList, products);
}

// Lắng nghe thao tác tìm kiếm, lọc và sắp xếp
if (searchInput) {
    searchInput.addEventListener("input", loadProducts);
}

if (categoryFilter) {
    categoryFilter.addEventListener("change", loadProducts);
}

if (sortSelect) {
    sortSelect.addEventListener("change", loadProducts);
}

// Chỉ chạy khi trang có danh sách sản phẩm
if (productList) {
    loadProducts();
}
