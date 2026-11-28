package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: E5.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LE5/HicDZW;", "", "", "eszJ2B0a", "Z", "()Z", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "aXYSYCVY", "I", "()I", "rolloutPercentage", "", "", "eLbhX59K", "Ljava/util/List;", "()Ljava/util/List;", "whitelist", "LE5/XbU7b;", "zDWsfFRp", "LE5/XbU7b;", "getMetaBoolean", "()LE5/XbU7b;", "metaBoolean", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleFeatureConfig {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("rp")
    private final int rolloutPercentage;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("w")
    private final List<String> whitelist;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("e")
    private final boolean enabled;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("mtb")
    private final MetaBoolean metaBoolean;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final List getWhitelist() {
        return this.whitelist;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleFeatureConfig)) {
            return false;
        }
        SimpleFeatureConfig simpleFeatureConfig = (SimpleFeatureConfig) obj;
        return this.enabled == simpleFeatureConfig.enabled && this.rolloutPercentage == simpleFeatureConfig.rolloutPercentage && Intrinsics.areEqual(this.whitelist, simpleFeatureConfig.whitelist) && Intrinsics.areEqual(this.metaBoolean, simpleFeatureConfig.metaBoolean);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int hashCode() {
        int iHashCode = (this.whitelist.hashCode() + ((Integer.hashCode(this.rolloutPercentage) + (Boolean.hashCode(this.enabled) * 31)) * 31)) * 31;
        MetaBoolean metaBoolean = this.metaBoolean;
        return iHashCode + (metaBoolean == null ? 0 : metaBoolean.hashCode());
    }

    public final String toString() {
        return "SimpleFeatureConfig(enabled=" + this.enabled + ", rolloutPercentage=" + this.rolloutPercentage + ", whitelist=" + this.whitelist + ", metaBoolean=" + this.metaBoolean + ")";
    }
}
