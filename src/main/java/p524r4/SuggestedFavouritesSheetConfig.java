package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f¨\u0006#"}, d2 = {"Lr4/XR9Xco;", "", "", "enable", "", "initialLaunchDelay", "", "perSessionLimit", "showAfterDays", "showUntilDays", "minSuggestionsCount", "maxSuggestionsCount", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "aXYSYCVY", "Ljava/lang/Long;", "()Ljava/lang/Long;", "eLbhX59K", "Ljava/lang/Integer;", "ivfTYNl", "()Ljava/lang/Integer;", "zDWsfFRp", "osx7Pl0E", "dUI84", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestedFavouritesSheetConfig {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("initialLaunchDelay")
    private final Long initialLaunchDelay;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("maxSuggestionsCount")
    private final Integer maxSuggestionsCount;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("perSessionLimit")
    private final Integer perSessionLimit;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("enable")
    private final Boolean enable;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("showUntilDays")
    private final Integer showUntilDays;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("minSuggestionsCount")
    private final Integer minSuggestionsCount;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("showAfterDays")
    private final Integer showAfterDays;

    public SuggestedFavouritesSheetConfig() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Long getInitialLaunchDelay() {
        return this.initialLaunchDelay;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Integer getShowUntilDays() {
        return this.showUntilDays;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Integer getMaxSuggestionsCount() {
        return this.maxSuggestionsCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedFavouritesSheetConfig)) {
            return false;
        }
        SuggestedFavouritesSheetConfig suggestedFavouritesSheetConfig = (SuggestedFavouritesSheetConfig) other;
        return Intrinsics.areEqual(this.enable, suggestedFavouritesSheetConfig.enable) && Intrinsics.areEqual(this.initialLaunchDelay, suggestedFavouritesSheetConfig.initialLaunchDelay) && Intrinsics.areEqual(this.perSessionLimit, suggestedFavouritesSheetConfig.perSessionLimit) && Intrinsics.areEqual(this.showAfterDays, suggestedFavouritesSheetConfig.showAfterDays) && Intrinsics.areEqual(this.showUntilDays, suggestedFavouritesSheetConfig.showUntilDays) && Intrinsics.areEqual(this.minSuggestionsCount, suggestedFavouritesSheetConfig.minSuggestionsCount) && Intrinsics.areEqual(this.maxSuggestionsCount, suggestedFavouritesSheetConfig.maxSuggestionsCount);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.initialLaunchDelay;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num = this.perSessionLimit;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.showAfterDays;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.showUntilDays;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.minSuggestionsCount;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.maxSuggestionsCount;
        return iHashCode6 + (num5 != null ? num5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Integer getPerSessionLimit() {
        return this.perSessionLimit;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Integer getShowAfterDays() {
        return this.showAfterDays;
    }

    public String toString() {
        return "SuggestedFavouritesSheetConfig(enable=" + this.enable + ", initialLaunchDelay=" + this.initialLaunchDelay + ", perSessionLimit=" + this.perSessionLimit + ", showAfterDays=" + this.showAfterDays + ", showUntilDays=" + this.showUntilDays + ", minSuggestionsCount=" + this.minSuggestionsCount + ", maxSuggestionsCount=" + this.maxSuggestionsCount + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Integer getMinSuggestionsCount() {
        return this.minSuggestionsCount;
    }

    public SuggestedFavouritesSheetConfig(Boolean bool, Long l10, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.enable = bool;
        this.initialLaunchDelay = l10;
        this.perSessionLimit = num;
        this.showAfterDays = num2;
        this.showUntilDays = num3;
        this.minSuggestionsCount = num4;
        this.maxSuggestionsCount = num5;
    }

    public /* synthetic */ SuggestedFavouritesSheetConfig(Boolean bool, Long l10, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : num3, (i10 & 32) != 0 ? null : num4, (i10 & 64) != 0 ? null : num5);
    }
}
