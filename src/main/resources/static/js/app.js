const baseUrl = "http://localhost:8081/api/food";

async function getRecommendation() {
    const query = document.getElementById("query").value;
    if (!query) {
        alert("Please enter a query!");
        return;
    }

    try {
        const response = await fetch(`${baseUrl}/search?query=${encodeURIComponent(query)}`);
        const data = await response.json();

        if (data.length === 0) {
            displayResult({ name: "No Match", description: "No restaurants matched your query." });
        } else {
            displayResult(data[0]);
        }
    } catch (err) {
        console.error(err);
        alert("Error fetching recommendations!");
    }
}

async function surpriseMe() {
    try {
        const response = await fetch(`${baseUrl}/surprise`);
        const data = await response.json();
        displayResult(data);
    } catch (err) {
        console.error(err);
        alert("Error fetching surprise recommendation!");
    }
}

function displayResult(restaurant) {
    const resultDiv = document.getElementById("result");
    resultDiv.innerHTML = `
        <div class="card p-3">
            <h3>${restaurant.name}</h3>
            <p><strong>Cuisine:</strong> ${restaurant.cuisine}</p>
            <p><strong>Price:</strong> ${restaurant.price}</p>
            <p><strong>Rating:</strong> ${restaurant.rating || "N/A"}</p>
            <p><strong>Location:</strong> ${restaurant.location}</p>
            <p><strong>Best For:</strong> ${restaurant.bestFor}</p>
            <p><strong>Description:</strong> ${restaurant.description}</p>
        </div>
    `;
}
