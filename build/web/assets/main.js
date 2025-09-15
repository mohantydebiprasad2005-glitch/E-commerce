// main.js

// Fetch product list from backend (ProductServlet)
function loadProducts() {
    fetch("ProductServlet")
        .then(res => res.text())   // Backend returns plain text rows
        .then(text => {
            const container = document.getElementById("product-list");
            const lines = text.split("\n");
            lines.forEach(line => {
                if(line.trim() === "") return;
                const p = line.split("|");
                const id = p[0], name = p[1], price = p[2], desc = p[3], img = p[4];

                const div = document.createElement("div");
                div.className = "product-card";
                div.innerHTML = `
                    <img src="images/${img}" alt="${name}">
                    <h3>${name}</h3>
                    <p>₹${price}</p>
                    <p>${desc}</p>
                    <button class="cart-btn" onclick="addToCart(${id})">Add to Cart</button>
                `;
                container.appendChild(div);
            });
        });
}

// Add product to cart (CartServlet)
function addToCart(productId) {
    fetch("CartServlet", {
        method: "POST",
        body: new URLSearchParams({
            product_id: productId,
            quantity: 1
        })
    })
    .then(res => res.text())
    .then(msg => alert(msg));
}
