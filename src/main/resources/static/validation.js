function validateStudent(student){
    console.log("NEW VALIDATION CODE RUNNING");
    

    const nameRegax = /^[A-Za-z ]+$/;
    const emailRegax = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const phoneRegax = /^\+91-\d{10}$/;
    if(student.first_name.trim() == ""){
        alert("First name required")
        return false
    }

    if(!nameRegax.test(student.first_name)){
        alert("Number or special character not allowed in firt name");
        return false;
    }

    if(student.first_name.length<2 || student.first_name.length >50){
        alert("First name must be between 2 and 50 characters");
        return false;
    }

    if(student.last_name.trim() == ""){
        alert("First name required");
        return false;
    }

    if(!nameRegax.test(student.last_name)){
        alert("Number or special character not allowed in firt namey");
        return false;
    }

     if(student.last_name.length<2 || student.last_name.length >50){
        alert("Last name must be between 2 and 50 characters");
        return false;
    }

    if(!emailRegax.test(student.emailId)){
        alert("Enter valid Email Id");
        return false;
    }

    if(student.bDate !== ""){
        const dob = new Date(student.bDate);
        const today = new Date;

        let age = today.getFullYear() - dob.getFullYear();
        const monthDiff = today.getMonth() - dob.getMonth();

        if(monthDiff<0 ||
            (monthDiff ===0 && today.getDate() < dob.getDate())
        ){
            age--;
        }

        if(age < 10 || age > 30){
            alert("Student age must be between 10 to 30");
            return false;
        }
    }

    if (student.phoneNo === "+91-") {
        student.phoneNo = "";
    }

    if(student.phoneNo !== "" && !phoneRegax.test(student.phoneNo)){
            alert("Phone must be in this format: +91-9999999999");
            return false
    }

    if(student.address.length > 255){
            alert("Address must be maximum 255 characters");
            return false;
    }

    if(student.gpa !== ""){
            const gpa = parseFloat(student.gpa);
            if(gpa < 0 || gpa > 10){
                alert("GPA must be between 0.0 to 10.0");
                return false;
            }
            student.gpa = Number(gpa.toFixed(1));
    }else {
        student.gpa = "0";
    }

    if(student.status !== "active" &&
            student.status !== "inactive" &&
            student.status !== "graduated"
        ){
            alert("Invalid status");
            return false;
    }

     return true;
}