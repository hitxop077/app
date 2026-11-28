package V1;

import S1.XbU7b;
import T1.N1vNRFSd;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static volatile LNd998w uYRSwDm;
    public Handler aXYSYCVY;
    public final HashMap dUI84;
    public final float eLbhX59K;
    public final Context eszJ2B0a;
    public final int[] ivfTYNl;
    public final HashMap oZ7qYn;
    public float osx7Pl0E;
    public final Runnable q1ORKN;
    public final Handler qLLw0g;
    public final long rjljd6i;
    public final float zDWsfFRp;
    public final float zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final float aXYSYCVY;
        public final float eszJ2B0a;

        public AAnYcst(float f10, float f11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
        }

        public final float aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Float.compare(this.eszJ2B0a, aAnYcst.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, aAnYcst.aXYSYCVY) == 0;
        }

        public final float eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "Size(width=" + this.eszJ2B0a + ", height=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public final LNd998w eLbhX59K(Context context) {
            LNd998w lNd998w;
            Intrinsics.checkNotNullParameter(context, "context");
            LNd998w lNd998w2 = LNd998w.uYRSwDm;
            if (lNd998w2 != null) {
                return lNd998w2;
            }
            synchronized (this) {
                lNd998w = LNd998w.uYRSwDm;
                if (lNd998w == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    lNd998w = new LNd998w(applicationContext, null);
                    LNd998w.uYRSwDm = lNd998w;
                }
            }
            return lNd998w;
        }

        public final void eszJ2B0a(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LNd998w(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void q1ORKN(LNd998w lNd998w) {
        if (lNd998w.aXYSYCVY != null) {
            lNd998w.rjljd6i();
        }
    }

    public static final void yxejkub(N1vNRFSd n1vNRFSd, S1.MY3jR mY3jR, LNd998w lNd998w, View view) {
        String strAXYSYCVY;
        if (n1vNRFSd.zDWsfFRp(String.valueOf(mY3jR != null ? mY3jR.aXYSYCVY() : null)) || lNd998w.dUI84(view) < lNd998w.zPJpxWz) {
            return;
        }
        if (mY3jR == null || (strAXYSYCVY = mY3jR.aXYSYCVY()) == null) {
            strAXYSYCVY = "";
        }
        if (strAXYSYCVY.length() > 0) {
            n1vNRFSd.eLbhX59K(strAXYSYCVY);
            try {
                lNd998w.uTIfLNK0(mY3jR);
            } catch (Exception e10) {
                uTIfLNK0.aXYSYCVY("Ad_SDK : Error while sending Viewability Data to Signal - " + e10.getMessage());
            }
        }
    }

    public final float dUI84(View view) {
        if (view != null && oZ7qYn(view)) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            Rect rect = new Rect(i10, iArr[1], view.getWidth() + i10, iArr[1] + view.getHeight());
            Rect rect2 = new Rect(0, 0, Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
            Rect rect3 = new Rect();
            if (rect3.setIntersect(rect, rect2)) {
                float fWidth = rect3.width();
                float fHeight = rect3.height();
                float width = view.getWidth() > 0 ? view.getWidth() : 1.0f;
                float height = view.getHeight() > 0 ? view.getHeight() : 1.0f;
                float f10 = 100;
                float f11 = (fWidth / width) * f10;
                float f12 = (fHeight / height) * f10;
                if (width > 0.0f && height > 0.0f) {
                    return (f11 + f12) / 2;
                }
            }
        }
        return 0.0f;
    }

    public final synchronized void ivfTYNl(W1.MY3jR ad2) {
        XbU7b xbU7bEszJ2B0a;
        List listIvfTYNl;
        try {
            Intrinsics.checkNotNullParameter(ad2, "ad");
            try {
                if (Intrinsics.areEqual(this.oZ7qYn.get(new Pair(ad2.aXYSYCVY(), ad2.zDWsfFRp())), Boolean.TRUE)) {
                    if (ad2.eszJ2B0a() != null && (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(ad2.eszJ2B0a())) != null && (listIvfTYNl = xbU7bEszJ2B0a.ivfTYNl()) != null && listIvfTYNl.contains(AdsSignalEventLogger.VIEWABLE_IMPRESSION)) {
                        uYRSwDm((View) ad2.ivfTYNl().get(), ad2.eszJ2B0a());
                    }
                    return;
                }
                this.dUI84.put(new Pair(ad2.aXYSYCVY(), ad2.zDWsfFRp()), ad2);
                Handler handler = this.aXYSYCVY;
                if (handler == null) {
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    this.aXYSYCVY = handler2;
                    handler2.post(this.q1ORKN);
                } else {
                    if (handler != null) {
                        handler.removeCallbacks(this.q1ORKN);
                    }
                    Handler handler3 = this.aXYSYCVY;
                    if (handler3 != null) {
                        handler3.post(this.q1ORKN);
                    }
                }
            } catch (Exception e10) {
                uTIfLNK0.aXYSYCVY("Ad_SDK Exception: " + e10.getMessage());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean oZ7qYn(View view) {
        if (view != null) {
            view.getLocationOnScreen(this.ivfTYNl);
        }
        float fZPJpxWz = zPJpxWz(this.ivfTYNl[0]);
        float fZPJpxWz2 = zPJpxWz(this.ivfTYNl[1]);
        return !(fZPJpxWz == 0.0f && fZPJpxWz2 == 0.0f) && fZPJpxWz >= 0.0f && fZPJpxWz < this.eLbhX59K && fZPJpxWz2 >= 0.0f && fZPJpxWz2 < this.zDWsfFRp;
    }

    public final AAnYcst osx7Pl0E() {
        float fZPJpxWz;
        float fZPJpxWz2 = 360.0f;
        try {
            Object systemService = this.eszJ2B0a.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Point point = new Point(0, 0);
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            fZPJpxWz2 = zPJpxWz(point.x);
            fZPJpxWz = zPJpxWz(point.y);
        } catch (Exception e10) {
            uTIfLNK0.aXYSYCVY("Ad_SDK - Exception occurred: " + e10.getMessage());
            fZPJpxWz = 640.0f;
        }
        return new AAnYcst(fZPJpxWz2, fZPJpxWz);
    }

    public final void qLLw0g(String str, V1.MY3jR.RFQ3AA8 impressionType) {
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        if (str != null) {
            try {
                if (this.dUI84.containsKey(new Pair(str, impressionType))) {
                    this.dUI84.remove(new Pair(str, impressionType));
                }
            } catch (Exception e10) {
                uTIfLNK0.aXYSYCVY("Ad_SDK Exception: " + e10.getMessage());
            }
        }
    }

    public final synchronized void rjljd6i() {
        XbU7b xbU7bEszJ2B0a;
        List listIvfTYNl;
        try {
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.dUI84.entrySet()) {
                    Pair pair = (Pair) entry.getKey();
                    W1.MY3jR mY3jR = (W1.MY3jR) entry.getValue();
                    View view = (View) mY3jR.ivfTYNl().get();
                    V1.MY3jR.InterfaceC0206MY3jR interfaceC0206MY3jRELbhX59K = mY3jR.eLbhX59K();
                    arrayList.add(pair);
                    Object obj = this.oZ7qYn.get(pair);
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(obj, bool)) {
                        uTIfLNK0.eszJ2B0a("Ad_SDK - crawledIds ignore - already added: " + pair);
                    } else if (oZ7qYn(view)) {
                        this.oZ7qYn.put(pair, bool);
                        uTIfLNK0.eszJ2B0a("Ad_SDK - crawledIds adding. adId: " + pair);
                        if (mY3jR.eszJ2B0a() != null && (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR.eszJ2B0a())) != null && (listIvfTYNl = xbU7bEszJ2B0a.ivfTYNl()) != null && listIvfTYNl.contains(AdsSignalEventLogger.VIEWABLE_IMPRESSION)) {
                            uYRSwDm(view, mY3jR.eszJ2B0a());
                        }
                        interfaceC0206MY3jRELbhX59K.eLbhX59K((V1.MY3jR.RFQ3AA8) pair.getSecond());
                        arrayList.add(pair);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        this.dUI84.remove((Pair) next);
                    }
                }
            } catch (Exception e10) {
                uTIfLNK0.aXYSYCVY("Ad_SDK processView() Exception: " + e10.getMessage());
            }
            if (this.dUI84.isEmpty()) {
                this.aXYSYCVY = null;
            } else {
                Handler handler = this.aXYSYCVY;
                if (handler != null) {
                    handler.postDelayed(this.q1ORKN, 473L);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void uTIfLNK0(S1.MY3jR mY3jR) {
        XbU7b xbU7bEszJ2B0a;
        List listIvfTYNl;
        if (mY3jR == null || (xbU7bEszJ2B0a = S1.AAnYcst.eszJ2B0a(mY3jR)) == null || (listIvfTYNl = xbU7bEszJ2B0a.ivfTYNl()) == null || !listIvfTYNl.contains(AdsSignalEventLogger.VIEWABLE_IMPRESSION)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_name", String.valueOf(mY3jR.osx7Pl0E()));
        Integer numDUI84 = mY3jR.dUI84();
        linkedHashMap.put("view_id", Integer.valueOf(numDUI84 != null ? numDUI84.intValue() : -1));
        linkedHashMap.put("banner_id", Integer.valueOf(mY3jR.zDWsfFRp()));
        linkedHashMap.put("ads_selection_id", String.valueOf(mY3jR.aXYSYCVY()));
        Integer numIvfTYNl = mY3jR.ivfTYNl();
        linkedHashMap.put(SFConstants.VIEW_POSITION, Integer.valueOf(numIvfTYNl != null ? numIvfTYNl.intValue() : -1));
        linkedHashMap.put("event_action", AdsSignalEventLogger.VIEWABLE_IMPRESSION);
        Z1.MY3jR.eszJ2B0a.eszJ2B0a(linkedHashMap);
    }

    public final void uYRSwDm(final View view, final S1.MY3jR mY3jR) {
        if (view == null || !oZ7qYn(view)) {
            return;
        }
        final N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.aXYSYCVY.eszJ2B0a();
        this.qLLw0g.postDelayed(new Runnable() { // from class: V1.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.yxejkub(n1vNRFSdEszJ2B0a, mY3jR, this, view);
            }
        }, this.rjljd6i);
    }

    public final float zPJpxWz(int i10) {
        if (i10 == 0) {
            return 0.0f;
        }
        return i10 / this.osx7Pl0E;
    }

    public LNd998w(Context context) {
        this.eszJ2B0a = context;
        this.ivfTYNl = new int[2];
        this.osx7Pl0E = Resources.getSystem().getDisplayMetrics().density;
        this.dUI84 = new HashMap();
        this.oZ7qYn = new HashMap();
        this.rjljd6i = 1000L;
        this.zPJpxWz = 50.0f;
        this.qLLw0g = new Handler(Looper.getMainLooper());
        this.q1ORKN = new Runnable() { // from class: V1.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.q1ORKN(this.njNibPNp);
            }
        };
        AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E();
        this.eLbhX59K = aAnYcstOsx7Pl0E.aXYSYCVY();
        this.zDWsfFRp = aAnYcstOsx7Pl0E.eszJ2B0a();
    }
}
