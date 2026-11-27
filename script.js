let company = document.getElementById("companyName");
let jobrole = document.getElementById("jobRole");
let applications = [];

function showCompanyAndRole(){
    if (company.value.trim() === "" || jobrole.value.trim() === ""){
        console.log("Company name and role are required");
        return;
    }
    applications.push({
        company: company.value,
        role: jobrole.value
    });
    let result = document.getElementById("applicationResult");
    result.textContent = "";
    for (let i = 0; i < applications.length; i++){
        
        result.textContent += applications[i].company + " - " + applications[i].role + " | ";

    }
    console.log(applications);
}

function deleteApplication(index){
    applications.splice(index);
}
    
    


