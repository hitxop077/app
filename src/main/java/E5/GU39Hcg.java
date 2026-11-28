package E5;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR&\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR&\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR&\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R&\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR&\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0005\u0010\bR&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001e\u0010\bR&\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\r\u0010\b¨\u0006\""}, d2 = {"LE5/GU39Hcg;", "", "LE5/AAnYcst;", "", "", "eszJ2B0a", "LE5/AAnYcst;", "rjljd6i", "()LE5/AAnYcst;", "knownRootPackages", "aXYSYCVY", "dUI84", "knownDangerousApps", "eLbhX59K", "oZ7qYn", "knownRootCloakingPackages", "zDWsfFRp", "q1ORKN", "suPaths", "LE5/HicDZW;", "ivfTYNl", "LE5/HicDZW;", "()LE5/HicDZW;", "dangerousProps", "osx7Pl0E", "qLLw0g", "pathsThatShouldNotBeWritable", "detectTestKeys", "checkWhichSuExists", "checkForRootNative", "zPJpxWz", "checkForMagiskBinary", "magiskHide", "checkHideMyAppList", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GU39Hcg {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("kda")
    private final FeatureConfig<List<String>> knownDangerousApps;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("dtk")
    private final FeatureConfig<List<String>> detectTestKeys;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("krcp")
    private final FeatureConfig<List<String>> knownRootCloakingPackages;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("krp")
    private final FeatureConfig<List<String>> knownRootPackages;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("dp")
    private final SimpleFeatureConfig dangerousProps;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("cwse")
    private final SimpleFeatureConfig checkWhichSuExists;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName("ptsnbw")
    private final FeatureConfig<List<String>> pathsThatShouldNotBeWritable;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    @SerializedName("chmal")
    private final FeatureConfig<List<String>> checkHideMyAppList;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    @SerializedName("mgxh")
    private final FeatureConfig<List<String>> magiskHide;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("cfrn")
    private final FeatureConfig<List<String>> checkForRootNative;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("sp")
    private final FeatureConfig<List<String>> suPaths;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("cfmb")
    private final FeatureConfig<List<String>> checkForMagiskBinary;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final FeatureConfig getCheckForRootNative() {
        return this.checkForRootNative;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final FeatureConfig getKnownDangerousApps() {
        return this.knownDangerousApps;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final FeatureConfig getCheckHideMyAppList() {
        return this.checkHideMyAppList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.knownRootPackages, gU39Hcg.knownRootPackages) && Intrinsics.areEqual(this.knownDangerousApps, gU39Hcg.knownDangerousApps) && Intrinsics.areEqual(this.knownRootCloakingPackages, gU39Hcg.knownRootCloakingPackages) && Intrinsics.areEqual(this.suPaths, gU39Hcg.suPaths) && Intrinsics.areEqual(this.dangerousProps, gU39Hcg.dangerousProps) && Intrinsics.areEqual(this.pathsThatShouldNotBeWritable, gU39Hcg.pathsThatShouldNotBeWritable) && Intrinsics.areEqual(this.detectTestKeys, gU39Hcg.detectTestKeys) && Intrinsics.areEqual(this.checkWhichSuExists, gU39Hcg.checkWhichSuExists) && Intrinsics.areEqual(this.checkForRootNative, gU39Hcg.checkForRootNative) && Intrinsics.areEqual(this.checkForMagiskBinary, gU39Hcg.checkForMagiskBinary) && Intrinsics.areEqual(this.magiskHide, gU39Hcg.magiskHide) && Intrinsics.areEqual(this.checkHideMyAppList, gU39Hcg.checkHideMyAppList);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final FeatureConfig getCheckForMagiskBinary() {
        return this.checkForMagiskBinary;
    }

    public final int hashCode() {
        return this.checkHideMyAppList.hashCode() + ((this.magiskHide.hashCode() + ((this.checkForMagiskBinary.hashCode() + ((this.checkForRootNative.hashCode() + ((this.checkWhichSuExists.hashCode() + ((this.detectTestKeys.hashCode() + ((this.pathsThatShouldNotBeWritable.hashCode() + ((this.dangerousProps.hashCode() + ((this.suPaths.hashCode() + ((this.knownRootCloakingPackages.hashCode() + ((this.knownDangerousApps.hashCode() + (this.knownRootPackages.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final SimpleFeatureConfig getDangerousProps() {
        return this.dangerousProps;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final FeatureConfig getKnownRootCloakingPackages() {
        return this.knownRootCloakingPackages;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final FeatureConfig getDetectTestKeys() {
        return this.detectTestKeys;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final FeatureConfig getSuPaths() {
        return this.suPaths;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final FeatureConfig getPathsThatShouldNotBeWritable() {
        return this.pathsThatShouldNotBeWritable;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final FeatureConfig getKnownRootPackages() {
        return this.knownRootPackages;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final SimpleFeatureConfig getCheckWhichSuExists() {
        return this.checkWhichSuExists;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final FeatureConfig getMagiskHide() {
        return this.magiskHide;
    }

    public final String toString() {
        return "RootChecks(knownRootPackages=" + this.knownRootPackages + ", knownDangerousApps=" + this.knownDangerousApps + ", knownRootCloakingPackages=" + this.knownRootCloakingPackages + ", suPaths=" + this.suPaths + ", dangerousProps=" + this.dangerousProps + ", pathsThatShouldNotBeWritable=" + this.pathsThatShouldNotBeWritable + ", detectTestKeys=" + this.detectTestKeys + ", checkWhichSuExists=" + this.checkWhichSuExists + ", checkForRootNative=" + this.checkForRootNative + ", checkForMagiskBinary=" + this.checkForMagiskBinary + qYkcJkCHDCbfS.WqE + this.magiskHide + ", checkHideMyAppList=" + this.checkHideMyAppList + ")";
    }
}
