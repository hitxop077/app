package p523r3;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: r3.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JT\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0015¨\u0006("}, d2 = {"Lr3/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "lightThemeUrl", "darkThemeUrl", "stripEnabled", "stripColor", "", "containerMaxHeight", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "copy", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;)Lr3/LNd998w;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getEnabled", "Ljava/lang/String;", "getLightThemeUrl", "getDarkThemeUrl", "getStripEnabled", "getStripColor", "Ljava/lang/Integer;", "getContainerMaxHeight", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenLogoConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("containerMaxHeight")
    private final Integer containerMaxHeight;

    @SerializedName("darkThemeUrl")
    private final String darkThemeUrl;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final boolean enabled;

    @SerializedName("lightThemeUrl")
    private final String lightThemeUrl;

    @SerializedName("stripColor")
    private final String stripColor;

    @SerializedName("stripEnabled")
    private final boolean stripEnabled;

    public ScreenLogoConfig(boolean z10, String str, String str2, boolean z11, String str3, Integer num) {
        this.enabled = z10;
        this.lightThemeUrl = str;
        this.darkThemeUrl = str2;
        this.stripEnabled = z11;
        this.stripColor = str3;
        this.containerMaxHeight = num;
    }

    public static /* synthetic */ ScreenLogoConfig copy$default(ScreenLogoConfig screenLogoConfig, boolean z10, String str, String str2, boolean z11, String str3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = screenLogoConfig.enabled;
        }
        if ((i10 & 2) != 0) {
            str = screenLogoConfig.lightThemeUrl;
        }
        if ((i10 & 4) != 0) {
            str2 = screenLogoConfig.darkThemeUrl;
        }
        if ((i10 & 8) != 0) {
            z11 = screenLogoConfig.stripEnabled;
        }
        if ((i10 & 16) != 0) {
            str3 = screenLogoConfig.stripColor;
        }
        if ((i10 & 32) != 0) {
            num = screenLogoConfig.containerMaxHeight;
        }
        String str4 = str3;
        Integer num2 = num;
        return screenLogoConfig.copy(z10, str, str2, z11, str4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLightThemeUrl() {
        return this.lightThemeUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDarkThemeUrl() {
        return this.darkThemeUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getStripEnabled() {
        return this.stripEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStripColor() {
        return this.stripColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getContainerMaxHeight() {
        return this.containerMaxHeight;
    }

    public final ScreenLogoConfig copy(boolean enabled, String lightThemeUrl, String darkThemeUrl, boolean stripEnabled, String stripColor, Integer containerMaxHeight) {
        return new ScreenLogoConfig(enabled, lightThemeUrl, darkThemeUrl, stripEnabled, stripColor, containerMaxHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenLogoConfig)) {
            return false;
        }
        ScreenLogoConfig screenLogoConfig = (ScreenLogoConfig) other;
        return this.enabled == screenLogoConfig.enabled && Intrinsics.areEqual(this.lightThemeUrl, screenLogoConfig.lightThemeUrl) && Intrinsics.areEqual(this.darkThemeUrl, screenLogoConfig.darkThemeUrl) && this.stripEnabled == screenLogoConfig.stripEnabled && Intrinsics.areEqual(this.stripColor, screenLogoConfig.stripColor) && Intrinsics.areEqual(this.containerMaxHeight, screenLogoConfig.containerMaxHeight);
    }

    public final Integer getContainerMaxHeight() {
        return this.containerMaxHeight;
    }

    public final String getDarkThemeUrl() {
        return this.darkThemeUrl;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getLightThemeUrl() {
        return this.lightThemeUrl;
    }

    public final String getStripColor() {
        return this.stripColor;
    }

    public final boolean getStripEnabled() {
        return this.stripEnabled;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        String str = this.lightThemeUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.darkThemeUrl;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.stripEnabled)) * 31;
        String str3 = this.stripColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.containerMaxHeight;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ScreenLogoConfig(enabled=" + this.enabled + ", lightThemeUrl=" + this.lightThemeUrl + ", darkThemeUrl=" + this.darkThemeUrl + ", stripEnabled=" + this.stripEnabled + ", stripColor=" + this.stripColor + ", containerMaxHeight=" + this.containerMaxHeight + ")";
    }

    public /* synthetic */ ScreenLogoConfig(boolean z10, String str, String str2, boolean z11, String str3, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, str, str2, (i10 & 8) != 0 ? false : z11, str3, num);
    }
}
