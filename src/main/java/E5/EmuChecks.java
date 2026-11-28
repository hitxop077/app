package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"LE5/MY3jR;", "", "LE5/AAnYcst;", "", "", "eszJ2B0a", "LE5/AAnYcst;", "eLbhX59K", "()LE5/AAnYcst;", "emuPaths", "aXYSYCVY", "emuKeyWords", "emuKnownNumbers", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EmuChecks {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("ekw")
    private final FeatureConfig<List<String>> emuKeyWords;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("ekn")
    private final FeatureConfig<List<String>> emuKnownNumbers;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("ep")
    private final FeatureConfig<List<String>> emuPaths;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final FeatureConfig getEmuKnownNumbers() {
        return this.emuKnownNumbers;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final FeatureConfig getEmuPaths() {
        return this.emuPaths;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmuChecks)) {
            return false;
        }
        EmuChecks emuChecks = (EmuChecks) obj;
        return Intrinsics.areEqual(this.emuPaths, emuChecks.emuPaths) && Intrinsics.areEqual(this.emuKeyWords, emuChecks.emuKeyWords) && Intrinsics.areEqual(this.emuKnownNumbers, emuChecks.emuKnownNumbers);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final FeatureConfig getEmuKeyWords() {
        return this.emuKeyWords;
    }

    public final int hashCode() {
        return this.emuKnownNumbers.hashCode() + ((this.emuKeyWords.hashCode() + (this.emuPaths.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EmuChecks(emuPaths=" + this.emuPaths + ", emuKeyWords=" + this.emuKeyWords + ", emuKnownNumbers=" + this.emuKnownNumbers + ")";
    }
}
