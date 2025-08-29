package view;

import config.MachineConfig;
import controller.AccountController;
import controller.MachineController;
import controller.OrderController;
import controller.ServiceController;
import model.Account;
import model.Machine;
import model.Order;
import model.Service;
import util.ColorChar;
import util.FormatPrice;
import util.InputHelper;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.List;


public class MainMenu {
    private final AccountController accountManage;
    private final MachineController machineManage;
    private final ServiceController serviceManage;
    private final OrderController orderManage;
    private final InputHelper input;

    public MainMenu() {
        accountManage = new AccountController();
        machineManage = new MachineController();
        serviceManage = new ServiceController();
        orderManage = new OrderController();
        input = new InputHelper();
    }

    public void showLogin() {
        do {
            System.out.println("-------- Đăng nhập --------");
            String username = input.inputString("Username: ");
            String password = input.inputString("Password: ");
            boolean isLogged = accountManage.checkLogin(username, password);
            if (isLogged) {
                System.out.println(ColorChar.getBlue("Đăng nhập thành công!!!\n"));
                handleSystem();
                break;
            } else {
                System.out.println(ColorChar.getRed("Đăng nhập thất bại"));
            }
        } while (true);
    }

    public void handleSystem() {
        int choice;
        do {
            showMenuManage();
            choice = input.inputInt("Nhập lựa chọn: ");
            switch (choice) {
                case 0:
                    break;
                case 1:
                    handleShowAllMachines();
                    break;
                case 2:
                    handleAddMachine();
                    break;
                case 3:
                    handleUpdateMachine();
                    break;
                case 4:
                    handleDeleteMachine();
                    break;
                case 5:
                    handleAddService();
                    break;
                case 6:
                    handleEditHourlyRate();
                    break;
                case 7:
                    handleCheckBill();
                    break;
                case 8:
                    handleLoginAccountManage();
                    break;
                case 9:
                    handleShowRevenue();
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ!!\n");
                    break;
            }
        } while (choice != 0);
    }

    public void showMenuManage() {
        System.out.println("------ Quản lý phòng net -------");
        System.out.println("1. Hiển thị danh sách máy.");
        System.out.println("2. Thêm máy mới vào danh sách.");
        System.out.println("3. Sửa đổi thông tin máy.");
        System.out.println("4. Xóa máy khỏi danh sách.");
        System.out.println("5. Thêm dịch vụ vào danh sách.");
        System.out.println("6. Chỉnh sửa giá theo giờ.");
        System.out.println("7. Tính tiền (tính tiền / thêm dịch vụ).");
        System.out.println("8. Quản lý tài khoản đăng nhập.");
        System.out.println("9. Doanh thu.");
        System.out.println("0. Thoát chương trình.");
    }

