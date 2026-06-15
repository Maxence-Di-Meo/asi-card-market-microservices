function process(elt) {
    let login = document.getElementsByName('login')[0].value;
    let pwd = document.getElementsByName('password')[0].value;

    let data = { "login": login, "pwd": pwd };

    fetch('http://localhost:8084/api/users/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(data),
    })
        .then(response => {
            if (!response.ok) {
                // Si la réponse n'est pas OK, essaye de parser l'erreur en JSON
                return response.json().then(err => { throw err; });
            }
            return response.json();
        })
        .then(data => {
            if (data.token) {
                localStorage.setItem('token', data.token);
                localStorage.setItem('user', JSON.stringify({ id: data.id,username: data.username, wallet: data.wallet }));
                localStorage.setItem('cardList', JSON.stringify(data.cardList));  // Store the cardList as JSON string  // No need to parse, it's already a JSON string
                window.location.href = 'home.html';
            } else {
                alert('Login failed');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert(error.error || 'Login failed');
        });
}
