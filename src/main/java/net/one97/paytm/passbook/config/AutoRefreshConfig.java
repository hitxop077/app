package net.one97.paytm.passbook.config;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/passbook/config/AutoRefreshConfig;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "autoRefreshEnabled", "", "autoRefreshInterval", "", "doneAnimationDuration", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "getAutoRefreshEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAutoRefreshInterval", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDoneAnimationDuration", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)Lnet/one97/paytm/passbook/config/AutoRefreshConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AutoRefreshConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("autoRefreshEnabled")
    private final Boolean autoRefreshEnabled;

    @SerializedName("autoRefreshInterval")
    private final Long autoRefreshInterval;

    @SerializedName("doneAnimationDuration")
    private final Long doneAnimationDuration;

    public AutoRefreshConfig(Boolean bool, Long l10, Long l11) {
        this.autoRefreshEnabled = bool;
        this.autoRefreshInterval = l10;
        this.doneAnimationDuration = l11;
    }

    public static /* synthetic */ AutoRefreshConfig copy$default(AutoRefreshConfig autoRefreshConfig, Boolean bool, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = autoRefreshConfig.autoRefreshEnabled;
        }
        if ((i10 & 2) != 0) {
            l10 = autoRefreshConfig.autoRefreshInterval;
        }
        if ((i10 & 4) != 0) {
            l11 = autoRefreshConfig.doneAnimationDuration;
        }
        return autoRefreshConfig.copy(bool, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAutoRefreshEnabled() {
        return this.autoRefreshEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getAutoRefreshInterval() {
        return this.autoRefreshInterval;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDoneAnimationDuration() {
        return this.doneAnimationDuration;
    }

    public final AutoRefreshConfig copy(Boolean autoRefreshEnabled, Long autoRefreshInterval, Long doneAnimationDuration) {
        return new AutoRefreshConfig(autoRefreshEnabled, autoRefreshInterval, doneAnimationDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoRefreshConfig)) {
            return false;
        }
        AutoRefreshConfig autoRefreshConfig = (AutoRefreshConfig) other;
        return Intrinsics.areEqual(this.autoRefreshEnabled, autoRefreshConfig.autoRefreshEnabled) && Intrinsics.areEqual(this.autoRefreshInterval, autoRefreshConfig.autoRefreshInterval) && Intrinsics.areEqual(this.doneAnimationDuration, autoRefreshConfig.doneAnimationDuration);
    }

    public final Boolean getAutoRefreshEnabled() {
        return this.autoRefreshEnabled;
    }

    public final Long getAutoRefreshInterval() {
        return this.autoRefreshInterval;
    }

    public final Long getDoneAnimationDuration() {
        return this.doneAnimationDuration;
    }

    public int hashCode() {
        Boolean bool = this.autoRefreshEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.autoRefreshInterval;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.doneAnimationDuration;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "AutoRefreshConfig(autoRefreshEnabled=" + this.autoRefreshEnabled + ", autoRefreshInterval=" + this.autoRefreshInterval + ", doneAnimationDuration=" + this.doneAnimationDuration + ")";
    }
}