    public void showAllMachines() {
        List<Machine> list = machineManage.getAllMachines();
        System.out.println("------ Danh sách máy trong quán ------");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }

    }

    public void handleShowAllMachines() {
        int choice;
        showAllMachines();
        do {
            System.out.println("---- Chức năng ----");
            System.out.println("1. Xem chi tiết máy.");
            System.out.println("2. Xem các máy đang online.");
            System.out.println("3. Xem các máy đang offline.");
            System.out.println("0. Quay lại");
            choice = input.inputInt("Nhập lựa chọn: ");
            switch (choice) {
                case 1:
                    int index = input.inputInt("Nhập số thứ tự máy: ");
                    showMachineDetail(index - 1);
                    break;
                case 2:
                    showMachineAvailable();
                    break;
                case 3:
                    handleTurnOnMachine();
                    break;
                case 0:
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ - Vui lòng chọn lại\n");
                    break;
            }
        } while (choice != 0);
    }

    public void showMachineDetail(int index) {
        try {
            Machine m = machineManage.findOneByIndex(index);
            if (m.getStatus().equals("Disable")) {
                System.out.println("Thông tin chi tiết: " + m);
            } else {
                System.out.println("Thông tin chi tiết: " + m
                        + " | Thời gian sử dụng: " + m.getUsageTime() + "(phút) | " +
                        "Tiền tương ứng: " + (machineManage.getPriceEachHour() / 60 * m.getUsageTime()));
            }
            System.out.println();
        } catch (IndexOutOfBoundsException e) {
            System.out.println(ColorChar.getRed("Không tồn tại máy này!\n"));
        }
    }

    public void handleAddMachine() {
        String name;
        System.out.println("--------- Thêm máy vào danh sách ---------");
        while (true) {
            name = input.inputString("Nhập tên máy: ");
            if (!machineManage.isExistName(name)) {
                break;
            } else System.out.println(ColorChar.getRed("Tên này đã tồn tại - Vui lòng thử lại!"));
        }
        Machine machine = new Machine(name);
        machineManage.addMachine(machine);
        System.out.println(ColorChar.getBlue("Thêm máy vào danh sách thành công!\n"));
    }

    public void handleUpdateMachine() {
        String name;
        showAllMachines();
        Machine machine = getChoiceIndexInList(machineManage.getAllMachines(), "Nhập số máy muốn sửa: ", "Không tồn tại máy này!");
        while (true) {
            name = input.inputString("Nhập tên máy mới: ");
            if (machineManage.isExistName(name)) {
                System.out.println(ColorChar.getRed("Tên này đã tồn tại - Vui lòng thử lại!"));
            } else {
                break;
            }
        }

        machine.setName(name);
        machineManage.updateMachine(machine.getId(), machine);
        System.out.println(ColorChar.getBlue("Sửa thành công!"));
    }

    public void handleDeleteMachine() {
        showAllMachines();
        Machine machine = getChoiceIndexInList(machineManage.getAllMachines(), "Nhập số máy muốn xóa: ", "Không tồn tại máy này!");

        while (true) { // confirm action delete
            System.out.println("Chắc chắn muốn xóa?");
            int choice = input.inputInt("Nhập 1 để xóa / 0 để hủy: ");
            if (choice == 1) {
                // xóa
                machineManage.deleteMachine(machine.getId());
                System.out.println(ColorChar.getBlue("Xóa thành công!"));
                return;
            } else if (choice == 0) {
                return;
            } else {
                System.out.println(ColorChar.getRed("Lựa chọn tào lao!"));
            }
        }
    }

    public List<Machine> showMachineAvailable() {
        List<Machine> avaiList = machineManage.getMachinesByStatus("Available");
        if (!avaiList.isEmpty()) System.out.println("----- Danh sách máy đang online -----");
        else System.out.println("----- Không có máy nào được bật -----");

        for (int i = 0; i < avaiList.size(); i++) {
            System.out.println((i + 1) + ". " + avaiList.get(i));
        }
        return avaiList;
    }

    public List<Machine> showMachineDisable() {
        List<Machine> disableList = machineManage.getMachinesByStatus("Disable");
        if (!disableList.isEmpty()) System.out.println("----- Danh sách máy đang offline -----");
        else System.out.println("----- Không có máy nào đang offline -----");
        for (int i = 0; i < disableList.size(); i++) {
            System.out.println((i + 1) + ". " + disableList.get(i));
        }
        return disableList;
    }

    public void handleTurnOnMachine() {
        Machine machine = getChoiceIndexInList(
                showMachineDisable(),
                "----- Nhập số máy cần bật / nhập 0 để quay lại: ",
                "Không tồn tại máy này");
        if (machine == null) return;
        else {
            Long id = machine.getId();
            boolean isSuccess = machineManage.turnOn(id);
            if (isSuccess) System.out.println(ColorChar.getBlue("Đã bật " + machine.getName()));
            else System.out.println(ColorChar.getRed("Máy đang đuợc bật"));
        }
    }

    public void handleAddService() {
        System.out.println("----- Thêm dịch vụ vào danh sách -----");
        String name = input.inputString("Nhập tên dịch vụ: ");
        double price = input.inputDouble("Nhập giá dịch vụ: ");
        boolean isSuccess = serviceManage.addService(new Service(name, price));
        if (isSuccess) System.out.println(ColorChar.getBlue("Thêm dịch vụ vào danh sách thành công!\n"));
        else System.err.println("Thêm dịch vụ vào máy không thành công!\n");
    }

    public void handleCheckBill() {
        int choice;
        do {
            System.out.println("---- Chức năng -----");
            System.out.println("1. Tính tiền");
            System.out.println("2. Thêm dịch vụ");
            System.out.println("0. Quay lại.");
            choice = input.inputInt("Nhập lựa chọn của bạn: ");
            switch (choice) {
                case 0:
                    break;
                case 1:
                    handleGetBill();
                    break;
                case 2:
                    handleAddServiceToMachine();
                    break;
                default:
                    System.out.println(ColorChar.getRed("Lựa chọn không hợp lệ"));
            }
        } while (choice != 0);
    }

    public List<Service> showAllService() {
        List<Service> services = serviceManage.getAllService();
        System.out.println("----- Danh sách dịch vụ -----");
        for (int i = 0; i < services.size(); i++) {
            System.out.println((i + 1) + ". " + services.get(i));
        }
        return services;
    }

    public void handleAddServiceToMachine() {
        Machine machine = getChoiceIndexInList(
                showMachineAvailable(),
                "Chọn số máy cần thêm dịch vụ (Nhập 0 để quay lại): ",
                "Máy không hoạt động hoặc không có"
        );
        if (machine == null) return;
        Service s = getChoiceIndexInList(
                showAllService(),
                "Chọn dịch vụ cần thêm (Nhập 0 để quay lại): ",
                "Không tồn tại dịch vụ này"
        );
        if (s == null) return;
        machine.setServices(machine.getServices() + s.getPrice());
        machineManage.updateMachine(machine.getId(), machine);
        System.out.println(ColorChar.getBlue("Thêm dịch vụ thành công"));
    }

    public void handleGetBill() {
        Machine machine = getChoiceIndexInList(
                showMachineAvailable(),
                "Chọn số máy cần tính tiền (Nhập 0 để quay lại): ",
                "Máy không hoạt động hoặc không có"
        );
        if (machine == null) return;
        double totalAmount = (double) Math.round(machineManage.getBill(machine.getId()) * 10) / 10;
        Order order = new Order(machine.getId(), totalAmount, LocalDate.now());
        orderManage.addOrder(order);
        double uTime = machine.getUsageTime();
        double priceUnit = MachineConfig.getPriceEachHour();
        DecimalFormat df = new DecimalFormat("#.#");
        System.out.println("Số tiền theo giờ ("
                + (int) uTime + "phút x " + priceUnit + "vnđ/1h): "
                + ColorChar.getBlue(df.format(uTime / 60 * priceUnit) + " vnđ"));
        System.out.println("Số tiền dịch vụ: " + ColorChar.getBlue(df.format(machine.getServices()) + " vnđ"));
        System.out.println("Tổng tiền thanh toán: " + ColorChar.getBlue(totalAmount + " vnđ"));
        machineManage.resetMachine(machine.getId());
    }

    public <T> T getChoiceIndexInList(List<T> list, String messageIn, String messageError) {
        if (list.isEmpty()) return null;
        do {
            int index = input.inputInt(messageIn);
            if (index == 0) return null;
            if (index > 0 && index <= list.size()) {
                return list.get(index - 1);
            }
            System.out.println(ColorChar.getRed(messageError));
        } while (true);
    }

    public void handleLoginAccountManage() {
        int choice;
        do {
            System.out.println("---- Quản lý tài khoản ----");
            System.out.println("1. Thêm mới.");
            System.out.println("2. Sửa.");
            System.out.println("3. Xóa.");
            System.out.println("4. Danh sách các tài khoản.");
            System.out.println("0. Quay lại");
            choice = input.inputInt("Nhập lựa chọn: ");
            switch (choice) {
                case 1:
                    handleAddAccount();
                    break;
                case 2:
                    handleUpdateAccount();
                    break;
                case 3:
                    handleDeleteAccount();
                    break;
                case 4:
                    showAllAccount();
                    break;
                case 0:
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ - Vui lòng chọn lại\n");
                    break;
            }
        } while (choice != 0);
    }

    public void showAllAccount() {
        List<Account> listAccount = accountManage.getAllAccount();
        System.out.println("---- Danh sách tài khoản -----");
        for (Account a : listAccount) {
            System.out.println(a);
        }
    }

    public void handleAddAccount() {
        String user, pass;
        while (true) { // validate required, unique username
            user = input.inputString("Nhập vào username: ");
            if (user.isEmpty()) {
                System.out.println(ColorChar.getRed("Vui lòng nhập trường này!"));
            } else if (accountManage.findByUsername(user) != null) {
                System.out.println(ColorChar.getRed("Username đã tồn tại!"));
            } else {
                break;
            }
        }
        while (true) {  // validate required password
            pass = input.inputString("Nhập vào password: ");
            if (!pass.isEmpty()) break;
            System.out.println(ColorChar.getRed("Vui lòng nhập trường này!"));
        }
        Account account = new Account(user, pass);
        accountManage.addAccount(account);
        System.out.println(ColorChar.getBlue("Thêm tài khoản thành công!"));
    }

    public void handleUpdateAccount() {
        String user, pass;
        Account account;
        showAllAccount();
        while (true) { // validate id account
            Long id = input.inputLong("Chọn id tài khoản cần sửa: ");
            account = accountManage.findOneAccount(id);
            if (account == null) {
                System.out.println(ColorChar.getRed("Id không đúng - Vui lòng nhập lại"));
            } else {
                break;
            }
        }

        // Hiển thị account cũ - oldUsername, oldPassword
        System.out.println("OldUsername: " + account.getUsername() + " - OldPassword: " + account.getPassword());

        while (true) { // validate required, unique username & same old username
            user = input.inputString("Nhập vào username: ");
            if (user.isEmpty()) {
                System.out.println(ColorChar.getRed("Vui lòng nhập trường này!"));
            } else if (user.equals(account.getUsername())) {
                System.out.println(ColorChar.getRed("Username không được trùng với oldUsername"));
            } else if (accountManage.findByUsername(user) != null) {
                System.out.println(ColorChar.getRed("Username đã tồn tại!"));
            } else break;
        }

        while (true) {  // validate required password && same old password
            pass = input.inputString("Nhập vào password: ");
            if (pass.isEmpty()) {
                System.out.println(ColorChar.getRed("Vui lòng nhập trường này!"));
            } else if (pass.equals(account.getPassword())) {
                System.out.println(ColorChar.getRed("newPassword không được trùng với oldPassword"));
            } else break;
        }

        account.setUsername(user);
        account.setPassword(pass);
        accountManage.updateAccount(account.getId(), account);
        System.out.println(ColorChar.getBlue("Sửa tài khoản thành công!"));
    }

    public void handleDeleteAccount() {
        Long id;
        showAllAccount();
        while (true) { // validate id account
            id = input.inputLong("Chọn id tài khoản cần xóa: ");
            Account account = accountManage.findOneAccount(id);
            if (account == null) {
                System.out.println(ColorChar.getRed("Id không đúng - Vui lòng nhập lại"));
            } else {
                break;
            }
        }

        while (true) { // confirm action delete
            System.out.println("Chắc chắn muốn xóa?");
            int choice = input.inputInt("Nhập 1 để xóa / 0 để hủy: ");
            if (choice == 1) {
                // xóa
                accountManage.deleteAccount(id);
                System.out.println(ColorChar.getBlue("Xóa thành công!"));
                return;
            } else if (choice == 0) {
                return;
            } else {
                System.out.println(ColorChar.getRed("Lựa chọn tào lao!"));
            }
        }
    }

    public void handleShowRevenue() {
        System.out.println("----- Quản lý doanh thu -----");
        System.out.println("1. Xem tổng doanh thu.");
        System.out.println("2. Xem doanh thu theo thời gian.");
        int choice = input.inputInt("Nhập lựa chọn của bạn: ");
        switch (choice) {
            case 0:
                return;
            case 1:
                showSumRevenue();
                break;
            case 2:
                showRevenueByDate();
                break;
            default:
                System.out.println(ColorChar.getRed("Lựa chọn không hợp lệ!"));
                break;
        }
    }

    public void showSumRevenue() {
        double revenue = orderManage.getTotalRevenue();
        System.out.println("Tổng doanh thu hệ thống: " + ColorChar.getBlue(FormatPrice.doublePrice(revenue) + " VNĐ\n"));
    }

    public void showRevenueByDate() {
        System.out.println("Doanh thu theo thời gian: ");
        LocalDate from = input.inputDate("Từ");
        LocalDate to = input.inputDate("Đến");
        double revenue = orderManage.getRevenueByDate(from, to);
        System.out.println("Tổng doanh thu " + from + " -> " + to + ": " + ColorChar.getBlue(FormatPrice.doublePrice(revenue) + " VNĐ\n"));
    }

    public void handleEditHourlyRate() {
        System.out.println("----- Sửa giá tiền trên một giờ -----");
        double newPrice = input.inputInt("Nhập giá mới: ");
        machineManage.updatePriceEachHour(newPrice);
        System.out.println(ColorChar.getBlue("Sửa thành công!"));
    }
}
