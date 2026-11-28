package net.one97.paytm.nativesdk.common.view;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferUiState;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\u001aM\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0012\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\"\u0010#\u001a%\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b%\u0010&\u001a%\u0010'\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b'\u0010(\u001a-\u0010)\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0003¢\u0006\u0004\b+\u0010#\u001a\u000f\u0010,\u001a\u00020\u0003H\u0003¢\u0006\u0004\b,\u0010\u0019\u001a\u000f\u0010-\u001a\u00020\u0003H\u0003¢\u0006\u0004\b-\u0010\u0019\u001a\u000f\u0010.\u001a\u00020\u0003H\u0003¢\u0006\u0004\b.\u0010\u0019\u001a\u000f\u0010/\u001a\u00020\u0003H\u0003¢\u0006\u0004\b/\u0010\u0019\u001a\u000f\u00100\u001a\u00020\u0003H\u0003¢\u0006\u0004\b0\u0010\u0019\u001a\u000f\u00101\u001a\u00020\u0003H\u0003¢\u0006\u0004\b1\u0010\u0019\u001a\u000f\u00102\u001a\u00020\u0003H\u0003¢\u0006\u0004\b2\u0010\u0019\u001a\u000f\u00103\u001a\u00020\u0003H\u0003¢\u0006\u0004\b3\u0010\u0019\u001a\u000f\u00104\u001a\u00020\u0003H\u0003¢\u0006\u0004\b4\u0010\u0019¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;", "uiState", "Lkotlin/Function0;", "", "onInfoIconClick", "Lkotlin/Function1;", "", "onTncClick", "onItemWiseDiscountViewClick", "ChargesAndOfferDetailScreen", "(Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "msg", "LoaderRow", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", p497q7.SFMiYa.INTENT_OFFER_LIST, "onItemWiseViewClick", "MultiOfferList", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "offer", "onViewClick", "OfferRow", "(Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "OfferSeparator", "(Landroidx/compose/runtime/SFMiYa;I)V", "", "iconRes", "", "isError", "CashbackOfferRow", "(Ljava/lang/String;IZLandroidx/compose/runtime/SFMiYa;I)V", "label", "amount", "DiscountOfferRow", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "text", "DiscountAppliedStrip", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "FeesDetailCard", "(Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "FeeRow", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "DiscountRow", "PreviewLoader", "PreviewCashback", "PreviewPromoError", "PreviewAllFees", "PreviewVoucherAppliedOffers", "PreviewSingleVoucherOffer", "PreviewNonVoucherMultiOffer", "PreviewNonVoucherDiscountOnly", "PreviewItemWiseDiscountStrip", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChargesAndOfferDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void CashbackOfferRow(String str, final int i10, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str2 = str;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-431986920);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str2) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-431986920, i12, -1, "net.one97.paytm.nativesdk.common.view.CashbackOfferRow (ChargesAndOfferDetailScreen.kt:321)");
            }
            if (z10) {
                sFMiYaMK94T.rJCQt16(1603167089);
                androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
                SafeColors safeColors = SafeColors.INSTANCE;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhUYRSwDm, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(str2, null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, (i12 & 14) | 3072, 0, 131058);
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
                str2 = str;
            } else {
                sFMiYaMK94T.rJCQt16(1603746169);
                SafeColors safeColors2 = SafeColors.INSTANCE;
                int i13 = Kc.AAnYcst.textPositiveStrong;
                int i14 = R.color.pg_text_positive_strong;
                long jM1963colorwmQWz5c = safeColors2.m1963colorwmQWz5c(i13, i14, sFMiYaMK94T, 384);
                long jM1963colorwmQWz5c2 = safeColors2.m1963colorwmQWz5c(i13, i14, sFMiYaMK94T, 384);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 8;
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), safeColors2.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR3.rjljd6i(), sFMiYaMK94T, 48);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2093247761);
                if (i10 != 0) {
                    androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c2, r11p5ikb.GU39Hcg.oZ7qYn());
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                    int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
                    Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_tick_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), safeColors2.m1963colorwmQWz5c(Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
                    sFMiYaMK94T.dUI84();
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                str2 = str;
                HTDmd.aXYSYCVY(str2, null, jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, (i12 & 14) | 199680, 0, 131026);
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.AliKj1I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.CashbackOfferRow$lambda$35(str2, i10, z10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CashbackOfferRow$lambda$35(String str, int i10, boolean z10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        CashbackOfferRow(str, i10, z10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0362  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145  */
    /* JADX WARN: Code duplicated, block: B:81:0x0164  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:86:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0311  */
    /* JADX WARN: Code duplicated, block: B:97:0x0356  */
    public static final void ChargesAndOfferDetailScreen(final ChargesAndOfferUiState uiState, Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0<Unit> function3;
        int i13;
        Function1<? super String, Unit> function4;
        int i14;
        int i15;
        Function0<Unit> function5;
        int i16;
        final Function0<Unit> function6;
        final Function1<? super String, Unit> function7;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean z10;
        final Function0<Unit> function8;
        final Function1<? super String, Unit> function9;
        final Function0<Unit> function10;
        Object objSgXstV;
        Object objSgXstV2;
        Object objSgXstV3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1632673705);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(uiState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                function3 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    function4 = function1;
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        function5 = function2;
                        if (sFMiYaMK94T.aNB31q(function5)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(1891929994);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function6 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function6 = function3;
                        }
                        if (i13 != 0) {
                            sFMiYaMK94T.rJCQt16(1891931242);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            function7 = (Function1) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function7 = function4;
                        }
                        if (i15 != 0) {
                            sFMiYaMK94T.rJCQt16(1891932842);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function5 = (Function0) objSgXstV;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                        }
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                        function2AXYSYCVY = mY3jR.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        final Function0<Unit> function11 = function5;
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                                }
                                ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                                }
                                ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function11, sFMiYa2, 0, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                                }
                                ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                                }
                                ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function11, sFMiYa2, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                                }
                                ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                                }
                                ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        if (uiState.isDetailCardVisible() || !(uiState.isPlatformFeeVisible() || uiState.isConvenienceFeeVisible() || uiState.isDiscountVisible())) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                invoke(jqavh, sFMiYa2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                                }
                                ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function8 = function6;
                        function9 = function7;
                        function10 = function11;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        function8 = function3;
                        function9 = function4;
                        function10 = function5;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                function5 = function2;
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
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
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function12 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function12, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function12, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function12;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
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
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function13 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function13, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function13, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function13;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            function4 = function1;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    function5 = function2;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                    function2AXYSYCVY = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function14 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function14, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function14, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function14;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function15 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function15, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function15, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function15;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function5 = function2;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function16 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function16, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function16, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function16;
            } else {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function17 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function17, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function17, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function17;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        function3 = function0;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                function4 = function1;
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    function5 = function2;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i12 & 1171) == 1170) {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn8 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR8.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a8, mY3jR8.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR8.dUI84());
                    function2AXYSYCVY = mY3jR8.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR8.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt13 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function18 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function18, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function18, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt13, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function18;
                } else {
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(1891929994);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function6 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function6 = function3;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1891931242);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function7 = (Function1) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function7 = function4;
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(1891932842);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function5 = (Function0) objSgXstV;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn9 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR9.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR9.dUI84());
                    function2AXYSYCVY = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt14 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    final Function0<Unit> function19 = function5;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                            }
                            ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                            }
                            ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function19, sFMiYa2, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function19, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                            }
                            ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                            }
                            ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    if (uiState.isDetailCardVisible()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt14, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(jqavh, sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                            }
                            ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function8 = function6;
                    function9 = function7;
                    function10 = function19;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function5 = function2;
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn10 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR10.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a10, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR10.dUI84());
                function2AXYSYCVY = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR10.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt15 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function110 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function110, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function110, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt15, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function110;
            } else {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn11 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR11.dUI84());
                function2AXYSYCVY = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt16 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function111 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function111, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function111, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt16, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function111;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function4 = function1;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                function5 = function2;
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            if ((i12 & 1171) == 1170) {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn12 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR12.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a12, mY3jR12.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR12.dUI84());
                function2AXYSYCVY = mY3jR12.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR12.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt17 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function112 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function112, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function112, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt17, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function112;
            } else {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(1891929994);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function6 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function6 = function3;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1891931242);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function7 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function7 = function4;
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(1891932842);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function0) objSgXstV;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn13 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt18 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final Function0<Unit> function113 = function5;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                        }
                        ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                        }
                        ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function113, sFMiYa2, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function113, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                        }
                        ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                        }
                        ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                if (uiState.isDetailCardVisible()) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt18, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(jqavh, sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                        }
                        ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function8 = function6;
                function9 = function7;
                function10 = function113;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function5 = function2;
        if ((i12 & 1171) == 1170) {
            if (i17 != 0) {
                sFMiYaMK94T.rJCQt16(1891929994);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function6 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function6 = function3;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(1891931242);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function7 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function7 = function4;
            }
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(1891932842);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                function5 = (Function0) objSgXstV;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn14 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR14.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a14, mY3jR14.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR14.dUI84());
            function2AXYSYCVY = mY3jR14.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR14.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt19 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            final Function0<Unit> function114 = function5;
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                    }
                    ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                    }
                    ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function114, sFMiYa2, 0, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                    }
                    ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                    }
                    ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function114, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                    }
                    ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                    }
                    ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            if (uiState.isDetailCardVisible()) {
                z10 = false;
            } else {
                z10 = false;
            }
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt19, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                    }
                    ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function8 = function6;
            function9 = function7;
            function10 = function114;
        } else {
            if (i17 != 0) {
                sFMiYaMK94T.rJCQt16(1891929994);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.SFMiYa
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function6 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function6 = function3;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(1891931242);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.U080F
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$3$lambda$2((String) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function7 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function7 = function4;
            }
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(1891932842);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                function5 = (Function0) objSgXstV;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1632673705, i12, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen (ChargesAndOfferDetailScreen.kt:54)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn15 = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a15 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR15.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a15, mY3jR15.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR15.dUI84());
            function2AXYSYCVY = mY3jR15.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR15.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt110 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            final Function0<Unit> function115 = function5;
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, uiState.isLoaderVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-903546331, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-903546331, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:61)");
                    }
                    ChargesAndOfferDetailScreenKt.LoaderRow(uiState.getLoaderMsg(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, !uiState.getAppliedOffers().isEmpty(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1742435100, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1742435100, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:72)");
                    }
                    ChargesAndOfferDetailScreenKt.MultiOfferList(uiState.getAppliedOffers(), function7, function115, sFMiYa2, 0, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, uiState.isMultiItemStripVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-16924771, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-16924771, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:85)");
                    }
                    ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getMultiItemStripText(), uiState.getOfferIconRes(), false, sFMiYa2, 384);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, uiState.getShowItemWiseDiscountStrip(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1776284642, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1776284642, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:97)");
                    }
                    ChargesAndOfferDetailScreenKt.DiscountAppliedStrip(uiState.getItemWiseDiscountText(), function115, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, uiState.isCashbackVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(759322783, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(759322783, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:109)");
                    }
                    ChargesAndOfferDetailScreenKt.CashbackOfferRow(uiState.getCashbackMsg(), uiState.getOfferIconRes(), uiState.isOfferError(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, uiState.isDiscountVisible(), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1000037088, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1000037088, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:122)");
                    }
                    ChargesAndOfferDetailScreenKt.DiscountOfferRow(uiState.getDiscountLabel(), uiState.getDiscountMsg(), sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            if (uiState.isDetailCardVisible()) {
                z10 = false;
            } else {
                z10 = false;
            }
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt110, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1535570337, true, new Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreenKt$ChargesAndOfferDetailScreen$4$7
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(jqavh, sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa2, int i18) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1535570337, i18, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailScreen.<anonymous>.<anonymous> (ChargesAndOfferDetailScreen.kt:137)");
                    }
                    ChargesAndOfferDetailScreenKt.FeesDetailCard(uiState, function6, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, 1600518, 18);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function8 = function6;
            function9 = function7;
            function10 = function115;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen$lambda$7(uiState, function8, function9, function10, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChargesAndOfferDetailScreen$lambda$3$lambda$2(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChargesAndOfferDetailScreen$lambda$7(ChargesAndOfferUiState chargesAndOfferUiState, Function0 function0, Function1 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ChargesAndOfferDetailScreen(chargesAndOfferUiState, function0, function1, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiscountAppliedStrip(String str, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str2 = str;
        final Function0<Unit> function1 = function0;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2096737551);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2096737551, i12, -1, "net.one97.paytm.nativesdk.common.view.DiscountAppliedStrip (ChargesAndOfferDetailScreen.kt:420)");
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 54);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR2.rjljd6i();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_offer_icon, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, 3504, 0);
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(12);
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            HTDmd.aXYSYCVY(str2, null, jM1963colorwmQWz5c, jRjljd6i, null, mY3jR4.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i12 & 14) | 199680, 0, 131026);
            sFMiYaMK94T.dUI84();
            function1 = function0;
            str2 = str;
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_view, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR, false, null, null, function0, 7, null), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, mY3jR4.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.DiscountAppliedStrip$lambda$41(str2, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountAppliedStrip$lambda$41(String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        DiscountAppliedStrip(str, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiscountOfferRow(final String str, final String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(616184057);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(616184057, i11, -1, "net.one97.paytm.nativesdk.common.view.DiscountOfferRow (ChargesAndOfferDetailScreen.kt:380)");
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            int i12 = Kc.AAnYcst.textPositiveStrong;
            int i13 = R.color.pg_text_positive_strong;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(i12, i13, sFMiYaMK94T, 384);
            long jM1963colorwmQWz5c2 = safeColors.m1963colorwmQWz5c(i12, i13, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c2, r11p5ikb.GU39Hcg.oZ7qYn());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_tick_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            HTDmd.aXYSYCVY(str + " " + str2, null, jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.DiscountOfferRow$lambda$38(str, str2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountOfferRow$lambda$38(String str, String str2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        DiscountOfferRow(str, str2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void DiscountRow(final String str, String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1969701947);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1969701947, i11, -1, "net.one97.paytm.nativesdk.common.view.DiscountRow (ChargesAndOfferDetailScreen.kt:544)");
            }
            long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            int i12 = i11;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str, CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, (i12 & 14) | 3072, 0, 131056);
            str3 = str2;
            HTDmd.aXYSYCVY(str3, null, jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i12 >> 3) & 14) | 199680, 0, 131026);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.DiscountRow$lambda$49(str, str3, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiscountRow$lambda$49(String str, String str2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        DiscountRow(str, str2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void FeeRow(final String str, String str2, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1235284136);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str3 = str2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1235284136, i11, -1, "net.one97.paytm.nativesdk.common.view.FeeRow (ChargesAndOfferDetailScreen.kt:512)");
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            int i12 = i11;
            HTDmd.aXYSYCVY(str, CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i12 & 14) | 3072, 0, 131056);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_info_subs, sFMiYaMK94T, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_help_convenience_fee, sFMiYaMK94T, 0);
            long jM1963colorwmQWz5c2 = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null);
            sFMiYaMK94T.rJCQt16(-965849791);
            boolean z10 = (i12 & 896) == 256;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.JmXmcSi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChargesAndOfferDetailScreenKt.FeeRow$lambda$46$lambda$45$lambda$44(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhUYRSwDm, false, null, null, (Function0) objSgXstV, 7, null), jM1963colorwmQWz5c2, sFMiYaMK94T, 0, 0);
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            str3 = str2;
            HTDmd.aXYSYCVY(str3, null, jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i12 >> 3) & 14) | 199680, 0, 131026);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.FeeRow$lambda$47(str, str3, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeRow$lambda$46$lambda$45$lambda$44(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeRow$lambda$47(String str, String str2, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FeeRow(str, str2, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FeesDetailCard(final ChargesAndOfferUiState chargesAndOfferUiState, final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-479574503);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(chargesAndOfferUiState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-479574503, i11, -1, "net.one97.paytm.nativesdk.common.view.FeesDetailCard (ChargesAndOfferDetailScreen.kt:465)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            int i12 = R.dimen.dimen_12dp;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavhOZ7qYn, 0.0f, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
            SafeColors safeColors = SafeColors.INSTANCE;
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhUYRSwDm, fQLLw0g, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYaMK94T, 384), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_16dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1540152427);
            if (chargesAndOfferUiState.isPlatformFeeVisible()) {
                FeeRow(chargesAndOfferUiState.getPlatformFeeLabel(), chargesAndOfferUiState.getPlatformFeeMsg(), function0, sFMiYaMK94T, (i11 << 3) & 896);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1540160128);
            if (chargesAndOfferUiState.isConvenienceFeeVisible()) {
                sFMiYaMK94T.rJCQt16(1540161509);
                if (chargesAndOfferUiState.isPlatformFeeVisible()) {
                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                FeeRow(chargesAndOfferUiState.getConvenienceFeeLabel(), chargesAndOfferUiState.getConvenienceFeeMsg(), function0, sFMiYaMK94T, (i11 << 3) & 896);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1540170435);
            if (chargesAndOfferUiState.isDiscountVisible()) {
                sFMiYaMK94T.rJCQt16(1540171688);
                if (chargesAndOfferUiState.isPlatformFeeVisible() || chargesAndOfferUiState.isConvenienceFeeVisible()) {
                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                DiscountRow(chargesAndOfferUiState.getDiscountLabel(), chargesAndOfferUiState.getDiscountMsg(), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.Qq2TyU2J
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.FeesDetailCard$lambda$43(chargesAndOfferUiState, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeesDetailCard$lambda$43(ChargesAndOfferUiState chargesAndOfferUiState, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FeesDetailCard(chargesAndOfferUiState, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoaderRow(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1083892554);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1083892554, i11, -1, "net.one97.paytm.nativesdk.common.view.LoaderRow (ChargesAndOfferDetailScreen.kt:146)");
            }
            long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(str, null, jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i11 & 14) | 3072, 0, 131058);
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_ellipsis, sFMiYaMK94T, 0), Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 0.0f, 14, null), jM1963colorwmQWz5c, fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3120, 0, 131056);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.ZKBAd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.LoaderRow$lambda$9(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoaderRow$lambda$9(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        LoaderRow(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:71:0x0192  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7 A[LOOP:2: B:75:0x01c1->B:77:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x020c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x020e  */
    /* JADX WARN: Code duplicated, block: B:90:0x021b  */
    /* JADX WARN: Code duplicated, block: B:94:0x023a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0244  */
    public static final void MultiOfferList(final List<AppliedOfferDisplayItem> list, final Function1<? super String, Unit> function1, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function1<? super String, Unit> function2;
        Function0<Unit> function3;
        int i13;
        Function0<Unit> function4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Iterator it2;
        int i14;
        final Function0<Unit> function5;
        Object objSgXstV;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-725598182);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
            }
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                function3 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function3) ? 256 : 128;
            }
            i13 = i12;
            if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-1522581252);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.AfGFIA
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function4 = (Function0) objSgXstV;
                } else {
                    function4 = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-725598182, i13, -1, "net.one97.paytm.nativesdk.common.view.MultiOfferList (ChargesAndOfferDetailScreen.kt:173)");
                }
                List<AppliedOfferDisplayItem> list2 = list;
                arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (!((AppliedOfferDisplayItem) obj).isVoucherOffer()) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((AppliedOfferDisplayItem) obj2).isVoucherOffer()) {
                        arrayList2.add(obj2);
                    }
                }
                boolean zIsEmpty = arrayList.isEmpty();
                arrayList2.isEmpty();
                float f10 = 8;
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(679738549);
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    OfferRow((AppliedOfferDisplayItem) it2.next(), function2, function4, sFMiYaMK94T, i13 & 1008, 0);
                    function2 = function1;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(679747372);
                i14 = 0;
                for (Object obj3 : arrayList2) {
                    int i16 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    AppliedOfferDisplayItem appliedOfferDisplayItem = (AppliedOfferDisplayItem) obj3;
                    if (i14 != 0 && !zIsEmpty) {
                        sFMiYaMK94T.rJCQt16(-938825766);
                        OfferSeparator(sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (i14 > 0) {
                        sFMiYaMK94T.rJCQt16(-938757318);
                        OfferSeparator(sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-938711190);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    OfferRow(appliedOfferDisplayItem, function1, function4, sFMiYaMK94T, i13 & 1008, 0);
                    i14 = i16;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function4;
            } else {
                sFMiYaMK94T.qLLw0g();
                function5 = function3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.RNKsLmd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return ChargesAndOfferDetailScreenKt.MultiOfferList$lambda$17(list, function1, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function3 = function0;
        i13 = i12;
        if ((i13 & 147) == 146) {
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(-1522581252);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.AfGFIA
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                function4 = (Function0) objSgXstV;
            } else {
                function4 = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-725598182, i13, -1, "net.one97.paytm.nativesdk.common.view.MultiOfferList (ChargesAndOfferDetailScreen.kt:173)");
            }
            List<AppliedOfferDisplayItem> list3 = list;
            arrayList = new ArrayList();
            while (r5.hasNext()) {
                if (!((AppliedOfferDisplayItem) obj).isVoucherOffer()) {
                    arrayList.add(obj);
                }
            }
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                if (((AppliedOfferDisplayItem) obj2).isVoucherOffer()) {
                    arrayList2.add(obj2);
                }
            }
            boolean zIsEmpty2 = arrayList.isEmpty();
            arrayList2.isEmpty();
            float f11 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f11));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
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
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(679738549);
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                OfferRow((AppliedOfferDisplayItem) it2.next(), function2, function4, sFMiYaMK94T, i13 & 1008, 0);
                function2 = function1;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(679747372);
            i14 = 0;
            while (r2.hasNext()) {
                int i17 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AppliedOfferDisplayItem appliedOfferDisplayItem2 = (AppliedOfferDisplayItem) obj3;
                if (i14 != 0) {
                    if (i14 > 0) {
                        sFMiYaMK94T.rJCQt16(-938757318);
                        OfferSeparator(sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-938711190);
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else if (i14 > 0) {
                    sFMiYaMK94T.rJCQt16(-938757318);
                    OfferSeparator(sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-938711190);
                    sFMiYaMK94T.uYRSwDm();
                }
                OfferRow(appliedOfferDisplayItem2, function1, function4, sFMiYaMK94T, i13 & 1008, 0);
                i14 = i17;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function4;
        } else {
            if (i15 != 0) {
                sFMiYaMK94T.rJCQt16(-1522581252);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.AfGFIA
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                function4 = (Function0) objSgXstV;
            } else {
                function4 = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-725598182, i13, -1, "net.one97.paytm.nativesdk.common.view.MultiOfferList (ChargesAndOfferDetailScreen.kt:173)");
            }
            List<AppliedOfferDisplayItem> list4 = list;
            arrayList = new ArrayList();
            while (r5.hasNext()) {
                if (!((AppliedOfferDisplayItem) obj).isVoucherOffer()) {
                    arrayList.add(obj);
                }
            }
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                if (((AppliedOfferDisplayItem) obj2).isVoucherOffer()) {
                    arrayList2.add(obj2);
                }
            }
            boolean zIsEmpty3 = arrayList.isEmpty();
            arrayList2.isEmpty();
            float f12 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f12));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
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
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(679738549);
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                OfferRow((AppliedOfferDisplayItem) it2.next(), function2, function4, sFMiYaMK94T, i13 & 1008, 0);
                function2 = function1;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(679747372);
            i14 = 0;
            while (r2.hasNext()) {
                int i18 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AppliedOfferDisplayItem appliedOfferDisplayItem3 = (AppliedOfferDisplayItem) obj3;
                if (i14 != 0) {
                    if (i14 > 0) {
                        sFMiYaMK94T.rJCQt16(-938757318);
                        OfferSeparator(sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-938711190);
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else if (i14 > 0) {
                    sFMiYaMK94T.rJCQt16(-938757318);
                    OfferSeparator(sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-938711190);
                    sFMiYaMK94T.uYRSwDm();
                }
                OfferRow(appliedOfferDisplayItem3, function1, function4, sFMiYaMK94T, i13 & 1008, 0);
                i14 = i18;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.RNKsLmd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return ChargesAndOfferDetailScreenKt.MultiOfferList$lambda$17(list, function1, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiOfferList$lambda$17(List list, Function1 function1, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        MultiOfferList(list, function1, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x035f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0367  */
    /* JADX WARN: Code duplicated, block: B:105:0x0394  */
    /* JADX WARN: Code duplicated, block: B:106:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:109:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0403  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x0255  */
    /* JADX WARN: Code duplicated, block: B:87:0x0261  */
    /* JADX WARN: Code duplicated, block: B:88:0x0265  */
    /* JADX WARN: Code duplicated, block: B:91:0x0284  */
    /* JADX WARN: Code duplicated, block: B:93:0x0292  */
    /* JADX WARN: Code duplicated, block: B:96:0x0354  */
    /* JADX WARN: Code duplicated, block: B:97:0x0356  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void OfferRow(final AppliedOfferDisplayItem appliedOfferDisplayItem, final Function1<? super String, Unit> function1, Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0<Unit> function2;
        Function0<Unit> function3;
        String strAXYSYCVY;
        String tncUrl;
        boolean z10;
        long jM1963colorwmQWz5c;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR;
        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR2;
        int iMTWLV;
        long j10;
        final androidx.compose.ui.text.LNd998w lNd998wRJCQt16;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int i13;
        float f10;
        boolean z11;
        boolean z12;
        Object objSgXstV;
        final Function0<Unit> function4;
        int iMTWLV2;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1426749417);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(appliedOfferDisplayItem) : sFMiYaMK94T.aNB31q(appliedOfferDisplayItem) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & 384) == 0) {
                function2 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    sFMiYaMK94T.rJCQt16(-725535527);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function0) objSgXstV2;
                } else {
                    function3 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1426749417, i12, -1, "net.one97.paytm.nativesdk.common.view.OfferRow (ChargesAndOfferDetailScreen.kt:211)");
                }
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_view_tnc, sFMiYaMK94T, 0);
                tncUrl = appliedOfferDisplayItem.getTncUrl();
                if (tncUrl != null || StringsKt.isBlank(tncUrl)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                SafeColors safeColors = SafeColors.INSTANCE;
                int i15 = Kc.AAnYcst.textPositiveStrong;
                int i16 = R.color.pg_text_positive_strong;
                long jM1963colorwmQWz5c2 = safeColors.m1963colorwmQWz5c(i15, i16, sFMiYaMK94T, 384);
                jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
                long jM1963colorwmQWz5c3 = safeColors.m1963colorwmQWz5c(i15, i16, sFMiYaMK94T, 384);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                mY3jR2 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jM1963colorwmQWz5c2, 0L, mY3jR2.osx7Pl0E(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
                try {
                    mY3jR.zPJpxWz(appliedOfferDisplayItem.getOfferText());
                    Unit unit = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    if (z10) {
                        j10 = jM1963colorwmQWz5c;
                    } else {
                        mY3jR.zPJpxWz("  ");
                        String tncUrl2 = appliedOfferDisplayItem.getTncUrl();
                        Intrinsics.checkNotNull(tncUrl2);
                        mY3jR.yxejkub("tnc", tncUrl2);
                        j10 = jM1963colorwmQWz5c;
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(j10, 0L, mY3jR2.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
                        try {
                            mY3jR.zPJpxWz(strAXYSYCVY);
                            mY3jR.uTIfLNK0(iMTWLV2);
                            mY3jR.q1ORKN();
                        } catch (Throwable th2) {
                            mY3jR.uTIfLNK0(iMTWLV2);
                            throw th2;
                        }
                    }
                    lNd998wRJCQt16 = mY3jR.rJCQt16();
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 1, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR4.q1ORKN(), sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c3, r11p5ikb.GU39Hcg.oZ7qYn());
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
                    function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                    function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    float f11 = 8;
                    i13 = i12;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_tick_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
                    sFMiYaMK94T.dUI84();
                    FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                    ZTkvew3 zTkvew3 = new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null);
                    f10 = 1;
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavhIvfTYNl, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    sFMiYaMK94T.rJCQt16(-1057806322);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998wRJCQt16);
                    if ((i13 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zMTWLV | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.XR9Xco
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChargesAndOfferDetailScreenKt.OfferRow$lambda$27$lambda$26$lambda$25(lNd998wRJCQt16, function1, ((Integer) obj).intValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.text.N1vNRFSd.eszJ2B0a(lNd998wRJCQt16, jqavhUYRSwDm, zTkvew3, false, 0, 0, null, (Function1) objSgXstV, sFMiYaMK94T, 384, 120);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.rJCQt16(-1057799599);
                    if (appliedOfferDisplayItem.getHasItemWiseDetails()) {
                        HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_view, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), false, null, null, function3, 7, null), j10, fxz8mb.XR9Xco.rjljd6i(12), null, mY3jR2.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
                        sFMiYaMK94T = sFMiYaMK94T;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function3;
                } catch (Throwable th3) {
                    mY3jR.uTIfLNK0(iMTWLV);
                    throw th3;
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                function4 = function2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChargesAndOfferDetailScreenKt.OfferRow$lambda$28(appliedOfferDisplayItem, function1, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function2 = function0;
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                sFMiYaMK94T.rJCQt16(-725535527);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function3 = (Function0) objSgXstV2;
            } else {
                function3 = function2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1426749417, i12, -1, "net.one97.paytm.nativesdk.common.view.OfferRow (ChargesAndOfferDetailScreen.kt:211)");
            }
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_view_tnc, sFMiYaMK94T, 0);
            tncUrl = appliedOfferDisplayItem.getTncUrl();
            if (tncUrl != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            SafeColors safeColors2 = SafeColors.INSTANCE;
            int i17 = Kc.AAnYcst.textPositiveStrong;
            int i18 = R.color.pg_text_positive_strong;
            long jM1963colorwmQWz5c4 = safeColors2.m1963colorwmQWz5c(i17, i18, sFMiYaMK94T, 384);
            jM1963colorwmQWz5c = safeColors2.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
            long jM1963colorwmQWz5c5 = safeColors2.m1963colorwmQWz5c(i17, i18, sFMiYaMK94T, 384);
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR2 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jM1963colorwmQWz5c4, 0L, mY3jR2.osx7Pl0E(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
            mY3jR.zPJpxWz(appliedOfferDisplayItem.getOfferText());
            Unit unit2 = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            if (z10) {
                mY3jR.zPJpxWz("  ");
                String tncUrl3 = appliedOfferDisplayItem.getTncUrl();
                Intrinsics.checkNotNull(tncUrl3);
                mY3jR.yxejkub("tnc", tncUrl3);
                j10 = jM1963colorwmQWz5c;
                iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(j10, 0L, mY3jR2.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz(strAXYSYCVY);
                mY3jR.uTIfLNK0(iMTWLV2);
                mY3jR.q1ORKN();
            } else {
                j10 = jM1963colorwmQWz5c;
            }
            lNd998wRJCQt16 = mY3jR.rJCQt16();
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR6.q1ORKN(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c5, r11p5ikb.GU39Hcg.oZ7qYn());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            float f12 = 8;
            i13 = i12;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_tick_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), safeColors2.m1963colorwmQWz5c(Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            ZTkvew3 zTkvew4 = new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = CPitRVD.ivfTYNl(bcXKTU2, mY3jR3, 1.0f, false, 2, null);
            f10 = 1;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(jqavhIvfTYNl2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            sFMiYaMK94T.rJCQt16(-1057806322);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16);
            if ((i13 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zMTWLV2 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargesAndOfferDetailScreenKt.OfferRow$lambda$27$lambda$26$lambda$25(lNd998wRJCQt16, function1, ((Integer) obj).intValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargesAndOfferDetailScreenKt.OfferRow$lambda$27$lambda$26$lambda$25(lNd998wRJCQt16, function1, ((Integer) obj).intValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.N1vNRFSd.eszJ2B0a(lNd998wRJCQt16, jqavhUYRSwDm2, zTkvew4, false, 0, 0, null, (Function1) objSgXstV, sFMiYaMK94T, 384, 120);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(-1057799599);
            if (appliedOfferDisplayItem.getHasItemWiseDetails()) {
                HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_view, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), false, null, null, function3, 7, null), j10, fxz8mb.XR9Xco.rjljd6i(12), null, mY3jR2.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
                sFMiYaMK94T = sFMiYaMK94T;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function3;
        } else {
            if (i14 != 0) {
                sFMiYaMK94T.rJCQt16(-725535527);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function3 = (Function0) objSgXstV2;
            } else {
                function3 = function2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1426749417, i12, -1, "net.one97.paytm.nativesdk.common.view.OfferRow (ChargesAndOfferDetailScreen.kt:211)");
            }
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_view_tnc, sFMiYaMK94T, 0);
            tncUrl = appliedOfferDisplayItem.getTncUrl();
            if (tncUrl != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            SafeColors safeColors3 = SafeColors.INSTANCE;
            int i19 = Kc.AAnYcst.textPositiveStrong;
            int i110 = R.color.pg_text_positive_strong;
            long jM1963colorwmQWz5c6 = safeColors3.m1963colorwmQWz5c(i19, i110, sFMiYaMK94T, 384);
            jM1963colorwmQWz5c = safeColors3.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
            long jM1963colorwmQWz5c7 = safeColors3.m1963colorwmQWz5c(i19, i110, sFMiYaMK94T, 384);
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR2 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jM1963colorwmQWz5c6, 0L, mY3jR2.osx7Pl0E(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
            mY3jR.zPJpxWz(appliedOfferDisplayItem.getOfferText());
            Unit unit3 = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            if (z10) {
                mY3jR.zPJpxWz("  ");
                String tncUrl4 = appliedOfferDisplayItem.getTncUrl();
                Intrinsics.checkNotNull(tncUrl4);
                mY3jR.yxejkub("tnc", tncUrl4);
                j10 = jM1963colorwmQWz5c;
                iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(j10, 0L, mY3jR2.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz(strAXYSYCVY);
                mY3jR.uTIfLNK0(iMTWLV2);
                mY3jR.q1ORKN();
            } else {
                j10 = jM1963colorwmQWz5c;
            }
            lNd998wRJCQt16 = mY3jR.rJCQt16();
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR8.q1ORKN(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR9.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR9.dUI84());
            function2AXYSYCVY = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR9.osx7Pl0E());
            BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c7, r11p5ikb.GU39Hcg.oZ7qYn());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
            function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR9.dUI84());
            function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR9.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            float f13 = 8;
            i13 = i12;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_tick_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f13)), safeColors3.m1963colorwmQWz5c(Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
            ZTkvew3 zTkvew5 = new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = CPitRVD.ivfTYNl(bcXKTU3, mY3jR3, 1.0f, false, 2, null);
            f10 = 1;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(jqavhIvfTYNl3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            sFMiYaMK94T.rJCQt16(-1057806322);
            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(lNd998wRJCQt16);
            if ((i13 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zMTWLV3 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargesAndOfferDetailScreenKt.OfferRow$lambda$27$lambda$26$lambda$25(lNd998wRJCQt16, function1, ((Integer) obj).intValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChargesAndOfferDetailScreenKt.OfferRow$lambda$27$lambda$26$lambda$25(lNd998wRJCQt16, function1, ((Integer) obj).intValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.text.N1vNRFSd.eszJ2B0a(lNd998wRJCQt16, jqavhUYRSwDm3, zTkvew5, false, 0, 0, null, (Function1) objSgXstV, sFMiYaMK94T, 384, 120);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(-1057799599);
            if (appliedOfferDisplayItem.getHasItemWiseDetails()) {
                HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_view, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), false, null, null, function3, 7, null), j10, fxz8mb.XR9Xco.rjljd6i(12), null, mY3jR2.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
                sFMiYaMK94T = sFMiYaMK94T;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.GMtmhHQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.OfferRow$lambda$28(appliedOfferDisplayItem, function1, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferRow$lambda$27$lambda$26$lambda$25(androidx.compose.ui.text.LNd998w lNd998w, Function1 function1, int i10) {
        androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) CollectionsKt.firstOrNull(lNd998w.zPJpxWz("tnc", i10, i10));
        if (rfq3aa8 != null) {
            function1.invoke(rfq3aa8.ivfTYNl());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferRow$lambda$28(AppliedOfferDisplayItem appliedOfferDisplayItem, Function1 function1, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        OfferRow(appliedOfferDisplayItem, function1, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final void OfferSeparator(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1913534183);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1913534183, i10, -1, "net.one97.paytm.nativesdk.common.view.OfferSeparator (ChargesAndOfferDetailScreen.kt:280)");
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            float f10 = 1;
            FjjWA4N.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.rjljd6i(CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10)), jM1963colorwmQWz5c, null, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), jM1963colorwmQWz5c, r11p5ikb.GU39Hcg.oZ7qYn());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.pg_add_white, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), sFMiYaMK94T, 432, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.rjljd6i(CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10)), jM1963colorwmQWz5c, null, 2, null), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.EY5bX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.OfferSeparator$lambda$31(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferSeparator$lambda$31(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        OfferSeparator(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewAllFees(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-598286666);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-598286666, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewAllFees (ChargesAndOfferDetailScreen.kt:602)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, false, false, true, "Platform fee", "₹5.00", true, "Convenience fee", "₹10.00", true, "Bank offer", "- ₹100.00", false, null, null, null, null, false, 33031167, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.I1KGSb0S
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewAllFees$lambda$53(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewAllFees$lambda$53(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewAllFees(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewCashback(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1152423786);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1152423786, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewCashback (ChargesAndOfferDetailScreen.kt:578)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, true, "₹50 cashback on this transaction", R.drawable.ic_offer_applied, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 33554403, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.PGzD6265
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewCashback$lambda$51(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCashback$lambda$51(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewCashback(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewItemWiseDiscountStrip(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-925386360);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-925386360, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewItemWiseDiscountStrip (ChargesAndOfferDetailScreen.kt:685)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, true, false, false, null, null, false, null, null, false, null, null, true, "₹12 Discount Applied", null, null, null, false, 31981311, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.RkdvoZ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewItemWiseDiscountStrip$lambda$58(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewItemWiseDiscountStrip$lambda$58(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewItemWiseDiscountStrip(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewLoader(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-968654321);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-968654321, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewLoader (ChargesAndOfferDetailScreen.kt:567)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(true, "Fetching fees & charges", false, null, 0, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 33554428, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewLoader$lambda$50(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewLoader$lambda$50(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewLoader(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewNonVoucherDiscountOnly(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1834660042);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1834660042, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewNonVoucherDiscountOnly (ChargesAndOfferDetailScreen.kt:672)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, false, false, false, null, null, false, null, null, true, "Bank offer", "- ₹100.00", false, null, null, null, null, false, 16318463, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewNonVoucherDiscountOnly$lambda$57(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewNonVoucherDiscountOnly$lambda$57(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewNonVoucherDiscountOnly(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewNonVoucherMultiOffer(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1619532960);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1619532960, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewNonVoucherMultiOffer (ChargesAndOfferDetailScreen.kt:659)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, R.drawable.ic_offer_applied, false, true, "₹8.1 discount + ₹10 cashback", false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 16777007, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.UjGBKKw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewNonVoucherMultiOffer$lambda$56(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewNonVoucherMultiOffer$lambda$56(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewNonVoucherMultiOffer(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewPromoError(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1953689653);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1953689653, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewPromoError (ChargesAndOfferDetailScreen.kt:590)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, true, "Applied promo code is not valid", 0, true, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 33554387, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.IMpOqqn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewPromoError$lambda$52(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPromoError$lambda$52(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewPromoError(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewSingleVoucherOffer(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-677074894);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-677074894, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewSingleVoucherOffer (ChargesAndOfferDetailScreen.kt:642)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, CollectionsKt.listOf(new AppliedOfferDisplayItem("₹8.1 discount applied successfully.", "https://example.com/tnc", true, false, 8, null)), true, 8388607, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewSingleVoucherOffer$lambda$55(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewSingleVoucherOffer$lambda$55(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewSingleVoucherOffer(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void PreviewVoucherAppliedOffers(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1951777438);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1951777438, i10, -1, "net.one97.paytm.nativesdk.common.view.PreviewVoucherAppliedOffers (ChargesAndOfferDetailScreen.kt:620)");
            }
            ChargesAndOfferDetailScreen(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, CollectionsKt.listOf((Object[]) new AppliedOfferDisplayItem[]{new AppliedOfferDisplayItem("₹8.1 discount applied successfully.", "https://example.com/tnc", true, false, 8, null), new AppliedOfferDisplayItem("₹10 cashback will be credited.", "https://example.com/tnc2", true, false, 8, null)}), true, 8388607, null), null, null, null, sFMiYaMK94T, 0, 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.LksRT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChargesAndOfferDetailScreenKt.PreviewVoucherAppliedOffers$lambda$54(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewVoucherAppliedOffers$lambda$54(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PreviewVoucherAppliedOffers(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
