package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0004\u0010\u000e¨\u0006\u0010"}, d2 = {"LE5/JQAVH;", "T", "", "", "eszJ2B0a", "I", "eLbhX59K", "()I", "version", "aXYSYCVY", "rolloutPercentage", "", "", "Ljava/util/List;", "()Ljava/util/List;", "config", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VersionConfig<T> {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("rp")
    private final int rolloutPercentage;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("c")
    private final List<String> config;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("v")
    private final int version;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VersionConfig)) {
            return false;
        }
        VersionConfig versionConfig = (VersionConfig) obj;
        return this.version == versionConfig.version && this.rolloutPercentage == versionConfig.rolloutPercentage && Intrinsics.areEqual(this.config, versionConfig.config);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final List getConfig() {
        return this.config;
    }

    public final int hashCode() {
        return this.config.hashCode() + ((Integer.hashCode(this.rolloutPercentage) + (Integer.hashCode(this.version) * 31)) * 31);
    }

    public final String toString() {
        return "VersionConfig(version=" + this.version + ", rolloutPercentage=" + this.rolloutPercentage + ", config=" + this.config + ")";
    }
}
