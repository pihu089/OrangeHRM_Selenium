package com.context;

import com.pages.*;
import com.base.DriverManager;

public class Test_context {
    public static LoginPage login;
    public static DashboardPage dashboard;
    public static AdminPage admin;
    public static PIMPage pim;
//    public static RecruitmentPage recruitment;
//    public static LeavePage leave;
//    public static TimePage time;
//    public static PerformancePage performance;
//    public static DirectoryPage directory;
//    public static MaintenancePage maintenance;
//    public static BuzzPage buzz;
//    public static MyInfoPage myInfo;

    public static void initPages() {
        // ensure driver is initialized
        DriverManager.getDriver();
        login = new LoginPage();
        dashboard = new DashboardPage();
        admin = new AdminPage();
        pim = new PIMPage();
//        recruitment = new RecruitmentPage();
//        leave = new LeavePage();
//        time = new TimePage();
//        performance = new PerformancePage();
//        directory = new DirectoryPage();
//        maintenance = new MaintenancePage();
//        buzz = new BuzzPage();
//        myInfo = new MyInfoPage();
    }
}