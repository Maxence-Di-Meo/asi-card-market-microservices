let user = {"username":"John","wallet":5000};

// Fonction pour récupérer une carte par son ID
async function fetchCardById(id) {
    const response = await fetch(`http://localhost:8081/api/cards/${id}`);
    if (!response.ok) {
        throw new Error('Network response was not ok');
    }
    return response.json();
}

// Fonction pour récupérer toutes les cartes de cardList et les afficher
async function fetchAndDisplayCards() {
    try {
        // Simulez une liste d'IDs de cartes pour récupérer les informations depuis le backend
        const cardIds = [1, 2, 3, 4, 5, 6, 7];  // Vous pouvez remplacer cette liste par les IDs réels

        const cardPromises = cardIds.map(id => fetchCardById(id));
        const cards = await Promise.all(cardPromises);

        // Afficher les cartes
        setTemplate("#cardlist", "#tableContent", cards);
    } catch (error) {
        console.error('Error fetching cards:', error);
    }
}

// Fonction pour mettre à jour les informations de l'utilisateur
function setUserInfo() {
    document.getElementById("userNameId").innerHTML = user.username;
    document.getElementById("walletId").innerHTML = user.wallet;
}

// Fonction pour afficher les cartes en utilisant un modèle
function setTemplate(idTemplate, idContainer, cList) {
    let template = document.querySelector(idTemplate);
    if (template == null) {
        return;
    }

    for (const card of cList) {
        let clone = document.importNode(template.content, true);

        newContent = clone.firstElementChild.innerHTML
            .replace(/{{family_src}}/g, card.family_src)
            .replace(/{{family_name}}/g, card.family_name)
            .replace(/{{img_src}}/g, card.img_src)
            .replace(/{{name}}/g, card.name)
            .replace(/{{description}}/g, card.description)
            .replace(/{{hp}}/g, card.hp)
            .replace(/{{energy}}/g, card.energy)
            .replace(/{{attack}}/g, card.attack)
            .replace(/{{defense}}/g, card.defense)
            .replace(/{{price}}/g, card.price)
            .replace(/{{onProcessParam}}/g, card.id);

        clone.firstElementChild.innerHTML = newContent;

        let cardContainer = document.querySelector(idContainer);
        cardContainer.appendChild(clone);
    }
}

// Fonction pour traiter un clic sur une carte
function onProcess(id) {
    console.log(id);
}

// Initialisation de l'utilisateur et des cartes
setUserInfo();
fetchAndDisplayCards();
