package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FjjWA4N {
    public N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd {
        public float aXYSYCVY;
        public final Interpolator eLbhX59K;
        public final int eszJ2B0a;
        public float ivfTYNl = 1.0f;
        public final long zDWsfFRp;

        public N1vNRFSd(int i10, Interpolator interpolator, long j10) {
            this.eszJ2B0a = i10;
            this.eLbhX59K = interpolator;
            this.zDWsfFRp = j10;
        }

        public long aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public float eLbhX59K() {
            Interpolator interpolator = this.eLbhX59K;
            return interpolator != null ? interpolator.getInterpolation(this.aXYSYCVY) : this.aXYSYCVY;
        }

        public float eszJ2B0a() {
            return this.ivfTYNl;
        }

        public void ivfTYNl(float f10) {
            this.aXYSYCVY = f10;
        }

        public int zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends N1vNRFSd {
        public static final Interpolator osx7Pl0E = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final Interpolator dUI84 = new u59z72tu.MY3jR();
        public static final Interpolator oZ7qYn = new DecelerateInterpolator(1.5f);
        public static final Interpolator rjljd6i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements View.OnApplyWindowInsetsListener {
            public HTDmd aXYSYCVY;
            public final AAnYcst eszJ2B0a;

            /* JADX INFO: compiled from: Obfuscated */
            public class AAnYcst extends AnimatorListenerAdapter {
                public final /* synthetic */ View aXYSYCVY;
                public final /* synthetic */ FjjWA4N eszJ2B0a;

                public AAnYcst(FjjWA4N fjjWA4N, View view) {
                    this.eszJ2B0a = fjjWA4N;
                    this.aXYSYCVY = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.eszJ2B0a.osx7Pl0E(1.0f);
                    RFQ3AA8.zPJpxWz(this.aXYSYCVY, this.eszJ2B0a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.FjjWA4N$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class C0577MY3jR implements ValueAnimator.AnimatorUpdateListener {
                public final /* synthetic */ HTDmd aXYSYCVY;
                public final /* synthetic */ HTDmd eLbhX59K;
                public final /* synthetic */ FjjWA4N eszJ2B0a;
                public final /* synthetic */ View ivfTYNl;
                public final /* synthetic */ int zDWsfFRp;

                public C0577MY3jR(FjjWA4N fjjWA4N, HTDmd hTDmd, HTDmd hTDmd2, int i10, View view) {
                    this.eszJ2B0a = fjjWA4N;
                    this.aXYSYCVY = hTDmd;
                    this.eLbhX59K = hTDmd2;
                    this.zDWsfFRp = i10;
                    this.ivfTYNl = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.eszJ2B0a.osx7Pl0E(valueAnimator.getAnimatedFraction());
                    RFQ3AA8.q1ORKN(this.ivfTYNl, RFQ3AA8.mTWLV(this.aXYSYCVY, this.eLbhX59K, this.eszJ2B0a.eLbhX59K(), this.zDWsfFRp), Collections.singletonList(this.eszJ2B0a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.FjjWA4N$RFQ3AA8$MY3jR$RFQ3AA8, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class RunnableC0578RFQ3AA8 implements Runnable {
                public final /* synthetic */ MY3jR gmzPK;
                public final /* synthetic */ View njNibPNp;
                public final /* synthetic */ FjjWA4N vo5p9AUA;
                public final /* synthetic */ ValueAnimator zYD7SXW6;

                public RunnableC0578RFQ3AA8(View view, FjjWA4N fjjWA4N, MY3jR mY3jR, ValueAnimator valueAnimator) {
                    this.njNibPNp = view;
                    this.vo5p9AUA = fjjWA4N;
                    this.gmzPK = mY3jR;
                    this.zYD7SXW6 = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RFQ3AA8.uTIfLNK0(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
                    this.zYD7SXW6.start();
                }
            }

            public MY3jR(View view, AAnYcst aAnYcst) {
                this.eszJ2B0a = aAnYcst;
                HTDmd hTDmdZ3luKc = B7egvu.z3luKc(view);
                this.aXYSYCVY = hTDmdZ3luKc != null ? new HTDmd.MY3jR(hTDmdZ3luKc).eszJ2B0a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.aXYSYCVY = HTDmd.eTQUrp(windowInsets, view);
                    return RFQ3AA8.uYRSwDm(view, windowInsets);
                }
                HTDmd hTDmdETQUrp = HTDmd.eTQUrp(windowInsets, view);
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = B7egvu.z3luKc(view);
                }
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = hTDmdETQUrp;
                    return RFQ3AA8.uYRSwDm(view, windowInsets);
                }
                AAnYcst aAnYcstYxejkub = RFQ3AA8.yxejkub(view);
                if (aAnYcstYxejkub != null && Objects.equals(aAnYcstYxejkub.njNibPNp, hTDmdETQUrp)) {
                    return RFQ3AA8.uYRSwDm(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                RFQ3AA8.osx7Pl0E(hTDmdETQUrp, this.aXYSYCVY, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.aXYSYCVY = hTDmdETQUrp;
                    return RFQ3AA8.uYRSwDm(view, windowInsets);
                }
                HTDmd hTDmd = this.aXYSYCVY;
                FjjWA4N fjjWA4N = new FjjWA4N(i12, RFQ3AA8.oZ7qYn(i10, i11), (HTDmd.VI3TfJlk.eLbhX59K() & i12) != 0 ? 160L : 250L);
                fjjWA4N.osx7Pl0E(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(fjjWA4N.aXYSYCVY());
                MY3jR mY3jRDUI84 = RFQ3AA8.dUI84(hTDmdETQUrp, hTDmd, i12);
                RFQ3AA8.qLLw0g(view, fjjWA4N, hTDmdETQUrp, false);
                duration.addUpdateListener(new C0577MY3jR(fjjWA4N, hTDmdETQUrp, hTDmd, i12, view));
                duration.addListener(new AAnYcst(fjjWA4N, view));
                QChIE25g.eszJ2B0a(view, new RunnableC0578RFQ3AA8(view, fjjWA4N, mY3jRDUI84, duration));
                this.aXYSYCVY = hTDmdETQUrp;
                return RFQ3AA8.uYRSwDm(view, windowInsets);
            }
        }

        public RFQ3AA8(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        public static MY3jR dUI84(HTDmd hTDmd, HTDmd hTDmd2, int i10) {
            xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(i10);
            xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = hTDmd2.osx7Pl0E(i10);
            return new MY3jR(xg1i86h.N1vNRFSd.eLbhX59K(Math.min(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E2.eszJ2B0a), Math.min(n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E2.aXYSYCVY), Math.min(n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E2.eLbhX59K), Math.min(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp)), xg1i86h.N1vNRFSd.eLbhX59K(Math.max(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E2.eszJ2B0a), Math.max(n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E2.aXYSYCVY), Math.max(n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E2.eLbhX59K), Math.max(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp)));
        }

        public static HTDmd mTWLV(HTDmd hTDmd, HTDmd hTDmd2, float f10, int i10) {
            HTDmd.MY3jR mY3jR = new HTDmd.MY3jR(hTDmd);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    mY3jR.aXYSYCVY(i11, hTDmd.osx7Pl0E(i11));
                } else {
                    xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(i11);
                    xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = hTDmd2.osx7Pl0E(i11);
                    float f11 = 1.0f - f10;
                    mY3jR.aXYSYCVY(i11, HTDmd.mTWLV(n1vNRFSdOsx7Pl0E, (int) (((double) ((n1vNRFSdOsx7Pl0E.eszJ2B0a - n1vNRFSdOsx7Pl0E2.eszJ2B0a) * f11)) + 0.5d), (int) (((double) ((n1vNRFSdOsx7Pl0E.aXYSYCVY - n1vNRFSdOsx7Pl0E2.aXYSYCVY) * f11)) + 0.5d), (int) (((double) ((n1vNRFSdOsx7Pl0E.eLbhX59K - n1vNRFSdOsx7Pl0E2.eLbhX59K) * f11)) + 0.5d), (int) (((double) ((n1vNRFSdOsx7Pl0E.zDWsfFRp - n1vNRFSdOsx7Pl0E2.zDWsfFRp) * f11)) + 0.5d)));
                }
            }
            return mY3jR.eszJ2B0a();
        }

        public static Interpolator oZ7qYn(int i10, int i11) {
            if ((HTDmd.VI3TfJlk.eLbhX59K() & i10) != 0) {
                return osx7Pl0E;
            }
            if ((HTDmd.VI3TfJlk.eLbhX59K() & i11) != 0) {
                return dUI84;
            }
            if ((i10 & HTDmd.VI3TfJlk.oZ7qYn()) != 0) {
                return oZ7qYn;
            }
            if ((HTDmd.VI3TfJlk.oZ7qYn() & i11) != 0) {
                return rjljd6i;
            }
            return null;
        }

        public static void osx7Pl0E(HTDmd hTDmd, HTDmd hTDmd2, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(i10);
                xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = hTDmd2.osx7Pl0E(i10);
                int i11 = n1vNRFSdOsx7Pl0E.eszJ2B0a;
                int i12 = n1vNRFSdOsx7Pl0E2.eszJ2B0a;
                boolean z10 = i11 > i12 || n1vNRFSdOsx7Pl0E.aXYSYCVY > n1vNRFSdOsx7Pl0E2.aXYSYCVY || n1vNRFSdOsx7Pl0E.eLbhX59K > n1vNRFSdOsx7Pl0E2.eLbhX59K || n1vNRFSdOsx7Pl0E.zDWsfFRp > n1vNRFSdOsx7Pl0E2.zDWsfFRp;
                if (z10 != (i11 < i12 || n1vNRFSdOsx7Pl0E.aXYSYCVY < n1vNRFSdOsx7Pl0E2.aXYSYCVY || n1vNRFSdOsx7Pl0E.eLbhX59K < n1vNRFSdOsx7Pl0E2.eLbhX59K || n1vNRFSdOsx7Pl0E.zDWsfFRp < n1vNRFSdOsx7Pl0E2.zDWsfFRp)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        public static void q1ORKN(View view, HTDmd hTDmd, List list) {
            AAnYcst aAnYcstYxejkub = yxejkub(view);
            if (aAnYcstYxejkub != null) {
                hTDmd = aAnYcstYxejkub.zDWsfFRp(hTDmd, list);
                if (aAnYcstYxejkub.eszJ2B0a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    q1ORKN(viewGroup.getChildAt(i10), hTDmd, list);
                }
            }
        }

        public static void qLLw0g(View view, FjjWA4N fjjWA4N, HTDmd hTDmd, boolean z10) {
            AAnYcst aAnYcstYxejkub = yxejkub(view);
            if (aAnYcstYxejkub != null) {
                aAnYcstYxejkub.njNibPNp = hTDmd;
                if (!z10) {
                    aAnYcstYxejkub.eLbhX59K(fjjWA4N);
                    z10 = aAnYcstYxejkub.eszJ2B0a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    qLLw0g(viewGroup.getChildAt(i10), fjjWA4N, hTDmd, z10);
                }
            }
        }

        public static void rJCQt16(View view, AAnYcst aAnYcst) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerRjljd6i = aAnYcst != null ? rjljd6i(view, aAnYcst) : null;
            view.setTag(qojn7z.RFQ3AA8.tag_window_insets_animation_callback, onApplyWindowInsetsListenerRjljd6i);
            if (view.getTag(qojn7z.RFQ3AA8.tag_compat_insets_dispatch) == null && view.getTag(qojn7z.RFQ3AA8.tag_on_apply_window_listener) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerRjljd6i);
            }
        }

        public static View.OnApplyWindowInsetsListener rjljd6i(View view, AAnYcst aAnYcst) {
            return new MY3jR(view, aAnYcst);
        }

        public static void uTIfLNK0(View view, FjjWA4N fjjWA4N, MY3jR mY3jR) {
            AAnYcst aAnYcstYxejkub = yxejkub(view);
            if (aAnYcstYxejkub != null) {
                aAnYcstYxejkub.ivfTYNl(fjjWA4N, mY3jR);
                if (aAnYcstYxejkub.eszJ2B0a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    uTIfLNK0(viewGroup.getChildAt(i10), fjjWA4N, mY3jR);
                }
            }
        }

        public static WindowInsets uYRSwDm(View view, WindowInsets windowInsets) {
            return view.getTag(qojn7z.RFQ3AA8.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        public static AAnYcst yxejkub(View view) {
            Object tag = view.getTag(qojn7z.RFQ3AA8.tag_window_insets_animation_callback);
            if (tag instanceof MY3jR) {
                return ((MY3jR) tag).eszJ2B0a;
            }
            return null;
        }

        public static void zPJpxWz(View view, FjjWA4N fjjWA4N) {
            AAnYcst aAnYcstYxejkub = yxejkub(view);
            if (aAnYcstYxejkub != null) {
                aAnYcstYxejkub.aXYSYCVY(fjjWA4N);
                if (aAnYcstYxejkub.eszJ2B0a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    zPJpxWz(viewGroup.getChildAt(i10), fjjWA4N);
                }
            }
        }
    }

    public FjjWA4N(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.eszJ2B0a = new LNd998w(i10, interpolator, j10);
        } else {
            this.eszJ2B0a = new RFQ3AA8(i10, interpolator, j10);
        }
    }

    public static FjjWA4N dUI84(WindowInsetsAnimation windowInsetsAnimation) {
        return new FjjWA4N(windowInsetsAnimation);
    }

    public static void ivfTYNl(View view, AAnYcst aAnYcst) {
        if (Build.VERSION.SDK_INT >= 30) {
            LNd998w.rjljd6i(view, aAnYcst);
        } else {
            RFQ3AA8.rJCQt16(view, aAnYcst);
        }
    }

    public long aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public float eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public float eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public void osx7Pl0E(float f10) {
        this.eszJ2B0a.ivfTYNl(f10);
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends N1vNRFSd {
        public final WindowInsetsAnimation osx7Pl0E;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR extends WindowInsetsAnimation$Callback {
            public List aXYSYCVY;
            public ArrayList eLbhX59K;
            public final AAnYcst eszJ2B0a;
            public final HashMap zDWsfFRp;

            public MY3jR(AAnYcst aAnYcst) {
                super(aAnYcst.eszJ2B0a());
                this.zDWsfFRp = new HashMap();
                this.eszJ2B0a = aAnYcst;
            }

            public final FjjWA4N eszJ2B0a(WindowInsetsAnimation windowInsetsAnimation) {
                FjjWA4N fjjWA4N = (FjjWA4N) this.zDWsfFRp.get(windowInsetsAnimation);
                if (fjjWA4N != null) {
                    return fjjWA4N;
                }
                FjjWA4N fjjWA4NDUI84 = FjjWA4N.dUI84(windowInsetsAnimation);
                this.zDWsfFRp.put(windowInsetsAnimation, fjjWA4NDUI84);
                return fjjWA4NDUI84;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.eszJ2B0a.aXYSYCVY(eszJ2B0a(windowInsetsAnimation));
                this.zDWsfFRp.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.eszJ2B0a.eLbhX59K(eszJ2B0a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.eLbhX59K;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.eLbhX59K = arrayList2;
                    this.aXYSYCVY = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationEszJ2B0a = FtzTzIH2.eszJ2B0a(list.get(size));
                    FjjWA4N fjjWA4NEszJ2B0a = eszJ2B0a(windowInsetsAnimationEszJ2B0a);
                    fjjWA4NEszJ2B0a.osx7Pl0E(windowInsetsAnimationEszJ2B0a.getFraction());
                    this.eLbhX59K.add(fjjWA4NEszJ2B0a);
                }
                return this.eszJ2B0a.zDWsfFRp(HTDmd.mK94T(windowInsets), this.aXYSYCVY).eImdmIyv();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.eszJ2B0a.ivfTYNl(eszJ2B0a(windowInsetsAnimation), MY3jR.zDWsfFRp(bounds)).eLbhX59K();
            }
        }

        public LNd998w(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.osx7Pl0E = windowInsetsAnimation;
        }

        public static xg1i86h.N1vNRFSd dUI84(WindowInsetsAnimation.Bounds bounds) {
            return xg1i86h.N1vNRFSd.ivfTYNl(bounds.getUpperBound());
        }

        public static xg1i86h.N1vNRFSd oZ7qYn(WindowInsetsAnimation.Bounds bounds) {
            return xg1i86h.N1vNRFSd.ivfTYNl(bounds.getLowerBound());
        }

        public static WindowInsetsAnimation.Bounds osx7Pl0E(MY3jR mY3jR) {
            OhhnIqrf.eszJ2B0a();
            return IGmZk.eszJ2B0a(mY3jR.eszJ2B0a().osx7Pl0E(), mY3jR.aXYSYCVY().osx7Pl0E());
        }

        public static void rjljd6i(View view, AAnYcst aAnYcst) {
            view.setWindowInsetsAnimationCallback(aAnYcst != null ? new MY3jR(aAnYcst) : null);
        }

        @Override // androidx.core.view.FjjWA4N.N1vNRFSd
        public long aXYSYCVY() {
            return this.osx7Pl0E.getDurationMillis();
        }

        @Override // androidx.core.view.FjjWA4N.N1vNRFSd
        public float eLbhX59K() {
            return this.osx7Pl0E.getInterpolatedFraction();
        }

        @Override // androidx.core.view.FjjWA4N.N1vNRFSd
        public float eszJ2B0a() {
            return this.osx7Pl0E.getAlpha();
        }

        @Override // androidx.core.view.FjjWA4N.N1vNRFSd
        public void ivfTYNl(float f10) {
            this.osx7Pl0E.setFraction(f10);
        }

        @Override // androidx.core.view.FjjWA4N.N1vNRFSd
        public int zDWsfFRp() {
            return this.osx7Pl0E.getTypeMask();
        }

        public LNd998w(int i10, Interpolator interpolator, long j10) {
            this(PI2oT3rO.eszJ2B0a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public final xg1i86h.N1vNRFSd aXYSYCVY;
        public final xg1i86h.N1vNRFSd eszJ2B0a;

        public MY3jR(xg1i86h.N1vNRFSd n1vNRFSd, xg1i86h.N1vNRFSd n1vNRFSd2) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = n1vNRFSd2;
        }

        public static MY3jR zDWsfFRp(WindowInsetsAnimation.Bounds bounds) {
            return new MY3jR(bounds);
        }

        public xg1i86h.N1vNRFSd aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public WindowInsetsAnimation.Bounds eLbhX59K() {
            return LNd998w.osx7Pl0E(this);
        }

        public xg1i86h.N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Bounds{lower=" + this.eszJ2B0a + " upper=" + this.aXYSYCVY + "}";
        }

        public MY3jR(WindowInsetsAnimation.Bounds bounds) {
            this.eszJ2B0a = LNd998w.oZ7qYn(bounds);
            this.aXYSYCVY = LNd998w.dUI84(bounds);
        }
    }

    public FjjWA4N(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.eszJ2B0a = new LNd998w(windowInsetsAnimation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public HTDmd njNibPNp;
        public final int vo5p9AUA;

        public AAnYcst(int i10) {
            this.vo5p9AUA = i10;
        }

        public final int eszJ2B0a() {
            return this.vo5p9AUA;
        }

        public abstract HTDmd zDWsfFRp(HTDmd hTDmd, List list);

        public void aXYSYCVY(FjjWA4N fjjWA4N) {
        }

        public void eLbhX59K(FjjWA4N fjjWA4N) {
        }

        public MY3jR ivfTYNl(FjjWA4N fjjWA4N, MY3jR mY3jR) {
            return mY3jR;
        }
    }
}
