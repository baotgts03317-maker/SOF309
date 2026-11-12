
const banners = [
    {
        title: "Chào mừng đến với Snacky",
        description: "Món ngon nhỏ, niềm vui lớn.",
        image: "https://placehold.co/1200x350?text=Welcome+to+Snacky"
    },
    {
        title: "Snack giòn thơm",
        description: "Khám phá các món snack yêu thích.",
        image: "https://placehold.co/1200x350?text=Delicious+Snack"
    },
    {
        title: "Thế giới bánh kẹo",
        description: "Nhiều món ngon dành cho bạn.",
        image: "https://placehold.co/1200x350?text=Cakes+and+Candy"
    }
];

const bannerImage = document.getElementById("banner-image");
const bannerTitle = document.getElementById("banner-title");
const bannerDescription = document.getElementById("banner-description");
const prevButton = document.getElementById("banner-prev");
const nextButton = document.getElementById("banner-next");

if (bannerImage && bannerTitle && bannerDescription) {
    let currentIndex = 0;

    // Hiển thị banner theo vị trí trong mảng
    function showBanner(index) {
        bannerImage.src = banners[index].image;
        bannerTitle.textContent = banners[index].title;
        bannerDescription.textContent = banners[index].description;
    }

    if (prevButton && nextButton) {
        prevButton.addEventListener("click", function () {
            currentIndex--;

            if (currentIndex < 0) {
                currentIndex = banners.length - 1;
            }

            showBanner(currentIndex);
        });

        nextButton.addEventListener("click", function () {
            currentIndex++;

            if (currentIndex >= banners.length) {
                currentIndex = 0;
            }

            showBanner(currentIndex);
        });
    }

    showBanner(currentIndex);
}
