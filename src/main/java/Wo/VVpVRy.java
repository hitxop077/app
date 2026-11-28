package Wo;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b$\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013¨\u0006&"}, d2 = {"LWo/VVpVRy;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "deviceId", "umn", "operation", "pauseStartDate", "pauseEndDate", "validityEndDate", "amount", "mpin", CJRConstants.APP, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getSeqNo", "()Ljava/lang/String;", "setSeqNo", "(Ljava/lang/String;)V", "getDeviceId", "setDeviceId", "getUmn", "setUmn", "getOperation", "setOperation", "getPauseStartDate", "setPauseStartDate", "getPauseEndDate", "setPauseEndDate", "getValidityEndDate", "setValidityEndDate", "getAmount", "setAmount", "getMpin", "setMpin", "getApp", "setApp", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("amount")
    private String amount;

    @SerializedName(CJRConstants.APP)
    private String app;

    @SerializedName("deviceId")
    private String deviceId;

    @SerializedName("mpin")
    private String mpin;

    @SerializedName("operation")
    private String operation;

    @SerializedName("pauseEndDate")
    private String pauseEndDate;

    @SerializedName("pauseStartDate")
    private String pauseStartDate;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private String seqNo;

    @SerializedName("umn")
    private String umn;

    @SerializedName("validityEndDate")
    private String validityEndDate;

    public VVpVRy(String seqNo, String deviceId, String umn, String str, String str2, String str3, String str4, String amount, String mpin, String app2) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(app2, "app");
        this.seqNo = seqNo;
        this.deviceId = deviceId;
        this.umn = umn;
        this.operation = str;
        this.pauseStartDate = str2;
        this.pauseEndDate = str3;
        this.validityEndDate = str4;
        this.amount = amount;
        this.mpin = mpin;
        this.app = app2;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMpin() {
        return this.mpin;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getPauseEndDate() {
        return this.pauseEndDate;
    }

    public final String getPauseStartDate() {
        return this.pauseStartDate;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setApp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.app = str;
    }

    public final void setDeviceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setMpin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mpin = str;
    }

    public final void setOperation(String str) {
        this.operation = str;
    }

    public final void setPauseEndDate(String str) {
        this.pauseEndDate = str;
    }

    public final void setPauseStartDate(String str) {
        this.pauseStartDate = str;
    }

    public final void setSeqNo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.seqNo = str;
    }

    public final void setUmn(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.umn = str;
    }

    public final void setValidityEndDate(String str) {
        this.validityEndDate = str;
    }
}
