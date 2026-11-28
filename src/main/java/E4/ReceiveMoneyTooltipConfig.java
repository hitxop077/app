package E4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: E4.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"LE4/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "autoDismissDuration", "nudgeInterval", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Long;", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)LE4/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnabled", "Ljava/lang/Long;", "getAutoDismissDuration", "getNudgeInterval", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReceiveMoneyTooltipConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("autoDismissDuration")
    private final Long autoDismissDuration;

    @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enabled;

    @SerializedName("nudgeInterval")
    private final Long nudgeInterval;

    public ReceiveMoneyTooltipConfig(Boolean bool, Long l10, Long l11) {
        this.enabled = bool;
        this.autoDismissDuration = l10;
        this.nudgeInterval = l11;
    }

    public static /* synthetic */ ReceiveMoneyTooltipConfig copy$default(ReceiveMoneyTooltipConfig receiveMoneyTooltipConfig, Boolean bool, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = receiveMoneyTooltipConfig.enabled;
        }
        if ((i10 & 2) != 0) {
            l10 = receiveMoneyTooltipConfig.autoDismissDuration;
        }
        if ((i10 & 4) != 0) {
            l11 = receiveMoneyTooltipConfig.nudgeInterval;
        }
        return receiveMoneyTooltipConfig.copy(bool, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getAutoDismissDuration() {
        return this.autoDismissDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getNudgeInterval() {
        return this.nudgeInterval;
    }

    public final ReceiveMoneyTooltipConfig copy(Boolean enabled, Long autoDismissDuration, Long nudgeInterval) {
        return new ReceiveMoneyTooltipConfig(enabled, autoDismissDuration, nudgeInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiveMoneyTooltipConfig)) {
            return false;
        }
        ReceiveMoneyTooltipConfig receiveMoneyTooltipConfig = (ReceiveMoneyTooltipConfig) other;
        return Intrinsics.areEqual(this.enabled, receiveMoneyTooltipConfig.enabled) && Intrinsics.areEqual(this.autoDismissDuration, receiveMoneyTooltipConfig.autoDismissDuration) && Intrinsics.areEqual(this.nudgeInterval, receiveMoneyTooltipConfig.nudgeInterval);
    }

    public final Long getAutoDismissDuration() {
        return this.autoDismissDuration;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final Long getNudgeInterval() {
        return this.nudgeInterval;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.autoDismissDuration;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.nudgeInterval;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "ReceiveMoneyTooltipConfig(enabled=" + this.enabled + ", autoDismissDuration=" + this.autoDismissDuration + ", nudgeInterval=" + this.nudgeInterval + ")";
    }
}
