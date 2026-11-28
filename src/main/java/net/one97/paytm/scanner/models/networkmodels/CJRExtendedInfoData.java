package net.one97.paytm.scanner.models.networkmodels;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRExtendedInfoData implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("deepLink")
    private String mDeepLink;

    @SerializedName("logoUrl")
    private String mLogoUrl;

    @SerializedName("ORDER_ID")
    private String mQRCodeRefrenceOrderID;

    @SerializedName("qr_code_timeStamp")
    private String mQrCodeTimestamp;

    @SerializedName("merchantQrTag")
    private String merchantQRTag;

    @SerializedName("qrCodeid")
    private String qrCodeId;

    public String getDeepLink() {
        return this.mDeepLink;
    }

    public String getLogoUrl() {
        return this.mLogoUrl;
    }

    public String getMerchantQRTag() {
        return this.merchantQRTag;
    }

    public String getQrCodeId() {
        return this.qrCodeId;
    }

    public String getmQRCodeRefrenceOrderID() {
        return this.mQRCodeRefrenceOrderID;
    }

    public String getmQrCodeTimestamp() {
        return this.mQrCodeTimestamp;
    }

    public void setQrCodeId(String str) {
        this.qrCodeId = str;
    }

    public void setmQRCodeRefrenceOrderID(String str) {
        this.mQRCodeRefrenceOrderID = str;
    }

    public void setmQrCodeTimestamp(String str) {
        this.mQrCodeTimestamp = str;
    }
}
