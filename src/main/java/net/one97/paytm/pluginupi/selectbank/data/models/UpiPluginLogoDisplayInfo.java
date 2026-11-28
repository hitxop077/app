package net.one97.paytm.pluginupi.selectbank.data.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.data.models.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/data/models/W7Cnq5;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "imageLogoUrl", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "screen", "ultraThemeUrl", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/selectbank/data/models/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageLogoUrl", "Z", "getEnabled", "getScreen", "getUltraThemeUrl", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginLogoDisplayInfo extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final boolean enabled;

    @SerializedName("imageLogoUrl")
    private final String imageLogoUrl;

    @SerializedName("screen")
    private final String screen;

    @SerializedName("ultraThemeUrl")
    private final String ultraThemeUrl;

    public static /* synthetic */ UpiPluginLogoDisplayInfo copy$default(UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo, String str, boolean z10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginLogoDisplayInfo.imageLogoUrl;
        }
        if ((i10 & 2) != 0) {
            z10 = upiPluginLogoDisplayInfo.enabled;
        }
        if ((i10 & 4) != 0) {
            str2 = upiPluginLogoDisplayInfo.screen;
        }
        if ((i10 & 8) != 0) {
            str3 = upiPluginLogoDisplayInfo.ultraThemeUrl;
        }
        return upiPluginLogoDisplayInfo.copy(str, z10, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageLogoUrl() {
        return this.imageLogoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUltraThemeUrl() {
        return this.ultraThemeUrl;
    }

    public final UpiPluginLogoDisplayInfo copy(String imageLogoUrl, boolean enabled, String screen, String ultraThemeUrl) {
        Intrinsics.checkNotNullParameter(imageLogoUrl, "imageLogoUrl");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(ultraThemeUrl, "ultraThemeUrl");
        return new UpiPluginLogoDisplayInfo(imageLogoUrl, enabled, screen, ultraThemeUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginLogoDisplayInfo)) {
            return false;
        }
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo = (UpiPluginLogoDisplayInfo) other;
        return Intrinsics.areEqual(this.imageLogoUrl, upiPluginLogoDisplayInfo.imageLogoUrl) && this.enabled == upiPluginLogoDisplayInfo.enabled && Intrinsics.areEqual(this.screen, upiPluginLogoDisplayInfo.screen) && Intrinsics.areEqual(this.ultraThemeUrl, upiPluginLogoDisplayInfo.ultraThemeUrl);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getImageLogoUrl() {
        return this.imageLogoUrl;
    }

    public final String getScreen() {
        return this.screen;
    }

    public final String getUltraThemeUrl() {
        return this.ultraThemeUrl;
    }

    public int hashCode() {
        return (((((this.imageLogoUrl.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + this.screen.hashCode()) * 31) + this.ultraThemeUrl.hashCode();
    }

    public String toString() {
        return "UpiPluginLogoDisplayInfo(imageLogoUrl=" + this.imageLogoUrl + ", enabled=" + this.enabled + ", screen=" + this.screen + ", ultraThemeUrl=" + this.ultraThemeUrl + ")";
    }

    public UpiPluginLogoDisplayInfo(String imageLogoUrl, boolean z10, String screen, String str) {
        Intrinsics.checkNotNullParameter(imageLogoUrl, "imageLogoUrl");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(str, YiyAhAFssd.QcJ);
        this.imageLogoUrl = imageLogoUrl;
        this.enabled = z10;
        this.screen = screen;
        this.ultraThemeUrl = str;
    }
}
