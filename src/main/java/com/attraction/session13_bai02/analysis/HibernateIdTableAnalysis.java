package com.attraction.session13_bai02.analysis;

/*
    PHẦN 1 - PHÂN TÍCH: Vì sao Hibernate bắt buộc phải có @Id?


Mỗi Entity trong JPA/Hibernate phải có định danh duy nhất (primary key).
Annotation @Id đánh dấu thuộc tính là khóa chính của bảng.


Hibernate cần @Id để:




Quản lý vòng đời đối tượng trong Persistence Context (cache cấp 1).


Phân biệt 2 object có phải cùng một bản ghi DB hay không.


Tạo câu lệnh UPDATE/DELETE chính xác theo khóa chính.


Thực hiện dirty checking (theo dõi thay đổi) đúng đối tượng.




Nếu không có @Id, Hibernate không biết danh tính bản ghi → báo lỗi:
"No identifier specified for entity".


PHẦN 1 - CÁCH CẤU HÌNH TÊN BẢNG KHÁC TÊN CLASS JAVA


Mặc định, Hibernate thường suy ra tên bảng từ tên class (ví dụ Medicine).


Để đặt tên bảng theo quy định riêng (ví dụ medicines), dùng:


@Entity
@Table(name = "medicines")


Nếu cần đổi tên cột khác với tên field Java, dùng thêm @Column(name = "...").


Ví dụ mapping đúng cho bài này:


Class: Medicine


Table DB: medicines


Khóa chính: id (gắn @Id, có thể kèm @GeneratedValue(strategy = GenerationType.IDENTITY))


 */
public final class HibernateIdTableAnalysis {

    private HibernateIdTableAnalysis() {
        // Utility class holder for documentation-only analysis.
    }
}

