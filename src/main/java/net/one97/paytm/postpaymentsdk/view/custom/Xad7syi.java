package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupCard;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupNote;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupRow;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentBreakupTone;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Xad7syi {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PaymentBreakupTone.values().length];
            try {
                iArr[PaymentBreakupTone.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentBreakupTone.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Unit bsO5Vo(String str, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rtsRj(str, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(PaymentBreakupNote paymentBreakupNote, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sMxPLer(paymentBreakupNote, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(final PaymentBreakupRow paymentBreakupRow, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1286431610);
        if ((i10 & 6) == 0) {
            i11 = i10 | ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(paymentBreakupRow) : sFMiYaMK94T.aNB31q(paymentBreakupRow) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1286431610, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupRowView (PaymentBreakupCardView.kt:184)");
            }
            Xc.W7Cnq5 w7Cnq5AXYSYCVY = Xc.HicDZW.aXYSYCVY();
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jNLC3lHE(context));
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_horizontal_inset, sFMiYaMK94T, 0), 0.0f, 2, null), "net.one97.paytm:id/paymentBreakupRow");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            String label = paymentBreakupRow.getLabel();
            String string = label != null ? StringsKt.trim((CharSequence) label).toString() : null;
            String str = string == null ? "" : string;
            String str2 = str;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(w7Cnq5AXYSYCVY.eszJ2B0a(), jAXYSYCVY, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, 0, 0, null, 16646140, null), sFMiYaMK94T, 0, 3120, 55292);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            String value = paymentBreakupRow.getValue();
            String string2 = value != null ? StringsKt.trim((CharSequence) value).toString() : null;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(string2 == null ? "" : string2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/paymentBreakupRowValue"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(w7Cnq5AXYSYCVY.egsKh(), jdF33N(paymentBreakupRow.getTone(), jAXYSYCVY, context), fxz8mb.XR9Xco.rjljd6i(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, 0, 0, null, 16646140, null), sFMiYa2, 48, 3072, 57340);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UhFXwfhx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.mK94T(paymentBreakupRow, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void eTQUrp(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1801341388);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1801341388, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupTagChip (PaymentBreakupCardView.kt:116)");
            }
            Xc.W7Cnq5 w7Cnq5AXYSYCVY = Xc.HicDZW.aXYSYCVY();
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            androidx.compose.ui.text.ZTkvew3 zTkvew3ZDWsfFRp = w7Cnq5AXYSYCVY.zDWsfFRp();
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_12dp, sFMiYaMK94T, 0))), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.yxejkub(context)), null, 2, null), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_10dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/paymentBreakupTag"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3ZDWsfFRp, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.akPTh9t(context)), fxz8mb.XR9Xco.rjljd6i(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0, 0, null, 16646140, null), sFMiYa2, i11 & 14, 3072, 57340);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Sk4GIh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.nyeBEo(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jAM6dcNA(String str, String str2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rJCQt16(str, str2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final long jdF33N(PaymentBreakupTone paymentBreakupTone, long j10, Context context) {
        int i10 = paymentBreakupTone == null ? -1 : MY3jR.eszJ2B0a[paymentBreakupTone.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? j10 : androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.wZvYQ(context));
        }
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.akPTh9t(context));
    }

    public static final Unit mK94T(PaymentBreakupRow paymentBreakupRow, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eImdmIyv(paymentBreakupRow, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        yxejkub(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(String str, Context context, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (!Intrinsics.areEqual(imageView.getTag(), str)) {
            imageView.setTag(str);
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null), imageView, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eTQUrp(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final ImageView oyaOvpOs(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ImageView imageView = new ImageView(ctx);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    public static final Unit q1ORKN(List list, PaymentBreakupNote paymentBreakupNote, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        qLLw0g(list, paymentBreakupNote, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final List list, final PaymentBreakupNote paymentBreakupNote, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(890244785);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(paymentBreakupNote) : sFMiYaMK94T.aNB31q(paymentBreakupNote) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(890244785, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupBody (PaymentBreakupCardView.kt:159)");
            }
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_row_spacing, sFMiYaMK94T, 0);
            float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_note_top_spacing, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1616636966);
            int i12 = 0;
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PaymentBreakupRow paymentBreakupRow = (PaymentBreakupRow) obj;
                sFMiYaMK94T.rJCQt16(-1616635688);
                if (i12 > 0) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fEszJ2B0a), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                eImdmIyv(paymentBreakupRow, sFMiYaMK94T, 0);
                i12 = i13;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1616630386);
            if (paymentBreakupNote != null) {
                sFMiYaMK94T.rJCQt16(-1616629884);
                if (!list.isEmpty()) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fEszJ2B0a2), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sMxPLer(paymentBreakupNote, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.IGWlX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Xad7syi.q1ORKN(list, paymentBreakupNote, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void rJCQt16(final String str, String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1265370222);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str3 = str2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1265370222, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupHeader (PaymentBreakupCardView.kt:78)");
            }
            Xc.W7Cnq5 w7Cnq5AXYSYCVY = Xc.HicDZW.aXYSYCVY();
            long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_horizontal_inset, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1951040091);
            if (str == null) {
                sFMiYa2 = sFMiYaMK94T;
                mY3jR = mY3jR2;
            } else {
                mY3jR = mY3jR2;
                androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eszJ2B0a(mY3jR2, 1.0f, false), "net.one97.paytm:id/paymentBreakupTitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(w7Cnq5AXYSYCVY.wtGiK9b(), jAXYSYCVY, fxz8mb.XR9Xco.rjljd6i(18), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(24), null, null, null, 0, 0, null, 16646140, null), sFMiYaMK94T, 0, 3120, 55292);
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1951020678);
            str3 = str2;
            if (str3 != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYa2, 0)), sFMiYa2, 0);
                eTQUrp(str3, sFMiYa2, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.MkXy0K3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.jAM6dcNA(str, str3, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void rtsRj(final String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-576388310);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-576388310, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupNoteIcon (PaymentBreakupCardView.kt:266)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(154164871);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.OTtpwH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Xad7syi.oyaOvpOs((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(154168716);
            boolean zANB31q = ((i11 & 14) == 4) | sFMiYaMK94T.aNB31q(context);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.QeEV5ji
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Xad7syi.n84TFkA9(str, context, (ImageView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            jqavh2 = jqavh;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavh2, (Function1) objSgXstV2, sFMiYaMK94T, (i11 & 112) | 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.S104V
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.bsO5Vo(str, jqavh2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    public static final void sMxPLer(final PaymentBreakupNote paymentBreakupNote, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String string;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-95452564);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(paymentBreakupNote) : sFMiYaMK94T.aNB31q(paymentBreakupNote) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-95452564, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupNoteView (PaymentBreakupCardView.kt:226)");
            }
            Xc.W7Cnq5 w7Cnq5AXYSYCVY = Xc.HicDZW.aXYSYCVY();
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            String iconUrl = paymentBreakupNote.getIconUrl();
            if (iconUrl == null || (string = StringsKt.trim((CharSequence) iconUrl).toString()) == null) {
                string = null;
            } else {
                if (!(string.length() > 0)) {
                    string = null;
                }
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            int i12 = Sk.RFQ3AA8.dimen_12dp;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 2, null);
            int i13 = Sk.RFQ3AA8.dimen_16dp;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhQ1ORKN, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0))), wtGiK9b(paymentBreakupNote.getTone(), context), null, 2, null), yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), "net.one97.paytm:id/paymentBreakupNote");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1328927846);
            if (string != null) {
                rtsRj(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_24dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/paymentBreakupNoteIcon"), sFMiYaMK94T, 0);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            String text = paymentBreakupNote.getText();
            String string2 = text != null ? StringsKt.trim((CharSequence) text).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(string2, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(w7Cnq5AXYSYCVY.eLbhX59K(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context)), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, 0, 0, null, 16646140, null), sFMiYa2, 0, 0, 65532);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Wl27nX2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.c1pvtY(paymentBreakupNote, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x015a  */
    /* JADX WARN: Code duplicated, block: B:88:0x015e  */
    /* JADX WARN: Code duplicated, block: B:91:0x017d  */
    /* JADX WARN: Code duplicated, block: B:93:0x018b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac  */
    public static final void uTIfLNK0(final PaymentBreakupCard card, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.ui.JQAVH jqavh3;
        String title;
        String string;
        String tag;
        String string2;
        List rows;
        List listEmptyList;
        PaymentBreakupNote note;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i13;
        List list;
        String text;
        boolean z10;
        String label;
        String value;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(card, "card");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1020808371);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(card) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = 2 & i11;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1020808371, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupCardView (PaymentBreakupCardView.kt:48)");
                }
                title = card.getTitle();
                if (title != null || (string = StringsKt.trim((CharSequence) title).toString()) == null || string.length() <= 0) {
                    string = null;
                }
                tag = card.getTag();
                if (tag != null || (string2 = StringsKt.trim((CharSequence) tag).toString()) == null || string2.length() <= 0) {
                    string2 = null;
                }
                rows = card.getRows();
                if (rows != null) {
                    listEmptyList = new ArrayList();
                    for (Object obj : rows) {
                        PaymentBreakupRow paymentBreakupRow = (PaymentBreakupRow) obj;
                        label = paymentBreakupRow.getLabel();
                        if ((label == null && !StringsKt.isBlank(label)) || ((value = paymentBreakupRow.getValue()) != null && !StringsKt.isBlank(value))) {
                            listEmptyList.add(obj);
                        }
                    }
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                note = card.getNote();
                if (note == null) {
                    note = null;
                } else {
                    text = note.getText();
                    if (text != null || StringsKt.isBlank(text)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        note = null;
                    }
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_corner_radius, sFMiYaMK94T, 0))), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.ceTXybVl()), null, 2, null), "net.one97.paytm:id/paymentBreakupCard");
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(975703126);
                if (string == null || string2 != null) {
                    i13 = 0;
                    rJCQt16(string, string2, sFMiYaMK94T, 0);
                } else {
                    i13 = 0;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(975706708);
                list = listEmptyList;
                if (!list.isEmpty()) {
                    yxejkub(sFMiYaMK94T, i13);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(975709273);
                if (list.isEmpty() || note != null) {
                    qLLw0g(listEmptyList, note, sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.CadWAic
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Xad7syi.uYRSwDm(card, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1020808371, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupCardView (PaymentBreakupCardView.kt:48)");
            }
            title = card.getTitle();
            if (title != null) {
                string = null;
            } else {
                string = null;
            }
            tag = card.getTag();
            if (tag != null) {
                string2 = null;
            } else {
                string2 = null;
            }
            rows = card.getRows();
            if (rows != null) {
                listEmptyList = new ArrayList();
                while (r9.hasNext()) {
                    PaymentBreakupRow paymentBreakupRow2 = (PaymentBreakupRow) obj;
                    label = paymentBreakupRow2.getLabel();
                    if (label == null) {
                    }
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            note = card.getNote();
            if (note == null) {
                note = null;
            } else {
                text = note.getText();
                if (text != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (z10) {
                    note = null;
                }
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_corner_radius, sFMiYaMK94T, 0))), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.ceTXybVl()), null, 2, null), "net.one97.paytm:id/paymentBreakupCard");
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(975703126);
            if (string == null) {
                i13 = 0;
                rJCQt16(string, string2, sFMiYaMK94T, 0);
            } else {
                i13 = 0;
                rJCQt16(string, string2, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975706708);
            list = listEmptyList;
            if (!list.isEmpty()) {
                yxejkub(sFMiYaMK94T, i13);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975709273);
            if (list.isEmpty()) {
                qLLw0g(listEmptyList, note, sFMiYaMK94T, 0);
            } else {
                qLLw0g(listEmptyList, note, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1020808371, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupCardView (PaymentBreakupCardView.kt:48)");
            }
            title = card.getTitle();
            if (title != null) {
                string = null;
            } else {
                string = null;
            }
            tag = card.getTag();
            if (tag != null) {
                string2 = null;
            } else {
                string2 = null;
            }
            rows = card.getRows();
            if (rows != null) {
                listEmptyList = new ArrayList();
                while (r9.hasNext()) {
                    PaymentBreakupRow paymentBreakupRow3 = (PaymentBreakupRow) obj;
                    label = paymentBreakupRow3.getLabel();
                    if (label == null) {
                    }
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            note = card.getNote();
            if (note == null) {
                note = null;
            } else {
                text = note.getText();
                if (text != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (z10) {
                    note = null;
                }
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.pps_payment_breakup_card_corner_radius, sFMiYaMK94T, 0))), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.ceTXybVl()), null, 2, null), "net.one97.paytm:id/paymentBreakupCard");
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(975703126);
            if (string == null) {
                i13 = 0;
                rJCQt16(string, string2, sFMiYaMK94T, 0);
            } else {
                i13 = 0;
                rJCQt16(string, string2, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975706708);
            list = listEmptyList;
            if (!list.isEmpty()) {
                yxejkub(sFMiYaMK94T, i13);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(975709273);
            if (list.isEmpty()) {
                qLLw0g(listEmptyList, note, sFMiYaMK94T, 0);
            } else {
                qLLw0g(listEmptyList, note, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.CadWAic
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Xad7syi.uYRSwDm(card, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(PaymentBreakupCard paymentBreakupCard, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(paymentBreakupCard, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final long wtGiK9b(PaymentBreakupTone paymentBreakupTone, Context context) {
        int i10 = paymentBreakupTone == null ? -1 : MY3jR.eszJ2B0a[paymentBreakupTone.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.uYRSwDm(context)) : androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.rjljd6i(context));
        }
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.yxejkub(context));
    }

    public static final void yxejkub(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1395098416);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1395098416, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.PaymentBreakupDivider (PaymentBreakupCardView.kt:141)");
            }
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(p205gl.O5Z56VT6.eszJ2B0a.jAM6dcNA((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()))), null, 2, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.B7jyquGm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Xad7syi.mTWLV(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
