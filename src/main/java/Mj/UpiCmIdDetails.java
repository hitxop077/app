package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"LMj/W7Cnq5;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "cmId", "cmIdType", "vpa", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LMj/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCmId", "setCmId", "(Ljava/lang/String;)V", "getCmIdType", "setCmIdType", "getVpa", "setVpa", "getStatus", "setStatus", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCmIdDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("cmIdType")
    private String cmIdType;

    @SerializedName("status")
    private String status;

    @SerializedName("vpa")
    private String vpa;

    public UpiCmIdDetails() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ UpiCmIdDetails copy$default(UpiCmIdDetails upiCmIdDetails, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiCmIdDetails.cmId;
        }
        if ((i10 & 2) != 0) {
            str2 = upiCmIdDetails.cmIdType;
        }
        if ((i10 & 4) != 0) {
            str3 = upiCmIdDetails.vpa;
        }
        if ((i10 & 8) != 0) {
            str4 = upiCmIdDetails.status;
        }
        return upiCmIdDetails.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCmIdType() {
        return this.cmIdType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final UpiCmIdDetails copy(String cmId, String cmIdType, String vpa, String status) {
        return new UpiCmIdDetails(cmId, cmIdType, vpa, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCmIdDetails)) {
            return false;
        }
        UpiCmIdDetails upiCmIdDetails = (UpiCmIdDetails) other;
        return Intrinsics.areEqual(this.cmId, upiCmIdDetails.cmId) && Intrinsics.areEqual(this.cmIdType, upiCmIdDetails.cmIdType) && Intrinsics.areEqual(this.vpa, upiCmIdDetails.vpa) && Intrinsics.areEqual(this.status, upiCmIdDetails.status);
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final String getCmIdType() {
        return this.cmIdType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.cmId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cmIdType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vpa;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setCmIdType(String str) {
        this.cmIdType = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "UpiCmIdDetails(cmId=" + this.cmId + ", cmIdType=" + this.cmIdType + ", vpa=" + this.vpa + ", status=" + this.status + ")";
    }

    public /* synthetic */ UpiCmIdDetails(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public UpiCmIdDetails(String str, String str2, String str3, String str4) {
        this.cmId = str;
        this.cmIdType = str2;
        this.vpa = str3;
        this.status = str4;
    }
}
