package Bd;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Bd.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010!R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010!¨\u0006."}, d2 = {"LBd/W7Cnq5;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "eventType", "verticalName", "", "block", "flowName", "lastKillReason", "traceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LBd/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventType", "setEventType", "(Ljava/lang/String;)V", "getVerticalName", "setVerticalName", "Ljava/lang/Boolean;", "getBlock", "setBlock", "(Ljava/lang/Boolean;)V", "getFlowName", "setFlowName", "getLastKillReason", "setLastKillReason", "getTraceName", "setTraceName", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Rule implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("block")
    private Boolean block;

    @SerializedName("eventType")
    private String eventType;

    @SerializedName("flowName")
    private String flowName;

    @SerializedName("lkr")
    private String lastKillReason;

    @SerializedName("tn")
    private String traceName;

    @SerializedName("verticalName")
    private String verticalName;

    public Rule() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Rule copy$default(Rule rule, String str, String str2, Boolean bool, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rule.eventType;
        }
        if ((i10 & 2) != 0) {
            str2 = rule.verticalName;
        }
        if ((i10 & 4) != 0) {
            bool = rule.block;
        }
        if ((i10 & 8) != 0) {
            str3 = rule.flowName;
        }
        if ((i10 & 16) != 0) {
            str4 = rule.lastKillReason;
        }
        if ((i10 & 32) != 0) {
            str5 = rule.traceName;
        }
        String str6 = str4;
        String str7 = str5;
        return rule.copy(str, str2, bool, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastKillReason() {
        return this.lastKillReason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTraceName() {
        return this.traceName;
    }

    public final Rule copy(String eventType, String verticalName, Boolean block, String flowName, String lastKillReason, String traceName) {
        return new Rule(eventType, verticalName, block, flowName, lastKillReason, traceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rule)) {
            return false;
        }
        Rule rule = (Rule) other;
        return Intrinsics.areEqual(this.eventType, rule.eventType) && Intrinsics.areEqual(this.verticalName, rule.verticalName) && Intrinsics.areEqual(this.block, rule.block) && Intrinsics.areEqual(this.flowName, rule.flowName) && Intrinsics.areEqual(this.lastKillReason, rule.lastKillReason) && Intrinsics.areEqual(this.traceName, rule.traceName);
    }

    public final Boolean getBlock() {
        return this.block;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getLastKillReason() {
        return this.lastKillReason;
    }

    public final String getTraceName() {
        return this.traceName;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public int hashCode() {
        String str = this.eventType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.verticalName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.block;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.flowName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastKillReason;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.traceName;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setBlock(Boolean bool) {
        this.block = bool;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setFlowName(String str) {
        this.flowName = str;
    }

    public final void setLastKillReason(String str) {
        this.lastKillReason = str;
    }

    public final void setTraceName(String str) {
        this.traceName = str;
    }

    public final void setVerticalName(String str) {
        this.verticalName = str;
    }

    public String toString() {
        return "Rule(eventType=" + this.eventType + ", verticalName=" + this.verticalName + ", block=" + this.block + ", flowName=" + this.flowName + ", lastKillReason=" + this.lastKillReason + ", traceName=" + this.traceName + ")";
    }

    public Rule(String str, String str2, Boolean bool, String str3, String str4, String str5) {
        this.eventType = str;
        this.verticalName = str2;
        this.block = bool;
        this.flowName = str3;
        this.lastKillReason = str4;
        this.traceName = str5;
    }

    public /* synthetic */ Rule(String str, String str2, Boolean bool, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
    }
}
