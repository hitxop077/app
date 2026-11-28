package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\\\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b(\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0017¨\u0006+"}, d2 = {"LIo/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "isSuccess", "", "response", "message", "rrn", SDKConstants.SEQUENCE_NUMBER, "upiTranlogId", "LIo/U080F;", "mobileAppData", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LIo/U080F;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()LIo/U080F;", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LIo/U080F;)LIo/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getResponse", "getMessage", "getRrn", "getSeqNo", "getUpiTranlogId", "LIo/U080F;", "getMobileAppData", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckMandateStatusResponseModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("success")
    private final boolean isSuccess;

    @SerializedName("message")
    private final String message;

    @SerializedName("MobileAppData")
    private final U080F mobileAppData;

    @SerializedName("response")
    private final String response;

    @SerializedName("BankRRN")
    private final String rrn;

    @SerializedName("SeqNo")
    private final String seqNo;

    @SerializedName("UpiTranlogId")
    private final String upiTranlogId;

    public CheckMandateStatusResponseModelPlugin() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CheckMandateStatusResponseModelPlugin copy$default(CheckMandateStatusResponseModelPlugin checkMandateStatusResponseModelPlugin, boolean z10, String str, String str2, String str3, String str4, String str5, U080F u080f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = checkMandateStatusResponseModelPlugin.isSuccess;
        }
        if ((i10 & 2) != 0) {
            str = checkMandateStatusResponseModelPlugin.response;
        }
        if ((i10 & 4) != 0) {
            str2 = checkMandateStatusResponseModelPlugin.message;
        }
        if ((i10 & 8) != 0) {
            str3 = checkMandateStatusResponseModelPlugin.rrn;
        }
        if ((i10 & 16) != 0) {
            str4 = checkMandateStatusResponseModelPlugin.seqNo;
        }
        if ((i10 & 32) != 0) {
            str5 = checkMandateStatusResponseModelPlugin.upiTranlogId;
        }
        if ((i10 & 64) != 0) {
            u080f = checkMandateStatusResponseModelPlugin.mobileAppData;
        }
        String str6 = str5;
        U080F u080f2 = u080f;
        String str7 = str4;
        String str8 = str2;
        return checkMandateStatusResponseModelPlugin.copy(z10, str, str8, str3, str7, str6, u080f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpiTranlogId() {
        return this.upiTranlogId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final U080F getMobileAppData() {
        return this.mobileAppData;
    }

    public final CheckMandateStatusResponseModelPlugin copy(boolean isSuccess, String response, String message, String rrn, String seqNo, String upiTranlogId, U080F mobileAppData) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        return new CheckMandateStatusResponseModelPlugin(isSuccess, response, message, rrn, seqNo, upiTranlogId, mobileAppData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckMandateStatusResponseModelPlugin)) {
            return false;
        }
        CheckMandateStatusResponseModelPlugin checkMandateStatusResponseModelPlugin = (CheckMandateStatusResponseModelPlugin) other;
        return this.isSuccess == checkMandateStatusResponseModelPlugin.isSuccess && Intrinsics.areEqual(this.response, checkMandateStatusResponseModelPlugin.response) && Intrinsics.areEqual(this.message, checkMandateStatusResponseModelPlugin.message) && Intrinsics.areEqual(this.rrn, checkMandateStatusResponseModelPlugin.rrn) && Intrinsics.areEqual(this.seqNo, checkMandateStatusResponseModelPlugin.seqNo) && Intrinsics.areEqual(this.upiTranlogId, checkMandateStatusResponseModelPlugin.upiTranlogId) && Intrinsics.areEqual(this.mobileAppData, checkMandateStatusResponseModelPlugin.mobileAppData);
    }

    public final String getMessage() {
        return this.message;
    }

    public final U080F getMobileAppData() {
        return this.mobileAppData;
    }

    public final String getResponse() {
        return this.response;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getUpiTranlogId() {
        return this.upiTranlogId;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isSuccess) * 31) + this.response.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.rrn.hashCode()) * 31) + this.seqNo.hashCode()) * 31;
        String str2 = this.upiTranlogId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        U080F u080f = this.mobileAppData;
        return iHashCode3 + (u080f != null ? u080f.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "CheckMandateStatusResponseModelPlugin(isSuccess=" + this.isSuccess + ", response=" + this.response + ", message=" + this.message + ", rrn=" + this.rrn + ", seqNo=" + this.seqNo + ", upiTranlogId=" + this.upiTranlogId + ", mobileAppData=" + this.mobileAppData + ")";
    }

    public /* synthetic */ CheckMandateStatusResponseModelPlugin(boolean z10, String str, String str2, String str3, String str4, String str5, U080F u080f, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? null : u080f);
    }

    public CheckMandateStatusResponseModelPlugin(boolean z10, String response, String str, String rrn, String seqNo, String str2, U080F u080f) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(rrn, "rrn");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        this.isSuccess = z10;
        this.response = response;
        this.message = str;
        this.rrn = rrn;
        this.seqNo = seqNo;
        this.upiTranlogId = str2;
        this.mobileAppData = u080f;
    }
}
