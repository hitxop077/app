package coil3.decode;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface U080F {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;
    public static final U080F aXYSYCVY = new U080F() { // from class: coil3.decode.Bv3FS
        @Override // coil3.decode.U080F
        public final boolean eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5) {
            return U080F.aXYSYCVY(str, w7Cnq5);
        }
    };
    public static final U080F eLbhX59K = new U080F() { // from class: coil3.decode.VVpVRy
        @Override // coil3.decode.U080F
        public final boolean eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5) {
            return U080F.dUI84(str, w7Cnq5);
        }
    };
    public static final U080F zDWsfFRp = new U080F() { // from class: coil3.decode.SFMiYa
        @Override // coil3.decode.U080F
        public final boolean eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5) {
            return U080F.eLbhX59K(str, w7Cnq5);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
    }

    static boolean aXYSYCVY(String str, p090cr.W7Cnq5 w7Cnq5) {
        return false;
    }

    static boolean dUI84(String str, p090cr.W7Cnq5 w7Cnq5) {
        if (str != null) {
            return Intrinsics.areEqual(str, "image/jpeg") || Intrinsics.areEqual(str, "image/webp") || Intrinsics.areEqual(str, "image/heic") || Intrinsics.areEqual(str, "image/heif");
        }
        return false;
    }

    static boolean eLbhX59K(String str, p090cr.W7Cnq5 w7Cnq5) {
        return true;
    }

    boolean eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5);
}
