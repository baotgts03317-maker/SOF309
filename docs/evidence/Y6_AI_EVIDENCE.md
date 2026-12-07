# Y6 — Minh chứng sử dụng AI trong các giai đoạn

**Dự án:** Hospital Management  
**Công cụ AI ghi nhận:** Codex (GPT-6), phiên làm việc hiện tại  
**Mục đích:** Lưu prompt, đầu ra AI, đối chiếu với mã cuối, kết quả debug và quyết định review theo năm giai đoạn trong đề.

> Ghi chú trung thực: Prompt và phần phân tích Y6 dưới đây được ghi lại/hoàn thiện trong phiên làm tài liệu này, dựa trên mã nguồn, log và workflow hiện có. Các đoạn “AI nháp” được đánh dấu là bản sinh để đối chiếu hiện tại, không khẳng định là bản ghi lịch sử nguyên văn của thời điểm code ban đầu.

## 1. Thiết kế Test Plan và Test Case — Gen AI + RAG

- **Prompt, bản AI sinh và bản đã chỉnh:** [Y2_AI_Prompt_Versions.docx](../Y2_AI_Prompt_Versions.docx).
- **RAG context:** `UserServiceImpl.java`, `AppointmentServiceImpl.java`, DTO đăng ký/đặt lịch, `AdminController.java` và các test hiện có.
- **Kết quả cuối:** workbook [Y2_Test_Cases.xlsx](../Y2_Test_Cases.xlsx), gồm Test Plan và 65 test case; chỉ các ca được ghi rõ đã có script mới tính là đã tự động hóa.
- **Rà soát:** chỉ giữ quy tắc xác minh được trong source/test; ghi rõ lịch trùng hiện xét bác sĩ + ngày, không suy đoán xét giờ.

## 2. Viết Page Object và Test Script

### Prompt

> Tạo Page Object bằng Java/Selenium cho đăng ký, đăng nhập và quản lý user. Tạo test đầu-cuối cho đăng ký bệnh nhân, đăng nhập bệnh nhân, đăng xuất, đăng nhập admin, khóa/mở khóa và xóa user. Dùng H2 profile, email duy nhất thuộc example.test, chờ trạng thái trang thay vì sleep cố định, xác nhận hộp thoại khi thao tác quản trị, và bảo đảm đóng trình duyệt sau test. Chỉ dùng locator/route hiện có trong ứng dụng.

### Bản AI sinh ban đầu (v1 — đoạn đại diện)

```java
public class AdminUsersPage {
    private WebDriver driver;

    public AdminUsersPage(WebDriver driver) { this.driver = driver; }

    public void delete(String email) {
        WebElement row = driver.findElement(
            By.xpath("//tr[.//*[text()='" + email + "']]")
        );
        row.findElement(By.xpath(
            ".//button[contains(@onclick,'/admin/users/delete/')]"
        )).click();
        driver.switchTo().alert().accept();
    }
}
```

Đây là bản khởi đầu ngắn để hiện thực thao tác xóa; chưa gom logic tìm hàng/xác nhận để tái sử dụng cho khóa và mở khóa.

### AI nháp Test Script (v1 — đoạn đại diện)

```java
@Test
@Tag("smoke")
void registerLoginAndManageUser() {
    String email = "patient-" + UUID.randomUUID() + "@example.test";
    registration.open(base);
    registration.registerPatient("Bệnh nhân thử nghiệm", email,
        "0900000002", "Patient123!");
    assertTrue(driver.getCurrentUrl().contains("/login"));
    login.login(email, "Patient123!");
    assertTrue(driver.getCurrentUrl().contains("/patient/dashboard"));
    // Tiếp tục đăng xuất, đăng nhập admin và thao tác CRUD user.
}
```

Đoạn nháp thể hiện luồng chính, nhưng kiểm tra URL ngay sau submit có thể chạy trước khi trình duyệt chuyển trang; phần CRUD cũng chưa có điều kiện chờ trạng thái.

### Bản cuối đã rà soát

Trong [AdminUsersPage.java](../../src/test/java/com/hospital/pages/AdminUsersPage.java), driver là `final`; `rowFor(email)` dùng chung locator chuẩn hóa khoảng trắng; `lock`, `unlock`, `delete` dùng chung `confirm(email, path)`. Ví dụ phần cốt lõi:

