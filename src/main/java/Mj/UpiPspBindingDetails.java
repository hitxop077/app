package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.NUIvmoc, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"LMj/NUIvmoc;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "pspName", "", "isDeviceBinded", "userOnboarded", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)LMj/NUIvmoc;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPspName", "setPspName", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "setDeviceBinded", "(Ljava/lang/Boolean;)V", "getUserOnboarded", "setUserOnboarded", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPspBindingDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("isDeviceBinded")
    private Boolean isDeviceBinded;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("userOnboarded")
    private Boolean userOnboarded;

    public UpiPspBindingDetails() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UpiPspBindingDetails copy$default(UpiPspBindingDetails upiPspBindingDetails, String str, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPspBindingDetails.pspName;
        }
        if ((i10 & 2) != 0) {
            bool = upiPspBindingDetails.isDeviceBinded;
        }
        if ((i10 & 4) != 0) {
            bool2 = upiPspBindingDetails.userOnboarded;
        }
        return upiPspBindingDetails.copy(str, bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsDeviceBinded() {
        return this.isDeviceBinded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getUserOnboarded() {
        return this.userOnboarded;
    }

    public final UpiPspBindingDetails copy(String pspName, Boolean isDeviceBinded, Boolean userOnboarded) {
        return new UpiPspBindingDetails(pspName, isDeviceBinded, userOnboarded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPspBindingDetails)) {
            return false;
        }
        UpiPspBindingDetails upiPspBindingDetails = (UpiPspBindingDetails) other;
        return Intrinsics.areEqual(this.pspName, upiPspBindingDetails.pspName) && Intrinsics.areEqual(this.isDeviceBinded, upiPspBindingDetails.isDeviceBinded) && Intrinsics.areEqual(this.userOnboarded, upiPspBindingDetails.userOnboarded);
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final Boolean getUserOnboarded() {
        return this.userOnboarded;
    }

    public int hashCode() {
        String str = this.pspName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isDeviceBinded;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.userOnboarded;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isDeviceBinded() {
        return this.isDeviceBinded;
    }

    public final void setDeviceBinded(Boolean bool) {
        this.isDeviceBinded = bool;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setUserOnboarded(Boolean bool) {
        this.userOnboarded = bool;
    }

    public String toString() {
        return "UpiPspBindingDetails(pspName=" + this.pspName + ", isDeviceBinded=" + this.isDeviceBinded + ", userOnboarded=" + this.userOnboarded + ")";
    }

    public /* synthetic */ UpiPspBindingDetails(String str, Boolean bool, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2);
    }

    public UpiPspBindingDetails(String str, Boolean bool, Boolean bool2) {
        this.pspName = str;
        this.isDeviceBinded = bool;
        this.userOnboarded = bool2;
    }
}
