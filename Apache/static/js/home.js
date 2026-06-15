let user = {"username": "John", "wallet": 5000};

function setUserInfo() {
    document.getElementById("userNameId").innerHTML = user.username;
    document.getElementById("walletId").innerHTML = user.wallet;
}

window.onload = function() {
    // Récupérer les informations de l'utilisateur depuis localStorage
    let userInfo = JSON.parse(localStorage.getItem('user'));
    if (userInfo) {
        user = userInfo;
        setUserInfo();
    }
};