```java
public WebElement rowFor(String email) {
    return driver.findElement(By.xpath(
        "//tr[.//*[normalize-space(text())='" + email + "']]"
    ));
}
public void lock(String email) { confirm(email, "/admin/users/lock/"); }
public void unlock(String email) { confirm(email, "/admin/users/unlock/"); }
public void delete(String email) { confirm(email, "/admin/users/delete/"); }
private void confirm(String email, String path) {
    rowFor(email).findElement(By.xpath(
        ".//button[contains(@onclick,'" + path + "')]"
    )).click();
    driver.switchTo().alert().accept();
}
```

Trong [HospitalUiSmokeTest.java](../../src/test/java/com/hospital/HospitalUiSmokeTest.java), bản cuối dùng email UUID, explicit wait cho chuyển trang/trạng thái CRUD, H2 test profile và `@AfterEach` để đóng browser. Ví dụ phần đã chỉnh:

```java
registration.registerPatient("Bệnh nhân thử nghiệm", email, "0900000002", "Patient123!");
wait.until(ExpectedConditions.urlContains("/login"));
login.login(email, "Patient123!");
wait.until(ExpectedConditions.urlContains("/patient/dashboard"));
```

Các Page Object còn lại: [RegistrationPage.java](../../src/test/java/com/hospital/pages/RegistrationPage.java), [LoginPage.java](../../src/test/java/com/hospital/pages/LoginPage.java). Bản chạy cuối của test UI: 1 test, 0 lỗi, 0 thất bại; toàn bộ profile smoke: 3 test, 0 lỗi, 0 thất bại.

### Đối chiếu v1 → bản cuối

| Nội dung | AI nháp v1 | Bản cuối | Lý do chỉnh |
|---|---|---|---|
| Tìm hàng user | Tìm trực tiếp trong thao tác xóa | Tách `rowFor(email)` và dùng `normalize-space` | Dùng chung cho khẳng định trạng thái, khóa, mở khóa và xóa |
| Thao tác CRUD | Chỉ minh họa xóa | Một helper `confirm` nhận route khóa/mở khóa/xóa | Giảm lặp và bảo đảm xác nhận alert nhất quán |
| Dữ liệu kiểm thử | Email cố định trong ví dụ ban đầu | UUID + `example.test` | Tránh trùng giữa các lần chạy, không dùng dữ liệu thật |
| Chờ giao diện | Chưa thể hiện trong đoạn nháp | `WebDriverWait`/`ExpectedConditions` | Chờ điều kiện thay vì phụ thuộc thời gian cố định |

## 3. Xử lý lỗi và Debug

### Log được đưa vào ngữ cảnh

```text
org.h2.jdbc.JdbcSQLSyntaxErrorException:
Syntax error in SQL statement "insert into users (...) values (...) returning id"
```

### Prompt phân tích

> Phân tích log lỗi H2 khi chạy test Spring Boot: câu SQL insert vào `users` có `returning id`. Hãy xác định nguyên nhân có căn cứ từ cấu hình database/dialect, đề xuất thay đổi chỉ áp dụng cho test profile để không ảnh hưởng PostgreSQL production, và nêu cách xác minh sau khi sửa.

### Phân tích AI và cách xử lý

AI nhận định Hibernate đang dùng dialect PostgreSQL khi chạy trên H2 nên phát sinh cú pháp `returning id` không phù hợp. Đề xuất đặt H2 dialect trong `src/test/resources/application-test.properties`, giữ nguyên cấu hình production PostgreSQL. Bản sửa hiện có khai báo `org.hibernate.dialect.H2Dialect` trong test profile; ghi nhận ban đầu sau sửa là 7 test đạt, 0 lỗi. Log và kết quả được lưu tại [GHI_NHAN_LOI_KIEM_THU.md](GHI_NHAN_LOI_KIEM_THU.md) và [KET_QUA_CHAY_TEST.md](KET_QUA_CHAY_TEST.md).

## 4. GitHub Actions

### Prompt yêu cầu AI tạo workflow

> Sinh GitHub Actions workflow cho dự án Java 17/Maven Spring Boot. Tự chạy khi push và pull request; có thể chạy thủ công; tạo job JUnit chạy toàn bộ test và job smoke chạy `-Psmoke`; cài Chrome cho Selenium; sau mỗi job luôn upload Surefire và Extent report làm artifact, kể cả khi test lỗi. Giải thích ngắn chức năng từng job và artifact.

### Bản YAML cuối

Workflow thực tế nằm tại [.github/workflows/tests.yml](../../.github/workflows/tests.yml). Nội dung cấu hình:

