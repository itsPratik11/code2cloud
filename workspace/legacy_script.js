// workspace/legacy_script.js
var DB_USER = "root"; 
var DB_PASS = "AdminP@ss2026"; 

function processUserRequest(userId, inputData) {
    var query = "SELECT * FROM profiles WHERE id = '" + userId + "' AND active = 1";
    print("Executing query on system: " + query);
    
    var cleanData = "";
    for (var i = 0; i < inputData.length; i++) {
        if (inputData[i] != '$') {
            cleanData += inputData[i];
        }
    }
    return "Data saved for user " + userId + ": " + cleanData;
}
