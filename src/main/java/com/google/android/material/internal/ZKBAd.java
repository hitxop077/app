package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZKBAd {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements RNKsLmd {
        public final /* synthetic */ LNd998w njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        public AAnYcst(LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = n1vNRFSd;
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            return this.njNibPNp.eszJ2B0a(view, hTDmd, new N1vNRFSd(this.vo5p9AUA));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface LNd998w {
        HTDmd eszJ2B0a(View view, HTDmd hTDmd, N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements LNd998w {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ boolean eLbhX59K;
        public final /* synthetic */ boolean eszJ2B0a;
        public final /* synthetic */ LNd998w zDWsfFRp;

        public MY3jR(boolean z10, boolean z11, boolean z12, LNd998w lNd998w) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
            this.eLbhX59K = z12;
            this.zDWsfFRp = lNd998w;
        }

        @Override // com.google.android.material.internal.ZKBAd.LNd998w
        public HTDmd eszJ2B0a(View view, HTDmd hTDmd, N1vNRFSd n1vNRFSd) {
            if (this.eszJ2B0a) {
                n1vNRFSd.zDWsfFRp += hTDmd.zPJpxWz();
            }
            boolean zYxejkub = ZKBAd.yxejkub(view);
            if (this.aXYSYCVY) {
                if (zYxejkub) {
                    n1vNRFSd.eLbhX59K += hTDmd.qLLw0g();
                } else {
                    n1vNRFSd.eszJ2B0a += hTDmd.qLLw0g();
                }
            }
            if (this.eLbhX59K) {
                if (zYxejkub) {
                    n1vNRFSd.eszJ2B0a += hTDmd.q1ORKN();
                } else {
                    n1vNRFSd.eLbhX59K += hTDmd.q1ORKN();
                }
            }
            n1vNRFSd.eszJ2B0a(view);
            LNd998w lNd998w = this.zDWsfFRp;
            return lNd998w != null ? lNd998w.eszJ2B0a(view, hTDmd, n1vNRFSd) : hTDmd;
        }
    }

    public static Rect aXYSYCVY(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, view2.getWidth() + i12, view2.getHeight() + i13);
    }

    public static float dUI84(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Rect eLbhX59K(View view) {
        return zDWsfFRp(view, 0);
    }

    public static void ivfTYNl(View view, AttributeSet attributeSet, int i10, int i11, LNd998w lNd998w) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, g13xi.VVpVRy.Insets, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.Insets_paddingBottomSystemWindowInsets, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.Insets_paddingLeftSystemWindowInsets, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.Insets_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        osx7Pl0E(view, new MY3jR(z10, z11, z12, lNd998w));
    }

    public static void jAM6dcNA(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.rtsRj(view, z10);
            }
        });
    }

    public static PorterDuff.Mode mTWLV(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static Integer oZ7qYn(View view) {
        ColorStateList colorStateListDUI84 = ojf0p.LNd998w.dUI84(view.getBackground());
        if (colorStateListDUI84 != null) {
            return Integer.valueOf(colorStateListDUI84.getDefaultColor());
        }
        return null;
    }

    public static void osx7Pl0E(View view, LNd998w lNd998w) {
        B7egvu.oG3PNj(view, new AAnYcst(lNd998w, new N1vNRFSd(B7egvu.gA0EO(view), view.getPaddingTop(), B7egvu.jdF33N(view), view.getPaddingBottom())));
        rJCQt16(view);
    }

    public static ItX6BnZf q1ORKN(View view) {
        if (view == null) {
            return null;
        }
        return new AliKj1I(view);
    }

    public static InputMethodManager qLLw0g(View view) {
        return (InputMethodManager) fc6oya3h.RFQ3AA8.q1ORKN(view.getContext(), InputMethodManager.class);
    }

    public static void rJCQt16(View view) {
        if (B7egvu.hOK23P5(view)) {
            B7egvu.e13FQ6(view);
        } else {
            view.addOnAttachStateChangeListener(new RFQ3AA8());
        }
    }

    public static ViewGroup rjljd6i(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static void rtsRj(View view, boolean z10) {
        PxxW8Q1 pxxW8Q1SgXstV;
        if (!z10 || (pxxW8Q1SgXstV = B7egvu.sgXstV(view)) == null) {
            qLLw0g(view).showSoftInput(view, 1);
        } else {
            pxxW8Q1SgXstV.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K());
        }
    }

    public static float uTIfLNK0(View view) {
        float fN84TFkA9 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fN84TFkA9 += B7egvu.n84TFkA9((View) parent);
        }
        return fN84TFkA9;
    }

    public static void uYRSwDm(View view, boolean z10) {
        PxxW8Q1 pxxW8Q1SgXstV;
        if (z10 && (pxxW8Q1SgXstV = B7egvu.sgXstV(view)) != null) {
            pxxW8Q1SgXstV.eszJ2B0a(HTDmd.VI3TfJlk.eLbhX59K());
            return;
        }
        InputMethodManager inputMethodManagerQLLw0g = qLLw0g(view);
        if (inputMethodManagerQLLw0g != null) {
            inputMethodManagerQLLw0g.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean yxejkub(View view) {
        return B7egvu.mK94T(view) == 1;
    }

    public static Rect zDWsfFRp(View view, int i10) {
        return new Rect(view.getLeft(), view.getTop() + i10, view.getRight(), view.getBottom() + i10);
    }

    public static ItX6BnZf zPJpxWz(View view) {
        return q1ORKN(rjljd6i(view));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class N1vNRFSd {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public N1vNRFSd(int i10, int i11, int i12, int i13) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
        }

        public void eszJ2B0a(View view) {
            B7egvu.gGesuy64(view, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public N1vNRFSd(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd.eszJ2B0a;
            this.aXYSYCVY = n1vNRFSd.aXYSYCVY;
            this.eLbhX59K = n1vNRFSd.eLbhX59K;
            this.zDWsfFRp = n1vNRFSd.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            B7egvu.e13FQ6(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
