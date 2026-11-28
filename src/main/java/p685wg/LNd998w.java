package p685wg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final LNd998w dUI84 = new LNd998w(false, false, null, null, null, 28, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(boolean z10, boolean z11, String rule, String type, String vulnAction) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(vulnAction, "vulnAction");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = rule;
        this.zDWsfFRp = type;
        this.ivfTYNl = vulnAction;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl);
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a && this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "NativeLoginThreatDetectionSnapshot(supported=" + this.eszJ2B0a + ", threatDetected=" + this.aXYSYCVY + ", rule=" + this.eLbhX59K + ", type=" + this.zDWsfFRp + ", vulnAction=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ LNd998w(boolean z10, boolean z11, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? "" : str3);
    }
}
