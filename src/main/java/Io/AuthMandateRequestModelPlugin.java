package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJj\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010\u000f¨\u0006-"}, d2 = {"LIo/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "deviceId", "action", "mpin", "umn", "payerIfsc", "payerVa", p524r4.HicDZW.KEY_ACC_REF_ID, "mandateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "getDeviceId", "getAction", "getMpin", "getUmn", "getPayerIfsc", "getPayerVa", "getAccRefId", "getMandateType", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AuthMandateRequestModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("action")
    private final String action;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("mandateType")
    private final String mandateType;

    @SerializedName("mpin")
    private final String mpin;

    @SerializedName("payerIfsc")
    private final String payerIfsc;

    @SerializedName("payerVa")
    private final String payerVa;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("umn")
    private final String umn;

    public AuthMandateRequestModelPlugin(String seqNo, String deviceId, String action, String mpin, String umn, String payerIfsc, String payerVa, String accRefId, String mandateType) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(payerIfsc, "payerIfsc");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(mandateType, "mandateType");
        this.seqNo = seqNo;
        this.deviceId = deviceId;
        this.action = action;
        this.mpin = mpin;
        this.umn = umn;
        this.payerIfsc = payerIfsc;
        this.payerVa = payerVa;
        this.accRefId = accRefId;
        this.mandateType = mandateType;
    }

    public static /* synthetic */ AuthMandateRequestModelPlugin copy$default(AuthMandateRequestModelPlugin authMandateRequestModelPlugin, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = authMandateRequestModelPlugin.seqNo;
        }
        if ((i10 & 2) != 0) {
            str2 = authMandateRequestModelPlugin.deviceId;
        }
        if ((i10 & 4) != 0) {
            str3 = authMandateRequestModelPlugin.action;
        }
        if ((i10 & 8) != 0) {
            str4 = authMandateRequestModelPlugin.mpin;
        }
        if ((i10 & 16) != 0) {
            str5 = authMandateRequestModelPlugin.umn;
        }
        if ((i10 & 32) != 0) {
            str6 = authMandateRequestModelPlugin.payerIfsc;
        }
        if ((i10 & 64) != 0) {
            str7 = authMandateRequestModelPlugin.payerVa;
        }
        if ((i10 & 128) != 0) {
            str8 = authMandateRequestModelPlugin.accRefId;
        }
        if ((i10 & 256) != 0) {
            str9 = authMandateRequestModelPlugin.mandateType;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return authMandateRequestModelPlugin.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMpin() {
        return this.mpin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayerIfsc() {
        return this.payerIfsc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayerVa() {
        return this.payerVa;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMandateType() {
        return this.mandateType;
    }

    public final AuthMandateRequestModelPlugin copy(String seqNo, String deviceId, String action, String mpin, String umn, String payerIfsc, String payerVa, String accRefId, String mandateType) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(payerIfsc, "payerIfsc");
        Intrinsics.checkNotNullParameter(payerVa, "payerVa");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(mandateType, "mandateType");
        return new AuthMandateRequestModelPlugin(seqNo, deviceId, action, mpin, umn, payerIfsc, payerVa, accRefId, mandateType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthMandateRequestModelPlugin)) {
            return false;
        }
        AuthMandateRequestModelPlugin authMandateRequestModelPlugin = (AuthMandateRequestModelPlugin) other;
        return Intrinsics.areEqual(this.seqNo, authMandateRequestModelPlugin.seqNo) && Intrinsics.areEqual(this.deviceId, authMandateRequestModelPlugin.deviceId) && Intrinsics.areEqual(this.action, authMandateRequestModelPlugin.action) && Intrinsics.areEqual(this.mpin, authMandateRequestModelPlugin.mpin) && Intrinsics.areEqual(this.umn, authMandateRequestModelPlugin.umn) && Intrinsics.areEqual(this.payerIfsc, authMandateRequestModelPlugin.payerIfsc) && Intrinsics.areEqual(this.payerVa, authMandateRequestModelPlugin.payerVa) && Intrinsics.areEqual(this.accRefId, authMandateRequestModelPlugin.accRefId) && Intrinsics.areEqual(this.mandateType, authMandateRequestModelPlugin.mandateType);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMandateType() {
        return this.mandateType;
    }

    public final String getMpin() {
        return this.mpin;
    }

    public final String getPayerIfsc() {
        return this.payerIfsc;
    }

    public final String getPayerVa() {
        return this.payerVa;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getUmn() {
        return this.umn;
    }

    public int hashCode() {
        return (((((((((((((((this.seqNo.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.action.hashCode()) * 31) + this.mpin.hashCode()) * 31) + this.umn.hashCode()) * 31) + this.payerIfsc.hashCode()) * 31) + this.payerVa.hashCode()) * 31) + this.accRefId.hashCode()) * 31) + this.mandateType.hashCode();
    }

    public String toString() {
        return "AuthMandateRequestModelPlugin(seqNo=" + this.seqNo + ", deviceId=" + this.deviceId + ", action=" + this.action + ", mpin=" + this.mpin + ", umn=" + this.umn + ", payerIfsc=" + this.payerIfsc + ", payerVa=" + this.payerVa + ", accRefId=" + this.accRefId + ", mandateType=" + this.mandateType + ")";
    }
}
