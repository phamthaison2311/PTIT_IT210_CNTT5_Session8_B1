package re.b1_ss8.model.entity;

public class ShippingLabel {
    private String receiverName;
    private String detailAddress;

    public ShippingLabel(String receiverName, String detailAddress) {
        this.receiverName = receiverName;
        this.detailAddress = detailAddress;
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
