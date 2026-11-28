package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000e¨\u0006$"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/CredsAllowedV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "CredsAllowedDLength", "", "CredsAllowedDType", "CredsAllowedSubType", "CredsAllowedType", "dLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCredsAllowedDLength", "()Ljava/lang/String;", "setCredsAllowedDLength", "(Ljava/lang/String;)V", "getCredsAllowedDType", "setCredsAllowedDType", "getCredsAllowedSubType", "setCredsAllowedSubType", "getCredsAllowedType", "setCredsAllowedType", "getDLength", "setDLength", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CredsAllowedV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName(alternate = {"credsAllowedDLength"}, value = "CredsAllowedDLength")
    private String CredsAllowedDLength;

    @SerializedName(alternate = {"credsAllowedDType"}, value = "CredsAllowedDType")
    private String CredsAllowedDType;

    @SerializedName(alternate = {"credsAllowedSubType"}, value = "CredsAllowedSubType")
    private String CredsAllowedSubType;

    @SerializedName(alternate = {"credsAllowedType"}, value = "CredsAllowedType")
    private String CredsAllowedType;

    @SerializedName(alternate = {"dlength"}, value = "dLength")
    private String dLength;

    public CredsAllowedV2() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CredsAllowedV2 copy$default(CredsAllowedV2 credsAllowedV2, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = credsAllowedV2.CredsAllowedDLength;
        }
        if ((i10 & 2) != 0) {
            str2 = credsAllowedV2.CredsAllowedDType;
        }
        if ((i10 & 4) != 0) {
            str3 = credsAllowedV2.CredsAllowedSubType;
        }
        if ((i10 & 8) != 0) {
            str4 = credsAllowedV2.CredsAllowedType;
        }
        if ((i10 & 16) != 0) {
            str5 = credsAllowedV2.dLength;
        }
        String str6 = str5;
        String str7 = str3;
        return credsAllowedV2.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredsAllowedSubType() {
        return this.CredsAllowedSubType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredsAllowedType() {
        return this.CredsAllowedType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDLength() {
        return this.dLength;
    }

    public final CredsAllowedV2 copy(String CredsAllowedDLength, String CredsAllowedDType, String CredsAllowedSubType, String CredsAllowedType, String dLength) {
        return new CredsAllowedV2(CredsAllowedDLength, CredsAllowedDType, CredsAllowedSubType, CredsAllowedType, dLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CredsAllowedV2)) {
            return false;
        }
        CredsAllowedV2 credsAllowedV2 = (CredsAllowedV2) other;
        return Intrinsics.areEqual(this.CredsAllowedDLength, credsAllowedV2.CredsAllowedDLength) && Intrinsics.areEqual(this.CredsAllowedDType, credsAllowedV2.CredsAllowedDType) && Intrinsics.areEqual(this.CredsAllowedSubType, credsAllowedV2.CredsAllowedSubType) && Intrinsics.areEqual(this.CredsAllowedType, credsAllowedV2.CredsAllowedType) && Intrinsics.areEqual(this.dLength, credsAllowedV2.dLength);
    }

    public final String getCredsAllowedDLength() {
        return this.CredsAllowedDLength;
    }

    public final String getCredsAllowedDType() {
        return this.CredsAllowedDType;
    }

    public final String getCredsAllowedSubType() {
        return this.CredsAllowedSubType;
    }

    public final String getCredsAllowedType() {
        return this.CredsAllowedType;
    }

    public final String getDLength() {
        return this.dLength;
    }

    public int hashCode() {
        String str = this.CredsAllowedDLength;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.CredsAllowedDType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.CredsAllowedSubType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.CredsAllowedType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dLength;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCredsAllowedDLength(String str) {
        this.CredsAllowedDLength = str;
    }

    public final void setCredsAllowedDType(String str) {
        this.CredsAllowedDType = str;
    }

    public final void setCredsAllowedSubType(String str) {
        this.CredsAllowedSubType = str;
    }

    public final void setCredsAllowedType(String str) {
        this.CredsAllowedType = str;
    }

    public final void setDLength(String str) {
        this.dLength = str;
    }

    public String toString() {
        return "CredsAllowedV2(CredsAllowedDLength=" + this.CredsAllowedDLength + ", CredsAllowedDType=" + this.CredsAllowedDType + ", CredsAllowedSubType=" + this.CredsAllowedSubType + ", CredsAllowedType=" + this.CredsAllowedType + ", dLength=" + this.dLength + ")";
    }

    public /* synthetic */ CredsAllowedV2(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }

    public CredsAllowedV2(String str, String str2, String str3, String str4, String str5) {
        this.CredsAllowedDLength = str;
        this.CredsAllowedDType = str2;
        this.CredsAllowedSubType = str3;
        this.CredsAllowedType = str4;
        this.dLength = str5;
    }
}
