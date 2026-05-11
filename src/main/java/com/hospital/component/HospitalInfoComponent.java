package com.hospital.component;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoComponent {
    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    @Value("${hospital.db-ip}")
    private String dbIp;

    @PostConstruct // phương thức tự chạy sau khi Bean đc khởi tạo xong
    public void showHospitalInfo(){
        System.out.println("===== HOSPITAL CONFIG =====");
        System.out.println("Hospital Name: " + name);
        System.out.println("Hotline: " + hotline);
        System.out.println("Database IP: " + dbIp);
    }
}
