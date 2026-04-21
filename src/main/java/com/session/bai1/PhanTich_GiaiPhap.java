package com.session.bai1;

import org.apache.catalina.Server;

public class PhanTich_GiaiPhap {
}

//
//1. Tại sao gọi là "Starter"?
//
//Nó là một "gói combo" chứa sẵn các thư viện đã được test tương thích với nhau. Giúp lập trình viên
//không phải tự tìm và cấu hình từng thư viện lẻ, tránh lỗi xung đột phiên bản.
//
//        2. Nó bao gồm những thư viện chính nào?
//Chỉ với 1 dòng spring-boot-starter-web, nó tự động tải về:
//
//spring-webmvc: Lõi tạo API và xử lý Web (Controller, Routing).
//
//spring-boot-starter-tomcat: Server Tomcat nhúng sẵn (Chạy luôn không cần cài đặt server rời).
//
//jackson-databind: Thư viện tự động chuyển đổi Object Java sang JSON và ngược lại.