```yaml
name: Kiem thu

on:
  push:
  pull_request:
  workflow_dispatch:

jobs:
  junit:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
          cache: maven
      - uses: browser-actions/setup-chrome@v1
      - name: Chay JUnit
        run: mvn --batch-mode test
      - name: Luu bao cao JUnit va Extent
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: junit-extent-report
          path: |
            target/surefire-reports/
            target/extent-report/
          if-no-files-found: warn

  selenium-smoke:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
          cache: maven
      - uses: browser-actions/setup-chrome@v1
      - name: Chay Selenium smoke
        run: mvn --batch-mode -Psmoke test
      - name: Luu bao cao Selenium va Extent
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: selenium-extent-report
          path: |
            target/surefire-reports/
            target/extent-report/
          if-no-files-found: warn
```

### Giải thích và xác minh

- `push`, `pull_request`, `workflow_dispatch`: chạy tự động khi cập nhật code, khi có pull request, hoặc chạy thủ công.
- Job `junit`: chuẩn bị Java 17/Chrome và chạy toàn bộ test.
- Job `selenium-smoke`: chạy nhóm có tag `smoke`, gồm luồng Selenium.
- `if: always()` cùng `upload-artifact`: vẫn lưu log/report kể cả khi bước test thất bại; artifact được tách theo job.
- Lịch sử Actions có dấu xanh ở commit `e33ca90` (“Record successful Y4 Selenium run”). Workflow local hiện tại có đúng hai job trên.

## 5. Tối ưu và Review

### Prompt review

> Review các test Page Object/Selenium, test đăng ký/đặt lịch và GitHub Actions. Chỉ nêu rủi ro hoặc cải tiến có liên hệ với source hiện tại; phân loại mức độ; với mỗi ý ghi tác động và đề xuất quyết định giữ/sửa/để sau. Không tự thay đổi quy tắc nghiệp vụ chưa được xác nhận.

### Đề xuất AI và quyết định hiện tại trong source

| Đề xuất review | Tác động | Quyết định ghi nhận |
|---|---|---|
| Dùng `assertFalse(...)` thay cho `assertTrue(!...)` ở khẳng định email đã xóa | Dễ đọc hơn, không đổi hành vi | **Để sau:** không ảnh hưởng kết quả test; có thể áp dụng trong lần dọn code kế tiếp |
| Tách luồng đăng ký/đăng nhập và CRUD thành nhiều test UI độc lập | Cô lập lỗi tốt hơn nhưng cần seed/cleanup riêng và tăng thời gian chạy | **Giữ một smoke flow:** yêu cầu Y4 cần chứng minh luồng liên tục register → login → CRUD; hiện test đã chạy đạt |
| Thêm điều kiện thời gian vào phát hiện lịch trùng | Có thể cho phép nhiều lịch cùng ngày ở khung giờ khác | **Không đổi nghiệp vụ:** source hiện kiểm tra bác sĩ + ngày; chỉ sửa khi có business rule xác nhận |
| Pin GitHub Actions theo SHA thay vì tag phiên bản lớn | Tăng khả năng tái lập và kiểm soát thay đổi upstream | **Để sau:** workflow hiện dùng tag major phổ biến; có thể pin SHA trong đợt hardening riêng |
| Giữ explicit wait, email dùng một lần, dữ liệu H2 và đóng browser sau test | Giảm flaky test, tránh trùng dữ liệu và ảnh hưởng DB thật | **Giữ:** các cơ chế này đã có trong bản cuối và smoke run đạt |

“Quyết định hiện tại trong source” mô tả trạng thái code/config đã kiểm tra; đây không phải khẳng định về một log quyết định cá nhân có từ trước.

## Đối chiếu Y6

| Giai đoạn đề bài | Minh chứng |
|---|---|
| Thiết kế Test Case & Test Plan | [Y2_AI_Prompt_Versions.docx](../Y2_AI_Prompt_Versions.docx), [Y2_Test_Cases.xlsx](../Y2_Test_Cases.xlsx) |
| Page Object & Test Script | Prompt, AI nháp, so sánh và đường dẫn bản cuối tại mục 2 |
| Xử lý lỗi & Debug | Log, prompt, phân tích và cách sửa tại mục 3; log chi tiết tại `GHI_NHAN_LOI_KIEM_THU.md` |
| GitHub Actions | Prompt, YAML cuối, giải thích và bằng chứng Actions tại mục 4 |
| Tối ưu & Review | Prompt review, danh sách đề xuất và quyết định hiện tại tại mục 5 |
