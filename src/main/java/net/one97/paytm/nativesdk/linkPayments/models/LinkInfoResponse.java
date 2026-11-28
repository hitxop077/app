package net.one97.paytm.nativesdk.linkPayments.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class LinkInfoResponse extends BaseDataModel {

    @SerializedName("active")
    public boolean active;

    @SerializedName("amount")
    public double amount;

    @SerializedName("blockAmount")
    public String blockAmount;

    @SerializedName("buttonCount")
    public int buttonCount;

    @SerializedName("createdDate")
    public long createdDate;

    @SerializedName("dueDate")
    public String dueDate;

    @SerializedName("errorCode")
    public String errorCode;

    @SerializedName("errorMessage")
    public String errorMessage;

    @SerializedName(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    public String expiryDate;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    public long f3972id;

    @SerializedName("imageData")
    public String imageData;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGENAME)
    public String imageName;

    @SerializedName("invoiceId")
    public String invoiceId;

    @SerializedName("isActive")
    public boolean isActive;

    @SerializedName("linkDescription")
    public String linkDescription;

    @SerializedName(SDKConstants.KEY_LINK_NAME)
    public String linkName;

    @SerializedName(CJRQRScanResultModel.KEY_LINK_TYPE)
    public String linkType;

    @SerializedName("longUrl")
    public String longUrl;

    @SerializedName("merchantHtml")
    public String merchantHtml;

    @SerializedName("merchantName")
    public String merchantName;

    @SerializedName("mid")
    public String mid;

    @SerializedName("orderId")
    public String orderId;

    @SerializedName("paidAmount")
    public String paidAmount;

    @SerializedName("partialAmountTaken")
    public boolean partialAmountTaken;

    @SerializedName("partialLinkPayments")
    public List<PartialLinkPayment> partialLinkPayments;

    @SerializedName("partialPayment")
    public boolean partialPayment;

    @SerializedName(SDKConstants.KEY_PAYABLE_AMOUNT)
    public String payableAmount;

    @SerializedName("penaltyFee")
    public int penaltyFee;

    @SerializedName(CJRQRScanResultModel.KEY_PG_ENABLED)
    public boolean pgEnabled;

    @SerializedName("sendEmail")
    public boolean sendEmail;

    @SerializedName("sendSMS")
    public boolean sendSMS;

    @SerializedName("shortUrl")
    public String shortUrl;

    @SerializedName("txnToken")
    public String txnToken;

    @SerializedName("updatedAt")
    public long updatedAt;

    @SerializedName("warningMessage")
    public String warningMessage;

    @SerializedName("warningMessageContainer")
    public WarningMessageContainer warningMessageContainer;

    /* JADX INFO: compiled from: Obfuscated */
    public class PartialLinkPayment {
        public String amount;
        public String txnTimestamp;

        public PartialLinkPayment() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class WarningMessageContainer {
        public int priority;
        public String state;
        public String warningMessage;

        public WarningMessageContainer() {
        }
    }
}
