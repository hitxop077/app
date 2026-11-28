package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.LksRT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, d2 = {"Lr4/LksRT6;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "experimentID", "range", "", "targetCount", "", "Lr4/Gyx10a;", "queryRules", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lr4/LksRT6;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getExperimentID", "getRange", "Ljava/lang/Integer;", "getTargetCount", "Ljava/util/List;", "getQueryRules", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestionExperiment implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("experimentID")
    private final String experimentID;

    @SerializedName("queryRules")
    private final List<QueryRule> queryRules;

    @SerializedName("range")
    private final String range;

    @SerializedName("targetCount")
    private final Integer targetCount;

    public SuggestionExperiment() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestionExperiment copy$default(SuggestionExperiment suggestionExperiment, String str, String str2, Integer num, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = suggestionExperiment.experimentID;
        }
        if ((i10 & 2) != 0) {
            str2 = suggestionExperiment.range;
        }
        if ((i10 & 4) != 0) {
            num = suggestionExperiment.targetCount;
        }
        if ((i10 & 8) != 0) {
            list = suggestionExperiment.queryRules;
        }
        return suggestionExperiment.copy(str, str2, num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperimentID() {
        return this.experimentID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTargetCount() {
        return this.targetCount;
    }

    public final List<QueryRule> component4() {
        return this.queryRules;
    }

    public final SuggestionExperiment copy(String experimentID, String range, Integer targetCount, List<QueryRule> queryRules) {
        return new SuggestionExperiment(experimentID, range, targetCount, queryRules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionExperiment)) {
            return false;
        }
        SuggestionExperiment suggestionExperiment = (SuggestionExperiment) other;
        return Intrinsics.areEqual(this.experimentID, suggestionExperiment.experimentID) && Intrinsics.areEqual(this.range, suggestionExperiment.range) && Intrinsics.areEqual(this.targetCount, suggestionExperiment.targetCount) && Intrinsics.areEqual(this.queryRules, suggestionExperiment.queryRules);
    }

    public final String getExperimentID() {
        return this.experimentID;
    }

    public final List<QueryRule> getQueryRules() {
        return this.queryRules;
    }

    public final String getRange() {
        return this.range;
    }

    public final Integer getTargetCount() {
        return this.targetCount;
    }

    public int hashCode() {
        String str = this.experimentID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.range;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.targetCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<QueryRule> list = this.queryRules;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SuggestionExperiment(experimentID=" + this.experimentID + ", range=" + this.range + ", targetCount=" + this.targetCount + ", queryRules=" + this.queryRules + ")";
    }

    public SuggestionExperiment(String str, String str2, Integer num, List<QueryRule> list) {
        this.experimentID = str;
        this.range = str2;
        this.targetCount = num;
        this.queryRules = list;
    }

    public /* synthetic */ SuggestionExperiment(String str, String str2, Integer num, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : list);
    }
}
