package net.one97.paytm.nativesdk.common.compose;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.AL02fFI;
import androidx.compose.material.FsJiNjAN;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.GMtmhHQ;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.AXWzg4r;
import com.paytm.utility.imagelib.VVpVRy;
import fxz8mb.XR9Xco;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.theme.SafeColors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\n\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\f\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0013\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012\"\u001a\u0010\u0015\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u001a\u0010\u0017\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012\"\u001a\u0010\u0019\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012\"\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010 \u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f\"\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lkotlin/Function0;", "", "onShowOffers", "OfferSection", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "offer", "", "offerCount", "onClick", "BankOfferStrip", "(Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "BankOfferStripMultipleOffer", "(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "Lfxz8mb/GU39Hcg;", "OFFER_STRIP_SIDE_MARGIN", "F", "getOFFER_STRIP_SIDE_MARGIN", "()F", "OFFER_STRIP_PADDING", "getOFFER_STRIP_PADDING", "OFFER_STRIP_HEIGHT", "getOFFER_STRIP_HEIGHT", "OFFER_STRIP_CORNER_RADIUS", "getOFFER_STRIP_CORNER_RADIUS", "OFFER_STRIP_ICON_SIZE", "getOFFER_STRIP_ICON_SIZE", "Lfxz8mb/Jg4Z0Io9;", "OFFER_STRIP_TEXT_SIZE", "J", "getOFFER_STRIP_TEXT_SIZE", "()J", "OFFER_STRIP_LINE_HEIGHT", "getOFFER_STRIP_LINE_HEIGHT", "Landroidx/compose/ui/text/ZTkvew3;", "offerStripTextStyle", "Landroidx/compose/ui/text/ZTkvew3;", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BankOfferStripKt {
    private static final long OFFER_STRIP_LINE_HEIGHT;
    private static final float OFFER_STRIP_PADDING;
    private static final float OFFER_STRIP_SIDE_MARGIN;
    private static final long OFFER_STRIP_TEXT_SIZE;
    private static final ZTkvew3 offerStripTextStyle;
    private static final float OFFER_STRIP_HEIGHT = fxz8mb.GU39Hcg.qLLw0g(44);
    private static final float OFFER_STRIP_CORNER_RADIUS = fxz8mb.GU39Hcg.qLLw0g(24);
    private static final float OFFER_STRIP_ICON_SIZE = fxz8mb.GU39Hcg.qLLw0g(20);

    static {
        float f10 = 12;
        OFFER_STRIP_SIDE_MARGIN = fxz8mb.GU39Hcg.qLLw0g(f10);
        OFFER_STRIP_PADDING = fxz8mb.GU39Hcg.qLLw0g(f10);
        long jRjljd6i = XR9Xco.rjljd6i(14);
        OFFER_STRIP_TEXT_SIZE = jRjljd6i;
        long jRjljd6i2 = XR9Xco.rjljd6i(20);
        OFFER_STRIP_LINE_HEIGHT = jRjljd6i2;
        offerStripTextStyle = new ZTkvew3(0L, jRjljd6i, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jRjljd6i2, null, new GMtmhHQ(false), new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15073277, null);
    }

    public static final void BankOfferStrip(final PaymentOffer paymentOffer, final int i10, final Function0<Unit> onClick, SFMiYa sFMiYa, final int i11) {
        int i12;
        SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(319961297);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(paymentOffer) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(319961297, i12, -1, "net.one97.paytm.nativesdk.common.compose.BankOfferStrip (BankOfferStrip.kt:106)");
            }
            if (paymentOffer == null) {
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.compose.LNd998w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BankOfferStripKt.BankOfferStrip$lambda$3(paymentOffer, i10, onClick, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (i10 > 1) {
                sFMiYaMK94T.rJCQt16(2131320825);
                sFMiYaMK94T.rJCQt16(484395825);
                boolean z10 = (i12 & 896) == 256;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.compose.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BankOfferStripKt.BankOfferStrip$lambda$5$lambda$4(onClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                BankOfferStripMultipleOffer(i10, (Function0) objSgXstV, sFMiYaMK94T, (i12 >> 3) & 14);
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYaMK94T.rJCQt16(2131470462);
                JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
                JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                float f10 = OFFER_STRIP_SIDE_MARGIN;
                float f11 = 8;
                JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.qLLw0g(Db8eU7XV.uTIfLNK0(jqavhOZ7qYn, f10, fxz8mb.GU39Hcg.qLLw0g(f11), f10, fxz8mb.GU39Hcg.qLLw0g(0)), OFFER_STRIP_HEIGHT, 0.0f, 2, null), r11p5ikb.GU39Hcg.ivfTYNl(OFFER_STRIP_CORNER_RADIUS));
                SafeColors safeColors = SafeColors.INSTANCE;
                JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null);
                sFMiYaMK94T.rJCQt16(484411281);
                boolean z11 = (i12 & 896) == 256;
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV2 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.compose.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BankOfferStripKt.BankOfferStrip$lambda$7$lambda$6(onClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, (Function0) objSgXstV2, 7, null), OFFER_STRIP_PADDING);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, OFFER_STRIP_ICON_SIZE);
                sFMiYaMK94T.rJCQt16(-997774365);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                SFMiYa.MY3jR mY3jR4 = SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.common.compose.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BankOfferStripKt.BankOfferStrip$lambda$14$lambda$10$lambda$9((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function1 = (Function1) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-997761405);
                boolean zANB31q = sFMiYaMK94T.aNB31q(paymentOffer);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.nativesdk.common.compose.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BankOfferStripKt.BankOfferStrip$lambda$14$lambda$12$lambda$11(paymentOffer, (ImageView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhJAM6dcNA, (Function1) objSgXstV4, sFMiYaMK94T, 54, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
                UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                String titleRegional = paymentOffer.getOffer().getTitleRegional();
                String str = titleRegional == null ? "" : titleRegional;
                AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
                int i13 = AL02fFI.aXYSYCVY;
                ZTkvew3 zTkvew3ZDWsfFRp = aL02fFI.eLbhX59K(sFMiYaMK94T, i13).zDWsfFRp();
                ZTkvew3 zTkvew3 = offerStripTextStyle;
                ZTkvew3 zTkvew3MyMyVU = zTkvew3ZDWsfFRp.myMyVU(zTkvew3);
                long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong, sFMiYaMK94T, 384);
                AXWzg4r.MY3jR mY3jR5 = AXWzg4r.eszJ2B0a;
                int iAXYSYCVY = mY3jR5.aXYSYCVY();
                ZKBAd.MY3jR mY3jR6 = ZKBAd.vo5p9AUA;
                HTDmd.aXYSYCVY(str, null, jM1963colorwmQWz5c, 0L, null, mY3jR6.osx7Pl0E(), null, 0L, null, null, 0L, iAXYSYCVY, false, 2, 0, null, zTkvew3MyMyVU, sFMiYaMK94T, 196608, 3120, 55258);
                sFMiYaMK94T.rJCQt16(-491105882);
                String textRegional = paymentOffer.getOffer().getTextRegional();
                if (textRegional == null || textRegional.length() == 0) {
                    sFMiYa2 = sFMiYaMK94T;
                } else {
                    String textRegional2 = paymentOffer.getOffer().getTextRegional();
                    if (textRegional2 == null) {
                        textRegional2 = "";
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(textRegional2, null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384), 0L, null, mY3jR6.osx7Pl0E(), null, 0L, null, null, 0L, mY3jR5.aXYSYCVY(), false, 2, 0, null, aL02fFI.eLbhX59K(sFMiYaMK94T, i13).zDWsfFRp().myMyVU(zTkvew3), sFMiYa2, 196608, 3120, 55258);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.compose.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BankOfferStripKt.BankOfferStrip$lambda$15(paymentOffer, i10, onClick, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView BankOfferStrip$lambda$14$lambda$10$lambda$9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStrip$lambda$14$lambda$12$lambda$11(PaymentOffer paymentOffer, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), paymentOffer.getOffer().getIcon(), null, 2, null), imageView, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStrip$lambda$15(PaymentOffer paymentOffer, int i10, Function0 function0, int i11, SFMiYa sFMiYa, int i12) {
        BankOfferStrip(paymentOffer, i10, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStrip$lambda$3(PaymentOffer paymentOffer, int i10, Function0 function0, int i11, SFMiYa sFMiYa, int i12) {
        BankOfferStrip(paymentOffer, i10, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStrip$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStrip$lambda$7$lambda$6(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void BankOfferStripMultipleOffer(final int i10, final Function0<Unit> onClick, SFMiYa sFMiYa, final int i11) {
        int i12;
        String string;
        String string2;
        SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(991879743);
        if ((i11 & 6) == 0) {
            i12 = i11 | (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(991879743, i12, -1, "net.one97.paytm.nativesdk.common.compose.BankOfferStripMultipleOffer (BankOfferStrip.kt:170)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
            JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            float f10 = OFFER_STRIP_SIDE_MARGIN;
            float f11 = 8;
            JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Db8eU7XV.uTIfLNK0(jqavhOZ7qYn, f10, fxz8mb.GU39Hcg.qLLw0g(f11), f10, fxz8mb.GU39Hcg.qLLw0g(0)), OFFER_STRIP_HEIGHT), r11p5ikb.GU39Hcg.ivfTYNl(OFFER_STRIP_CORNER_RADIUS));
            SafeColors safeColors = SafeColors.INSTANCE;
            JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null);
            sFMiYaMK94T.rJCQt16(1401335093);
            boolean z10 = (i12 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.compose.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BankOfferStripKt.BankOfferStripMultipleOffer$lambda$17$lambda$16(onClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, (Function0) objSgXstV, 7, null), OFFER_STRIP_PADDING);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR2.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null);
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_offer_icon_new, sFMiYaMK94T, 0);
            float f12 = OFFER_STRIP_ICON_SIZE;
            O0DWnU.eszJ2B0a(lNd998wELbhX59K, "Offers", Wg91SLQ.jAM6dcNA(mY3jR, f12), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            Context activity = ViewKeyboardUtils.getActivity(context);
            if (activity == null || (string = activity.getString(R.string.pg_exclusive_offer_text, Integer.valueOf(i10))) == null) {
                string = "";
            }
            AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
            int i13 = AL02fFI.aXYSYCVY;
            ZTkvew3 zTkvew3ZDWsfFRp = aL02fFI.eLbhX59K(sFMiYaMK94T, i13).zDWsfFRp();
            ZTkvew3 zTkvew3 = offerStripTextStyle;
            ZTkvew3 zTkvew3MyMyVU = zTkvew3ZDWsfFRp.myMyVU(zTkvew3);
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong, sFMiYaMK94T, 384);
            ZKBAd.MY3jR mY3jR4 = ZKBAd.vo5p9AUA;
            HTDmd.aXYSYCVY(string, null, jM1963colorwmQWz5c, 0L, null, mY3jR4.oZ7qYn(), null, 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3MyMyVU, sFMiYaMK94T, 196608, 3120, 55258);
            sFMiYaMK94T.dUI84();
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            Context activity2 = ViewKeyboardUtils.getActivity(context);
            if (activity2 == null || (string2 = activity2.getString(R.string.pg_view_all)) == null) {
                string2 = "View All";
            }
            String str = string2;
            ZTkvew3 zTkvew3MyMyVU2 = aL02fFI.eLbhX59K(sFMiYaMK94T, i13).zDWsfFRp().myMyVU(zTkvew3);
            int i14 = Kc.AAnYcst.textPrimaryMedium;
            int i15 = R.color.pg_text_primary_medium;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str, Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), safeColors.m1963colorwmQWz5c(i14, i15, sFMiYaMK94T, 384), 0L, null, mY3jR4.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3MyMyVU2, sFMiYa2, 196656, 3072, 57304);
            FsJiNjAN.aXYSYCVY(z5w1aoe.XbU7b.eszJ2B0a(y6ckw.MY3jR.eszJ2B0a.eszJ2B0a()), "View all offers", Wg91SLQ.jAM6dcNA(mY3jR, f12), safeColors.m1963colorwmQWz5c(i14, i15, sFMiYa2, 384), sFMiYa2, 432, 0);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.compose.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BankOfferStripKt.BankOfferStripMultipleOffer$lambda$21(i10, onClick, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStripMultipleOffer$lambda$17$lambda$16(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOfferStripMultipleOffer$lambda$21(int i10, Function0 function0, int i11, SFMiYa sFMiYa, int i12) {
        BankOfferStripMultipleOffer(i10, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final void OfferSection(final Function0<Unit> onShowOffers, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(onShowOffers, "onShowOffers");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1703840719);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(onShowOffers) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1703840719, i11, -1, "net.one97.paytm.nativesdk.common.compose.OfferSection (BankOfferStrip.kt:75)");
            }
            sFMiYaMK94T.rJCQt16(871094091);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(871096826);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new BankOfferStripKt$OfferSection$1$1(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            List list = (List) fjjWA4N.getValue();
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                BankOfferStrip((PaymentOffer) CollectionsKt.first(list), list.size(), onShowOffers, sFMiYaMK94T, (i11 << 6) & 896);
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.compose.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BankOfferStripKt.OfferSection$lambda$2(onShowOffers, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferSection$lambda$2(Function0 function0, int i10, SFMiYa sFMiYa, int i11) {
        OfferSection(function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final float getOFFER_STRIP_CORNER_RADIUS() {
        return OFFER_STRIP_CORNER_RADIUS;
    }

    public static final float getOFFER_STRIP_HEIGHT() {
        return OFFER_STRIP_HEIGHT;
    }

    public static final float getOFFER_STRIP_ICON_SIZE() {
        return OFFER_STRIP_ICON_SIZE;
    }

    public static final long getOFFER_STRIP_LINE_HEIGHT() {
        return OFFER_STRIP_LINE_HEIGHT;
    }

    public static final float getOFFER_STRIP_PADDING() {
        return OFFER_STRIP_PADDING;
    }

    public static final float getOFFER_STRIP_SIDE_MARGIN() {
        return OFFER_STRIP_SIDE_MARGIN;
    }

    public static final long getOFFER_STRIP_TEXT_SIZE() {
        return OFFER_STRIP_TEXT_SIZE;
    }
}
