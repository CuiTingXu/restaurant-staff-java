import java.util.ArrayList;
import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        // 场景：餐厅日常运营管理
        
        // 创建对象
        Child1 waiter = new Child1("张伟", 2, 5);
        Child2 chef = new Child2("李娜", 5, "中式烹饪");
        OtherClass table1 = new OtherClass(1, 4);
        OtherClass table2 = new OtherClass(2, 6);
        
        // 输出初始对象信息
        System.out.println("=== 餐厅初始状态 ===");
        System.out.println(waiter);
        System.out.println(chef);
        System.out.println(table1);
        System.out.println(table2);
        
        // 用户输入功能 - 改变对象状态
        System.out.println("\n=== 员工信息更新 ===");
        System.out.print("请输入服务员新的工作经验年数: ");
        int newExp = In.readInt();
        waiter.setExperienceYears(newExp);
        
        // 使用if语句处理用户选择
        System.out.print("是否安排厨师准备今日特色菜? (1=是, 2=否): ");
        int choice = In.readInt();
        boolean prepareSpecial;
        
        if (choice == 1) {
            prepareSpecial = true;
            chef.prepareSpecialDish();
            System.out.println("厨师开始准备特色菜...");
        } else {
            prepareSpecial = false;
            System.out.println("今日不准备特色菜");
        }
        
        // 使用ArrayList管理多个餐桌
        ArrayList<OtherClass> tables = new ArrayList<>();
        tables.add(table1);
        tables.add(table2);
        tables.add(new OtherClass(3, 2));
        tables.add(new OtherClass(4, 8));
        
        // 使用for循环处理所有餐桌
        System.out.println("\n=== 餐桌状态检查 ===");
        for (int i = 0; i < tables.size(); i++) {
            OtherClass table = tables.get(i);
            if (table.isOccupied()) {
                System.out.println("餐桌 " + table.getTableNumber() + " - 已占用");
            } else {
                System.out.println("餐桌 " + table.getTableNumber() + " - 空闲");
            }
        }
        
        // 预订餐桌 - 用户输入决定
        System.out.print("\n请输入要预订的餐桌号: ");
        int tableToReserve = In.readInt();
        boolean foundTable = false;
        
        for (int i = 0; i < tables.size(); i++) {
            OtherClass table = tables.get(i);
            if (table.getTableNumber() == tableToReserve) {
                table.reserve();
                foundTable = true;
                break;
            }
        }
        
        if (!foundTable) {
            System.out.println("未找到编号为 " + tableToReserve + " 的餐桌");
        }
        
        // 使用while循环模拟服务过程
        System.out.println("\n=== 服务员工作模拟 ===");
        int customersServed = 0;
        while (customersServed < 3) {
            waiter.performDuty();
            customersServed++;
        }
        
        // 对象数组与null值演示
        Parent[] staffMembers = new Parent[4];
        staffMembers[0] = waiter;
        staffMembers[1] = chef;
        staffMembers[2] = new Child1("王芳", 1, 2);
        staffMembers[3] = null; // 第四个位置为空
        
        System.out.println("\n=== 员工数组状态 ===");
        for (int i = 0; i < staffMembers.length; i++) {
            if (staffMembers[i] != null) {
                System.out.println("位置 " + i + ": " + staffMembers[i].getName());
            } else {
                System.out.println("位置 " + i + ": 空缺职位");
            }
        }
        
        // 异常处理演示
        try {
            if (staffMembers[3] == null) {
                throw new NullPointerException("发现空缺的员工位置");
            }
        } catch (NullPointerException e) {
            System.out.println("捕获异常: " + e.getMessage());
        }
        
        // 最终对象信息输出
        System.out.println("\n=== 最终状态汇总 ===");
        System.out.println(waiter);
        System.out.println(chef);
        System.out.println("餐桌1: " + table1);
        System.out.println("餐桌2: " + table2);
        
        // 方法调用展示
        System.out.println("\n=== 工作汇报 ===");
        System.out.println(waiter.reportWork());
        System.out.println(chef.reportWork());
    }
    
    // 输入处理类
    static class In {
        private static Scanner scanner = new Scanner(System.in);
        
        public static int readInt() {
            try {
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.println("输入格式错误，请输入整数！");
                scanner.next(); // 清除错误输入
                return 0;
            }
        }
    }
}

