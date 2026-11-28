package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"LMj/Lx1jI;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "internationalServiceStatus", "expiryInternationalEpoch", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)LMj/Lx1jI;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInternationalServiceStatus", "setInternationalServiceStatus", "(Ljava/lang/String;)V", "getExpiryInternationalEpoch", "setExpiryInternationalEpoch", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiInternationalDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("expiryInternationalEpoch")
    private String expiryInternationalEpoch;

    @SerializedName("internationalServiceStatus")
    private String internationalServiceStatus;

    public UpiInternationalDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiInternationalDetails copy$default(UpiInternationalDetails upiInternationalDetails, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiInternationalDetails.internationalServiceStatus;
        }
        if ((i10 & 2) != 0) {
            str2 = upiInternationalDetails.expiryInternationalEpoch;
        }
        return upiInternationalDetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInternationalServiceStatus() {
        return this.internationalServiceStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpiryInternationalEpoch() {
        return this.expiryInternationalEpoch;
    }

    public final UpiInternationalDetails copy(String internationalServiceStatus, String expiryInternationalEpoch) {
        return new UpiInternationalDetails(internationalServiceStatus, expiryInternationalEpoch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiInternationalDetails)) {
            return false;
        }
        UpiInternationalDetails upiInternationalDetails = (UpiInternationalDetails) other;
        return Intrinsics.areEqual(this.internationalServiceStatus, upiInternationalDetails.internationalServiceStatus) && Intrinsics.areEqual(this.expiryInternationalEpoch, upiInternationalDetails.expiryInternationalEpoch);
    }

    public final String getExpiryInternationalEpoch() {
        return this.expiryInternationalEpoch;
    }

    public final String getInternationalServiceStatus() {
        return this.internationalServiceStatus;
    }

    public int hashCode() {
        String str = this.internationalServiceStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expiryInternationalEpoch;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setExpiryInternationalEpoch(String str) {
        this.expiryInternationalEpoch = str;
    }

    public final void setInternationalServiceStatus(String str) {
        this.internationalServiceStatus = str;
    }

    public String toString() {
        return "UpiInternationalDetails(internationalServiceStatus=" + this.internationalServiceStatus + ", expiryInternationalEpoch=" + this.expiryInternationalEpoch + ")";
    }

    public /* synthetic */ UpiInternationalDetails(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public UpiInternationalDetails(String str, String str2) {
        this.internationalServiceStatus = str;
        this.expiryInternationalEpoch = str2;
    }
}
