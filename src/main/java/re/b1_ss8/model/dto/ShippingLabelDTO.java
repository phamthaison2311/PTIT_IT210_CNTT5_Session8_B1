package re.b1_ss8.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Phân tích lỗi lọt khoảng trắng vào database
 * Nguyên nhân: Do chưa đặt các ràng buộc (Constraints) trong Class ShippingLabelDTO.
 *
 * Cơ chế: Khi người dùng nhập toàn khoảng trắng (space),
 * hệ thống chỉ hiểu đó là một chuỗi ký tự bình thường có độ dài > 0.
 * Nếu không dùng Annotation @NotBlank,
 * Spring Validation vẫn coi chuỗi toàn khoảng trắng là hợp lệ, dẫn đến dữ liệu "rác" được lưu vào DB.
 */

public class ShippingLabelDTO {
    @NotBlank(message = "Tên nguoười nhận không được để trống hoặc chỉ chứa khoảng cách")
    @Size(max = 50, message = "Tên người nhận không dài quá 50 ký tự")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được để chống")
    @Size(min = 10, max = 200, message = "Địa chỉ phải có độ dài từ 10 đến 200 ký tự")
    private String detailAddress;

    public ShippingLabelDTO(String receiverName, String detailAddress) {
        this.receiverName = receiverName;
        this.detailAddress = detailAddress;
    }

    public ShippingLabelDTO() {

    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailAddress() {
        return detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }
}
