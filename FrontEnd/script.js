const API_URL = "http://localhost:8081/api/furniture";

function getFurnitureData(){

    return{
        furnitureId: Number(document.getElementById("furnitureId").value),
        furnitureName: document.getElementById("furnitureName").value,
        furnitureCategory: document.getElementById("furnitureCategory").value,
        material: document.getElementById("material").value,
        brand: document.getElementById("brand").value,
        price: Number(document.getElementById("price").value),
        stockQuantity: Number(document.getElementById("stockQuantity").value),
        warrantyYears: Number(document.getElementById("warrantyYears").value)
    };
}

async function addFurniture(){

    const furniture = getFurnitureData();

    const response = await fetch(API_URL,{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(furniture)
    });

    if(response.ok){
        alert("Furniture Added");
        loadFurniture();
    }
}

async function loadFurniture(){

    const response = await fetch(API_URL);

    const data = await response.json();

    let rows = "";

    data.forEach(furniture => {

        rows += `
        <tr>
            <td>${furniture.furnitureId}</td>
            <td>${furniture.furnitureName}</td>
            <td>${furniture.furnitureCategory}</td>
            <td>${furniture.material}</td>
            <td>${furniture.brand}</td>
            <td>${furniture.price}</td>
            <td>${furniture.stockQuantity}</td>
            <td>${furniture.warrantyYears}</td>
            <td>
                <button onclick="viewFurniture(${furniture.furnitureId})">
                    View
                </button>

                <button onclick="deleteFurniture(${furniture.furnitureId})">
                    Delete
                </button>
            </td>
        </tr>`;
    });

    document.getElementById("furnitureTable").innerHTML = rows;
}

async function viewFurniture(id){

    const response = await fetch(`${API_URL}/${id}`);

    const furniture = await response.json();

    document.getElementById("furnitureId").value=furniture.furnitureId;
    document.getElementById("furnitureName").value=furniture.furnitureName;
    document.getElementById("furnitureCategory").value=furniture.furnitureCategory;
    document.getElementById("material").value=furniture.material;
    document.getElementById("brand").value=furniture.brand;
    document.getElementById("price").value=furniture.price;
    document.getElementById("stockQuantity").value=furniture.stockQuantity;
    document.getElementById("warrantyYears").value=furniture.warrantyYears;
}

async function updateFurniture(){

    const id=document.getElementById("furnitureId").value;

    const furniture=getFurnitureData();

    const response = await fetch(`${API_URL}/${id}`,{
        method:"PUT",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(furniture)
    });

    if(response.ok){
        alert("Furniture Updated");
        loadFurniture();
    }
}

async function deleteFurniture(id){

    const response = await fetch(`${API_URL}/${id}`,{
        method:"DELETE"
    });

    const msg = await response.text();

    alert(msg);

    loadFurniture();
}

window.onload = loadFurniture;