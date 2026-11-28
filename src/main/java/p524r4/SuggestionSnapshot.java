package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.AliKj1I, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJj\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0015J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u001a\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001bR\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b1\u0010\u001bR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001e¨\u00064"}, d2 = {"Lr4/AliKj1I;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "schemaVersion", "", "userScopeHash", "experimentID", "configFingerprint", "", "contactsPermission", "", "savedAtMillis", "generation", "", "Lr4/LNd998w;", "suggestions", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJLjava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Z", "component6", "()J", "component7", "component8", "()Ljava/util/List;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJLjava/util/List;)Lr4/AliKj1I;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getSchemaVersion", "Ljava/lang/String;", "getUserScopeHash", "getExperimentID", "getConfigFingerprint", "Z", "getContactsPermission", "J", "getSavedAtMillis", "getGeneration", "Ljava/util/List;", "getSuggestions", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestionSnapshot implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("configFingerprint")
    private final String configFingerprint;

    @SerializedName("contactsPermission")
    private final boolean contactsPermission;

    @SerializedName("experimentID")
    private final String experimentID;

    @SerializedName("generation")
    private final long generation;

    @SerializedName("savedAtMillis")
    private final long savedAtMillis;

    @SerializedName("schemaVersion")
    private final int schemaVersion;

    @SerializedName("suggestions")
    private final List<CachedSuggestion> suggestions;

    @SerializedName("userScopeHash")
    private final String userScopeHash;

    public SuggestionSnapshot(int i10, String userScopeHash, String str, String configFingerprint, boolean z10, long j10, long j11, List<CachedSuggestion> list) {
        Intrinsics.checkNotNullParameter(userScopeHash, "userScopeHash");
        Intrinsics.checkNotNullParameter(configFingerprint, "configFingerprint");
        this.schemaVersion = i10;
        this.userScopeHash = userScopeHash;
        this.experimentID = str;
        this.configFingerprint = configFingerprint;
        this.contactsPermission = z10;
        this.savedAtMillis = j10;
        this.generation = j11;
        this.suggestions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestionSnapshot copy$default(SuggestionSnapshot suggestionSnapshot, int i10, String str, String str2, String str3, boolean z10, long j10, long j11, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = suggestionSnapshot.schemaVersion;
        }
        if ((i11 & 2) != 0) {
            str = suggestionSnapshot.userScopeHash;
        }
        if ((i11 & 4) != 0) {
            str2 = suggestionSnapshot.experimentID;
        }
        if ((i11 & 8) != 0) {
            str3 = suggestionSnapshot.configFingerprint;
        }
        if ((i11 & 16) != 0) {
            z10 = suggestionSnapshot.contactsPermission;
        }
        if ((i11 & 32) != 0) {
            j10 = suggestionSnapshot.savedAtMillis;
        }
        if ((i11 & 64) != 0) {
            j11 = suggestionSnapshot.generation;
        }
        if ((i11 & 128) != 0) {
            list = suggestionSnapshot.suggestions;
        }
        List list2 = list;
        long j12 = j11;
        long j13 = j10;
        boolean z11 = z10;
        String str4 = str2;
        return suggestionSnapshot.copy(i10, str, str4, str3, z11, j13, j12, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserScopeHash() {
        return this.userScopeHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperimentID() {
        return this.experimentID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfigFingerprint() {
        return this.configFingerprint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getContactsPermission() {
        return this.contactsPermission;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getSavedAtMillis() {
        return this.savedAtMillis;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    public final List<CachedSuggestion> component8() {
        return this.suggestions;
    }

    public final SuggestionSnapshot copy(int schemaVersion, String userScopeHash, String experimentID, String configFingerprint, boolean contactsPermission, long savedAtMillis, long generation, List<CachedSuggestion> suggestions) {
        Intrinsics.checkNotNullParameter(userScopeHash, "userScopeHash");
        Intrinsics.checkNotNullParameter(configFingerprint, "configFingerprint");
        return new SuggestionSnapshot(schemaVersion, userScopeHash, experimentID, configFingerprint, contactsPermission, savedAtMillis, generation, suggestions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionSnapshot)) {
            return false;
        }
        SuggestionSnapshot suggestionSnapshot = (SuggestionSnapshot) other;
        return this.schemaVersion == suggestionSnapshot.schemaVersion && Intrinsics.areEqual(this.userScopeHash, suggestionSnapshot.userScopeHash) && Intrinsics.areEqual(this.experimentID, suggestionSnapshot.experimentID) && Intrinsics.areEqual(this.configFingerprint, suggestionSnapshot.configFingerprint) && this.contactsPermission == suggestionSnapshot.contactsPermission && this.savedAtMillis == suggestionSnapshot.savedAtMillis && this.generation == suggestionSnapshot.generation && Intrinsics.areEqual(this.suggestions, suggestionSnapshot.suggestions);
    }

    public final String getConfigFingerprint() {
        return this.configFingerprint;
    }

    public final boolean getContactsPermission() {
        return this.contactsPermission;
    }

    public final String getExperimentID() {
        return this.experimentID;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final long getSavedAtMillis() {
        return this.savedAtMillis;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public final List<CachedSuggestion> getSuggestions() {
        return this.suggestions;
    }

    public final String getUserScopeHash() {
        return this.userScopeHash;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.schemaVersion) * 31) + this.userScopeHash.hashCode()) * 31;
        String str = this.experimentID;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.configFingerprint.hashCode()) * 31) + Boolean.hashCode(this.contactsPermission)) * 31) + Long.hashCode(this.savedAtMillis)) * 31) + Long.hashCode(this.generation)) * 31;
        List<CachedSuggestion> list = this.suggestions;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SuggestionSnapshot(schemaVersion=" + this.schemaVersion + ", userScopeHash=" + this.userScopeHash + ", experimentID=" + this.experimentID + ", configFingerprint=" + this.configFingerprint + ", contactsPermission=" + this.contactsPermission + ", savedAtMillis=" + this.savedAtMillis + ", generation=" + this.generation + ", suggestions=" + this.suggestions + ")";
    }
}
