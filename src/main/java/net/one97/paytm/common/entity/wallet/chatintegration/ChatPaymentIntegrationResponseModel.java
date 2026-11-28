package net.one97.paytm.common.entity.wallet.chatintegration;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b1\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u00104\u001a\u00020\u0004HÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0091\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R \u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R \u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016¨\u0006C"}, d2 = {"Lnet/one97/paytm/common/entity/wallet/chatintegration/ChatPaymentIntegrationResponseModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "mode", "", SDKConstants.PAYEE_VPA, "payeeBankAccountNo", SDKConstants.PAYER_VPA, "payerBankAccountNo", "amount", "date", "", "status", "orderId", "transcationid", "themeId", "errMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMode", "()Ljava/lang/String;", "setMode", "(Ljava/lang/String;)V", "getPayeeVpa", "setPayeeVpa", "getPayeeBankAccountNo", "setPayeeBankAccountNo", "getPayerVpa", "setPayerVpa", "getPayerBankAccountNo", "setPayerBankAccountNo", "getAmount", "setAmount", "getDate", "()J", "setDate", "(J)V", "getStatus", "setStatus", "getOrderId", "setOrderId", "getTranscationid", "setTranscationid", "getThemeId", "setThemeId", "getErrMsg", "setErrMsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatPaymentIntegrationResponseModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("date")
    private long date;

    @SerializedName("errMsg")
    private String errMsg;

    @SerializedName("mode")
    private String mode;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("payeeBankAccountNo")
    private String payeeBankAccountNo;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private String payeeVpa;

    @SerializedName("payerBankAccountNo")
    private String payerBankAccountNo;

    @SerializedName(SDKConstants.PAYER_VPA)
    private String payerVpa;

    @SerializedName("status")
    private String status;

    @SerializedName("themeId")
    private String themeId;

    @SerializedName("transcationid")
    private String transcationid;

    public ChatPaymentIntegrationResponseModel(String mode, String str, String str2, String str3, String str4, String amount, long j10, String status, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        this.mode = mode;
        this.payeeVpa = str;
        this.payeeBankAccountNo = str2;
        this.payerVpa = str3;
        this.payerBankAccountNo = str4;
        this.amount = amount;
        this.date = j10;
        this.status = status;
        this.orderId = str5;
        this.transcationid = str6;
        this.themeId = str7;
        this.errMsg = str8;
    }

    public static /* synthetic */ ChatPaymentIntegrationResponseModel copy$default(ChatPaymentIntegrationResponseModel chatPaymentIntegrationResponseModel, String str, String str2, String str3, String str4, String str5, String str6, long j10, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatPaymentIntegrationResponseModel.mode;
        }
        return chatPaymentIntegrationResponseModel.copy(str, (i10 & 2) != 0 ? chatPaymentIntegrationResponseModel.payeeVpa : str2, (i10 & 4) != 0 ? chatPaymentIntegrationResponseModel.payeeBankAccountNo : str3, (i10 & 8) != 0 ? chatPaymentIntegrationResponseModel.payerVpa : str4, (i10 & 16) != 0 ? chatPaymentIntegrationResponseModel.payerBankAccountNo : str5, (i10 & 32) != 0 ? chatPaymentIntegrationResponseModel.amount : str6, (i10 & 64) != 0 ? chatPaymentIntegrationResponseModel.date : j10, (i10 & 128) != 0 ? chatPaymentIntegrationResponseModel.status : str7, (i10 & 256) != 0 ? chatPaymentIntegrationResponseModel.orderId : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? chatPaymentIntegrationResponseModel.transcationid : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? chatPaymentIntegrationResponseModel.themeId : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? chatPaymentIntegrationResponseModel.errMsg : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTranscationid() {
        return this.transcationid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayeeBankAccountNo() {
        return this.payeeBankAccountNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayerBankAccountNo() {
        return this.payerBankAccountNo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final ChatPaymentIntegrationResponseModel copy(String mode, String payeeVpa, String payeeBankAccountNo, String payerVpa, String payerBankAccountNo, String amount, long date, String status, String orderId, String transcationid, String themeId, String errMsg) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ChatPaymentIntegrationResponseModel(mode, payeeVpa, payeeBankAccountNo, payerVpa, payerBankAccountNo, amount, date, status, orderId, transcationid, themeId, errMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPaymentIntegrationResponseModel)) {
            return false;
        }
        ChatPaymentIntegrationResponseModel chatPaymentIntegrationResponseModel = (ChatPaymentIntegrationResponseModel) other;
        return Intrinsics.areEqual(this.mode, chatPaymentIntegrationResponseModel.mode) && Intrinsics.areEqual(this.payeeVpa, chatPaymentIntegrationResponseModel.payeeVpa) && Intrinsics.areEqual(this.payeeBankAccountNo, chatPaymentIntegrationResponseModel.payeeBankAccountNo) && Intrinsics.areEqual(this.payerVpa, chatPaymentIntegrationResponseModel.payerVpa) && Intrinsics.areEqual(this.payerBankAccountNo, chatPaymentIntegrationResponseModel.payerBankAccountNo) && Intrinsics.areEqual(this.amount, chatPaymentIntegrationResponseModel.amount) && this.date == chatPaymentIntegrationResponseModel.date && Intrinsics.areEqual(this.status, chatPaymentIntegrationResponseModel.status) && Intrinsics.areEqual(this.orderId, chatPaymentIntegrationResponseModel.orderId) && Intrinsics.areEqual(this.transcationid, chatPaymentIntegrationResponseModel.transcationid) && Intrinsics.areEqual(this.themeId, chatPaymentIntegrationResponseModel.themeId) && Intrinsics.areEqual(this.errMsg, chatPaymentIntegrationResponseModel.errMsg);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final long getDate() {
        return this.date;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayeeBankAccountNo() {
        return this.payeeBankAccountNo;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerBankAccountNo() {
        return this.payerBankAccountNo;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getTranscationid() {
        return this.transcationid;
    }

    public int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        String str = this.payeeVpa;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payeeBankAccountNo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payerVpa;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payerBankAccountNo;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.amount.hashCode()) * 31) + Long.hashCode(this.date)) * 31) + this.status.hashCode()) * 31;
        String str5 = this.orderId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.transcationid;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.themeId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errMsg;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setDate(long j10) {
        this.date = j10;
    }

    public final void setErrMsg(String str) {
        this.errMsg = str;
    }

    public final void setMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mode = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPayeeBankAccountNo(String str) {
        this.payeeBankAccountNo = str;
    }

    public final void setPayeeVpa(String str) {
        this.payeeVpa = str;
    }

    public final void setPayerBankAccountNo(String str) {
        this.payerBankAccountNo = str;
    }

    public final void setPayerVpa(String str) {
        this.payerVpa = str;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setTranscationid(String str) {
        this.transcationid = str;
    }

    public String toString() {
        return "ChatPaymentIntegrationResponseModel(mode=" + this.mode + ", payeeVpa=" + this.payeeVpa + ", payeeBankAccountNo=" + this.payeeBankAccountNo + ", payerVpa=" + this.payerVpa + ", payerBankAccountNo=" + this.payerBankAccountNo + ", amount=" + this.amount + ", date=" + this.date + ", status=" + this.status + ", orderId=" + this.orderId + ", transcationid=" + this.transcationid + ", themeId=" + this.themeId + ", errMsg=" + this.errMsg + ")";
    }
}
