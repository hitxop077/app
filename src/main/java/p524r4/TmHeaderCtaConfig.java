package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.ItX6BnZf, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lr4/ItX6BnZf;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "helpEnabled", "settingsEnabled", "", "helpDeeplink", "settingsDeeplink", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lr4/ItX6BnZf;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getHelpEnabled", "getSettingsEnabled", "Ljava/lang/String;", "getHelpDeeplink", "getSettingsDeeplink", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TmHeaderCtaConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("hlp_deeplink")
    private final String helpDeeplink;

    @SerializedName("hlp_enb")
    private final Boolean helpEnabled;

    @SerializedName("cnt_deeplink")
    private final String settingsDeeplink;

    @SerializedName("cnt_enb")
    private final Boolean settingsEnabled;

    public TmHeaderCtaConfig() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TmHeaderCtaConfig copy$default(TmHeaderCtaConfig tmHeaderCtaConfig, Boolean bool, Boolean bool2, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = tmHeaderCtaConfig.helpEnabled;
        }
        if ((i10 & 2) != 0) {
            bool2 = tmHeaderCtaConfig.settingsEnabled;
        }
        if ((i10 & 4) != 0) {
            str = tmHeaderCtaConfig.helpDeeplink;
        }
        if ((i10 & 8) != 0) {
            str2 = tmHeaderCtaConfig.settingsDeeplink;
        }
        return tmHeaderCtaConfig.copy(bool, bool2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHelpEnabled() {
        return this.helpEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSettingsEnabled() {
        return this.settingsEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHelpDeeplink() {
        return this.helpDeeplink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSettingsDeeplink() {
        return this.settingsDeeplink;
    }

    public final TmHeaderCtaConfig copy(Boolean helpEnabled, Boolean settingsEnabled, String helpDeeplink, String settingsDeeplink) {
        return new TmHeaderCtaConfig(helpEnabled, settingsEnabled, helpDeeplink, settingsDeeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TmHeaderCtaConfig)) {
            return false;
        }
        TmHeaderCtaConfig tmHeaderCtaConfig = (TmHeaderCtaConfig) other;
        return Intrinsics.areEqual(this.helpEnabled, tmHeaderCtaConfig.helpEnabled) && Intrinsics.areEqual(this.settingsEnabled, tmHeaderCtaConfig.settingsEnabled) && Intrinsics.areEqual(this.helpDeeplink, tmHeaderCtaConfig.helpDeeplink) && Intrinsics.areEqual(this.settingsDeeplink, tmHeaderCtaConfig.settingsDeeplink);
    }

    public final String getHelpDeeplink() {
        return this.helpDeeplink;
    }

    public final Boolean getHelpEnabled() {
        return this.helpEnabled;
    }

    public final String getSettingsDeeplink() {
        return this.settingsDeeplink;
    }

    public final Boolean getSettingsEnabled() {
        return this.settingsEnabled;
    }

    public int hashCode() {
        Boolean bool = this.helpEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.settingsEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.helpDeeplink;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.settingsDeeplink;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TmHeaderCtaConfig(helpEnabled=" + this.helpEnabled + ", settingsEnabled=" + this.settingsEnabled + ", helpDeeplink=" + this.helpDeeplink + ", settingsDeeplink=" + this.settingsDeeplink + ")";
    }

    public TmHeaderCtaConfig(Boolean bool, Boolean bool2, String str, String str2) {
        this.helpEnabled = bool;
        this.settingsEnabled = bool2;
        this.helpDeeplink = str;
        this.settingsDeeplink = str2;
    }

    public /* synthetic */ TmHeaderCtaConfig(Boolean bool, Boolean bool2, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? Boolean.FALSE : bool2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2);
    }
}
