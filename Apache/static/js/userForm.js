function process(elt) {
    let login = document.getElementsByName('first-name')[0].value;
    let lastName = document.getElementsByName('last-name')[0].value;
    let pwd = document.getElementsByName('password')[0].value;

    let data = { "login": login, "lastName": lastName, "pwd": pwd };

    fetch('http://localhost:8084/api/users/register', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(data),
    })
        .then(response => {
            if (!response.ok) {
                // Try to parse the error response as JSON
                return response.json().then(err => { throw err; });
            }
            return response.json();
        })
        .then(data => {
            window.location.href = 'loginUser.html';
        })
        .catch(error => {
            console.error('Error:', error);
            document.getElementById('message').innerText = error.error || 'Failed to create user.';
            document.getElementById('message').style.color = 'red';
        });
}

function check(input) {
    console.log("checked");
}