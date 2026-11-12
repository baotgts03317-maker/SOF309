
const defaultProducts = [
    {
        id: 1,
        name: "Snack khoai tây",
        price: 25000,
        category: "Snack",
        image: "https://placehold.co/300x200?text=Potato+Snack",
        description: "Snack khoai tây giòn ngon."
    },
    {
        id: 2,
        name: "Bánh quy chocolate",
        price: 30000,
        category: "Bánh",
        image: "https://placehold.co/300x200?text=Chocolate+Cookies",
        description: "Bánh quy thơm vị chocolate."
    },
    {
        id: 3,
        name: "Kẹo dẻo trái cây",
        price: 15000,
        category: "Kẹo",
        image: "https://placehold.co/300x200?text=Fruit+Candy",
        description: "Kẹo dẻo có vị trái cây."
    },
    {
        id: 4,
        name: "Bánh snack phô mai",
        price: 20000,
        category: "Snack",
        image: "https://placehold.co/300x200?text=Cheese+Snack",
        description: "Snack giòn với vị phô mai."
    },
    {
        id: 5,
        name: "Snack rong biển",
        price: 18000,
        category: "Snack",
        image: "https://placehold.co/300x200?text=Seaweed+Snack",
        description: "Snack rong biển thơm ngon."
    },
    {
        id: 6,
        name: "Bánh quy bơ",
        price: 28000,
        category: "Bánh",
        image: "https://placehold.co/300x200?text=Butter+Cookies",
        description: "Bánh quy bơ giòn và thơm."
    },
    {
        id: 7,
        name: "Kẹo chocolate",
        price: 22000,
        category: "Kẹo",
        image: "https://placehold.co/300x200?text=Chocolate+Candy",
        description: "Kẹo chocolate ngọt dịu."
    },
    {
        id: 8,
        name: "Snack bắp",
        price: 17000,
        category: "Snack",
        image: "https://placehold.co/300x200?text=Corn+Snack",
        description: "Snack bắp giòn, dễ ăn."
    },
    {
        id: 9,
        name: "Bánh gạo giòn",
        price: 25000,
        category: "Bánh",
        image: "https://placehold.co/300x200?text=Rice+Crackers",
        description: "Bánh gạo giòn thơm."
    },
    {
        id: 10,
        name: "Kẹo dâu",
        price: 12000,
        category: "Kẹo",
        image: "https://placehold.co/300x200?text=Strawberry+Candy",
        description: "Kẹo vị dâu ngọt ngào."
    },
    {
        id: 11,
        name: "Snack BBQ",
        price: 23000,
        category: "Snack",
        image: "https://placehold.co/300x200?text=BBQ+Snack",
        description: "Snack vị thịt nướng BBQ."
    },
    {
        id: 12,
        name: "Bánh quy dâu",
        price: 32000,
        category: "Bánh",
        image: "https://placehold.co/300x200?text=Strawberry+Cookies",
        description: "Bánh quy có vị dâu thơm ngon."
    }
];


// Đọc danh sách sản phẩm
export function getProducts() {
    const data = localStorage.getItem("snacky_products");

    if (data) {
        return JSON.parse(data);
    }

    // Lần đầu chạy thì lưu dữ liệu mẫu
    localStorage.setItem(
        "snacky_products",
        JSON.stringify(defaultProducts)
    );

    return defaultProducts;
}

// Lưu danh sách sản phẩm
export function saveProducts(products) {
    localStorage.setItem(
        "snacky_products",
        JSON.stringify(products)
    );
}

// Đọc giỏ hàng
export function getCart() {
    return JSON.parse(localStorage.getItem("snacky_cart")) || [];
}

// Lưu giỏ hàng
export function saveCart(cart) {
    localStorage.setItem("snacky_cart", JSON.stringify(cart));
}
