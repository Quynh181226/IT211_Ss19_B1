# PHÂN TÍCH VẤN ĐỀ ACCESS TOKEN HẾT HẠN SỚM

## Nguyên nhân

Trong lớp `TokenService`, thời gian hết hạn của Access Token được cấu hình:

```java
private final long ACCESS_TOKEN_EXPIRATION_MS =
        TimeUnit.SECONDS.toMillis(30);
```

Điều này có nghĩa là token chỉ có thời hạn 30 giây.

Khi token hết hạn, các yêu cầu truy cập tài nguyên bảo vệ sẽ bị từ chối và người dùng phải đăng nhập lại.

## Vấn đề

Theo yêu cầu nghiệp vụ, Access Token phải có thời hạn 15 phút để đảm bảo trải nghiệm sử dụng liên tục.

Tuy nhiên hệ thống hiện tại chỉ cho token tồn tại 30 giây, khiến người dùng thường xuyên bị đăng xuất và phải đăng nhập lại.

## Giải pháp

Thay đổi thời gian hết hạn của token thành 15 phút:

```java
private final long ACCESS_TOKEN_EXPIRATION_MS =
        TimeUnit.MINUTES.toMillis(15);
```

Sau khi sửa, Access Token sẽ có thời hạn đúng 15 phút, đáp ứng yêu cầu nghiệp vụ và cải thiện trải nghiệm người dùng.

## Kết luận

Nguyên nhân của lỗi là cấu hình thời gian hết hạn token không đúng. Việc đổi từ 30 giây sang 15 phút sẽ giúp hệ thống hoạt động đúng theo yêu cầu và hạn chế việc người dùng phải đăng nhập lại liên tục.
