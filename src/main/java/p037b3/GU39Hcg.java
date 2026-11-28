package p037b3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.UvR31Td;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.RFQ3AA8;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.layout.AL02fFI;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.node.W7Cnq5;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import fu36n3.HicDZW;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements UvR31Td {
        public final /* synthetic */ HicDZW eszJ2B0a;

        public MY3jR(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            Bitmap bitmap = (Bitmap) this.eszJ2B0a.aXYSYCVY().getValue();
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            this.eszJ2B0a.aXYSYCVY().setValue(null);
            this.eszJ2B0a.zDWsfFRp(null);
        }
    }

    public static final HicDZW dUI84(FjjWA4N fjjWA4N) {
        return (HicDZW) fjjWA4N.getValue();
    }

    public static final Unit oZ7qYn(FjjWA4N fjjWA4N, Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        zPJpxWz(fjjWA4N, Build.VERSION.SDK_INT >= 26 ? XR9Xco.eLbhX59K(it2) : XR9Xco.aXYSYCVY(it2));
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(FjjWA4N fjjWA4N, View view, HicDZW hicDZW) {
        HicDZW hicDZWDUI84 = dUI84(fjjWA4N);
        if (hicDZWDUI84 != null && hicDZWDUI84.uYRSwDm() != 0.0f && hicDZWDUI84.oZ7qYn() != 0.0f) {
            p037b3.MY3jR mY3jRUTIfLNK0 = uTIfLNK0(view, hicDZWDUI84);
            hicDZW.eLbhX59K().setValue(mY3jRUTIfLNK0);
            if (mY3jRUTIfLNK0 instanceof b3.MY3jR.RFQ3AA8) {
                hicDZW.aXYSYCVY().setValue(((b3.MY3jR.RFQ3AA8) mY3jRUTIfLNK0).eszJ2B0a());
            }
        }
        return Unit.INSTANCE;
    }

    public static final UvR31Td qLLw0g(final HicDZW hicDZW, final FjjWA4N fjjWA4N, final View view, O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        hicDZW.zDWsfFRp(new Function0() { // from class: b3.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.q1ORKN(fjjWA4N, view, hicDZW);
            }
        });
        return new MY3jR(hicDZW);
    }

    public static final Unit rjljd6i(JQAVH jqavh, HicDZW hicDZW, Function3 function3, int i10, int i11, SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, hicDZW, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final p037b3.MY3jR uTIfLNK0(View view, HicDZW bounds) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) bounds.uYRSwDm(), (int) bounds.oZ7qYn(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (Build.VERSION.SDK_INT >= 26) {
                Context context = view.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                PixelCopy.request(((Activity) context).getWindow(), TeLT1.eszJ2B0a(bounds), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: b3.W7Cnq5
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i10) {
                        GU39Hcg.uYRSwDm(i10);
                    }
                }, new Handler(Looper.getMainLooper()));
            } else {
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.translate(-bounds.rjljd6i(), -bounds.q1ORKN());
                view.draw(canvas);
                canvas.setBitmap(null);
            }
            return new b3.MY3jR.RFQ3AA8(bitmapCreateBitmap);
        } catch (Exception unused) {
            return p037b3.MY3jR.C0758MY3jR.eszJ2B0a;
        }
    }

    public static final void zPJpxWz(FjjWA4N fjjWA4N, HicDZW hicDZW) {
        fjjWA4N.setValue(hicDZW);
    }

    public static final void osx7Pl0E(JQAVH jqavh, final HicDZW screenshotState, final Function3 function3, SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(screenshotState, "screenshotState");
        Intrinsics.checkNotNullParameter(function3, cGjUweLtXwkulA.cpfFLtDKWuCEz);
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1319239838);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(screenshotState) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = JQAVH.eszJ2B0a;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1319239838, i12, -1, "com.paytm.android.chat.ui.utils.screenshot.ScreenshotBox (ScreenshotBox.kt:31)");
            }
            final View view = (View) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | sFMiYaMK94T.aNB31q(view);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: b3.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.qLLw0g(screenshotState, fjjWA4N, view, (O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV2, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(5004770);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: b3.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.oZ7qYn(fjjWA4N, (Jg4Z0Io9) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhEszJ2B0a = AL02fFI.eszJ2B0a(jqavh, (Function1) objSgXstV3);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            W7Cnq5.MY3jR mY3jR2 = W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            function3.invoke(Bv3FS.eszJ2B0a, sFMiYaMK94T, Integer.valueOf(6 | ((i12 >> 3) & 112)));
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        final JQAVH jqavh2 = jqavh;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: b3.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.rjljd6i(jqavh2, screenshotState, function3, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void uYRSwDm(int i10) {
    }
}
