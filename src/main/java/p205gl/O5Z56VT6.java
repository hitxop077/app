package p205gl;

import Kc.AAnYcst;
import Kc.N1vNRFSd;
import Sk.LNd998w;
import Yc.XbU7b;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.widget.W7Cnq5;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final int cn2fu() {
        return 0;
    }

    public static final int qCP0O() {
        return -1;
    }

    public static final int rJCQt16() {
        return SFMiYa.QR_KEY_BLACK;
    }

    public final int aNB31q() {
        return Color.parseColor("#00AA00");
    }

    public final void aXYSYCVY(ImageView logoView, Context context) {
        Intrinsics.checkNotNullParameter(logoView, "logoView");
        Intrinsics.checkNotNullParameter(context, "context");
        W7Cnq5.eLbhX59K(logoView, null);
        logoView.setImageResource(d3penA());
    }

    public final int akPTh9t(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textPositiveStrong, Color.parseColor("#21C179"));
    }

    public final int baBvqf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textUniversalInverseStrong, gbFHS2());
    }

    public final int bsO5Vo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.brandPrimaryStrong, Color.parseColor("#00B8F5"));
    }

    public final int bzHsCEa(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textNeutralMedium, gbFHS2());
    }

    public final int c1pvtY(int i10, float f10) {
        return Color.argb((int) (RangesKt.coerceIn(f10, 0.0f, 1.0f) * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    public final int ceTXybVl() {
        return Color.parseColor(z3luKc() ? "#252729" : "#F5F8FA");
    }

    public final int d3penA() {
        return z3luKc() ? N1vNRFSd.ic_paytm_inverse : N1vNRFSd.ic_paytm;
    }

    public final int dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNeutralStrong, gbFHS2());
    }

    public final int dhljW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textPrimaryVariant, gbFHS2());
    }

    public final int eImdmIyv() {
        return Color.parseColor("#1AB2EAFC");
    }

    public final void eLbhX59K(View overlay, Context context) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(context, "context");
        overlay.setBackground(supclA(context));
    }

    public final int eTQUrp() {
        return Color.argb(64, 0, 124, 233);
    }

    public final int egsKh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RFQ3AA8.eLbhX59K(context, z3luKc() ? Sk.AAnYcst.green_success : Sk.AAnYcst.pps_paid_successfully_green);
    }

    public final void eszJ2B0a(View lightStripe, View darkStripe, Context context) {
        Intrinsics.checkNotNullParameter(lightStripe, "lightStripe");
        Intrinsics.checkNotNullParameter(darkStripe, "darkStripe");
        Intrinsics.checkNotNullParameter(context, "context");
        lightStripe.setBackgroundColor(n84TFkA9(context));
        darkStripe.setBackgroundColor(sMxPLer(context));
    }

    public final int f4bPf(Context context, TransactionStatus transactionStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = transactionStatus == null ? -1 : MY3jR.eszJ2B0a[transactionStatus.ordinal()];
        if (i10 == 1) {
            return m7KrVcu(context);
        }
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            return rjljd6i(context);
        }
        return i10 != 5 ? m7KrVcu(context) : ivfTYNl(context);
    }

    public final boolean fIz14cTt() {
        return !z3luKc();
    }

    public final int fk0tr(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.iconNeutralStrong, gbFHS2());
    }

    public final int gA0EO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.iconNeutralModerate, gbFHS2());
    }

    public final int gOqrBax(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textNeutralInverse, gbFHS2());
    }

    public final int gbFHS2() {
        return z3luKc() ? qCP0O() : rJCQt16();
    }

    public final int hOK23P5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sVizei(context);
    }

    public final int htsFy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textPrimaryStrong, gbFHS2());
    }

    public final int ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNegativeWeak, gbFHS2());
    }

    public final int jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.borderNeutralWeak, gbFHS2());
    }

    public final int jNLC3lHE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textNeutralModerate, gbFHS2());
    }

    public final int jdF33N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.iconNeutralMedium, gbFHS2());
    }

    public final int kOOHmYh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textNeutralStrong, gbFHS2());
    }

    public final int m7KrVcu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.surface2, gbFHS2());
    }

    public final int mK94T() {
        return Color.argb(26, 0, 124, 233);
    }

    public final int mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundPrimaryStrong, gbFHS2());
    }

    public final int myMyVU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sVizei(context);
    }

    public final int n84TFkA9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return bsO5Vo(context);
    }

    public final int nyeBEo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RFQ3AA8.eLbhX59K(context, Sk.AAnYcst.pps_emi_chip_success_surface);
    }

    public final int oFBLnx7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textUniversalStrong, gbFHS2());
    }

    public final int oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNoticeStrong, gbFHS2());
    }

    public final int oqgjooY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textPrimaryMedium, gbFHS2());
    }

    public final int osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNeutralInverse, gbFHS2());
    }

    public final int oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.borderPrimaryStrong, gbFHS2());
    }

    public final int pXVfQS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textUniversalDark, gbFHS2());
    }

    public final int q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundOffset2Medium, gbFHS2());
    }

    public final int qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundOffset1Weak, gbFHS2());
    }

    public final int rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNoticeWeak, Color.parseColor("#FFF8E1"));
    }

    public final int rrOpSI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.surface4, gbFHS2());
    }

    public final int rtsRj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.borderOffset2Medium, gbFHS2());
    }

    public final int sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.brandSecondaryStrong, gbFHS2());
    }

    public final int sVizei(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.surface1, gbFHS2());
    }

    public final Drawable sgXstV(Context context) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context, LNd998w.bg_pps_primary_white_btn_no_stroke);
        Drawable drawableMutate = (drawableOsx7Pl0E == null || (constantState = drawableOsx7Pl0E.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate();
        if (drawableMutate == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (drawableMutate instanceof GradientDrawable) {
            ((GradientDrawable) drawableMutate).setColor(uYRSwDm(context));
        }
        return drawableMutate;
    }

    public final Drawable supclA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z3luKc()) {
            Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context, LNd998w.pps_toolbar_scroll_fade_gradient);
            if (drawableOsx7Pl0E != null) {
                return drawableOsx7Pl0E;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        int iSVizei = sVizei(context);
        if (Build.VERSION.SDK_INT < 29) {
            Drawable drawableOsx7Pl0E2 = RFQ3AA8.osx7Pl0E(context, LNd998w.pps_toolbar_scroll_fade_gradient_dark);
            if (drawableOsx7Pl0E2 != null) {
                return drawableOsx7Pl0E2;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        O5Z56VT6 o5z56vt6 = eszJ2B0a;
        gradientDrawable.setColors(new int[]{o5z56vt6.c1pvtY(iSVizei, 1.0f), o5z56vt6.c1pvtY(iSVizei, 1.0f), o5z56vt6.c1pvtY(iSVizei, 0.9f), o5z56vt6.c1pvtY(iSVizei, 0.7f), o5z56vt6.c1pvtY(iSVizei, 0.0f)}, new float[]{0.0f, 0.191f, 0.722f, 0.856f, 1.0f});
        return gradientDrawable;
    }

    public final int uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundOffset2Strong, gbFHS2());
    }

    public final int uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundOffset2Weak, gbFHS2());
    }

    public final int wZvYQ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textNoticeStrong, gbFHS2());
    }

    public final int wtGiK9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.iconNeutralInverse, gbFHS2());
    }

    public final int ydGaB1bU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return myMyVU(context);
    }

    public final int yiLiUsMh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return rrOpSI(context);
    }

    public final int yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundPositiveWeak, gbFHS2());
    }

    public final boolean z3luKc() {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        return boolAkPTh9t.booleanValue();
    }

    public final int zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundNegativeStrong, gbFHS2());
    }

    public final int zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.backgroundOffset1Medium, gbFHS2());
    }

    public final int zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a(context, AAnYcst.textUniversalLight, gbFHS2());
    }
}
