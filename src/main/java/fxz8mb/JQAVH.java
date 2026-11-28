package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = aXYSYCVY(0);
    public static final long zDWsfFRp = aXYSYCVY(9205357640488583168L);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JQAVH(long j10) {
        this.eszJ2B0a = j10;
    }

    public static String dUI84(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) GU39Hcg.yxejkub(zDWsfFRp(j10))) + ", " + ((Object) GU39Hcg.yxejkub(ivfTYNl(j10))) + ')';
    }

    public static boolean eLbhX59K(long j10, Object obj) {
        return (obj instanceof JQAVH) && j10 == ((JQAVH) obj).oZ7qYn();
    }

    public static final /* synthetic */ JQAVH eszJ2B0a(long j10) {
        return new JQAVH(j10);
    }

    public static final float ivfTYNl(long j10) {
        return GU39Hcg.qLLw0g(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static int osx7Pl0E(long j10) {
        return Long.hashCode(j10);
    }

    public static final float zDWsfFRp(long j10) {
        return GU39Hcg.qLLw0g(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return osx7Pl0E(this.eszJ2B0a);
    }

    public final /* synthetic */ long oZ7qYn() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return dUI84(this.eszJ2B0a);
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
