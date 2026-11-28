package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: E5.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\n\u0010\u0012R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u0014\u0010\u001bR\u001c\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\u0018\u0010 R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0004\u0010\u001b¨\u0006#"}, d2 = {"LE5/AAnYcst;", "T", "", "", "eszJ2B0a", "Z", "eLbhX59K", "()Z", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "aXYSYCVY", "I", "dUI84", "()I", "rolloutPercentage", "LE5/JQAVH;", "LE5/JQAVH;", "osx7Pl0E", "()LE5/JQAVH;", "newVersion", "zDWsfFRp", "currentVersion", "", "", "ivfTYNl", "Ljava/util/List;", "oZ7qYn", "()Ljava/util/List;", "whitelist", "installerWhitelist", "LE5/XbU7b;", "LE5/XbU7b;", "()LE5/XbU7b;", "metaBoolean", "blacklist", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureConfig<T> {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("rp")
    private final int rolloutPercentage;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("mtb")
    private final MetaBoolean metaBoolean;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("nv")
    private final VersionConfig<T> newVersion;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("e")
    private final boolean enabled;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("w")
    private final List<String> whitelist;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("bl")
    private final List<String> blacklist;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("iw")
    private final List<String> installerWhitelist;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("cv")
    private final VersionConfig<T> currentVersion;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final VersionConfig getCurrentVersion() {
        return this.currentVersion;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final int getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureConfig)) {
            return false;
        }
        FeatureConfig featureConfig = (FeatureConfig) obj;
        return this.enabled == featureConfig.enabled && this.rolloutPercentage == featureConfig.rolloutPercentage && Intrinsics.areEqual(this.newVersion, featureConfig.newVersion) && Intrinsics.areEqual(this.currentVersion, featureConfig.currentVersion) && Intrinsics.areEqual(this.whitelist, featureConfig.whitelist) && Intrinsics.areEqual(this.installerWhitelist, featureConfig.installerWhitelist) && Intrinsics.areEqual(this.metaBoolean, featureConfig.metaBoolean) && Intrinsics.areEqual(this.blacklist, featureConfig.blacklist);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final List getBlacklist() {
        return this.blacklist;
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.rolloutPercentage) + (Boolean.hashCode(this.enabled) * 31)) * 31;
        VersionConfig<T> versionConfig = this.newVersion;
        int iHashCode2 = (this.whitelist.hashCode() + ((this.currentVersion.hashCode() + ((iHashCode + (versionConfig == null ? 0 : versionConfig.hashCode())) * 31)) * 31)) * 31;
        List<String> list = this.installerWhitelist;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MetaBoolean metaBoolean = this.metaBoolean;
        int iHashCode4 = (iHashCode3 + (metaBoolean == null ? 0 : metaBoolean.hashCode())) * 31;
        List<String> list2 = this.blacklist;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final MetaBoolean getMetaBoolean() {
        return this.metaBoolean;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final List getWhitelist() {
        return this.whitelist;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final VersionConfig getNewVersion() {
        return this.newVersion;
    }

    public final String toString() {
        return "FeatureConfig(enabled=" + this.enabled + ", rolloutPercentage=" + this.rolloutPercentage + ", newVersion=" + this.newVersion + ", currentVersion=" + this.currentVersion + ", whitelist=" + this.whitelist + ", installerWhitelist=" + this.installerWhitelist + ", metaBoolean=" + this.metaBoolean + ", blacklist=" + this.blacklist + ")";
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final List getInstallerWhitelist() {
        return this.installerWhitelist;
    }
}
