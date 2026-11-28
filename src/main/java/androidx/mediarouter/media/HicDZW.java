package androidx.mediarouter.media;

import android.content.Context;
import android.media.MediaRouter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MediaRouter.Callback {
        public final MY3jR eszJ2B0a;

        public AAnYcst(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.zDWsfFRp(routeInfo);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.eszJ2B0a(routeInfo);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i10) {
            this.eszJ2B0a.dUI84(routeInfo, routeGroup, i10);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.zPJpxWz(routeInfo);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteSelected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.aXYSYCVY(i10, routeInfo);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
            this.eszJ2B0a.osx7Pl0E(routeInfo, routeGroup);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteUnselected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.rjljd6i(i10, routeInfo);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            this.eszJ2B0a.qLLw0g(routeInfo);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static void aXYSYCVY(Object obj, int i10) {
            ((MediaRouter.UserRouteInfo) obj).setPlaybackStream(i10);
        }

        public static void dUI84(Object obj, int i10) {
            ((MediaRouter.UserRouteInfo) obj).setVolumeMax(i10);
        }

        public static void eLbhX59K(Object obj, int i10) {
            ((MediaRouter.UserRouteInfo) obj).setPlaybackType(i10);
        }

        public static void eszJ2B0a(Object obj, CharSequence charSequence) {
            ((MediaRouter.UserRouteInfo) obj).setName(charSequence);
        }

        public static void ivfTYNl(Object obj, Object obj2) {
            ((MediaRouter.UserRouteInfo) obj).setVolumeCallback((MediaRouter.VolumeCallback) obj2);
        }

        public static void osx7Pl0E(Object obj, int i10) {
            ((MediaRouter.UserRouteInfo) obj).setVolumeHandling(i10);
        }

        public static void zDWsfFRp(Object obj, int i10) {
            ((MediaRouter.UserRouteInfo) obj).setVolume(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(int i10, Object obj);

        void dUI84(Object obj, Object obj2, int i10);

        void eszJ2B0a(Object obj);

        void osx7Pl0E(Object obj, Object obj2);

        void qLLw0g(Object obj);

        void rjljd6i(int i10, Object obj);

        void zDWsfFRp(Object obj);

        void zPJpxWz(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void ivfTYNl(Object obj, int i10);

        void oZ7qYn(Object obj, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static int aXYSYCVY(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getPlaybackStream();
        }

        public static int dUI84(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getVolumeHandling();
        }

        public static int eLbhX59K(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getPlaybackType();
        }

        public static CharSequence eszJ2B0a(Object obj, Context context) {
            return ((MediaRouter.RouteInfo) obj).getName(context);
        }

        public static Object ivfTYNl(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getTag();
        }

        public static int oZ7qYn(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getVolumeMax();
        }

        public static int osx7Pl0E(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getVolume();
        }

        public static void qLLw0g(Object obj, Object obj2) {
            ((MediaRouter.RouteInfo) obj).setTag(obj2);
        }

        public static void rjljd6i(Object obj, int i10) {
            ((MediaRouter.RouteInfo) obj).requestSetVolume(i10);
        }

        public static int zDWsfFRp(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getSupportedTypes();
        }

        public static void zPJpxWz(Object obj, int i10) {
            ((MediaRouter.RouteInfo) obj).requestUpdateVolume(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends MediaRouter.VolumeCallback {
        public final N1vNRFSd eszJ2B0a;

        public XbU7b(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        @Override // android.media.MediaRouter.VolumeCallback
        public void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i10) {
            this.eszJ2B0a.oZ7qYn(routeInfo, i10);
        }

        @Override // android.media.MediaRouter.VolumeCallback
        public void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i10) {
            this.eszJ2B0a.ivfTYNl(routeInfo, i10);
        }
    }

    public static Object aXYSYCVY(Object obj, String str, boolean z10) {
        return ((MediaRouter) obj).createRouteCategory(str, z10);
    }

    public static Object dUI84(Object obj, int i10) {
        return ((MediaRouter) obj).getSelectedRoute(i10);
    }

    public static Object eLbhX59K(Object obj, Object obj2) {
        return ((MediaRouter) obj).createUserRoute((MediaRouter.RouteCategory) obj2);
    }

    public static void eszJ2B0a(Object obj, Object obj2) {
        ((MediaRouter) obj).addUserRoute((MediaRouter.UserRouteInfo) obj2);
    }

    public static Object ivfTYNl(Context context) {
        return context.getSystemService("media_router");
    }

    public static void oZ7qYn(Object obj, Object obj2) {
        ((MediaRouter) obj).removeCallback((MediaRouter.Callback) obj2);
    }

    public static List osx7Pl0E(Object obj) {
        MediaRouter mediaRouter = (MediaRouter) obj;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        for (int i10 = 0; i10 < routeCount; i10++) {
            arrayList.add(mediaRouter.getRouteAt(i10));
        }
        return arrayList;
    }

    public static void rjljd6i(Object obj, Object obj2) {
        ((MediaRouter) obj).removeUserRoute((MediaRouter.UserRouteInfo) obj2);
    }

    public static Object zDWsfFRp(N1vNRFSd n1vNRFSd) {
        return new XbU7b(n1vNRFSd);
    }

    public static void zPJpxWz(Object obj, int i10, Object obj2) {
        ((MediaRouter) obj).selectRoute(i10, (MediaRouter.RouteInfo) obj2);
    }
}
