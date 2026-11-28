package Fq;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public HicDZW(String category, String severity, String label, String detail) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.eszJ2B0a = category;
        this.aXYSYCVY = severity;
        this.eLbhX59K = label;
        this.zDWsfFRp = detail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + YEvqLi.ihueSqAL(this.eLbhX59K, YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "MapsNativeFinding(category=" + this.eszJ2B0a + ", severity=" + this.aXYSYCVY + ", label=" + this.eLbhX59K + ", detail=" + this.zDWsfFRp + ")";
    }
}
