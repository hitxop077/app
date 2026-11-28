package E5;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0011"}, d2 = {"LE5/RFQ3AA8;", "", "LE5/GU39Hcg;", "eszJ2B0a", "LE5/GU39Hcg;", "eLbhX59K", "()LE5/GU39Hcg;", "rootBeer", "LE5/MY3jR;", "aXYSYCVY", "LE5/MY3jR;", "()LE5/MY3jR;", "emuChecks", "LE5/W7Cnq5;", "LE5/W7Cnq5;", "()LE5/W7Cnq5;", "otherChecks", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IntegrityChecks {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("ec")
    private final EmuChecks emuChecks;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("oc")
    private final OtherChecks otherChecks;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("rc")
    private final GU39Hcg rootBeer;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final OtherChecks getOtherChecks() {
        return this.otherChecks;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final GU39Hcg getRootBeer() {
        return this.rootBeer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntegrityChecks)) {
            return false;
        }
        IntegrityChecks integrityChecks = (IntegrityChecks) obj;
        return Intrinsics.areEqual(this.rootBeer, integrityChecks.rootBeer) && Intrinsics.areEqual(this.emuChecks, integrityChecks.emuChecks) && Intrinsics.areEqual(this.otherChecks, integrityChecks.otherChecks);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final EmuChecks getEmuChecks() {
        return this.emuChecks;
    }

    public final int hashCode() {
        return this.otherChecks.hashCode() + ((this.emuChecks.hashCode() + (this.rootBeer.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IntegrityChecks(rootBeer=" + this.rootBeer + ", emuChecks=" + this.emuChecks + ", otherChecks=" + this.otherChecks + ")";
    }
}
