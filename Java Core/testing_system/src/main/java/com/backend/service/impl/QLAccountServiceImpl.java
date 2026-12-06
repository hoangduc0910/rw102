package com.backend.service.impl;

import com.backend.QLAccount;
import com.backend.common.StringCommon;
import com.backend.repository.IQLAccountRepository;
import com.backend.repository.IQLDepartmentRepository;
import com.backend.repository.IQLPositionRepository;
import com.backend.repository.impl.QLAccountRepositoryImpl;
import com.backend.repository.impl.QLDepartmentRepositoryImpl;
import com.backend.repository.impl.QLPositionRepositoryImpl;
import com.backend.service.IQLAccountService;
import com.entity.Account;
import com.entity.Department;
import com.entity.Position;

import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class QLAccountServiceImpl implements IQLAccountService {
    private IQLAccountRepository repository;
    private IQLDepartmentRepository departmentRepository;
    private IQLPositionRepository positionRepository;


    public QLAccountServiceImpl() {
            this.repository = new QLAccountRepositoryImpl();
            this.departmentRepository = new QLDepartmentRepositoryImpl();
            this.positionRepository = new QLPositionRepositoryImpl();
    }

    @Override
    public List<Account> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Account> findByUserName(String name) {
        return repository.findByUserName(name);
    }

    @Override
    public boolean deleteAccountByName(String userName) {
        return repository.deleteAccountByName(userName);
    }

    @Override
    public boolean updateFullNameByUsername(String userName, String fullName) {
        return repository.updateFullNameByUsername(userName, fullName);
    }

    @Override
    public List<Position> getAllPosition() {
        return repository.getAllPosition();
    }

    @Override
    public List<Department> getallDepartment() {
        return repository.getallDepartment();
    }

    @Override
    public boolean themMoiAccount(Account account) {
        return repository.themMoiAccount(account);
    }

    @Override
    public boolean exitsByUserName(String username) {
        return repository.exitsByUserName(username);
    }

    @Override
    public boolean exitsByEmail(String email) {
        return repository.exitsByEmail(email);
    }

    @Override
    public boolean deleteIfExits(String userName) {
        return repository.deleteIfExits(userName);
    }

    @Override
    public String importCSV(String path) {
        //C:\Users\ACER\OneDrive\Máy tính\rw102\Java Core\CSV\input_acc.csv
        //Lấy dữ lệu từ phai theo đường dẫn ở path
        //Kiểm tra file có tồn tại không, đúng định dạng không
        File file = new File(path);
        if (!path.endsWith(".csv") ){
            return "File ko đúng định dạng";
        }
        if (!file.exists()){
            return "File ko tồn tại";
        }
        //Đọc file
        String header = null;
        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            List<Account> accounts = repository.findAll();
            Map<String, Account> mapByUsername = accounts.stream()
                    .collect(Collectors.toMap(Account::getUserName, Function.identity()));
            Map<String, Account> mapByEmail = accounts.stream()
                    .collect(Collectors.toMap(Account::getEmail, Function.identity()));

            List<Department> departments = departmentRepository.findAll();
            Map<Integer, Department> mapByDepId = departments.stream()
                    .collect(Collectors.toMap(Department::getId, Function.identity()));

            List<Position> positions = positionRepository.findAll();
            Map<Integer, Position> mapByPosId = positions.stream()
                    .collect(Collectors.toMap(pos -> pos.getId(), pos -> pos));

            String line;
            List<Account> accountsImports = new ArrayList<>();
            header = br.readLine(); // đọc dòng đầu tiên header
            List<String> errosRow = new ArrayList<>(); //Danh sách các row bị lỗi

            while ((line = br.readLine()) != null){
                List<String> errors = new ArrayList<>();    //danh sách lỗi của row đó

                String[] arrs = line.split(",",-1);
                String email = arrs[0]; //unique(dùng map) -> lấy ra toàn bộ email
                String username = arrs[1];  //unique(dùng map) -> lấy ra toàn bộ username
                String fullName = arrs[2];
                String depIdStr = arrs[3];  //tồn tại, chỉ được nhập số
                String posIdStr = arrs[4];  //tồn tại, chỉ được nhập số

//                int depId = Integer.parseInt(arrs[3]);
//                int posId = Integer.parseInt(arrs[4]);

            //Validation email
                if (Objects.isNull(email) || email.trim().isEmpty()
                || email.trim().length() <5 || email.trim().length() > 50){
                    errors.add("Email phải có độ dài từ 5-50 ký tự");
                }
                if (!email.trim().matches(StringCommon.EMAIL_REGEX)){
                    errors.add("Email không đúng định dạng");
                }
                if (mapByEmail.get(email) != null){
                    errors.add("Email đã tồn tại");
                }

            //Validation username
                if (Objects.isNull(username) || username.trim().isEmpty()
                        || username.trim().length() <5 || username.trim().length() > 50){
                    errors.add("username phải có độ dài từ 5-50 ký tự");
                }
                if (!username.trim().matches(StringCommon.USERNAME_REGEX)){
                    errors.add("username chỉ được chứa số và ch");
                }
                if (mapByUsername.get(username) != null){
                    errors.add("username đã tồn tại");
                }


                //Validation fullName
                if (Objects.isNull(fullName) || fullName.trim().isEmpty()
                        || fullName.trim().length() <5 || fullName.trim().length() > 50){
                    errors.add("Fullname phải có độ dài từ 5-50 ký tự");
                }
                if (!fullName.trim().matches(StringCommon.USERNAME_REGEX)) {
                    errors.add("Fullname chỉ được chứa số và ch");
                }


                //Validation departmentId
                Department department = new Department();
                if (Objects.isNull(depIdStr) || !depIdStr.trim().matches(StringCommon.NUMBER_REGEX)) {
                    errors.add("Department Id không đúng định dạng");
                }else {
                    department = mapByDepId.get(Integer.parseInt(depIdStr));
                    if (Objects.isNull(department)){
                        errors.add("Department Id không tồn tại");
                    }
                }


                //Validation positionId
                Position position = new Position();
                if (Objects.isNull(posIdStr) || !posIdStr.trim().matches(StringCommon.NUMBER_REGEX)) {
                    errors.add("Position Id không đúng định dạng");
                }else {
                    position = mapByPosId.get(Integer.parseInt(posIdStr));
                    if (Objects.isNull(position)){
                        errors.add("Position Id không tồn tại");
                    }
                }


                //Chuyển depId -> Department    (findById)
//                Department department = departmentRepository.findById(depId);
//                //Chuyển posId -> Position
//                Position position = positionRepository.findById(posId);

                if (errors.isEmpty()){  //Không có lỗi
                    Account acc = new Account(position, department, fullName, email, username);
                    accountsImports.add(acc);
                }else {
                    errosRow.add(line + ","+String.join("-", errors));
                }


            }

            //Thêm ds vào DB
            if (!accountsImports.isEmpty()){
                repository.createALl(accounts);
            }
            //Xuất file lỗi
            if (!errosRow.isEmpty()){
                //Địa chỉ xuất file lỗi
                String pathErr = "C:\\Users\\ACER\\OneDrive\\Máy tính\\rw102\\Java Core\\CSV\\error_account.csv";
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(pathErr))) {
                    bw.write(header+","+"error_messages");
                    bw.newLine();
                    for (String error : errosRow) {
                        bw.write(error);
                        bw.newLine();
                    }
                bw.flush();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            return String.format("Import thành công %d, import thất bại %d, %s"
                ,accountsImports.size(),errosRow.size(), !errosRow.isEmpty() ? "Đã xuất ra file lỗi error_account.csv" : "" );

        } catch (Exception e) {
            e.printStackTrace();
            return "Import thất bại";
        }
    }
}
