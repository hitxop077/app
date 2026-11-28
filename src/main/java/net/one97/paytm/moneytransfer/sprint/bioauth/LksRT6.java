package net.one97.paytm.moneytransfer.sprint.bioauth;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LksRT6 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public LksRT6(String layoutUrl, String dataUrl, String layoutType, String dataType) {
        Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
        Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        this.eszJ2B0a = layoutUrl;
        this.aXYSYCVY = dataUrl;
        this.eLbhX59K = layoutType;
        this.zDWsfFRp = dataType;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lksRT6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lksRT6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lksRT6.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lksRT6.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "BioActivationSprintFlowAssetConfig(layoutUrl=" + this.eszJ2B0a + ", dataUrl=" + this.aXYSYCVY + ", layoutType=" + this.eLbhX59K + ", dataType=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
