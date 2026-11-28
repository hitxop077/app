package oil3gky;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static boolean aXYSYCVY(Uri uri) {
        return eLbhX59K(uri) && !osx7Pl0E(uri);
    }

    public static boolean eLbhX59K(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean eszJ2B0a(Uri uri) {
        return eLbhX59K(uri) && uri.getPathSegments().contains("picker");
    }

    public static boolean ivfTYNl(int i10, int i11) {
        return i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384;
    }

    public static boolean osx7Pl0E(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    public static boolean zDWsfFRp(Uri uri) {
        return eLbhX59K(uri) && osx7Pl0E(uri);
    }
}
