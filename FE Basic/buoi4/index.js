

var idUpdate = -1;  //Lưu giá trị id cần update
var URL = "http://localhost:8080/api/v1/accounts";
var page = 1;//trang htai
var sortOrder = "asc";//mặc định là sx tăng dần
var sortColumn = "";//cột đang được sxep
var sort = "";
loadTable();
loadDepartments();
loadPositions();


//Hiển thị icon theo giá trị của theme trong localstorage
    //light hoặc chưa tồn tại = sun
    //dark = moon
    var theme = localStorage.getItem("theme");

    if (theme === "dark") {
        $("#themeId").append(`<i class="fa fa-moon-o" style="font-size:24px"></i>`);
        $("html").attr("data-theme", "dark");
    } else {
        $("#themeId").append(`<i class="fa fa-sun-o" style="font-size:24px"></i>`);
        $("html").attr("data-theme", "light");
    }

    function loadDepartments(){
        //call api để lấy danh sách department
        $.ajax({
            type: "GET",
            url: "http://localhost:8080/api/v1/departments",
            dataType: "JSON",
            success: function (response) {
                $("#inputDepartmentName").empty();
                for (var i = 0; i < response.length; i++){
                    $("#inputDepartmentName").append(
                        `<option value="${response[i].id}">${response[i].name}</option>`);
                }
            }
        });
    }

    function loadPositions(){
        //call api để lấy danh sách department
        $.ajax({
            type: "GET",
            url: "http://localhost:8080/api/v1/positions",
            dataType: "JSON",
            success: function (response) {
                $("#inputPositionName").empty();
                for (var i = 0; i < response.length; i++){
                    $("#inputPositionName").append(
                        `<option value="${response[i].id}">${response[i].name}</option>`);
                }
            }
        });
    }


    //jqclick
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

function loadTable(v_page) {
    var filteredAccounts = [];
    var urlSearch = URL;
    var size = $("#inputSize").val();
    //call api để lấy ra ds account
    if(v_page != null){
        page = v_page;
    }

    urlSearch = URL + `?page=${page}&size=${size}&sort=${sort}`; 
    
    //jqAjax
    $.ajax({
        type: "GET",
        url: urlSearch,
        dataType: "JSON",   
        success: function (response) {  //response: dữ liệu trả ra
            var filteredAccounts = response.content;
$(".account-table-body").empty(); // xóa hết nội dung trong tbody
    for (var i = 0; i < filteredAccounts.length; i++){
        $(".account-table-body").append(`<tr>   
                <td>${filteredAccounts[i].id}</td>
                <td>${filteredAccounts[i].username}</td>
                <td>${filteredAccounts[i].fullName}</td>
                <td>${filteredAccounts[i].email}</td>
                <td>${filteredAccounts[i].departmentName != null ? filteredAccounts[i].departmentName :"-"}</td>
                <td>${filteredAccounts[i].positionName != null ? filteredAccounts[i].positionName :"-"}</td>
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
            //Hiển thị phân trang
            $(".pagination").empty();
            $(".pagination").append(`<li><a href="#">&laquo;</a></li>`);
            for (let i = 0; i < response.totalPages; i++) {
                $(".pagination").append(`<li><a href="#" onclick= "loadTable(${i+1})" >${i+1}</a></li>`);
            }
            $(".pagination").append(`<li><a href="#">&raquo;</a></li>`);

            //Hiển thị size
            $("#inputSize").val(response.size);
        }
    });     
}       


            //Khi thay đổi size thì load lại ds account
            //jqchange
            $("#inputSize").change(function (e) { 
                loadTable(1);
            });


        
        $("th").click(function (e) {
            var colName = $(this).text();
            //tên cột $(this).text()
            if(sortColumn != $(this).attr("id")){
            //click vào cột lần đầu tiên thì sx tăng dần
            sortOrder = "asc";
            sortColumn = $(this).attr("id");
            }else{
                //click lần thứ 2 sx giảm dần
                sortOrder = sortOrder === "asc"? "desc" : "asc";
            }
            $(this).empty();//xóa hết nd trong th
            $(".sort-icon").hide();
            $(this).append(colName); // thêm lại tên cột
            $(this).append(`<span 
                 class=" sort-icon glyphicon 
                glyphicon-triangle-${sortOrder === "asc" ?
                     "top" : "bottom"}" aria-hidden="true"></span>`);
          sort = sortColumn + "," + sortOrder;
          loadTable(null);
        });    


    function deleteAccount(id) {
        var confirm = window.confirm("Confirm delete account?")
        if (confirm){
        //call api để xóa dữ liệu
        $.ajax({
            type: "DELETE",
            url: URL+"/"+id,
            // dataType: "JSON",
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
    var v_fullName = $("#inputFullname").val();
    var v_email = $("#inputEmail").val();
    var v_departmentId = $("#inputDepartmentName").val();
    var v_positionId = $("#inputPositionName").val();

    //Tạo ra 1 object
    var newAccount = {
        // id: ++id   , //tăng id lên 1
        username: v_username,
        fullName: v_fullName,
        email: v_email,
        departmentId: v_departmentId,
        positionId: v_positionId    
    }

    //call api tạo account
    $.ajax({
        type: "POST",
        url: URL,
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
        url: URL+"/"+id,
        dataType: "JSON",
        success: function (response) {
            $("#inputUsername").val(response.username);
            $("#inputFullname").val(response.fullName);
            $("#inputEmail").val(response.email);
            $("#inputDepartmentName").val(response.departmentId);
            $("#inputPositionName").val(response.positionId);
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
    var v_fullName = $("#inputFullname").val();
    var v_email = $("#inputEmail").val();
    var v_departmentName = $("#inputDepartmentName").val();
    var v_positionName = $("#inputpositionName").val();

    var updateAccount = {
        // id: ++id   , //tăng id lên 1
        username: v_username,
        fullName: v_fullName,
        email: v_email,
        departmentName: v_departmentName,
        positionName: v_positionName
    };


    //call api update account
    $.ajax({
        type: "PUT",
        url: URL+"/"+ idUpdate,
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
    $("#inputFullname").val("");
    $("#inputEmail").val("");
    loadDepartments;
    loadPositions;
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