package yadzbrf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final C2359MY3jR aXYSYCVY = new C2359MY3jR(null);
    public static final String eLbhX59K = zDWsfFRp("Enter");
    public static final String zDWsfFRp = zDWsfFRp("Exit");
    public final String eszJ2B0a;

    /* JADX INFO: renamed from: yadzbrf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2359MY3jR {
        public /* synthetic */ C2359MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return MY3jR.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return MY3jR.eLbhX59K;
        }

        public C2359MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(String str) {
        this.eszJ2B0a = str;
    }

    public static int dUI84(String str) {
        return str.hashCode();
    }

    public static final /* synthetic */ MY3jR eLbhX59K(String str) {
        return new MY3jR(str);
    }

    public static boolean ivfTYNl(String str, Object obj) {
        return (obj instanceof MY3jR) && Intrinsics.areEqual(str, ((MY3jR) obj).rjljd6i());
    }

    public static final boolean osx7Pl0E(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return dUI84(this.eszJ2B0a);
    }

    public final /* synthetic */ String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public static String oZ7qYn(String str) {
        return str;
    }

    public static String zDWsfFRp(String str) {
        return str;
    }
}
