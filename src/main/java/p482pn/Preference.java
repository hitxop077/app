package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pn.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lpn/Bv3FS;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "prefCat", "prefKeys", "prefSubCat", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpn/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrefCat", "getPrefKeys", "getPrefSubCat", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Preference extends IJRPaytmDataModel {

    @SerializedName("prefCat")
    private final String prefCat;

    @SerializedName("prefKeys")
    private final String prefKeys;

    @SerializedName("prefSubCat")
    private final String prefSubCat;

    public Preference(String prefCat, String prefKeys, String prefSubCat) {
        Intrinsics.checkNotNullParameter(prefCat, "prefCat");
        Intrinsics.checkNotNullParameter(prefKeys, "prefKeys");
        Intrinsics.checkNotNullParameter(prefSubCat, "prefSubCat");
        this.prefCat = prefCat;
        this.prefKeys = prefKeys;
        this.prefSubCat = prefSubCat;
    }

    public static /* synthetic */ Preference copy$default(Preference preference, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = preference.prefCat;
        }
        if ((i10 & 2) != 0) {
            str2 = preference.prefKeys;
        }
        if ((i10 & 4) != 0) {
            str3 = preference.prefSubCat;
        }
        return preference.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrefCat() {
        return this.prefCat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrefKeys() {
        return this.prefKeys;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrefSubCat() {
        return this.prefSubCat;
    }

    public final Preference copy(String prefCat, String prefKeys, String prefSubCat) {
        Intrinsics.checkNotNullParameter(prefCat, "prefCat");
        Intrinsics.checkNotNullParameter(prefKeys, "prefKeys");
        Intrinsics.checkNotNullParameter(prefSubCat, "prefSubCat");
        return new Preference(prefCat, prefKeys, prefSubCat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Preference)) {
            return false;
        }
        Preference preference = (Preference) other;
        return Intrinsics.areEqual(this.prefCat, preference.prefCat) && Intrinsics.areEqual(this.prefKeys, preference.prefKeys) && Intrinsics.areEqual(this.prefSubCat, preference.prefSubCat);
    }

    public final String getPrefCat() {
        return this.prefCat;
    }

    public final String getPrefKeys() {
        return this.prefKeys;
    }

    public final String getPrefSubCat() {
        return this.prefSubCat;
    }

    public int hashCode() {
        return (((this.prefCat.hashCode() * 31) + this.prefKeys.hashCode()) * 31) + this.prefSubCat.hashCode();
    }

    public String toString() {
        return "Preference(prefCat=" + this.prefCat + ", prefKeys=" + this.prefKeys + ", prefSubCat=" + this.prefSubCat + ")";
    }
}
