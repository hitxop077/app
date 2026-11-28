package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010%J¦\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0016J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u001a\u0010-\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b3\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b4\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b5\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b6\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b7\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b8\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b9\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b:\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b\u000f\u0010\"R\u001a\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b\u0010\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b>\u0010%¨\u0006?"}, d2 = {"Lr4/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "type", "", "rank", "identifier", "ruleID", "experimentID", "customType", "displayName", "imageURL", "deeplink", "combinedRuleIds", "", "isFavorite", "isLastMessageIncomingPayment", "remType", "reminderType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Z", "component12", "component13", "()Ljava/lang/Integer;", "component14", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;Ljava/lang/Integer;)Lr4/LNd998w;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "I", "getRank", "getIdentifier", "getRuleID", "getExperimentID", "getCustomType", "getDisplayName", "getImageURL", "getDeeplink", "getCombinedRuleIds", "Z", "Ljava/lang/Integer;", "getRemType", "getReminderType", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CachedSuggestion implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("combinedRuleIds")
    private final String combinedRuleIds;

    @SerializedName("customType")
    private final String customType;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("experimentID")
    private final String experimentID;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("imageURL")
    private final String imageURL;

    @SerializedName("isFavorite")
    private final boolean isFavorite;

    @SerializedName("isLastMessageIncomingPayment")
    private final boolean isLastMessageIncomingPayment;

    @SerializedName("rank")
    private final int rank;

    @SerializedName("remType")
    private final Integer remType;

    @SerializedName("reminderType")
    private final Integer reminderType;

    @SerializedName("ruleID")
    private final String ruleID;

    @SerializedName("type")
    private final String type;

    public CachedSuggestion(String str, int i10, String identifier, String ruleID, String experimentID, String str2, String displayName, String str3, String deeplink, String combinedRuleIds, boolean z10, boolean z11, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(ruleID, "ruleID");
        Intrinsics.checkNotNullParameter(experimentID, "experimentID");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
        this.type = str;
        this.rank = i10;
        this.identifier = identifier;
        this.ruleID = ruleID;
        this.experimentID = experimentID;
        this.customType = str2;
        this.displayName = displayName;
        this.imageURL = str3;
        this.deeplink = deeplink;
        this.combinedRuleIds = combinedRuleIds;
        this.isFavorite = z10;
        this.isLastMessageIncomingPayment = z11;
        this.remType = num;
        this.reminderType = num2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCombinedRuleIds() {
        return this.combinedRuleIds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsLastMessageIncomingPayment() {
        return this.isLastMessageIncomingPayment;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getRemType() {
        return this.remType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getReminderType() {
        return this.reminderType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRuleID() {
        return this.ruleID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExperimentID() {
        return this.experimentID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final CachedSuggestion copy(String type, int rank, String identifier, String ruleID, String experimentID, String customType, String displayName, String imageURL, String deeplink, String combinedRuleIds, boolean isFavorite, boolean isLastMessageIncomingPayment, Integer remType, Integer reminderType) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(ruleID, "ruleID");
        Intrinsics.checkNotNullParameter(experimentID, "experimentID");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
        return new CachedSuggestion(type, rank, identifier, ruleID, experimentID, customType, displayName, imageURL, deeplink, combinedRuleIds, isFavorite, isLastMessageIncomingPayment, remType, reminderType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedSuggestion)) {
            return false;
        }
        CachedSuggestion cachedSuggestion = (CachedSuggestion) other;
        return Intrinsics.areEqual(this.type, cachedSuggestion.type) && this.rank == cachedSuggestion.rank && Intrinsics.areEqual(this.identifier, cachedSuggestion.identifier) && Intrinsics.areEqual(this.ruleID, cachedSuggestion.ruleID) && Intrinsics.areEqual(this.experimentID, cachedSuggestion.experimentID) && Intrinsics.areEqual(this.customType, cachedSuggestion.customType) && Intrinsics.areEqual(this.displayName, cachedSuggestion.displayName) && Intrinsics.areEqual(this.imageURL, cachedSuggestion.imageURL) && Intrinsics.areEqual(this.deeplink, cachedSuggestion.deeplink) && Intrinsics.areEqual(this.combinedRuleIds, cachedSuggestion.combinedRuleIds) && this.isFavorite == cachedSuggestion.isFavorite && this.isLastMessageIncomingPayment == cachedSuggestion.isLastMessageIncomingPayment && Intrinsics.areEqual(this.remType, cachedSuggestion.remType) && Intrinsics.areEqual(this.reminderType, cachedSuggestion.reminderType);
    }

    public final String getCombinedRuleIds() {
        return this.combinedRuleIds;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExperimentID() {
        return this.experimentID;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final int getRank() {
        return this.rank;
    }

    public final Integer getRemType() {
        return this.remType;
    }

    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final String getRuleID() {
        return this.ruleID;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.rank)) * 31) + this.identifier.hashCode()) * 31) + this.ruleID.hashCode()) * 31) + this.experimentID.hashCode()) * 31;
        String str2 = this.customType;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.displayName.hashCode()) * 31;
        String str3 = this.imageURL;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.deeplink.hashCode()) * 31) + this.combinedRuleIds.hashCode()) * 31) + Boolean.hashCode(this.isFavorite)) * 31) + Boolean.hashCode(this.isLastMessageIncomingPayment)) * 31;
        Integer num = this.remType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.reminderType;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isLastMessageIncomingPayment() {
        return this.isLastMessageIncomingPayment;
    }

    public String toString() {
        return "CachedSuggestion(type=" + this.type + ", rank=" + this.rank + ", identifier=" + this.identifier + ", ruleID=" + this.ruleID + ", experimentID=" + this.experimentID + ", customType=" + this.customType + ", displayName=" + this.displayName + ", imageURL=" + this.imageURL + ", deeplink=" + this.deeplink + ", combinedRuleIds=" + this.combinedRuleIds + ", isFavorite=" + this.isFavorite + ", isLastMessageIncomingPayment=" + this.isLastMessageIncomingPayment + ", remType=" + this.remType + ", reminderType=" + this.reminderType + ")";
    }
}
