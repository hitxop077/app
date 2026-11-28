package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.ANa7XE;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements HicDZW {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final azd8af.Lx1jI aXYSYCVY;
    public final boolean eLbhX59K;
    public final VI3TfJlk eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final W7Cnq5 invoke() {
            float fOZ7qYn;
            float fOsx7Pl0E;
            int iRoundToInt;
            int iRoundToInt2;
            p090cr.W7Cnq5 w7Cnq5Source = JmXmcSi.this.eszJ2B0a.source();
            try {
                sa7qfgf.GU39Hcg gU39HcgQ1ORKN = sa7qfgf.GU39Hcg.q1ORKN(w7Cnq5Source.cSLNcU());
                CloseableKt.closeFinally(w7Cnq5Source, null);
                RectF rectFDUI84 = gU39HcgQ1ORKN.dUI84();
                if (!JmXmcSi.this.osx7Pl0E() || rectFDUI84 == null) {
                    fOZ7qYn = gU39HcgQ1ORKN.oZ7qYn();
                    fOsx7Pl0E = gU39HcgQ1ORKN.osx7Pl0E();
                } else {
                    fOZ7qYn = rectFDUI84.width();
                    fOsx7Pl0E = rectFDUI84.height();
                }
                JmXmcSi jmXmcSi = JmXmcSi.this;
                Pair pairIvfTYNl = jmXmcSi.ivfTYNl(fOZ7qYn, fOsx7Pl0E, jmXmcSi.aXYSYCVY.uYRSwDm());
                float fFloatValue = ((Number) pairIvfTYNl.component1()).floatValue();
                float fFloatValue2 = ((Number) pairIvfTYNl.component2()).floatValue();
                if (fOZ7qYn <= 0.0f || fOsx7Pl0E <= 0.0f) {
                    iRoundToInt = MathKt.roundToInt(fFloatValue);
                    iRoundToInt2 = MathKt.roundToInt(fFloatValue2);
                } else {
                    float fZDWsfFRp = GU39Hcg.zDWsfFRp(fOZ7qYn, fOsx7Pl0E, fFloatValue, fFloatValue2, JmXmcSi.this.aXYSYCVY.uYRSwDm());
                    iRoundToInt = (int) (fZDWsfFRp * fOZ7qYn);
                    iRoundToInt2 = (int) (fZDWsfFRp * fOsx7Pl0E);
                }
                if (rectFDUI84 == null && fOZ7qYn > 0.0f && fOsx7Pl0E > 0.0f) {
                    gU39HcgQ1ORKN.c1pvtY(0.0f, 0.0f, fOZ7qYn, fOsx7Pl0E);
                }
                gU39HcgQ1ORKN.eImdmIyv("100%");
                gU39HcgQ1ORKN.sMxPLer("100%");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, coil.util.JQAVH.zDWsfFRp(JmXmcSi.this.aXYSYCVY.osx7Pl0E()));
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                String strEszJ2B0a = azd8af.VI3TfJlk.eszJ2B0a(JmXmcSi.this.aXYSYCVY.q1ORKN());
                gU39HcgQ1ORKN.jAM6dcNA(new Canvas(bitmapCreateBitmap), strEszJ2B0a != null ? new sa7qfgf.W7Cnq5().eszJ2B0a(strEszJ2B0a) : null);
                return new W7Cnq5(new BitmapDrawable(JmXmcSi.this.aXYSYCVY.dUI84().getResources(), bitmapCreateBitmap), true);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(w7Cnq5Source, th2);
                    throw th3;
                }
            }
        }
    }

    public JmXmcSi(VI3TfJlk vI3TfJlk, azd8af.Lx1jI lx1jI, boolean z10) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = z10;
    }

    @Override // coil.decode.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        return ANa7XE.eLbhX59K(null, new RFQ3AA8(), continuation, 1, null);
    }

    public final Pair ivfTYNl(float f10, float f11, l2hxr7s.W7Cnq5 w7Cnq5) {
        if (!l2hxr7s.AAnYcst.eszJ2B0a(this.aXYSYCVY.yxejkub())) {
            l2hxr7s.GU39Hcg gU39HcgYxejkub = this.aXYSYCVY.yxejkub();
            return TuplesKt.to(Float.valueOf(coil.util.JQAVH.eLbhX59K(gU39HcgYxejkub.eszJ2B0a(), w7Cnq5)), Float.valueOf(coil.util.JQAVH.eLbhX59K(gU39HcgYxejkub.aXYSYCVY(), w7Cnq5)));
        }
        if (f10 <= 0.0f) {
            f10 = 512.0f;
        }
        if (f11 <= 0.0f) {
            f11 = 512.0f;
        }
        return TuplesKt.to(Float.valueOf(f10), Float.valueOf(f11));
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW.MY3jR {
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public final boolean aXYSYCVY(coil.fetch.VVpVRy vVpVRy) {
            return Intrinsics.areEqual(vVpVRy.aXYSYCVY(), "image/svg+xml") || AXWzg4r.eszJ2B0a(GU39Hcg.eszJ2B0a, vVpVRy.eLbhX59K().source());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
        }

        @Override // coil.decode.HicDZW.MY3jR
        public HicDZW eszJ2B0a(coil.fetch.VVpVRy vVpVRy, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            if (aXYSYCVY(vVpVRy)) {
                return new JmXmcSi(vVpVRy.eLbhX59K(), lx1jI, this.eszJ2B0a);
            }
            return null;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public /* synthetic */ AAnYcst(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10);
        }
    }
}
