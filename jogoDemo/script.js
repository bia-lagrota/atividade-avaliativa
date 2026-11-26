
document.getElementById("formPet").addEventListener("submit", function(event) {
    event.preventDefault();

    const dados = new FormData();

    dados.append("name", document.getElementById("name").value);
    dados.append("type", document.getElementById("type").value);
    dados.append("breed", document.getElementById("breed").value);
    dados.append("age", document.getElementById("age").value);
    dados.append("sex", document.getElementById("sex").value);
    dados.append("tutorName", document.getElementById("tutorName").value);

    const thumbnail = document.getElementById("thumbnail").files[0];

    if (!thumbnail) {
        alert("Selecione uma imagem!");
        return;
    }

    dados.append("thumbnail", thumbnail);

    fetch("http://localhost:8080/pets", {
        method: "POST",
        body: dados
    })
    .then(async response => {
        if (!response.ok) {
            const erro = await response.text();
            throw new Error(erro || "Erro HTTP: " + response.status);
        }

        return response.json();
    })
    .then(data => {
        alert("Pet cadastrado com sucesso!");
        console.log(data);
        document.getElementById("formPet").reset();
    })
    .catch(error => {
        console.error("Erro:", error);
        alert("Erro ao cadastrar: " + error.message);
    });
});
