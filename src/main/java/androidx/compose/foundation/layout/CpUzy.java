package androidx.compose.foundation.layout;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.HTDmd;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CpUzy {
    public static boolean eTQUrp;
    public final LNd998w aXYSYCVY;
    public int bsO5Vo;
    public final LNd998w dUI84;
    public final LNd998w eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final HUwff jAM6dcNA;
    public final HUwff mTWLV;
    public final boolean n84TFkA9;
    public final LNd998w oZ7qYn;
    public final LNd998w osx7Pl0E;
    public final HUwff oyaOvpOs;
    public final ANa7XE q1ORKN;
    public final ANa7XE qLLw0g;
    public final HUwff rJCQt16;
    public final LNd998w rjljd6i;
    public final HUwff rtsRj;
    public final QChIE25g sMxPLer;
    public final ANa7XE uTIfLNK0;
    public final HUwff uYRSwDm;
    public final HUwff yxejkub;
    public final LNd998w zDWsfFRp;
    public final HUwff zPJpxWz;
    public static final MY3jR c1pvtY = new MY3jR(null);
    public static final int eImdmIyv = 8;
    public static final WeakHashMap mK94T = new WeakHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.CpUzy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0350MY3jR extends Lambda implements Function1 {
            final /* synthetic */ CpUzy $insets;
            final /* synthetic */ View $view;

            /* JADX INFO: renamed from: androidx.compose.foundation.layout.CpUzy$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0351MY3jR implements androidx.compose.runtime.UvR31Td {
                public final /* synthetic */ View aXYSYCVY;
                public final /* synthetic */ CpUzy eszJ2B0a;

                public C0351MY3jR(CpUzy cpUzy, View view) {
                    this.eszJ2B0a = cpUzy;
                    this.aXYSYCVY = view;
                }

                @Override // androidx.compose.runtime.UvR31Td
                public void dispose() {
                    this.eszJ2B0a.aXYSYCVY(this.aXYSYCVY);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0350MY3jR(CpUzy cpUzy, View view) {
                super(1);
                this.$insets = cpUzy;
                this.$view = view;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
                this.$insets.zPJpxWz(this.$view);
                return new C0351MY3jR(this.$insets, this.$view);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CpUzy eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1366542614, i10, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)");
            }
            View view = (View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            CpUzy cpUzyZDWsfFRp = zDWsfFRp(view);
            boolean zANB31q = sFMiYa.aNB31q(cpUzyZDWsfFRp) | sFMiYa.aNB31q(view);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C0350MY3jR(cpUzyZDWsfFRp, view);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(cpUzyZDWsfFRp, (Function1) objSgXstV, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            return cpUzyZDWsfFRp;
        }

        public final LNd998w ivfTYNl(HTDmd hTDmd, int i10, String str) {
            LNd998w lNd998w = new LNd998w(i10, str);
            if (hTDmd != null) {
                lNd998w.oZ7qYn(hTDmd, i10);
            }
            return lNd998w;
        }

        public final HUwff osx7Pl0E(HTDmd hTDmd, int i10, String str) {
            xg1i86h.N1vNRFSd n1vNRFSdDUI84;
            if (hTDmd == null || (n1vNRFSdDUI84 = hTDmd.dUI84(i10)) == null) {
                n1vNRFSdDUI84 = xg1i86h.N1vNRFSd.ivfTYNl;
            }
            return FtzTzIH2.eszJ2B0a(n1vNRFSdDUI84, str);
        }

        public final CpUzy zDWsfFRp(View view) {
            CpUzy cpUzy;
            synchronized (CpUzy.mK94T) {
                try {
                    WeakHashMap weakHashMap = CpUzy.mK94T;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        CpUzy cpUzy2 = new CpUzy(null, view, false ? 1 : 0);
                        weakHashMap.put(view, cpUzy2);
                        obj2 = cpUzy2;
                    }
                    cpUzy = (CpUzy) obj2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return cpUzy;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ CpUzy(HTDmd hTDmd, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(hTDmd, view);
    }

    public static /* synthetic */ void q1ORKN(CpUzy cpUzy, HTDmd hTDmd, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        cpUzy.qLLw0g(hTDmd, i10);
    }

    public final void aXYSYCVY(View view) {
        int i10 = this.bsO5Vo - 1;
        this.bsO5Vo = i10;
        if (i10 == 0) {
            androidx.core.view.B7egvu.oG3PNj(view, null);
            androidx.core.view.B7egvu.oZuW0(view, null);
            view.removeOnAttachStateChangeListener(this.sMxPLer);
        }
    }

    public final ANa7XE dUI84() {
        return this.qLLw0g;
    }

    public final boolean eLbhX59K() {
        return this.n84TFkA9;
    }

    public final LNd998w ivfTYNl() {
        return this.ivfTYNl;
    }

    public final LNd998w oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final ANa7XE osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public final void qLLw0g(HTDmd hTDmd, int i10) {
        if (eTQUrp) {
            WindowInsets windowInsetsEImdmIyv = hTDmd.eImdmIyv();
            Intrinsics.checkNotNull(windowInsetsEImdmIyv);
            hTDmd = HTDmd.mK94T(windowInsetsEImdmIyv);
        }
        this.eszJ2B0a.oZ7qYn(hTDmd, i10);
        this.eLbhX59K.oZ7qYn(hTDmd, i10);
        this.aXYSYCVY.oZ7qYn(hTDmd, i10);
        this.ivfTYNl.oZ7qYn(hTDmd, i10);
        this.osx7Pl0E.oZ7qYn(hTDmd, i10);
        this.dUI84.oZ7qYn(hTDmd, i10);
        this.oZ7qYn.oZ7qYn(hTDmd, i10);
        this.rjljd6i.oZ7qYn(hTDmd, i10);
        this.zDWsfFRp.oZ7qYn(hTDmd, i10);
        if (i10 == 0) {
            this.uYRSwDm.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.dUI84(HTDmd.VI3TfJlk.eszJ2B0a())));
            this.yxejkub.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.dUI84(HTDmd.VI3TfJlk.osx7Pl0E())));
            this.mTWLV.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.dUI84(HTDmd.VI3TfJlk.dUI84())));
            this.rJCQt16.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.dUI84(HTDmd.VI3TfJlk.oZ7qYn())));
            this.jAM6dcNA.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.dUI84(HTDmd.VI3TfJlk.zPJpxWz())));
            androidx.core.view.NUIvmoc nUIvmocIvfTYNl = hTDmd.ivfTYNl();
            if (nUIvmocIvfTYNl != null) {
                this.zPJpxWz.osx7Pl0E(FtzTzIH2.dUI84(nUIvmocIvfTYNl.ivfTYNl()));
            }
        }
        androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.uYRSwDm();
    }

    public final LNd998w rjljd6i() {
        return this.dUI84;
    }

    public final void uTIfLNK0(HTDmd hTDmd) {
        this.oyaOvpOs.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K())));
    }

    public final void uYRSwDm(HTDmd hTDmd) {
        this.rtsRj.osx7Pl0E(FtzTzIH2.dUI84(hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K())));
    }

    public final LNd998w zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final void zPJpxWz(View view) {
        if (this.bsO5Vo == 0) {
            androidx.core.view.B7egvu.oG3PNj(view, this.sMxPLer);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.sMxPLer);
            androidx.core.view.B7egvu.oZuW0(view, this.sMxPLer);
        }
        this.bsO5Vo++;
    }

    public CpUzy(HTDmd hTDmd, View view) {
        androidx.core.view.NUIvmoc nUIvmocIvfTYNl;
        xg1i86h.N1vNRFSd n1vNRFSdIvfTYNl;
        MY3jR mY3jR = c1pvtY;
        this.eszJ2B0a = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.eszJ2B0a(), "captionBar");
        LNd998w lNd998wIvfTYNl = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.aXYSYCVY(), "displayCutout");
        this.aXYSYCVY = lNd998wIvfTYNl;
        LNd998w lNd998wIvfTYNl2 = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.eLbhX59K(), "ime");
        this.eLbhX59K = lNd998wIvfTYNl2;
        LNd998w lNd998wIvfTYNl3 = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.ivfTYNl(), "mandatorySystemGestures");
        this.zDWsfFRp = lNd998wIvfTYNl3;
        this.ivfTYNl = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.osx7Pl0E(), "navigationBars");
        this.osx7Pl0E = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.dUI84(), "statusBars");
        LNd998w lNd998wIvfTYNl4 = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.oZ7qYn(), "systemBars");
        this.dUI84 = lNd998wIvfTYNl4;
        LNd998w lNd998wIvfTYNl5 = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.rjljd6i(), "systemGestures");
        this.oZ7qYn = lNd998wIvfTYNl5;
        LNd998w lNd998wIvfTYNl6 = mY3jR.ivfTYNl(hTDmd, HTDmd.VI3TfJlk.zPJpxWz(), "tappableElement");
        this.rjljd6i = lNd998wIvfTYNl6;
        HUwff hUwffEszJ2B0a = FtzTzIH2.eszJ2B0a((hTDmd == null || (nUIvmocIvfTYNl = hTDmd.ivfTYNl()) == null || (n1vNRFSdIvfTYNl = nUIvmocIvfTYNl.ivfTYNl()) == null) ? xg1i86h.N1vNRFSd.ivfTYNl : n1vNRFSdIvfTYNl, "waterfall");
        this.zPJpxWz = hUwffEszJ2B0a;
        ANa7XE aNa7XERjljd6i = IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(lNd998wIvfTYNl4, lNd998wIvfTYNl2), lNd998wIvfTYNl);
        this.qLLw0g = aNa7XERjljd6i;
        ANa7XE aNa7XERjljd6i2 = IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(lNd998wIvfTYNl6, lNd998wIvfTYNl3), lNd998wIvfTYNl5), hUwffEszJ2B0a);
        this.q1ORKN = aNa7XERjljd6i2;
        this.uTIfLNK0 = IvVqPzQ.rjljd6i(aNa7XERjljd6i, aNa7XERjljd6i2);
        this.uYRSwDm = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.eszJ2B0a(), "captionBarIgnoringVisibility");
        this.yxejkub = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.osx7Pl0E(), "navigationBarsIgnoringVisibility");
        this.mTWLV = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.dUI84(), "statusBarsIgnoringVisibility");
        this.rJCQt16 = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.oZ7qYn(), "systemBarsIgnoringVisibility");
        this.jAM6dcNA = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.zPJpxWz(), "tappableElementIgnoringVisibility");
        this.rtsRj = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.eLbhX59K(), "imeAnimationTarget");
        this.oyaOvpOs = mY3jR.osx7Pl0E(hTDmd, HTDmd.VI3TfJlk.eLbhX59K(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(androidx.compose.ui.SFMiYa.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.n84TFkA9 = bool != null ? bool.booleanValue() : true;
        this.sMxPLer = new QChIE25g(this);
    }
}
