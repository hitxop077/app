package ds0pr2c;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import besgcl9a.Qq2TyU2J;
import hby71.W7Cnq5;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final WeakReference gmzPK;
    public final Set njNibPNp;
    public final Handler vo5p9AUA;
    public final AtomicBoolean zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final Map fdmP9GD = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eLbhX59K(String str, String str2) {
            return Intrinsics.areEqual("r2", str) ? new Regex("[^\\d.]").replace(str2, "") : str2;
        }

        public final void ivfTYNl(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapAXYSYCVY = XbU7b.aXYSYCVY();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object xbU7b = mapAXYSYCVY.get(numValueOf);
            if (xbU7b == null) {
                xbU7b = new XbU7b(activity, null);
                mapAXYSYCVY.put(numValueOf, xbU7b);
            }
            XbU7b.eLbhX59K((XbU7b) xbU7b);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void zDWsfFRp(Map map, String str, String str2) {
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        str2 = (StringsKt.startsWith$default(str2, SFMiYa.CHANNELS_MERCHANT_TYPE, false, 2, (Object) null) || StringsKt.startsWith$default(str2, "b", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "ge", false, 2, (Object) null)) ? SFMiYa.CHANNELS_MERCHANT_TYPE : "f";
                    }
                    map.put(str, str2);
                    return;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3588:
                    if (str.equals("r6") && StringsKt.contains$default((CharSequence) str2, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                        Object[] array = new Regex(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER).split(str2, 0).toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        str2 = ((String[]) array)[0];
                    }
                    map.put(str, str2);
                    return;
                default:
                    map.put(str, str2);
                    return;
            }
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XbU7b(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    public static final /* synthetic */ Map aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return null;
        }
        try {
            return fdmP9GD;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
            return null;
        }
    }

    public static final /* synthetic */ void eLbhX59K(XbU7b xbU7b) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            xbU7b.oZ7qYn();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public static final void ivfTYNl(View view, XbU7b this$0) {
        if (btgy23u.MY3jR.zDWsfFRp(XbU7b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "$view");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.osx7Pl0E(view);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, XbU7b.class);
        }
    }

    public final void dUI84(Runnable runnable) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.vo5p9AUA.post(runnable);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (this.zYD7SXW6.getAndSet(true)) {
                return;
            }
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            View viewIvfTYNl = W7Cnq5.ivfTYNl((Activity) this.gmzPK.get());
            if (viewIvfTYNl == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewIvfTYNl.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalFocusChangeListener(this);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        if (view != null) {
            try {
                zDWsfFRp(view);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return;
            }
        }
        if (view2 != null) {
            zDWsfFRp(view2);
        }
    }

    public final void osx7Pl0E(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = StringsKt.trim((CharSequence) string).toString();
            if (string2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() != 0 && !this.njNibPNp.contains(lowerCase) && lowerCase.length() <= 100) {
                this.njNibPNp.add(lowerCase);
                HashMap map = new HashMap();
                List listAXYSYCVY = RFQ3AA8.aXYSYCVY(view);
                List listEszJ2B0a = null;
                for (LNd998w lNd998w : LNd998w.zDWsfFRp.eLbhX59K()) {
                    MY3jR mY3jR = xINpNt2d;
                    String strELbhX59K = mY3jR.eLbhX59K(lNd998w.eLbhX59K(), lowerCase);
                    if (lNd998w.zDWsfFRp().length() > 0) {
                        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                        if (!RFQ3AA8.osx7Pl0E(strELbhX59K, lNd998w.zDWsfFRp())) {
                        }
                    }
                    RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                    if (RFQ3AA8.ivfTYNl(listAXYSYCVY, lNd998w.aXYSYCVY())) {
                        mY3jR.zDWsfFRp(map, lNd998w.eLbhX59K(), strELbhX59K);
                    } else {
                        if (listEszJ2B0a == null) {
                            listEszJ2B0a = RFQ3AA8.eszJ2B0a(view);
                        }
                        if (RFQ3AA8.ivfTYNl(listEszJ2B0a, lNd998w.aXYSYCVY())) {
                            mY3jR.zDWsfFRp(map, lNd998w.eLbhX59K(), strELbhX59K);
                        }
                    }
                }
                Qq2TyU2J.aXYSYCVY.ivfTYNl(map);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void zDWsfFRp(final View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            dUI84(new Runnable() { // from class: ds0pr2c.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.ivfTYNl(view, this);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public XbU7b(Activity activity) {
        this.njNibPNp = new LinkedHashSet();
        this.vo5p9AUA = new Handler(Looper.getMainLooper());
        this.gmzPK = new WeakReference(activity);
        this.zYD7SXW6 = new AtomicBoolean(false);
    }
}
