package w55ucy1o;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final C2309MY3jR aXYSYCVY = new C2309MY3jR(null);
    public static final int eLbhX59K = zDWsfFRp(1);
    public static final int zDWsfFRp = zDWsfFRp(2);
    public final int eszJ2B0a;

    /* JADX INFO: renamed from: w55ucy1o.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2309MY3jR {
        public /* synthetic */ C2309MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return MY3jR.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return MY3jR.zDWsfFRp;
        }

        public C2309MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    public static int dUI84(int i10) {
        return Integer.hashCode(i10);
    }

    public static final /* synthetic */ MY3jR eLbhX59K(int i10) {
        return new MY3jR(i10);
    }

    public static boolean ivfTYNl(int i10, Object obj) {
        return (obj instanceof MY3jR) && i10 == ((MY3jR) obj).rjljd6i();
    }

    public static String oZ7qYn(int i10) {
        if (osx7Pl0E(i10, eLbhX59K)) {
            return "Touch";
        }
        return osx7Pl0E(i10, zDWsfFRp) ? "Keyboard" : "Error";
    }

    public static final boolean osx7Pl0E(int i10, int i11) {
        return i10 == i11;
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return dUI84(this.eszJ2B0a);
    }

    public final /* synthetic */ int rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public static int zDWsfFRp(int i10) {
        return i10;
    }
}
