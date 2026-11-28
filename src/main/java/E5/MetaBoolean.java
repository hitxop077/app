package E5;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"LE5/XbU7b;", "", "", "eszJ2B0a", "Ljava/lang/Boolean;", "eLbhX59K", "()Ljava/lang/Boolean;", "value", "aXYSYCVY", "disableAccessibilityManager", "disableFoundSweep", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MetaBoolean {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("v")
    private final Boolean value = null;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("dam")
    private final Boolean disableAccessibilityManager = null;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("dfs")
    private final Boolean disableFoundSweep = null;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Boolean getDisableFoundSweep() {
        return this.disableFoundSweep;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final Boolean getValue() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaBoolean)) {
            return false;
        }
        MetaBoolean metaBoolean = (MetaBoolean) obj;
        return Intrinsics.areEqual(this.value, metaBoolean.value) && Intrinsics.areEqual(this.disableAccessibilityManager, metaBoolean.disableAccessibilityManager) && Intrinsics.areEqual(this.disableFoundSweep, metaBoolean.disableFoundSweep);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Boolean getDisableAccessibilityManager() {
        return this.disableAccessibilityManager;
    }

    public final int hashCode() {
        Boolean bool = this.value;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.disableAccessibilityManager;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.disableFoundSweep;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "MetaBoolean(value=" + this.value + ", disableAccessibilityManager=" + this.disableAccessibilityManager + ", disableFoundSweep=" + this.disableFoundSweep + ")";
    }
}
