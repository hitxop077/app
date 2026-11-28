package androidx.mediarouter.media;

import android.media.MediaRouter;
import android.view.Display;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends HicDZW.AAnYcst {
        public AAnYcst(MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            ((MY3jR) this.eszJ2B0a).eLbhX59K(routeInfo);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends HicDZW.MY3jR {
        void eLbhX59K(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static boolean aXYSYCVY(Object obj) {
            return ((MediaRouter.RouteInfo) obj).isEnabled();
        }

        public static Display eszJ2B0a(Object obj) {
            try {
                return ((MediaRouter.RouteInfo) obj).getPresentationDisplay();
            } catch (NoSuchMethodError unused) {
                return null;
            }
        }
    }

    public static Object eszJ2B0a(MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }
}
