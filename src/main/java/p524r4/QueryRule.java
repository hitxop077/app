package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: r4.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b'\u0010$J\u0018\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b(\u0010$J\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0018\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b+\u0010$Jè\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0019J\u0010\u0010/\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b;\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b\n\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b>\u0010\u001dR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\bA\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\bB\u0010\u001dR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bC\u0010$R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bD\u0010$R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\bE\u0010\u001dR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00105\u001a\u0004\bF\u0010\u0019R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\bG\u0010$¨\u0006H"}, d2 = {"Lr4/Gyx10a;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "ruleID", "verticalID", "source", "", "weight", "limit", "", "isPinned", "shouldFetchLastMessage", "reminderType", "", "recurrance", "lastTxnDelta", "type", "customType", "validOn", "minScore", "contactQuery", "reminderStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lr4/Gyx10a;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRuleID", "getVerticalID", "getSource", "Ljava/lang/Integer;", "getWeight", "getLimit", "Ljava/lang/Boolean;", "getShouldFetchLastMessage", "getReminderType", "Ljava/util/List;", "getRecurrance", "getLastTxnDelta", "getType", "getCustomType", "getValidOn", "getMinScore", "getContactQuery", "getReminderStatus", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueryRule implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("contactQuery")
    private final String contactQuery;

    @SerializedName("customType")
    private final List<String> customType;

    @SerializedName("isPinned")
    private final Boolean isPinned;

    @SerializedName("lastTxnDelta")
    private final Integer lastTxnDelta;

    @SerializedName("limit")
    private final Integer limit;

    @SerializedName("minScore")
    private final Integer minScore;

    @SerializedName("recurrance")
    private final List<Integer> recurrance;

    @SerializedName("reminderStatus")
    private final List<String> reminderStatus;

    @SerializedName("reminderType")
    private final Integer reminderType;

    @SerializedName("ruleID")
    private final String ruleID;

    @SerializedName("shouldFetchLastMessage")
    private final Boolean shouldFetchLastMessage;

    @SerializedName("source")
    private final String source;

    @SerializedName("type")
    private final Integer type;

    @SerializedName("validOn")
    private final List<Integer> validOn;

    @SerializedName("verticalID")
    private final String verticalID;

    @SerializedName("weight")
    private final Integer weight;

    public QueryRule() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRuleID() {
        return this.ruleID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getLastTxnDelta() {
        return this.lastTxnDelta;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    public final List<String> component12() {
        return this.customType;
    }

    public final List<Integer> component13() {
        return this.validOn;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getMinScore() {
        return this.minScore;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getContactQuery() {
        return this.contactQuery;
    }

    public final List<String> component16() {
        return this.reminderStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerticalID() {
        return this.verticalID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsPinned() {
        return this.isPinned;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getShouldFetchLastMessage() {
        return this.shouldFetchLastMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final List<Integer> component9() {
        return this.recurrance;
    }

    public final QueryRule copy(String ruleID, String verticalID, String source, Integer weight, Integer limit, Boolean isPinned, Boolean shouldFetchLastMessage, Integer reminderType, List<Integer> recurrance, Integer lastTxnDelta, Integer type, List<String> customType, List<Integer> validOn, Integer minScore, String contactQuery, List<String> reminderStatus) {
        return new QueryRule(ruleID, verticalID, source, weight, limit, isPinned, shouldFetchLastMessage, reminderType, recurrance, lastTxnDelta, type, customType, validOn, minScore, contactQuery, reminderStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryRule)) {
            return false;
        }
        QueryRule queryRule = (QueryRule) other;
        return Intrinsics.areEqual(this.ruleID, queryRule.ruleID) && Intrinsics.areEqual(this.verticalID, queryRule.verticalID) && Intrinsics.areEqual(this.source, queryRule.source) && Intrinsics.areEqual(this.weight, queryRule.weight) && Intrinsics.areEqual(this.limit, queryRule.limit) && Intrinsics.areEqual(this.isPinned, queryRule.isPinned) && Intrinsics.areEqual(this.shouldFetchLastMessage, queryRule.shouldFetchLastMessage) && Intrinsics.areEqual(this.reminderType, queryRule.reminderType) && Intrinsics.areEqual(this.recurrance, queryRule.recurrance) && Intrinsics.areEqual(this.lastTxnDelta, queryRule.lastTxnDelta) && Intrinsics.areEqual(this.type, queryRule.type) && Intrinsics.areEqual(this.customType, queryRule.customType) && Intrinsics.areEqual(this.validOn, queryRule.validOn) && Intrinsics.areEqual(this.minScore, queryRule.minScore) && Intrinsics.areEqual(this.contactQuery, queryRule.contactQuery) && Intrinsics.areEqual(this.reminderStatus, queryRule.reminderStatus);
    }

    public final String getContactQuery() {
        return this.contactQuery;
    }

    public final List<String> getCustomType() {
        return this.customType;
    }

    public final Integer getLastTxnDelta() {
        return this.lastTxnDelta;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final Integer getMinScore() {
        return this.minScore;
    }

    public final List<Integer> getRecurrance() {
        return this.recurrance;
    }

    public final List<String> getReminderStatus() {
        return this.reminderStatus;
    }

    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final String getRuleID() {
        return this.ruleID;
    }

    public final Boolean getShouldFetchLastMessage() {
        return this.shouldFetchLastMessage;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getType() {
        return this.type;
    }

    public final List<Integer> getValidOn() {
        return this.validOn;
    }

    public final String getVerticalID() {
        return this.verticalID;
    }

    public final Integer getWeight() {
        return this.weight;
    }

    public int hashCode() {
        String str = this.ruleID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.verticalID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.source;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.weight;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.limit;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isPinned;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.shouldFetchLastMessage;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.reminderType;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<Integer> list = this.recurrance;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.lastTxnDelta;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.type;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<String> list2 = this.customType;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.validOn;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num6 = this.minScore;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str4 = this.contactQuery;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list4 = this.reminderStatus;
        return iHashCode15 + (list4 != null ? list4.hashCode() : 0);
    }

    public final Boolean isPinned() {
        return this.isPinned;
    }

    public String toString() {
        return "QueryRule(ruleID=" + this.ruleID + ", verticalID=" + this.verticalID + ", source=" + this.source + ", weight=" + this.weight + ", limit=" + this.limit + ", isPinned=" + this.isPinned + ", shouldFetchLastMessage=" + this.shouldFetchLastMessage + ", reminderType=" + this.reminderType + ", recurrance=" + this.recurrance + ", lastTxnDelta=" + this.lastTxnDelta + ", type=" + this.type + ", customType=" + this.customType + ", validOn=" + this.validOn + ", minScore=" + this.minScore + ", contactQuery=" + this.contactQuery + ", reminderStatus=" + this.reminderStatus + ")";
    }

    public QueryRule(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, List<Integer> list, Integer num4, Integer num5, List<String> list2, List<Integer> list3, Integer num6, String str4, List<String> list4) {
        this.ruleID = str;
        this.verticalID = str2;
        this.source = str3;
        this.weight = num;
        this.limit = num2;
        this.isPinned = bool;
        this.shouldFetchLastMessage = bool2;
        this.reminderType = num3;
        this.recurrance = list;
        this.lastTxnDelta = num4;
        this.type = num5;
        this.customType = list2;
        this.validOn = list3;
        this.minScore = num6;
        this.contactQuery = str4;
        this.reminderStatus = list4;
    }

    public /* synthetic */ QueryRule(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, List list, Integer num4, Integer num5, List list2, List list3, Integer num6, String str4, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : bool2, (i10 & 128) != 0 ? null : num3, (i10 & 256) != 0 ? null : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : list2, (i10 & 4096) != 0 ? null : list3, (i10 & 8192) != 0 ? null : num6, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : list4);
    }
}
