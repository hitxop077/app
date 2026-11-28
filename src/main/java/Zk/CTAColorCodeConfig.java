package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Zk.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"LZk/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "primaryYellow", "primaryRed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)LZk/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryYellow", "setPrimaryYellow", "(Ljava/lang/String;)V", "getPrimaryRed", "setPrimaryRed", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTAColorCodeConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("PRIMARY_RED")
    private String primaryRed;

    @SerializedName("PRIMARY_YELLOW")
    private String primaryYellow;

    public CTAColorCodeConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CTAColorCodeConfig copy$default(CTAColorCodeConfig cTAColorCodeConfig, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cTAColorCodeConfig.primaryYellow;
        }
        if ((i10 & 2) != 0) {
            str2 = cTAColorCodeConfig.primaryRed;
        }
        return cTAColorCodeConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryYellow() {
        return this.primaryYellow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryRed() {
        return this.primaryRed;
    }

    public final CTAColorCodeConfig copy(String primaryYellow, String primaryRed) {
        return new CTAColorCodeConfig(primaryYellow, primaryRed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAColorCodeConfig)) {
            return false;
        }
        CTAColorCodeConfig cTAColorCodeConfig = (CTAColorCodeConfig) other;
        return Intrinsics.areEqual(this.primaryYellow, cTAColorCodeConfig.primaryYellow) && Intrinsics.areEqual(this.primaryRed, cTAColorCodeConfig.primaryRed);
    }

    public final String getPrimaryRed() {
        return this.primaryRed;
    }

    public final String getPrimaryYellow() {
        return this.primaryYellow;
    }

    public int hashCode() {
        String str = this.primaryYellow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primaryRed;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPrimaryRed(String str) {
        this.primaryRed = str;
    }

    public final void setPrimaryYellow(String str) {
        this.primaryYellow = str;
    }

    public String toString() {
        return "CTAColorCodeConfig(primaryYellow=" + this.primaryYellow + ", primaryRed=" + this.primaryRed + ")";
    }

    public CTAColorCodeConfig(String str, String str2) {
        this.primaryYellow = str;
        this.primaryRed = str2;
    }

    public /* synthetic */ CTAColorCodeConfig(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
