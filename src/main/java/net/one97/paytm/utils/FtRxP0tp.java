package net.one97.paytm.utils;

import android.view.View;
import android.view.ViewGroup;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FtRxP0tp {
    public static final FtRxP0tp eszJ2B0a = new FtRxP0tp();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XaeRKn.values().length];
            try {
                iArr[XaeRKn.STATUS_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XaeRKn.NAVIGATION_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XaeRKn.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[XaeRKn.IME_NAVIGATION_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[XaeRKn.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final androidx.core.view.HTDmd dUI84(View v10, androidx.core.view.HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = windowInsets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = n1vNRFSdOsx7Pl0E.zDWsfFRp;
        v10.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public static final androidx.core.view.HTDmd oZ7qYn(View v10, androidx.core.view.HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = windowInsets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn() | androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        v10.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E.zDWsfFRp);
        return windowInsets;
    }

    public static final androidx.core.view.HTDmd osx7Pl0E(View v10, androidx.core.view.HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = windowInsets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.dUI84() | androidx.core.view.HTDmd.VI3TfJlk.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = n1vNRFSdOsx7Pl0E.aXYSYCVY;
        v10.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public static final androidx.core.view.HTDmd rjljd6i(View v10, androidx.core.view.HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = windowInsets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E() | androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = n1vNRFSdOsx7Pl0E.zDWsfFRp;
        v10.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public final void ivfTYNl(View view, XaeRKn systemBarInsetMode) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(systemBarInsetMode, "systemBarInsetMode");
        int i10 = MY3jR.eszJ2B0a[systemBarInsetMode.ordinal()];
        if (i10 == 1) {
            androidx.core.view.B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.utils.CuakH3s9
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view2, androidx.core.view.HTDmd hTDmd) {
                    return FtRxP0tp.osx7Pl0E(view2, hTDmd);
                }
            });
            return;
        }
        if (i10 == 2) {
            androidx.core.view.B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.utils.IJQvNt
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view2, androidx.core.view.HTDmd hTDmd) {
                    return FtRxP0tp.dUI84(view2, hTDmd);
                }
            });
            return;
        }
        if (i10 == 3) {
            androidx.core.view.B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.utils.D4KLUvX
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view2, androidx.core.view.HTDmd hTDmd) {
                    return FtRxP0tp.oZ7qYn(view2, hTDmd);
                }
            });
        } else if (i10 == 4) {
            androidx.core.view.B7egvu.oG3PNj(view, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.utils.KpPYc30
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view2, androidx.core.view.HTDmd hTDmd) {
                    return FtRxP0tp.rjljd6i(view2, hTDmd);
                }
            });
        } else if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
