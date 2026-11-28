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
import com.paytm.network.utils.RedirectTrail;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a3\u0010\b\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "items", "", EMIConstants.EFFECTIVE_PRICE, "Lkotlin/Function0;", "", "onClose", "ItemWiseDiscountSheetContent", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", TooltipItemAddressModel.TYPE_ITEM, "ItemWiseDiscountCard", "(Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;Landroidx/compose/runtime/SFMiYa;I)V", "FinalAmountCard", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "label", "amount", "", "isGreen", "isBold", "AmountRow", "(Ljava/lang/String;Ljava/lang/String;ZZLandroidx/compose/runtime/SFMiYa;I)V", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ItemWiseDiscountBottomSheetKt {
    private static final void AmountRow(final String str, final String str2, final boolean z10, final boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        String str3;
        int i11;
        long jM1963colorwmQWz5c;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(224995839);
        if ((i10 & 6) == 0) {
            str3 = str;
            i11 = (sFMiYaMK94T.mTWLV(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(224995839, i11, -1, "net.one97.paytm.nativesdk.common.view.AmountRow (ItemWiseDiscountBottomSheet.kt:260)");
            }
            if (z10) {
                sFMiYaMK94T.rJCQt16(1378874684);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1378972830);
                jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = z11 ? mY3jR.aXYSYCVY() : mY3jR.dUI84();
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.ivfTYNl(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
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
            long j10 = jM1963colorwmQWz5c;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(str3, null, j10, fxz8mb.XR9Xco.rjljd6i(12), null, zKBAdAXYSYCVY, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, (i11 & 14) | 3072, 0, 131026);
            HTDmd.aXYSYCVY(str2, null, j10, fxz8mb.XR9Xco.rjljd6i(12), null, zKBAdAXYSYCVY, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i11 >> 3) & 14) | 3072, 0, 131026);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.CWlPQz9u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItemWiseDiscountBottomSheetKt.AmountRow$lambda$11(str, str2, z10, z11, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AmountRow$lambda$11(String str, String str2, boolean z10, boolean z11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        AmountRow(str, str2, z10, z11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final void FinalAmountCard(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-962893242);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-962893242, i11, -1, "net.one97.paytm.nativesdk.common.view.FinalAmountCard (ItemWiseDiscountBottomSheet.kt:230)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)));
            SafeColors safeColors = SafeColors.INSTANCE;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(jqavhZDWsfFRp, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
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
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_final_amount_details, sFMiYaMK94T, 0), null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            AmountRow(yse280u.JQAVH.aXYSYCVY(R.string.pg_effective_price, sFMiYaMK94T, 0), str, false, true, sFMiYaMK94T, ((i11 << 3) & 112) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.YcaGN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItemWiseDiscountBottomSheetKt.FinalAmountCard$lambda$9(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FinalAmountCard$lambda$9(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FinalAmountCard(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x02ba  */
    private static final void ItemWiseDiscountCard(final EmiItemWiseDetailsModel emiItemWiseDetailsModel, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-386477502);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(emiItemWiseDetailsModel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-386477502, i11, -1, "net.one97.paytm.nativesdk.common.view.ItemWiseDiscountCard (ItemWiseDiscountBottomSheet.kt:155)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)));
            SafeColors safeColors = SafeColors.INSTANCE;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(jqavhZDWsfFRp, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_item_cart, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, 3504, 0);
            float f11 = 8;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            HTDmd.aXYSYCVY(emiItemWiseDetailsModel.getItemName(), null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_price, sFMiYaMK94T, 0);
            int i12 = R.string.pg_emi_amount_val;
            AmountRow(strAXYSYCVY, yse280u.JQAVH.eLbhX59K(i12, new Object[]{emiItemWiseDetailsModel.getPrice()}, sFMiYaMK94T, 0), false, false, sFMiYaMK94T, SDKConstants.REQUEST_CODE_SECURITY_SHIELD);
            sFMiYaMK94T.rJCQt16(355251879);
            if (ExtensionsKt.safeDouble(emiItemWiseDetailsModel.getBankOfferDiscount()) > 0.0d) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                AmountRow(yse280u.JQAVH.aXYSYCVY(R.string.pg_instant_discount_2, sFMiYaMK94T, 0), yse280u.JQAVH.eLbhX59K(i12, new Object[]{ExtensionsKt.priceWithDecimal(emiItemWiseDetailsModel.getBankOfferDiscount())}, sFMiYaMK94T, 0), true, false, sFMiYaMK94T, SDKConstants.REQUEST_CODE_SECURITY_SHIELD);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(355266728);
            if (ExtensionsKt.safeDouble(emiItemWiseDetailsModel.getBankOfferCashback()) > 0.0d) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                AmountRow(yse280u.JQAVH.aXYSYCVY(R.string.pg_additional_cashback, sFMiYaMK94T, 0), yse280u.JQAVH.eLbhX59K(i12, new Object[]{ExtensionsKt.priceWithDecimal(emiItemWiseDetailsModel.getBankOfferCashback())}, sFMiYaMK94T, 0), true, false, sFMiYaMK94T, SDKConstants.REQUEST_CODE_SECURITY_SHIELD);
            }
            sFMiYaMK94T.uYRSwDm();
            String effectiveAmount = emiItemWiseDetailsModel.getEffectiveAmount();
            if (effectiveAmount == null) {
                effectiveAmount = emiItemWiseDetailsModel.getPayableAmount();
            } else {
                if (StringsKt.isBlank(effectiveAmount)) {
                    effectiveAmount = null;
                }
                if (effectiveAmount == null) {
                    effectiveAmount = emiItemWiseDetailsModel.getPayableAmount();
                }
            }
            sFMiYaMK94T.rJCQt16(355284838);
            if (!StringsKt.isBlank(effectiveAmount)) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                FjjWA4N.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1)), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYaMK94T, 384), null, 2, null), sFMiYaMK94T, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                AmountRow(yse280u.JQAVH.aXYSYCVY(R.string.pg_effective_price, sFMiYaMK94T, 0), yse280u.JQAVH.eLbhX59K(i12, new Object[]{effectiveAmount}, sFMiYaMK94T, 0), false, true, sFMiYaMK94T, SDKConstants.REQUEST_CODE_SECURITY_SHIELD);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.BgOcqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItemWiseDiscountBottomSheetKt.ItemWiseDiscountCard$lambda$7(emiItemWiseDetailsModel, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemWiseDiscountCard$lambda$7(EmiItemWiseDetailsModel emiItemWiseDetailsModel, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ItemWiseDiscountCard(emiItemWiseDetailsModel, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void ItemWiseDiscountSheetContent(final List<EmiItemWiseDetailsModel> items, final String effectivePrice, final Function0<Unit> onClose, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(effectivePrice, "effectivePrice");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-487411956);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(items) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(effectivePrice) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClose) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-487411956, i11, -1, "net.one97.paytm.nativesdk.common.view.ItemWiseDiscountSheetContent (ItemWiseDiscountBottomSheet.kt:110)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null));
            SafeColors safeColors = SafeColors.INSTANCE;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhEszJ2B0a, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.backgroundNeutralWeak, R.color.pg_background_neutral_weak, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10)), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_item_wise_discount_details, sFMiYaMK94T, 0), CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(20), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.native_ic_close, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(R.string.pg_close_screen, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), false, null, null, onClose, 7, null), ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, 3072, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-1332620343);
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                ItemWiseDiscountCard((EmiItemWiseDetailsModel) it2.next(), sFMiYaMK94T, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1332615906);
            if (!StringsKt.isBlank(effectivePrice)) {
                FinalAmountCard(yse280u.JQAVH.eLbhX59K(R.string.pg_emi_amount_val, new Object[]{effectivePrice}, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItemWiseDiscountBottomSheetKt.ItemWiseDiscountSheetContent$lambda$3(items, effectivePrice, onClose, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemWiseDiscountSheetContent$lambda$3(List list, String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ItemWiseDiscountSheetContent(list, str, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
