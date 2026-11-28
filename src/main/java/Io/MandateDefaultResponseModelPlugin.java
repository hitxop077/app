package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ\\\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\r¨\u0006'"}, d2 = {"LIo/W7Cnq5;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", SDKConstants.SEQUENCE_NUMBER, "respCode", "respMessage", "qrData", "payeeAccount", "payeeBankName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getSeqNo", "getRespCode", "getRespMessage", "getQrData", "getPayeeAccount", "getPayeeBankName", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateDefaultResponseModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("payeeAccount")
    private final String payeeAccount;

    @SerializedName("payeeBankName")
    private final String payeeBankName;

    @SerializedName("qrData")
    private final String qrData;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("status")
    private final String status;

    public MandateDefaultResponseModelPlugin() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ MandateDefaultResponseModelPlugin copy$default(MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mandateDefaultResponseModelPlugin.status;
        }
        if ((i10 & 2) != 0) {
            str2 = mandateDefaultResponseModelPlugin.seqNo;
        }
        if ((i10 & 4) != 0) {
            str3 = mandateDefaultResponseModelPlugin.respCode;
        }
        if ((i10 & 8) != 0) {
            str4 = mandateDefaultResponseModelPlugin.respMessage;
        }
        if ((i10 & 16) != 0) {
            str5 = mandateDefaultResponseModelPlugin.qrData;
        }
        if ((i10 & 32) != 0) {
            str6 = mandateDefaultResponseModelPlugin.payeeAccount;
        }
        if ((i10 & 64) != 0) {
            str7 = mandateDefaultResponseModelPlugin.payeeBankName;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return mandateDefaultResponseModelPlugin.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQrData() {
        return this.qrData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeAccount() {
        return this.payeeAccount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayeeBankName() {
        return this.payeeBankName;
    }

    public final MandateDefaultResponseModelPlugin copy(String status, String seqNo, String respCode, String respMessage, String qrData, String payeeAccount, String payeeBankName) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        return new MandateDefaultResponseModelPlugin(status, seqNo, respCode, respMessage, qrData, payeeAccount, payeeBankName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateDefaultResponseModelPlugin)) {
            return false;
        }
        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) other;
        return Intrinsics.areEqual(this.status, mandateDefaultResponseModelPlugin.status) && Intrinsics.areEqual(this.seqNo, mandateDefaultResponseModelPlugin.seqNo) && Intrinsics.areEqual(this.respCode, mandateDefaultResponseModelPlugin.respCode) && Intrinsics.areEqual(this.respMessage, mandateDefaultResponseModelPlugin.respMessage) && Intrinsics.areEqual(this.qrData, mandateDefaultResponseModelPlugin.qrData) && Intrinsics.areEqual(this.payeeAccount, mandateDefaultResponseModelPlugin.payeeAccount) && Intrinsics.areEqual(this.payeeBankName, mandateDefaultResponseModelPlugin.payeeBankName);
    }

    public final String getPayeeAccount() {
        return this.payeeAccount;
    }

    public final String getPayeeBankName() {
        return this.payeeBankName;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.status.hashCode() * 31) + this.seqNo.hashCode()) * 31) + this.respCode.hashCode()) * 31) + this.respMessage.hashCode()) * 31;
        String str = this.qrData;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payeeAccount;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeBankName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MandateDefaultResponseModelPlugin(status=" + this.status + ", seqNo=" + this.seqNo + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", qrData=" + this.qrData + ", payeeAccount=" + this.payeeAccount + ", payeeBankName=" + this.payeeBankName + ")";
    }

    public /* synthetic */ MandateDefaultResponseModelPlugin(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? "" : str7);
    }

    public MandateDefaultResponseModelPlugin(String status, String seqNo, String respCode, String respMessage, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        this.status = status;
        this.seqNo = seqNo;
        this.respCode = respCode;
        this.respMessage = respMessage;
        this.qrData = str;
        this.payeeAccount = str2;
        this.payeeBankName = str3;
    }
}
