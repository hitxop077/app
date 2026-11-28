package djth7;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import dwu4u.RkdvoZ;
import dwu4u.SFMiYa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public static W7Cnq5 oZ7qYn;
    public final Set aXYSYCVY;
    public final Set eLbhX59K;
    public final Handler eszJ2B0a;
    public final HashMap ivfTYNl;
    public HashSet zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final String dUI84 = W7Cnq5.class.getCanonicalName();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final WeakReference eszJ2B0a;

        public AAnYcst(View view, String viewMapKey) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewMapKey, "viewMapKey");
            this.eszJ2B0a = new WeakReference(view);
            this.aXYSYCVY = viewMapKey;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final View eszJ2B0a() {
            WeakReference weakReference = this.eszJ2B0a;
            if (weakReference == null) {
                return null;
            }
            return (View) weakReference.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle aXYSYCVY(yowbxd6.MY3jR mY3jR, View rootView, View hostView) {
            List<yowbxd6.AAnYcst> listELbhX59K;
            yowbxd6.MY3jR mY3jR2;
            View view;
            List<AAnYcst> listEszJ2B0a;
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Bundle bundle = new Bundle();
            if (mY3jR != null && (listELbhX59K = mY3jR.eLbhX59K()) != null) {
                for (yowbxd6.AAnYcst aAnYcst : listELbhX59K) {
                    if (aAnYcst.zDWsfFRp() != null && aAnYcst.zDWsfFRp().length() > 0) {
                        bundle.putString(aAnYcst.eszJ2B0a(), aAnYcst.zDWsfFRp());
                    } else if (aAnYcst.aXYSYCVY().size() > 0) {
                        if (Intrinsics.areEqual(aAnYcst.eLbhX59K(), "relative")) {
                            RFQ3AA8.MY3jR mY3jR3 = RFQ3AA8.fdmP9GD;
                            List listAXYSYCVY = aAnYcst.aXYSYCVY();
                            String simpleName = hostView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "hostView.javaClass.simpleName");
                            yowbxd6.MY3jR mY3jR4 = mY3jR;
                            listEszJ2B0a = mY3jR3.eszJ2B0a(mY3jR4, hostView, listAXYSYCVY, 0, -1, simpleName);
                            mY3jR2 = mY3jR4;
                            view = rootView;
                        } else {
                            mY3jR2 = mY3jR;
                            RFQ3AA8.MY3jR mY3jR5 = RFQ3AA8.fdmP9GD;
                            List listAXYSYCVY2 = aAnYcst.aXYSYCVY();
                            String simpleName2 = rootView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "rootView.javaClass.simpleName");
                            view = rootView;
                            listEszJ2B0a = mY3jR5.eszJ2B0a(mY3jR2, view, listAXYSYCVY2, 0, -1, simpleName2);
                        }
                        for (AAnYcst aAnYcst2 : listEszJ2B0a) {
                            if (aAnYcst2.eszJ2B0a() != null) {
                                yowbxd6.XbU7b xbU7b = yowbxd6.XbU7b.eszJ2B0a;
                                String strQLLw0g = yowbxd6.XbU7b.qLLw0g(aAnYcst2.eszJ2B0a());
                                if (strQLLw0g.length() > 0) {
                                    bundle.putString(aAnYcst.eszJ2B0a(), strQLLw0g);
                                    break;
                                }
                            }
                        }
                        mY3jR = mY3jR2;
                        rootView = view;
                    }
                }
            }
            return bundle;
        }

        public final synchronized W7Cnq5 eszJ2B0a() {
            W7Cnq5 w7Cnq5AXYSYCVY;
            try {
                if (W7Cnq5.aXYSYCVY() == null) {
                    W7Cnq5.zDWsfFRp(new W7Cnq5(null));
                }
                w7Cnq5AXYSYCVY = W7Cnq5.aXYSYCVY();
                if (w7Cnq5AXYSYCVY == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return w7Cnq5AXYSYCVY;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        public static final MY3jR fdmP9GD = new MY3jR(null);
        public final Handler gmzPK;
        public final WeakReference njNibPNp;
        public List vo5p9AUA;
        public final String xINpNt2d;
        public final HashSet zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List aXYSYCVY(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                if (childCount > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        View child = viewGroup.getChildAt(i10);
                        if (child.getVisibility() == 0) {
                            Intrinsics.checkNotNullExpressionValue(child, "child");
                            arrayList.add(child);
                        }
                        if (i11 >= childCount) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r10.getClass().getSimpleName(), (java.lang.String) r12.get(r12.size() - 1)) == false) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean eLbhX59K(android.view.View r10, yowbxd6.RFQ3AA8 r11, int r12) {
                /*
                    Method dump skipped, instruction units count: 323
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: djth7.W7Cnq5.RFQ3AA8.MY3jR.eLbhX59K(android.view.View, yowbxd6.RFQ3AA8, int):boolean");
            }

            public final List eszJ2B0a(yowbxd6.MY3jR mY3jR, View view, List path, int i10, int i11, String mapKey) {
                yowbxd6.MY3jR mY3jR2;
                List list;
                MY3jR mY3jR3;
                List listAXYSYCVY;
                int size;
                List listAXYSYCVY2;
                int size2;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(mapKey, "mapKey");
                String str = mapKey + '.' + i11;
                ArrayList arrayList = new ArrayList();
                if (view != null) {
                    if (i10 >= path.size()) {
                        arrayList.add(new AAnYcst(view, str));
                        mY3jR2 = mY3jR;
                        list = path;
                        mY3jR3 = this;
                    } else {
                        yowbxd6.RFQ3AA8 rfq3aa8 = (yowbxd6.RFQ3AA8) path.get(i10);
                        if (Intrinsics.areEqual(rfq3aa8.eszJ2B0a(), "..")) {
                            ViewParent parent = view.getParent();
                            if ((parent instanceof ViewGroup) && (size = (listAXYSYCVY = aXYSYCVY((ViewGroup) parent)).size()) > 0) {
                                int i12 = 0;
                                while (true) {
                                    int i13 = i12 + 1;
                                    yowbxd6.MY3jR mY3jR4 = mY3jR;
                                    List list2 = path;
                                    arrayList.addAll(eszJ2B0a(mY3jR4, (View) listAXYSYCVY.get(i12), list2, i10 + 1, i12, str));
                                    if (i13 >= size) {
                                        break;
                                    }
                                    i12 = i13;
                                    mY3jR = mY3jR4;
                                    path = list2;
                                }
                            }
                        } else {
                            mY3jR2 = mY3jR;
                            list = path;
                            mY3jR3 = this;
                            if (Intrinsics.areEqual(rfq3aa8.eszJ2B0a(), ".")) {
                                arrayList.add(new AAnYcst(view, str));
                                return arrayList;
                            }
                            if (eLbhX59K(view, rfq3aa8, i11)) {
                                if (i10 == list.size() - 1) {
                                    arrayList.add(new AAnYcst(view, str));
                                }
                            }
                        }
                    }
                    if ((view instanceof ViewGroup) && (size2 = (listAXYSYCVY2 = aXYSYCVY((ViewGroup) view)).size()) > 0) {
                        int i14 = 0;
                        while (true) {
                            int i15 = i14 + 1;
                            arrayList.addAll(mY3jR3.eszJ2B0a(mY3jR2, (View) listAXYSYCVY2.get(i14), list, i10 + 1, i14, str));
                            if (i15 >= size2) {
                                break;
                            }
                            mY3jR3 = this;
                            i14 = i15;
                        }
                    }
                }
                return arrayList;
            }

            public MY3jR() {
            }
        }

        public RFQ3AA8(View view, Handler handler, HashSet listenerSet, String activityName) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(listenerSet, "listenerSet");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            this.njNibPNp = new WeakReference(view);
            this.gmzPK = handler;
            this.zYD7SXW6 = listenerSet;
            this.xINpNt2d = activityName;
            handler.postDelayed(this, 200L);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0027  */
        public final void aXYSYCVY(AAnYcst aAnYcst, View view, yowbxd6.MY3jR mY3jR) {
            boolean z10;
            View viewEszJ2B0a = aAnYcst.eszJ2B0a();
            if (viewEszJ2B0a == null) {
                return;
            }
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            View.OnClickListener onClickListenerDUI84 = yowbxd6.XbU7b.dUI84(viewEszJ2B0a);
            if (!(onClickListenerDUI84 instanceof djth7.AAnYcst.MY3jR)) {
                z10 = false;
            } else {
                if (onClickListenerDUI84 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                }
                if (((djth7.AAnYcst.MY3jR) onClickListenerDUI84).eszJ2B0a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (this.zYD7SXW6.contains(strAXYSYCVY) || z10) {
                return;
            }
            viewEszJ2B0a.setOnClickListener(djth7.AAnYcst.aXYSYCVY(mY3jR, view, viewEszJ2B0a));
            this.zYD7SXW6.add(strAXYSYCVY);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        public final void eLbhX59K(AAnYcst aAnYcst, View view, yowbxd6.MY3jR mY3jR) {
            boolean z10;
            AdapterView adapterView = (AdapterView) aAnYcst.eszJ2B0a();
            if (adapterView == null) {
                return;
            }
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (!(onItemClickListener instanceof djth7.AAnYcst.C1317AAnYcst)) {
                z10 = false;
            } else {
                if (onItemClickListener == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                }
                if (((djth7.AAnYcst.C1317AAnYcst) onItemClickListener).eszJ2B0a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (this.zYD7SXW6.contains(strAXYSYCVY) || z10) {
                return;
            }
            adapterView.setOnItemClickListener(djth7.AAnYcst.eLbhX59K(mY3jR, view, adapterView));
            this.zYD7SXW6.add(strAXYSYCVY);
        }

        public final void eszJ2B0a(AAnYcst aAnYcst, View view, yowbxd6.MY3jR mY3jR) {
            if (mY3jR == null) {
                return;
            }
            try {
                View viewEszJ2B0a = aAnYcst.eszJ2B0a();
                if (viewEszJ2B0a == null) {
                    return;
                }
                View viewEszJ2B0a2 = yowbxd6.XbU7b.eszJ2B0a(viewEszJ2B0a);
                if (viewEszJ2B0a2 != null && yowbxd6.XbU7b.eszJ2B0a.mTWLV(viewEszJ2B0a, viewEszJ2B0a2)) {
                    zDWsfFRp(aAnYcst, view, mY3jR);
                    return;
                }
                String name = viewEszJ2B0a.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
                if (StringsKt.startsWith$default(name, "com.facebook.react", false, 2, (Object) null)) {
                    return;
                }
                if (!(viewEszJ2B0a instanceof AdapterView)) {
                    aXYSYCVY(aAnYcst, view, mY3jR);
                } else if (viewEszJ2B0a instanceof ListView) {
                    eLbhX59K(aAnYcst, view, mY3jR);
                }
            } catch (Exception e10) {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                RkdvoZ.wZvYQ(W7Cnq5.eLbhX59K(), e10);
            }
        }

        public final void ivfTYNl(yowbxd6.MY3jR mY3jR, View view) {
            if (mY3jR == null || view == null) {
                return;
            }
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            if (strEszJ2B0a == null || strEszJ2B0a.length() == 0 || Intrinsics.areEqual(mY3jR.eszJ2B0a(), this.xINpNt2d)) {
                List listZDWsfFRp = mY3jR.zDWsfFRp();
                if (listZDWsfFRp.size() > 25) {
                    return;
                }
                Iterator it2 = fdmP9GD.eszJ2B0a(mY3jR, view, listZDWsfFRp, 0, -1, this.xINpNt2d).iterator();
                while (it2.hasNext()) {
                    eszJ2B0a((AAnYcst) it2.next(), view, mY3jR);
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            osx7Pl0E();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            osx7Pl0E();
        }

        public final void osx7Pl0E() {
            int size;
            List list = this.vo5p9AUA;
            if (list == null || this.njNibPNp.get() == null || (size = list.size() - 1) < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                ivfTYNl((yowbxd6.MY3jR) list.get(i10), (View) this.njNibPNp.get());
                if (i11 > size) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                dwu4u.GU39Hcg gU39HcgOsx7Pl0E = dwu4u.Bv3FS.osx7Pl0E(O5Z56VT6.uTIfLNK0());
                if (gU39HcgOsx7Pl0E != null && gU39HcgOsx7Pl0E.eLbhX59K()) {
                    List listAXYSYCVY = yowbxd6.MY3jR.zPJpxWz.aXYSYCVY(gU39HcgOsx7Pl0E.ivfTYNl());
                    this.vo5p9AUA = listAXYSYCVY;
                    if (listAXYSYCVY != null && (view = (View) this.njNibPNp.get()) != null) {
                        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.addOnGlobalLayoutListener(this);
                            viewTreeObserver.addOnScrollChangedListener(this);
                        }
                        osx7Pl0E();
                    }
                }
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0027  */
        public final void zDWsfFRp(AAnYcst aAnYcst, View view, yowbxd6.MY3jR mY3jR) {
            boolean z10;
            View viewEszJ2B0a = aAnYcst.eszJ2B0a();
            if (viewEszJ2B0a == null) {
                return;
            }
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            View.OnTouchListener onTouchListenerOZ7qYn = yowbxd6.XbU7b.oZ7qYn(viewEszJ2B0a);
            if (!(onTouchListenerOZ7qYn instanceof GU39Hcg.MY3jR)) {
                z10 = false;
            } else {
                if (onTouchListenerOZ7qYn == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                }
                if (((GU39Hcg.MY3jR) onTouchListenerOZ7qYn).eszJ2B0a()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (this.zYD7SXW6.contains(strAXYSYCVY) || z10) {
                return;
            }
            viewEszJ2B0a.setOnTouchListener(GU39Hcg.eszJ2B0a(mY3jR, view, viewEszJ2B0a));
            this.zYD7SXW6.add(strAXYSYCVY);
        }
    }

    public /* synthetic */ W7Cnq5(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ W7Cnq5 aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return null;
        }
        try {
            return oZ7qYn;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
            return null;
        }
    }

    public static final /* synthetic */ String eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return null;
        }
        try {
            return dUI84;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
            return null;
        }
    }

    public static final /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5) {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return;
        }
        try {
            oZ7qYn = w7Cnq5;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
        }
    }

    public static final void zPJpxWz(W7Cnq5 this$0) {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dUI84();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
        }
    }

    public final void dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            for (Activity activity : this.aXYSYCVY) {
                if (activity != null) {
                    View viewIvfTYNl = hby71.W7Cnq5.ivfTYNl(activity);
                    String activityName = activity.getClass().getSimpleName();
                    Handler handler = this.eszJ2B0a;
                    HashSet hashSet = this.zDWsfFRp;
                    Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
                    this.eLbhX59K.add(new RFQ3AA8(viewIvfTYNl, handler, hashSet, activityName));
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void ivfTYNl(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (SFMiYa.aXYSYCVY()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new ui8rywy.HicDZW("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.aXYSYCVY.add(activity);
            this.zDWsfFRp.clear();
            HashSet hashSet = (HashSet) this.ivfTYNl.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.zDWsfFRp = hashSet;
            }
            rjljd6i();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oZ7qYn(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (SFMiYa.aXYSYCVY()) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new ui8rywy.HicDZW("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.aXYSYCVY.remove(activity);
            this.eLbhX59K.clear();
            this.ivfTYNl.put(Integer.valueOf(activity.hashCode()), (HashSet) this.zDWsfFRp.clone());
            this.zDWsfFRp.clear();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void osx7Pl0E(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.ivfTYNl.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void rjljd6i() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                dUI84();
            } else {
                this.eszJ2B0a.post(new Runnable() { // from class: djth7.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.zPJpxWz(this.njNibPNp);
                    }
                });
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public W7Cnq5() {
        this.eszJ2B0a = new Handler(Looper.getMainLooper());
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.aXYSYCVY = setNewSetFromMap;
        this.eLbhX59K = new LinkedHashSet();
        this.zDWsfFRp = new HashSet();
        this.ivfTYNl = new HashMap();
    }
}
