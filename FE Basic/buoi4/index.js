

var idUpdate = -1;  //Lưu giá trị id cần update

loadTable();


//Hiển thị icon theo giá trị của theme trong localstorage
    //light hoặc chưa tồn tại = sun
    //dark = moon
    var theme = localStorage.getItem("theme");

    if (theme === "dark") {
        $("#themeId").append(`<i class="fa fa-moon-o" style="font-size:24px"></i>`);
        $("html").attr("data-theme", "dark");
    } else {
        $("#themeId").append(`<i class="fa fa-sun-o" style="font-size:24px"></i>`);
    }

    $("#themeId").click(function (e) { 
        var currentTheme = localStorage.getItem("theme");
        if (currentTheme === "light" || currentTheme == null) {
            //thay đổi css cho html để đổi màu theo theme
            $("html").attr("data-theme", "dark");
            //update giá trị cho theme trong localstorage
            localStorage.setItem("theme","dark");

            //đổi icon ở màn hình
            $("#themeId").empty();
            $("#themeId").append(`<i class="fa fa-moon-o" style="font-size:24px"></i>`);
        }else if (currentTheme === "dark") {
            $("html").attr("data-theme", "light");
            //update giá trị cho theme trong localstorage
            localStorage.setItem("theme","light");

            //đổi icon ở màn hình
            $("#themeId").empty();
            $("#themeId").append(`<i class="fa fa-sun-o" style="font-size:24px"></i>`);
        }
    });


//Hiển thị ds account
/* <tr>
                <td>1</td>
                <td>duchoang</td>
                <td>Duc@gmail.com</td>
                <td>sales</td>
                <td>PM</td>
                <!-- bs3-button + màu tương ứng: tạo button nhanh -->
                <td> 
                <a class="btn btn-primary" data-toggle="modal" href='#modal-id'>
                    <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>                    
                    </a>
                <button class="btn btn-danger">
                                
                                <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>
                                
                </button>
                </td>
            </tr>  id="account-table-body    */

function loadTable() {
    // //jqValGet:  Lấy giá trị của 1 phần tử nào đó
    // var searchValue = $("#inputSearch").val();
    // var filteredAccounts = []; //mảng chứa các account được lọc theo gtri tìm kiếm
    // if(searchValue){
    //     filteredAccounts = accounts.filter(function(account){
    //     return (
    //         account.username.includes(searchValue) ||
    //         account.email.includes(searchValue) ||
    //         account.departmentName.includes(searchValue) ||
    //         account.positionName.includes(searchValue)
    //         );
    //     });
    // }else{
    //     filteredAccounts = accounts; //ko có giá trị tìm kiếm thì lấy tất cả account
    // }
        
    var filteredAccounts = [];
    //call api để lấy ra ds account

    //jqAjax
    $.ajax({
        type: "GET",
        url: "https://6b0188641c637a569e5321b4.mockapi.io/api/v1/account",
        // data: "data",//dùng cho creat+update
        dataType: "JSON",
        success: function (response) {  //response: dữ liệu trả ra
            var filteredAccounts = response;
$(".account-table-body").empty(); // xóa hết nội dung trong tbody
    for (var i = 0; i < filteredAccounts.length; i++){
        $(".account-table-body").append(`<tr>   
                <td>${filteredAccounts[i].id}</td>
                <td>${filteredAccounts[i].username}</td>
                <td>${filteredAccounts[i].email}</td>
                <td>${filteredAccounts[i].departmentName}</td>
                <td>${filteredAccounts[i].positionName}</td>
                    <!-- bs3-button + màu tương ứng: tạo button nhanh -->
                    <td> 
                    <a class="btn btn-primary" data-toggle="modal" href='#modal-id' onclick = "editAccount(${filteredAccounts[i].id})">
                        <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>                    
                        </a>
                    <button class="btn btn-danger" onclick = deleteAccount(${filteredAccounts[i].id})>                               
                    <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>     
                    </button>
                </td>
            </tr>`);
            }
            
        }
    });     
}           


    function deleteAccount(id) {
        var confirm = window.confirm("Confirm delete account?")
        if (confirm){
        //call api để xóa dữ liệu
        $.ajax({
            type: "DELETE",
            url: "https://6b0188641c637a569e5321b4.mockapi.io/api/v1/account/"+id,
            dataType: "JSON",
            success: function (response) {
                loadTable(); // load lại danh sách account  
                alert("Xóa thành công")  
            }
        });
    }
    
}

