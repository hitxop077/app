package p235hk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: hk.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lhk/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "pspHandle", "pspName", "pspVpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lhk/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPspHandle", "getPspName", "getPspVpa", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StatusRespDetails extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("pspHandle")
    private final String pspHandle;

    @SerializedName("pspName")
    private final String pspName;

    @SerializedName("pspVpa")
    private final String pspVpa;

    public StatusRespDetails() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ StatusRespDetails copy$default(StatusRespDetails statusRespDetails, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = statusRespDetails.pspHandle;
        }
        if ((i10 & 2) != 0) {
            str2 = statusRespDetails.pspName;
        }
        if ((i10 & 4) != 0) {
            str3 = statusRespDetails.pspVpa;
        }
        return statusRespDetails.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPspHandle() {
        return this.pspHandle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPspVpa() {
        return this.pspVpa;
    }

    public final StatusRespDetails copy(String pspHandle, String pspName, String pspVpa) {
        return new StatusRespDetails(pspHandle, pspName, pspVpa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusRespDetails)) {
            return false;
        }
        StatusRespDetails statusRespDetails = (StatusRespDetails) other;
        return Intrinsics.areEqual(this.pspHandle, statusRespDetails.pspHandle) && Intrinsics.areEqual(this.pspName, statusRespDetails.pspName) && Intrinsics.areEqual(this.pspVpa, statusRespDetails.pspVpa);
    }

    public final String getPspHandle() {
        return this.pspHandle;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getPspVpa() {
        return this.pspVpa;
    }

    public int hashCode() {
        String str = this.pspHandle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pspName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pspVpa;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "StatusRespDetails(pspHandle=" + this.pspHandle + ", pspName=" + this.pspName + ", pspVpa=" + this.pspVpa + ")";
    }

    public /* synthetic */ StatusRespDetails(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }

    public StatusRespDetails(String str, String str2, String str3) {
        this.pspHandle = str;
        this.pspName = str2;
        this.pspVpa = str3;
    }
}
