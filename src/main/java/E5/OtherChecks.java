package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R(\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR(\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0003\u0010\r¨\u0006\u0010"}, d2 = {"LE5/W7Cnq5;", "", "LE5/HicDZW;", "eszJ2B0a", "LE5/HicDZW;", "aXYSYCVY", "()LE5/HicDZW;", "debuggableCheck", "LE5/AAnYcst;", "", "", "LE5/AAnYcst;", "eLbhX59K", "()LE5/AAnYcst;", "smsAppFound", "accessibilityAppFound", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OtherChecks {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("saf")
    private final FeatureConfig<List<String>> smsAppFound;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("aaf")
    private final FeatureConfig<List<String>> accessibilityAppFound;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("db")
    private final SimpleFeatureConfig debuggableCheck;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final SimpleFeatureConfig getDebuggableCheck() {
        return this.debuggableCheck;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final FeatureConfig getSmsAppFound() {
        return this.smsAppFound;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OtherChecks)) {
            return false;
        }
        OtherChecks otherChecks = (OtherChecks) obj;
        return Intrinsics.areEqual(this.debuggableCheck, otherChecks.debuggableCheck) && Intrinsics.areEqual(this.smsAppFound, otherChecks.smsAppFound) && Intrinsics.areEqual(this.accessibilityAppFound, otherChecks.accessibilityAppFound);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final FeatureConfig getAccessibilityAppFound() {
        return this.accessibilityAppFound;
    }

    public final int hashCode() {
        int iHashCode = this.debuggableCheck.hashCode() * 31;
        FeatureConfig<List<String>> featureConfig = this.smsAppFound;
        int iHashCode2 = (iHashCode + (featureConfig == null ? 0 : featureConfig.hashCode())) * 31;
        FeatureConfig<List<String>> featureConfig2 = this.accessibilityAppFound;
        return iHashCode2 + (featureConfig2 != null ? featureConfig2.hashCode() : 0);
    }

    public final String toString() {
        return "OtherChecks(debuggableCheck=" + this.debuggableCheck + ", smsAppFound=" + this.smsAppFound + ", accessibilityAppFound=" + this.accessibilityAppFound + ")";
    }
}
