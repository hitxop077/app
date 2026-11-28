package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface HicDZW {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final androidx.compose.animation.core.HicDZW aXYSYCVY = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        public static final HicDZW eLbhX59K = new C0333MY3jR();

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0333MY3jR implements HicDZW {
        }

        public final HicDZW aXYSYCVY() {
            return eLbhX59K;
        }

        public final androidx.compose.animation.core.HicDZW eLbhX59K() {
            return aXYSYCVY;
        }

        public final float eszJ2B0a(float f10, float f11, float f12) {
            float f13 = f11 + f10;
            if (f10 >= 0.0f && f13 <= f12) {
                return 0.0f;
            }
            if (f10 < 0.0f && f13 > f12) {
                return 0.0f;
            }
            float f14 = f13 - f12;
            return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
        }
    }

    default float aXYSYCVY(float f10, float f11, float f12) {
        return eszJ2B0a.eszJ2B0a(f10, f11, f12);
    }

    default androidx.compose.animation.core.HicDZW eszJ2B0a() {
        return eszJ2B0a.eLbhX59K();
    }
}