class Parent {
    // 私有属性实现数据封装
    private String name;
    private int experienceYears;
    
    // 构造方法
    public Parent(String name, int experienceYears) {
        this.name = name;
        this.experienceYears = experienceYears;
    }
    
    // getter和setter方法
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getExperienceYears() {
        return experienceYears;
    }
    
    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }
    
    // 方法1：有返回值
    public String reportWork() {
        return "员工 " + name + " - 工作经验: " + experienceYears + "年";
    }
    
    // 方法2：将被重写的方法
    public void performDuty() {
        System.out.println(name + " 正在执行工作职责");
    }
}

class Child1 extends Parent {
    // 子类独有属性
    private int tablesServed;
    
    // 构造方法
    public Child1(String name, int experienceYears, int tablesServed) {
        super(name, experienceYears);
        this.tablesServed = tablesServed;
    }
    
    // 独有属性的getter和setter
    public int getTablesServed() {
        return tablesServed;
    }
    
    public void setTablesServed(int tablesServed) {
        this.tablesServed = tablesServed;
    }
    
    // 重写方法1
    @Override
    public String reportWork() {
        return super.reportWork() + "，已服务餐桌: " + tablesServed + "桌";
    }
    
    // 重写方法2：修改属性值
    @Override
    public void performDuty() {
        super.performDuty();
        tablesServed++;
        System.out.println(super.getName() + " 完成一桌服务，累计: " + tablesServed + "桌");
    }
    
    @Override
    public String toString() {
        return "服务员[姓名=" + super.getName() + 
               ", 经验=" + super.getExperienceYears() + "年" +
               ", 服务桌数=" + tablesServed + "]";
    }
}

class Child2 extends Parent {
    // 子类独有属性
    private String specialty;
    
    // 构造方法
    public Child2(String name, int experienceYears, String specialty) {
        super(name, experienceYears);
        this.specialty = specialty;
    }
    
    // 独有属性的getter和setter
    public String getSpecialty() {
        return specialty;
    }
    
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
    
    // 重写方法1
    @Override
    public String reportWork() {
        return super.reportWork() + "，专长: " + specialty;
    }
    
    // 重写方法2
    @Override
    public void performDuty() {
        super.performDuty();
        System.out.println(super.getName() + " 正在烹饪 " + specialty + " 菜品");
    }
    
    // 子类特有方法
    public void prepareSpecialDish() {
        System.out.println(super.getName() + " 正在精心准备特色菜");
    }
    
    @Override
    public String toString() {
        return "厨师[姓名=" + super.getName() + 
               ", 经验=" + super.getExperienceYears() + "年" +
               ", 专长=" + specialty + "]";
    }
}

class OtherClass {
    // 私有属性
    private int tableNumber;
    private int capacity;
    private boolean occupied;
    
    // 构造方法
    public OtherClass(int tableNumber, int capacity) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.occupied = false;
    }
    
    // getter和setter方法
    public int getTableNumber() {
        return tableNumber;
    }
    
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public boolean isOccupied() {
        return occupied;
    }
    
    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
    
    // 方法1：修改属性值
    public void reserve() {
        this.occupied = true;
        System.out.println("餐桌 " + tableNumber + " 预订成功");
    }
    
    // 方法2
    public void clearTable() {
        this.occupied = false;
        System.out.println("餐桌 " + tableNumber + " 已清理");
    }
    
    @Override
    public String toString() {
        String status = occupied ? "已占用" : "空闲";
        return "餐桌[编号=" + tableNumber + 
               ", 容量=" + capacity + "人" +
               ", 状态=" + status + "]";
    }
}