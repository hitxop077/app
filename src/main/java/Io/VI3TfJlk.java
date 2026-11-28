package Io;

import androidx.navigation.internal.BX.meAnPBps;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011J\u008a\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b.\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b1\u0010\u0011R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b2\u0010\u0011¨\u00063"}, d2 = {"LIo/VI3TfJlk;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "deviceId", "mpin", "umn", "operation", "validityEndDate", "amount", "refId", "refUrl", "refCategory", "initiationMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/VI3TfJlk;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "getDeviceId", "getMpin", "getUmn", "getOperation", "getValidityEndDate", "getAmount", "getRefId", "getRefUrl", "getRefCategory", "getInitiationMode", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VI3TfJlk extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("initiationMode")
    private final String initiationMode;

    @SerializedName("mpin")
    private final String mpin;

    @SerializedName("operation")
    private final String operation;

    @SerializedName("refCategory")
    private final String refCategory;

    @SerializedName("refId")
    private final String refId;

    @SerializedName("refUrl")
    private final String refUrl;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("umn")
    private final String umn;

    @SerializedName("validityEndDate")
    private final String validityEndDate;

    public /* synthetic */ VI3TfJlk(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i10 & 128) != 0 ? "" : str8, (i10 & 256) != 0 ? "" : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str11);
    }

    public static /* synthetic */ VI3TfJlk copy$default(VI3TfJlk vI3TfJlk, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vI3TfJlk.seqNo;
        }
        if ((i10 & 2) != 0) {
            str2 = vI3TfJlk.deviceId;
        }
        if ((i10 & 4) != 0) {
            str3 = vI3TfJlk.mpin;
        }
        if ((i10 & 8) != 0) {
            str4 = vI3TfJlk.umn;
        }
        if ((i10 & 16) != 0) {
            str5 = vI3TfJlk.operation;
        }
        if ((i10 & 32) != 0) {
            str6 = vI3TfJlk.validityEndDate;
        }
        if ((i10 & 64) != 0) {
            str7 = vI3TfJlk.amount;
        }
        if ((i10 & 128) != 0) {
            str8 = vI3TfJlk.refId;
        }
        if ((i10 & 256) != 0) {
            str9 = vI3TfJlk.refUrl;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = vI3TfJlk.refCategory;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = vI3TfJlk.initiationMode;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return vI3TfJlk.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRefCategory() {
        return this.refCategory;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInitiationMode() {
        return this.initiationMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMpin() {
        return this.mpin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRefUrl() {
        return this.refUrl;
    }

    public final VI3TfJlk copy(String seqNo, String deviceId, String mpin, String umn, String operation, String validityEndDate, String amount, String refId, String refUrl, String refCategory, String initiationMode) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new VI3TfJlk(seqNo, deviceId, mpin, umn, operation, validityEndDate, amount, refId, refUrl, refCategory, initiationMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) other;
        return Intrinsics.areEqual(this.seqNo, vI3TfJlk.seqNo) && Intrinsics.areEqual(this.deviceId, vI3TfJlk.deviceId) && Intrinsics.areEqual(this.mpin, vI3TfJlk.mpin) && Intrinsics.areEqual(this.umn, vI3TfJlk.umn) && Intrinsics.areEqual(this.operation, vI3TfJlk.operation) && Intrinsics.areEqual(this.validityEndDate, vI3TfJlk.validityEndDate) && Intrinsics.areEqual(this.amount, vI3TfJlk.amount) && Intrinsics.areEqual(this.refId, vI3TfJlk.refId) && Intrinsics.areEqual(this.refUrl, vI3TfJlk.refUrl) && Intrinsics.areEqual(this.refCategory, vI3TfJlk.refCategory) && Intrinsics.areEqual(this.initiationMode, vI3TfJlk.initiationMode);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getInitiationMode() {
        return this.initiationMode;
    }

    public final String getMpin() {
        return this.mpin;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getRefCategory() {
        return this.refCategory;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getRefUrl() {
        return this.refUrl;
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

    public int hashCode() {
        int iHashCode = ((((((this.seqNo.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.mpin.hashCode()) * 31) + this.umn.hashCode()) * 31;
        String str = this.operation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.validityEndDate;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.amount.hashCode()) * 31;
        String str3 = this.refId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.refUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.refCategory;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.initiationMode;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public VI3TfJlk(String seqNo, String deviceId, String mpin, String umn, String str, String str2, String amount, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.seqNo = seqNo;
        this.deviceId = deviceId;
        this.mpin = mpin;
        this.umn = umn;
        this.operation = str;
        this.validityEndDate = str2;
        this.amount = amount;
        this.refId = str3;
        this.refUrl = str4;
        this.refCategory = str5;
        this.initiationMode = str6;
    }

    public String toString() {
        return "UpdateMandateRequestModelPlugin(seqNo=" + this.seqNo + ", deviceId=" + this.deviceId + meAnPBps.QRom + this.mpin + ", umn=" + this.umn + ", operation=" + this.operation + ", validityEndDate=" + this.validityEndDate + ", amount=" + this.amount + ", refId=" + this.refId + ", refUrl=" + this.refUrl + ", refCategory=" + this.refCategory + ", initiationMode=" + this.initiationMode + ")";
    }
}
