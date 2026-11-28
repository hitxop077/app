package p254i8;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: i8.ECK8f, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR2\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0002j\b\u0012\u0004\u0012\u00020\f`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Li8/ECK8f;", "Ljava/io/Serializable;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "setWhiteListedUsers", "(Ljava/util/ArrayList;)V", "whiteListedUsers", "Li8/JmXmcSi;", "setRules", "rules", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PBHawkEyeEngineRule implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("whiteListedUsers")
    private ArrayList<String> whiteListedUsers;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("rules")
    private ArrayList<PBHawkEyeRule> rules;

    public PBHawkEyeEngineRule() {
        ArrayList<String> whiteListedUsers = new ArrayList<>();
        ArrayList<PBHawkEyeRule> rules = new ArrayList<>();
        Intrinsics.checkNotNullParameter(whiteListedUsers, "whiteListedUsers");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.whiteListedUsers = whiteListedUsers;
        this.rules = rules;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ArrayList getRules() {
        return this.rules;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getWhiteListedUsers() {
        return this.whiteListedUsers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PBHawkEyeEngineRule)) {
            return false;
        }
        PBHawkEyeEngineRule pBHawkEyeEngineRule = (PBHawkEyeEngineRule) obj;
        return Intrinsics.areEqual(this.whiteListedUsers, pBHawkEyeEngineRule.whiteListedUsers) && Intrinsics.areEqual(this.rules, pBHawkEyeEngineRule.rules);
    }

    public final int hashCode() {
        return this.rules.hashCode() + (this.whiteListedUsers.hashCode() * 31);
    }

    public final String toString() {
        return "PBHawkEyeEngineRule(whiteListedUsers=" + this.whiteListedUsers + ", rules=" + this.rules + ")";
    }
}
