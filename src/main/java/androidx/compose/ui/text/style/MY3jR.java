package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final float eszJ2B0a;
    public static final C0547MY3jR aXYSYCVY = new C0547MY3jR(null);
    public static final float eLbhX59K = ivfTYNl(0.5f);
    public static final float zDWsfFRp = ivfTYNl(-0.5f);
    public static final float ivfTYNl = ivfTYNl(0.0f);

    /* JADX INFO: renamed from: androidx.compose.ui.text.style.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0547MY3jR {
        public /* synthetic */ C0547MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float aXYSYCVY() {
            return MY3jR.zDWsfFRp;
        }

        public final float eLbhX59K() {
            return MY3jR.eLbhX59K;
        }

        public final float eszJ2B0a() {
            return MY3jR.ivfTYNl;
        }

        public C0547MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(float f10) {
        this.eszJ2B0a = f10;
    }

    public static final boolean dUI84(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int oZ7qYn(float f10) {
        return Float.hashCode(f10);
    }

    public static boolean osx7Pl0E(float f10, Object obj) {
        return (obj instanceof MY3jR) && Float.compare(f10, ((MY3jR) obj).zPJpxWz()) == 0;
    }

    public static String rjljd6i(float f10) {
        return "BaselineShift(multiplier=" + f10 + ')';
    }

    public static final /* synthetic */ MY3jR zDWsfFRp(float f10) {
        return new MY3jR(f10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public String toString() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ float zPJpxWz() {
        return this.eszJ2B0a;
    }

    public static float ivfTYNl(float f10) {
        return f10;
    }
}
