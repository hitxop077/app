package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Zk.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J^\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010%R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010%R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010/R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u00103R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010,\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010/¨\u00066"}, d2 = {"LZk/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "backgroundImage", "leftIcon", "leftShadowIcon", "rightChevronIcon", "", "enableShimmer", "", "shimmerSpeed", "overrideCashbackSDKText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "()J", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJZ)LZk/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBackgroundImage", "setBackgroundImage", "(Ljava/lang/String;)V", "getLeftIcon", "setLeftIcon", "getLeftShadowIcon", "setLeftShadowIcon", "getRightChevronIcon", "setRightChevronIcon", "Z", "getEnableShimmer", "setEnableShimmer", "(Z)V", "J", "getShimmerSpeed", "setShimmerSpeed", "(J)V", "getOverrideCashbackSDKText", "setOverrideCashbackSDKText", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashbackStripConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("backgroundImage")
    private String backgroundImage;

    @SerializedName("enableShimmer")
    private boolean enableShimmer;

    @SerializedName("leftIcon")
    private String leftIcon;

    @SerializedName("leftShadowIcon")
    private String leftShadowIcon;

    @SerializedName("overrideCashbackSDKText")
    private boolean overrideCashbackSDKText;

    @SerializedName("rightChevronIcon")
    private String rightChevronIcon;

    @SerializedName("shimmerSpeed")
    private long shimmerSpeed;

    public CashbackStripConfig() {
        this(null, null, null, null, false, 0L, false, 127, null);
    }

    public static /* synthetic */ CashbackStripConfig copy$default(CashbackStripConfig cashbackStripConfig, String str, String str2, String str3, String str4, boolean z10, long j10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cashbackStripConfig.backgroundImage;
        }
        if ((i10 & 2) != 0) {
            str2 = cashbackStripConfig.leftIcon;
        }
        if ((i10 & 4) != 0) {
            str3 = cashbackStripConfig.leftShadowIcon;
        }
        if ((i10 & 8) != 0) {
            str4 = cashbackStripConfig.rightChevronIcon;
        }
        if ((i10 & 16) != 0) {
            z10 = cashbackStripConfig.enableShimmer;
        }
        if ((i10 & 32) != 0) {
            j10 = cashbackStripConfig.shimmerSpeed;
        }
        if ((i10 & 64) != 0) {
            z11 = cashbackStripConfig.overrideCashbackSDKText;
        }
        boolean z12 = z11;
        long j11 = j10;
        boolean z13 = z10;
        String str5 = str3;
        return cashbackStripConfig.copy(str, str2, str5, str4, z13, j11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLeftIcon() {
        return this.leftIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLeftShadowIcon() {
        return this.leftShadowIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRightChevronIcon() {
        return this.rightChevronIcon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnableShimmer() {
        return this.enableShimmer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getShimmerSpeed() {
        return this.shimmerSpeed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getOverrideCashbackSDKText() {
        return this.overrideCashbackSDKText;
    }

    public final CashbackStripConfig copy(String backgroundImage, String leftIcon, String leftShadowIcon, String rightChevronIcon, boolean enableShimmer, long shimmerSpeed, boolean overrideCashbackSDKText) {
        return new CashbackStripConfig(backgroundImage, leftIcon, leftShadowIcon, rightChevronIcon, enableShimmer, shimmerSpeed, overrideCashbackSDKText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackStripConfig)) {
            return false;
        }
        CashbackStripConfig cashbackStripConfig = (CashbackStripConfig) other;
        return Intrinsics.areEqual(this.backgroundImage, cashbackStripConfig.backgroundImage) && Intrinsics.areEqual(this.leftIcon, cashbackStripConfig.leftIcon) && Intrinsics.areEqual(this.leftShadowIcon, cashbackStripConfig.leftShadowIcon) && Intrinsics.areEqual(this.rightChevronIcon, cashbackStripConfig.rightChevronIcon) && this.enableShimmer == cashbackStripConfig.enableShimmer && this.shimmerSpeed == cashbackStripConfig.shimmerSpeed && this.overrideCashbackSDKText == cashbackStripConfig.overrideCashbackSDKText;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final boolean getEnableShimmer() {
        return this.enableShimmer;
    }

    public final String getLeftIcon() {
        return this.leftIcon;
    }

    public final String getLeftShadowIcon() {
        return this.leftShadowIcon;
    }

    public final boolean getOverrideCashbackSDKText() {
        return this.overrideCashbackSDKText;
    }

    public final String getRightChevronIcon() {
        return this.rightChevronIcon;
    }

    public final long getShimmerSpeed() {
        return this.shimmerSpeed;
    }

    public int hashCode() {
        String str = this.backgroundImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.leftIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leftShadowIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rightChevronIcon;
        return ((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.enableShimmer)) * 31) + Long.hashCode(this.shimmerSpeed)) * 31) + Boolean.hashCode(this.overrideCashbackSDKText);
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setEnableShimmer(boolean z10) {
        this.enableShimmer = z10;
    }

    public final void setLeftIcon(String str) {
        this.leftIcon = str;
    }

    public final void setLeftShadowIcon(String str) {
        this.leftShadowIcon = str;
    }

    public final void setOverrideCashbackSDKText(boolean z10) {
        this.overrideCashbackSDKText = z10;
    }

    public final void setRightChevronIcon(String str) {
        this.rightChevronIcon = str;
    }

    public final void setShimmerSpeed(long j10) {
        this.shimmerSpeed = j10;
    }

    public String toString() {
        return "CashbackStripConfig(backgroundImage=" + this.backgroundImage + ", leftIcon=" + this.leftIcon + ", leftShadowIcon=" + this.leftShadowIcon + ", rightChevronIcon=" + this.rightChevronIcon + ", enableShimmer=" + this.enableShimmer + ", shimmerSpeed=" + this.shimmerSpeed + ", overrideCashbackSDKText=" + this.overrideCashbackSDKText + ")";
    }

    public CashbackStripConfig(String str, String str2, String str3, String str4, boolean z10, long j10, boolean z11) {
        this.backgroundImage = str;
        this.leftIcon = str2;
        this.leftShadowIcon = str3;
        this.rightChevronIcon = str4;
        this.enableShimmer = z10;
        this.shimmerSpeed = j10;
        this.overrideCashbackSDKText = z11;
    }

    public /* synthetic */ CashbackStripConfig(String str, String str2, String str3, String str4, boolean z10, long j10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? 2000L : j10, (i10 & 64) != 0 ? true : z11);
    }
}