function create(){
    //Lấy dữ liệu từ input
    var v_username = $("#inputUsername").val();
    var v_email = $("#inputEmail").val();
    var v_departmentName = $("#inputDepartmentName").val();
    var v_positionName = $("#inputpositionName").val();

    //Tạo ra 1 object
    var newAccount = {
        // id: ++id   , //tăng id lên 1
        username: v_username,
        email: v_email,
        departmentName: v_departmentName,
        positionName: v_positionName
    }

    //call api tạo account
    $.ajax({
        type: "POST",
        url: "https://6b0188641c637a569e5321b4.mockapi.io/api/v1/account",
        data: JSON.stringify(newAccount),//chuyển object -> json
        contentType: "application/json",
        success: function (response) {
            //Đóng modal
            $("#modal-id").modal("hide");

            //Reset lại các ô input
            resetModal();
            
            //Thông báo
            alert("Tạo account thành công");

            //Gọi đến function loadTable hiển thị lại danh sách
            loadTable();
        }
    });
 
}

function editAccount(id){
    idUpdate = id
    //call api để tìm ra account tương ứng
    $.ajax({
        type: "GET",
        url: "https://6b0188641c637a569e5321b4.mockapi.io/api/v1/account/"+id,
        dataType: "JSON",
        success: function (response) {
            $("#inputUsername").val(response.username);
            $("#inputEmail").val(response.email);
            $("#inputDepartmentName").val(response.departmentName);
            $("#inputpositionName").val(response.positionName);
        },
        error: function(err){
            alert("Account not found");
            $("#modal-id").modal("hide");
            loadTable();
        }
    });
    
}

function update(){
    //Lấy dữ liệu từ input
    var v_username = $("#inputUsername").val();
    var v_email = $("#inputEmail").val();
    var v_departmentName = $("#inputDepartmentName").val();
    var v_positionName = $("#inputpositionName").val();

    var updateAccount = {
        // id: ++id   , //tăng id lên 1
        username: v_username,
        email: v_email,
        departmentName: v_departmentName,
        positionName: v_positionName
    };


    //call api update account
    $.ajax({
        type: "PUT",
        url: "https://6b0188641c637a569e5321b4.mockapi.io/api/v1/account/"+ idUpdate,
        data: JSON.stringify(updateAccount),//chuyển object -> json
        contentType: "application/json",
        success: function (response) {
            //Reset lại các ô input
            resetModal();

            //Đóng modal
            $("#modal-id").modal("hide");

            //Thông báo
            alert("Update account thành công");

            //Gọi đến function loadTable hiển thị lại danh sách
            loadTable();     
        }
    });
}

function resetModal(){
    $("#inputUsername").val("");
    $("#inputEmail").val("");
    $("#inputDepartmentName").val("");
    $("#inputpositionName").val("");
    idUpdate = -1;
}

//Khi đóng modal phải reset input
$("#modal-id").on("hide.bs.modal", function () {
    resetModal();
});

//Khi mở modal hiển thị title tương ứng
$("#modal-id").on("show.bs.modal", function () {
    $(".modal-title").empty();    //Xóa nội dung trong modal title
    $(".modal-title").append(idUpdate === -1 ? "Create Account" : "Update Account");
});

// create + update
function save() {
    if (idUpdate === -1) {
        create();
    }else{
        update();
    }
}

//lấy ra vtri của tbody trong bảng
/* var body = document.getElementById("account-table-body");
    //dùng for để hiển thị ds account
    for (var i = 0; i < accounts.length; i++){
        //nối lần lượt các account vào tbody
        body.innerHTML += `<tr>
                <td>${accounts[i].id}</td>
                <td>${accounts[i].username}</td>
                <td>${accounts[i].email}</td>
                <td>${accounts[i].departmentName}</td>
                <td>${accounts[i].positionName}</td>
                <!-- bs3-button + màu tương ứng: tạo button nhanh -->
                <td> 
                <a class="btn btn-primary" data-toggle="modal" href='#modal-id'>
                    <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>                    
                    </a>
                <button class="btn btn-danger">                               
                 <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>     
                </button>
                </td>
            </tr>`;
    }*/