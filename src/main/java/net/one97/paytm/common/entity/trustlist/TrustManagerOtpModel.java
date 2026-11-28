package net.one97.paytm.common.entity.trustlist;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class TrustManagerOtpModel {
    String amount;
    String manaulOtp;
    private String maskNumber;
    MessageInfo otpMsg;
    int retryCount;
    String time;
    String transactionId;

    public TrustManagerOtpModel(MessageInfo messageInfo, String str, String str2, String str3, int i10, String str4, String str5) {
        this.otpMsg = messageInfo;
        this.transactionId = str;
        this.amount = str2;
        this.time = str3;
        this.retryCount = i10;
        this.manaulOtp = str4;
        this.maskNumber = str5;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getManaulOtp() {
        return this.manaulOtp;
    }

    public String getMaskNumber() {
        return this.maskNumber;
    }

    public MessageInfo getOtpMsg() {
        return this.otpMsg;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public String getTime() {
        return this.time;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setManaulOtp(String str) {
        this.manaulOtp = str;
    }

    public void setRetryCount(int i10) {
        this.retryCount = i10;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }
}
