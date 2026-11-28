package Bd;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Bd.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u0004¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJD\u0010\r\u001a\u00020\u00002\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R2\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR2\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0002j\b\u0012\u0004\u0012\u00020\u0006`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"LBd/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "whiteListedUsers", "LBd/W7Cnq5;", "rules", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "component1", "()Ljava/util/ArrayList;", "component2", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)LBd/MY3jR;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getWhiteListedUsers", "setWhiteListedUsers", "(Ljava/util/ArrayList;)V", "getRules", "setRules", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HawkEyeEngineRule implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("rules")
    private ArrayList<Rule> rules;

    @SerializedName("whiteListedUsers")
    private ArrayList<String> whiteListedUsers;

    public HawkEyeEngineRule() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HawkEyeEngineRule copy$default(HawkEyeEngineRule hawkEyeEngineRule, ArrayList arrayList, ArrayList arrayList2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = hawkEyeEngineRule.whiteListedUsers;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = hawkEyeEngineRule.rules;
        }
        return hawkEyeEngineRule.copy(arrayList, arrayList2);
    }

    public final ArrayList<String> component1() {
        return this.whiteListedUsers;
    }

    public final ArrayList<Rule> component2() {
        return this.rules;
    }

    public final HawkEyeEngineRule copy(ArrayList<String> whiteListedUsers, ArrayList<Rule> rules) {
        Intrinsics.checkNotNullParameter(whiteListedUsers, "whiteListedUsers");
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new HawkEyeEngineRule(whiteListedUsers, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkEyeEngineRule)) {
            return false;
        }
        HawkEyeEngineRule hawkEyeEngineRule = (HawkEyeEngineRule) other;
        return Intrinsics.areEqual(this.whiteListedUsers, hawkEyeEngineRule.whiteListedUsers) && Intrinsics.areEqual(this.rules, hawkEyeEngineRule.rules);
    }

    public final ArrayList<Rule> getRules() {
        return this.rules;
    }

    public final ArrayList<String> getWhiteListedUsers() {
        return this.whiteListedUsers;
    }

    public int hashCode() {
        return (this.whiteListedUsers.hashCode() * 31) + this.rules.hashCode();
    }

    public final void setRules(ArrayList<Rule> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.rules = arrayList;
    }

    public final void setWhiteListedUsers(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.whiteListedUsers = arrayList;
    }

    public String toString() {
        return "HawkEyeEngineRule(whiteListedUsers=" + this.whiteListedUsers + ", rules=" + this.rules + ")";
    }

    public HawkEyeEngineRule(ArrayList<String> whiteListedUsers, ArrayList<Rule> rules) {
        Intrinsics.checkNotNullParameter(whiteListedUsers, "whiteListedUsers");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.whiteListedUsers = whiteListedUsers;
        this.rules = rules;
    }

    public /* synthetic */ HawkEyeEngineRule(ArrayList arrayList, ArrayList arrayList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : arrayList, (i10 & 2) != 0 ? new ArrayList() : arrayList2);
    }
}
