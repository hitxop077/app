package androidx.mediarouter.media;

import android.media.MediaRouter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static void eszJ2B0a(Object obj, CharSequence charSequence) {
            ((MediaRouter.UserRouteInfo) obj).setDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static boolean aXYSYCVY(Object obj) {
            return ((MediaRouter.RouteInfo) obj).isConnecting();
        }

        public static CharSequence eszJ2B0a(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getDescription();
        }
    }

    public static Object aXYSYCVY(Object obj) {
        return ((MediaRouter) obj).getDefaultRoute();
    }

    public static void eszJ2B0a(Object obj, int i10, Object obj2, int i11) {
        ((MediaRouter) obj).addCallback(i10, (MediaRouter.Callback) obj2, i11);
    }
}
