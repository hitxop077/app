package net.one97.paytm.nativesdk.paymethods.widgets;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.ImageView;
import androidx.compose.animation.core.O0DWnU;
import androidx.compose.animation.core.QChIE25g;
import androidx.compose.animation.core.VX4rr;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.layout.AL02fFI;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo;
import net.one97.paytm.nativesdk.paymethods.model.SubscriptionInfo;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarEvent;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarUiState;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u001aG\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a?\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\r2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&\u001a5\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b)\u0010*\u001a-\u0010,\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0007¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\rH\u0007¢\u0006\u0004\b/\u00100\u001a'\u00104\u001a\u00020\u00042\u0006\u00101\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105\u001a\u001b\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706H\u0000¢\u0006\u0004\b8\u00109\u001a!\u0010<\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\r2\u0006\u0010;\u001a\u00020\u0006H\u0000¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010@\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010A\u001a\u000f\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bB\u0010C¨\u0006K²\u0006\u000e\u0010D\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010E\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010F\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010H\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010J\u001a\u00020\u00178\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;", "uiState", "Lkotlin/Function1;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "", "onEvent", "", "toggleViewDetail", "setToggleViewDetail", "PaymentHeader", "(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "isViewDetailVisble", "(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;)Z", "", "label", "value", "showIcon", "feeDescription", "Lkotlin/Function0;", "onClick", "FeesItem", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "", "iconXPx", "onDismiss", "FeeDescriptionPopup", "(Ljava/lang/String;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "PaymentSummaryDetails", "(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;", "feesAndDiscountInfo", "amount", "FeeDiscountDetails", "(Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/SFMiYa;I)V", "sendViewDetailGAEvent", "(Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;)V", "isFeesOrDiscountApplied", "(Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;)Z", "Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;", p497q7.SFMiYa.AUTOMATIC_SUBSCRIPTION_INFO, "SubscriptionDetails", "(Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;Lkotlin/jvm/functions/Function1;Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;Landroidx/compose/runtime/SFMiYa;I)V", "showDetails", "OffusHeader", "(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "url", "MerchantLogo", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "titleText", "", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "AnimatedTitleText", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/FeesAndDiscountInfo;DLandroidx/compose/runtime/SFMiYa;I)V", "Lkotlin/Pair;", "", "purposeOfPaymentColorTokens", "()Lkotlin/Pair;", "logoUrl", "imageLoaded", "shouldShowMerchantLogoBackdrop", "(Ljava/lang/String;Z)Z", "Landroidx/compose/ui/JQAVH;", "modifier", "ShimmerBox", "(Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "GreetingPreview", "(Landroidx/compose/runtime/SFMiYa;I)V", "showPopup", "iconXPositionPx", "isFeeVisible", "logoLoaded", "logoFailed", "displayAmount", "translateAnim", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CustomInstrumentToolbarComposeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final double AnimatedTitleText$lambda$82(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimatedTitleText$lambda$83(FjjWA4N fjjWA4N, double d10) {
        fjjWA4N.setValue(Double.valueOf(d10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedTitleText$lambda$85(String str, FeesAndDiscountInfo feesAndDiscountInfo, double d10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        AnimatedTitleText(str, feesAndDiscountInfo, d10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedTitleText$lambda$89(String str, FeesAndDiscountInfo feesAndDiscountInfo, double d10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        AnimatedTitleText(str, feesAndDiscountInfo, d10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void FeeDescriptionPopup(final String description, final float f10, final Function0<Unit> onDismiss, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-22003816);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(description) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onDismiss) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-22003816, i11, -1, "net.one97.paytm.nativesdk.paymethods.widgets.FeeDescriptionPopup (CustomInstrumentToolbarCompose.kt:205)");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenWidthDp));
            float f11 = 12;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(250));
            float fWsnPLH4 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            int iE0iijGfH = lNd998w.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(16));
            final float fWsnPLH5 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(8));
            final float fWsnPLH6 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(14));
            final float fWsnPLH7 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            float f12 = (fWsnPLH2 / 2.0f) + f10;
            float fCoerceIn = RangesKt.coerceIn(f12 - (fWsnPLH3 / 2.0f), fWsnPLH4, RangesKt.coerceAtLeast((fWsnPLH - fWsnPLH4) - fWsnPLH3, fWsnPLH4));
            int iRoundToInt = MathKt.roundToInt(fCoerceIn - f10);
            final float fCoerceAtLeast = RangesKt.coerceAtLeast((f12 - fCoerceIn) - (fWsnPLH6 / 2.0f), fWsnPLH7);
            sFMiYaMK94T.rJCQt16(-185016104);
            boolean zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(fWsnPLH5) | sFMiYaMK94T.oyaOvpOs(fWsnPLH6) | sFMiYaMK94T.oyaOvpOs(fCoerceAtLeast) | sFMiYaMK94T.oyaOvpOs(fWsnPLH7);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new r11p5ikb.N1vNRFSd(new Function3() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CustomInstrumentToolbarComposeKt.FeeDescriptionPopup$lambda$32$lambda$31(fCoerceAtLeast, fWsnPLH7, fWsnPLH6, fWsnPLH5, (FjpcyPCD) obj, (fu36n3.VVpVRy) obj2, (fxz8mb.AXWzg4r) obj3);
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final r11p5ikb.N1vNRFSd n1vNRFSd = (r11p5ikb.N1vNRFSd) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.window.RFQ3AA8.eLbhX59K(null, fxz8mb.U080F.eszJ2B0a(iRoundToInt, iE0iijGfH), onDismiss, new androidx.compose.ui.window.NUIvmoc(true, false, false, false, 14, (DefaultConstructorMarker) null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-436656107, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.FeeDescriptionPopup.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-436656107, i12, -1, "net.one97.paytm.nativesdk.paymethods.widgets.FeeDescriptionPopup.<anonymous> (CustomInstrumentToolbarCompose.kt:281)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(Wg91SLQ.eImdmIyv(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(250), 1, null), fxz8mb.GU39Hcg.qLLw0g(4), n1vNRFSd, false, 0L, 0L, 28, null);
                    SafeColors safeColors = SafeColors.INSTANCE;
                    androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhAXYSYCVY, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface3, R.color.pg_surface_3, sFMiYa2, 384), n1vNRFSd);
                    String str = description;
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhELbhX59K);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    float f13 = 12;
                    IvVqPzQ.aXYSYCVY(str, Db8eU7XV.uTIfLNK0(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(8) + fxz8mb.GU39Hcg.qLLw0g(f13)), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13)), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYa2, 384), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 3072, 0, 131056);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, (i11 & 896) | 27648, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XR9Xco
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.FeeDescriptionPopup$lambda$33(description, f10, onDismiss, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeDescriptionPopup$lambda$32$lambda$31(float f10, float f11, float f12, float f13, FjpcyPCD GenericShape, fu36n3.VVpVRy vVpVRy, fxz8mb.AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNullParameter(GenericShape, "$this$GenericShape");
        Intrinsics.checkNotNullParameter(aXWzg4r, "<unused var>");
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(f10, f11), (fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()) - f11) - f12);
        GenericShape.eszJ2B0a(fCoerceAtMost, f13);
        GenericShape.aXYSYCVY((f12 / 2.0f) + fCoerceAtMost, 0.0f);
        GenericShape.aXYSYCVY(fCoerceAtMost + f12, f13);
        GenericShape.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()) - f11, f13);
        float f14 = 2 * f11;
        float f15 = f13 + f14;
        GenericShape.uYRSwDm(new fu36n3.HicDZW(fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()) - f14, f13, fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()), f15), -90.0f, 90.0f, false);
        GenericShape.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()), fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0()) - f11);
        GenericShape.uYRSwDm(new fu36n3.HicDZW(fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()) - f14, fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0()) - f14, fu36n3.VVpVRy.rjljd6i(vVpVRy.uTIfLNK0()), fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0())), 0.0f, 90.0f, false);
        GenericShape.aXYSYCVY(f11, fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0()));
        GenericShape.uYRSwDm(new fu36n3.HicDZW(0.0f, fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0()) - f14, f14, fu36n3.VVpVRy.dUI84(vVpVRy.uTIfLNK0())), 90.0f, 90.0f, false);
        GenericShape.aXYSYCVY(0.0f, f11 + f13);
        GenericShape.uYRSwDm(new fu36n3.HicDZW(0.0f, f13, f14, f15), 180.0f, 90.0f, false);
        GenericShape.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeDescriptionPopup$lambda$33(String str, float f10, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FeeDescriptionPopup(str, f10, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0467, code lost:
    
        r6 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FeeDiscountDetails(final net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo r43, final java.lang.String r44, final kotlin.jvm.functions.Function1<? super net.one97.paytm.nativesdk.paymethods.model.ToolbarEvent, kotlin.Unit> r45, androidx.compose.runtime.SFMiYa r46, final int r47) {
        /*
            Method dump skipped, instruction units count: 1263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.FeeDiscountDetails(net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.SFMiYa, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeDiscountDetails$lambda$48$lambda$47$lambda$46(Function1 function1, FeesAndDiscountInfo feesAndDiscountInfo) {
        function1.invoke(new ToolbarEvent.FeeInfoClicked(feesAndDiscountInfo.getShowConvenienceFee(), feesAndDiscountInfo.getConvenienceFee(), feesAndDiscountInfo.getPlatformFee()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeeDiscountDetails$lambda$49(FeesAndDiscountInfo feesAndDiscountInfo, String str, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        FeeDiscountDetails(feesAndDiscountInfo, str, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:116:0x031b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0329  */
    /* JADX WARN: Code duplicated, block: B:121:0x035f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0362  */
    /* JADX WARN: Code duplicated, block: B:125:0x036b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0374  */
    /* JADX WARN: Code duplicated, block: B:132:0x0382  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0418  */
    /* JADX WARN: Code duplicated, block: B:146:0x0459  */
    /* JADX WARN: Code duplicated, block: B:149:0x0469  */
    /* JADX WARN: Code duplicated, block: B:153:0x0474  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x013d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x021f  */
    public static final void FeesItem(final String label, final String value, final boolean z10, String str, final Function0<Unit> onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        String str2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        FjjWA4N fjjWA4N;
        Object objSgXstV2;
        FjjWA4N fjjWA4N2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        String str3;
        int i15;
        FjjWA4N fjjWA4N3;
        FjjWA4N fjjWA4N4;
        androidx.compose.ui.JQAVH.MY3jR mY3jR5;
        boolean z11;
        androidx.compose.ui.JQAVH.MY3jR mY3jR6;
        int i16;
        final String str4;
        int i17;
        int i18;
        String str5;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str6;
        Object objSgXstV3;
        final FjjWA4N fjjWA4N5;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        boolean z12;
        boolean z13;
        Object objSgXstV4;
        final FjjWA4N fjjWA4N6;
        Object objSgXstV5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1755057174);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(label) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(value) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        int i19 = i11 & 8;
        if (i19 == 0) {
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i13 = 8192;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i19 != 0) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1755057174, i14, -1, "net.one97.paytm.nativesdk.paymethods.widgets.FeesItem (CustomInstrumentToolbarCompose.kt:153)");
                }
                sFMiYaMK94T.rJCQt16(-110527790);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-110525809);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Float.valueOf(0.0f), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
                mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR3.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR3.rjljd6i();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = bcXKTU.eszJ2B0a(mY3jR2, 1.0f, false);
                UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-1076333912);
                if (label.length() > 0) {
                    z11 = true;
                    str3 = str2;
                    fjjWA4N3 = fjjWA4N;
                    fjjWA4N4 = fjjWA4N2;
                    mY3jR5 = mY3jR2;
                    i15 = i14;
                    IvVqPzQ.aXYSYCVY(label, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i14 & 14) | 199680, 0, 131026);
                    sFMiYaMK94T = sFMiYaMK94T;
                } else {
                    str3 = str2;
                    i15 = i14;
                    fjjWA4N3 = fjjWA4N;
                    fjjWA4N4 = fjjWA4N2;
                    mY3jR5 = mY3jR2;
                    z11 = true;
                }
                sFMiYaMK94T.uYRSwDm();
                mY3jR6 = mY3jR5;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-1076325118);
                if (z10) {
                    sFMiYaMK94T.rJCQt16(-1076323161);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        fjjWA4N5 = fjjWA4N4;
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$14$lambda$13(fjjWA4N5, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        fjjWA4N5 = fjjWA4N4;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = AL02fFI.eszJ2B0a(mY3jR6, (Function1) objSgXstV3);
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                    function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_info_subs, sFMiYaMK94T, 0);
                    i17 = 12;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(12));
                    sFMiYaMK94T.rJCQt16(766177155);
                    i16 = i15;
                    if ((i16 & 7168) == 2048) {
                        z12 = z11;
                    } else {
                        z12 = false;
                    }
                    z13 = z12 | ((57344 & i16) == 16384 ? z11 : false);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (!z13 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                        str4 = str3;
                        fjjWA4N6 = fjjWA4N3;
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XbU7b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(str4, onClick, fjjWA4N6);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        str4 = str3;
                        fjjWA4N6 = fjjWA4N3;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i18 = 384;
                    androidx.compose.material3.Qq2TyU2J.eszJ2B0a(lNd998wELbhX59K, "Info", androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, false, null, null, (Function0) objSgXstV4, 7, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384), sFMiYaMK94T, 48, 0);
                    sFMiYaMK94T.rJCQt16(766190920);
                    if (FeesItem$lambda$8(fjjWA4N6) && str4.length() > 0) {
                        float fFeesItem$lambda$11 = FeesItem$lambda$11(fjjWA4N5);
                        sFMiYaMK94T.rJCQt16(766198498);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.W7Cnq5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(fjjWA4N6);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        FeeDescriptionPopup(str4, fFeesItem$lambda$11, (Function0) objSgXstV5, sFMiYaMK94T, ((i16 >> 9) & 14) | 384);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                } else {
                    i16 = i15;
                    str4 = str3;
                    i17 = 12;
                    i18 = 384;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(1267388933);
                if (value.length() > 0) {
                    str5 = str4;
                    sFMiYa2 = sFMiYaMK94T;
                    IvVqPzQ.aXYSYCVY(value, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, i18), fxz8mb.XR9Xco.rjljd6i(i17), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i16 >> 3) & 14) | 199680, 0, 131026);
                } else {
                    str5 = str4;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str6 = str5;
            } else {
                sFMiYaMK94T.qLLw0g();
                str6 = str;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CustomInstrumentToolbarComposeKt.FeesItem$lambda$22(label, value, z10, str6, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onClick)) {
                i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i13 = 8192;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 9363) == 9362) {
            if (i19 != 0) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1755057174, i14, -1, "net.one97.paytm.nativesdk.paymethods.widgets.FeesItem (CustomInstrumentToolbarCompose.kt:153)");
            }
            sFMiYaMK94T.rJCQt16(-110527790);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-110525809);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Float.valueOf(0.0f), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl2 = n1vNRFSd2.ivfTYNl();
            mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(xbU7bIvfTYNl2, mY3jR3.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR4.ivfTYNl());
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
            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR3.rjljd6i();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = bcXKTU2.eszJ2B0a(mY3jR2, 1.0f, false);
            UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR4.dUI84());
            function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR4.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-1076333912);
            if (label.length() > 0) {
                z11 = true;
                str3 = str2;
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                mY3jR5 = mY3jR2;
                i15 = i14;
                IvVqPzQ.aXYSYCVY(label, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i14 & 14) | 199680, 0, 131026);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                str3 = str2;
                i15 = i14;
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                mY3jR5 = mY3jR2;
                z11 = true;
            }
            sFMiYaMK94T.uYRSwDm();
            mY3jR6 = mY3jR5;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-1076325118);
            if (z10) {
                sFMiYaMK94T.rJCQt16(-1076323161);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    fjjWA4N5 = fjjWA4N4;
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$14$lambda$13(fjjWA4N5, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    fjjWA4N5 = fjjWA4N4;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = AL02fFI.eszJ2B0a(mY3jR6, (Function1) objSgXstV3);
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR4.dUI84());
                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_info_subs, sFMiYaMK94T, 0);
                i17 = 12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(12));
                sFMiYaMK94T.rJCQt16(766177155);
                i16 = i15;
                if ((i16 & 7168) == 2048) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                z13 = z12 | ((57344 & i16) == 16384 ? z11 : false);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    str4 = str3;
                    fjjWA4N6 = fjjWA4N3;
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(str4, onClick, fjjWA4N6);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    str4 = str3;
                    fjjWA4N6 = fjjWA4N3;
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(str4, onClick, fjjWA4N6);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = 384;
                androidx.compose.material3.Qq2TyU2J.eszJ2B0a(lNd998wELbhX59K2, "Info", androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA2, false, null, null, (Function0) objSgXstV4, 7, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.rJCQt16(766190920);
                if (FeesItem$lambda$8(fjjWA4N6)) {
                    float fFeesItem$lambda$12 = FeesItem$lambda$11(fjjWA4N5);
                    sFMiYaMK94T.rJCQt16(766198498);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(fjjWA4N6);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    FeeDescriptionPopup(str4, fFeesItem$lambda$12, (Function0) objSgXstV5, sFMiYaMK94T, ((i16 >> 9) & 14) | 384);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            } else {
                i16 = i15;
                str4 = str3;
                i17 = 12;
                i18 = 384;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1267388933);
            if (value.length() > 0) {
                str5 = str4;
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.aXYSYCVY(value, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, i18), fxz8mb.XR9Xco.rjljd6i(i17), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i16 >> 3) & 14) | 199680, 0, 131026);
            } else {
                str5 = str4;
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
        } else {
            if (i19 != 0) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1755057174, i14, -1, "net.one97.paytm.nativesdk.paymethods.widgets.FeesItem (CustomInstrumentToolbarCompose.kt:153)");
            }
            sFMiYaMK94T.rJCQt16(-110527790);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-110525809);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Float.valueOf(0.0f), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl3 = n1vNRFSd3.ivfTYNl();
            mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(xbU7bIvfTYNl3, mY3jR3.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
            mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR4.osx7Pl0E());
            BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i3 = mY3jR3.rjljd6i();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = bcXKTU3.eszJ2B0a(mY3jR2, 1.0f, false);
            UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Rjljd6i3, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR4.dUI84());
            function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR4.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-1076333912);
            if (label.length() > 0) {
                z11 = true;
                str3 = str2;
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                mY3jR5 = mY3jR2;
                i15 = i14;
                IvVqPzQ.aXYSYCVY(label, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, (i14 & 14) | 199680, 0, 131026);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                str3 = str2;
                i15 = i14;
                fjjWA4N3 = fjjWA4N;
                fjjWA4N4 = fjjWA4N2;
                mY3jR5 = mY3jR2;
                z11 = true;
            }
            sFMiYaMK94T.uYRSwDm();
            mY3jR6 = mY3jR5;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-1076325118);
            if (z10) {
                sFMiYaMK94T.rJCQt16(-1076323161);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    fjjWA4N5 = fjjWA4N4;
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$14$lambda$13(fjjWA4N5, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    fjjWA4N5 = fjjWA4N4;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = AL02fFI.eszJ2B0a(mY3jR6, (Function1) objSgXstV3);
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR4.dUI84());
                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_info_subs, sFMiYaMK94T, 0);
                i17 = 12;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(12));
                sFMiYaMK94T.rJCQt16(766177155);
                i16 = i15;
                if ((i16 & 7168) == 2048) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                z13 = z12 | ((57344 & i16) == 16384 ? z11 : false);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    str4 = str3;
                    fjjWA4N6 = fjjWA4N3;
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(str4, onClick, fjjWA4N6);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    str4 = str3;
                    fjjWA4N6 = fjjWA4N3;
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(str4, onClick, fjjWA4N6);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = 384;
                androidx.compose.material3.Qq2TyU2J.eszJ2B0a(lNd998wELbhX59K3, "Info", androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA3, false, null, null, (Function0) objSgXstV4, 7, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384), sFMiYaMK94T, 48, 0);
                sFMiYaMK94T.rJCQt16(766190920);
                if (FeesItem$lambda$8(fjjWA4N6)) {
                    float fFeesItem$lambda$13 = FeesItem$lambda$11(fjjWA4N5);
                    sFMiYaMK94T.rJCQt16(766198498);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CustomInstrumentToolbarComposeKt.FeesItem$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(fjjWA4N6);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    FeeDescriptionPopup(str4, fFeesItem$lambda$13, (Function0) objSgXstV5, sFMiYaMK94T, ((i16 >> 9) & 14) | 384);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            } else {
                i16 = i15;
                str4 = str3;
                i17 = 12;
                i18 = 384;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1267388933);
            if (value.length() > 0) {
                str5 = str4;
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.aXYSYCVY(value, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, i18), fxz8mb.XR9Xco.rjljd6i(i17), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, ((i16 >> 3) & 14) | 199680, 0, 131026);
            } else {
                str5 = str4;
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str6 = str5;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.FeesItem$lambda$22(label, value, z10, str6, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float FeesItem$lambda$11(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).floatValue();
    }

    private static final void FeesItem$lambda$12(FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeesItem$lambda$21$lambda$20$lambda$14$lambda$13(FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        FeesItem$lambda$12(fjjWA4N, fu36n3.W7Cnq5.uTIfLNK0(coordinates.egsKh(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeesItem$lambda$21$lambda$20$lambda$19$lambda$16$lambda$15(String str, Function0 function0, FjjWA4N fjjWA4N) {
        if (str.length() > 0) {
            FeesItem$lambda$9(fjjWA4N, !FeesItem$lambda$8(fjjWA4N));
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeesItem$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(FjjWA4N fjjWA4N) {
        FeesItem$lambda$9(fjjWA4N, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeesItem$lambda$22(String str, String str2, boolean z10, String str3, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        FeesItem(str, str2, z10, str3, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private static final boolean FeesItem$lambda$8(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    private static final void FeesItem$lambda$9(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final void GreetingPreview(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-205994082);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-205994082, i10, -1, "net.one97.paytm.nativesdk.paymethods.widgets.GreetingPreview (CustomInstrumentToolbarCompose.kt:810)");
            }
            for (int i11 = 0; i11 < 3; i11++) {
                ShimmerBox(Db8eU7XV.q1ORKN(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16)), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 1, null), sFMiYaMK94T, 6, 0);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.GreetingPreview$lambda$93(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GreetingPreview$lambda$93(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        GreetingPreview(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void MerchantLogo(final String url, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(url, "url");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1310039725);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(url) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1310039725, i11, -1, "net.one97.paytm.nativesdk.paymethods.widgets.MerchantLogo (CustomInstrumentToolbarCompose.kt:606)");
            }
            if (StringsKt.isBlank(url)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.Lx1jI
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CustomInstrumentToolbarComposeKt.MerchantLogo$lambda$66(url, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYaMK94T.rJCQt16(-918237046);
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-918235062);
            boolean z11 = i12 == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final FjjWA4N fjjWA4N2 = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (MerchantLogo$lambda$71(fjjWA4N2)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.VVpVRy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CustomInstrumentToolbarComposeKt.MerchantLogo$lambda$73(url, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zShouldShowMerchantLogoBackdrop = shouldShowMerchantLogoBackdrop(url, MerchantLogo$lambda$68(fjjWA4N));
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_48dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-918212431);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = zShouldShowMerchantLogoBackdrop ? androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR, r11p5ikb.GU39Hcg.oZ7qYn()), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.backgroundUniversalLight, R.color.pg_background_universal_light, sFMiYaMK94T, 384), null, 2, null) : mY3jR;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhJAM6dcNA.ivfTYNl(jqavhZDWsfFRp);
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.sVizei(1168752438, url);
            sFMiYaMK94T.rJCQt16(1168754039);
            boolean zMTWLV = (i12 == 4) | sFMiYaMK94T.mTWLV(fjjWA4N) | sFMiYaMK94T.mTWLV(fjjWA4N2);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomInstrumentToolbarComposeKt.MerchantLogo$lambda$77$lambda$76$lambda$75(url, fjjWA4N, fjjWA4N2, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV3, Db8eU7XV.zPJpxWz(Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0)), null, sFMiYaMK94T, 0, 4);
            sFMiYaMK94T.gOqrBax();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo3 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo3 != null) {
            oTtpwHNyeBEo3.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.MerchantLogo$lambda$78(url, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MerchantLogo$lambda$66(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        MerchantLogo(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final boolean MerchantLogo$lambda$68(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MerchantLogo$lambda$69(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    private static final boolean MerchantLogo$lambda$71(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MerchantLogo$lambda$72(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MerchantLogo$lambda$73(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        MerchantLogo(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView MerchantLogo$lambda$77$lambda$76$lambda$75(String str, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, Context viewContext) {
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        ImageView imageView = new ImageView(viewContext);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context applicationContext = viewContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(applicationContext), str, null, 2, null).gbFHS2(imageView, new CustomInstrumentToolbarComposeKt$MerchantLogo$3$1$1$1$1(imageView, fjjWA4N, fjjWA4N2));
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MerchantLogo$lambda$78(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        MerchantLogo(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x04bd, code lost:
    
        r7 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OffusHeader(final net.one97.paytm.nativesdk.paymethods.model.ToolbarUiState r47, final boolean r48, final kotlin.jvm.functions.Function0<kotlin.Unit> r49, androidx.compose.runtime.SFMiYa r50, final int r51) {
        /*
            Method dump skipped, instruction units count: 1434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.OffusHeader(net.one97.paytm.nativesdk.paymethods.model.ToolbarUiState, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffusHeader$lambda$64$lambda$63$lambda$62$lambda$61$lambda$60(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OffusHeader$lambda$65(ToolbarUiState toolbarUiState, boolean z10, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        OffusHeader(toolbarUiState, z10, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void PaymentHeader(final ToolbarUiState uiState, Function1<? super ToolbarEvent, Unit> function1, final boolean z10, final Function1<? super Boolean, Unit> setToggleViewDetail, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String merchantLogoUrl;
        final Function1<? super ToolbarEvent, Unit> onEvent = function1;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Intrinsics.checkNotNullParameter(setToggleViewDetail, "setToggleViewDetail");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(84544522);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(uiState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onEvent) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(setToggleViewDetail) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(84544522, i11, -1, "net.one97.paytm.nativesdk.paymethods.widgets.PaymentHeader (CustomInstrumentToolbarCompose.kt:98)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 7, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1606333177);
            boolean z11 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CustomInstrumentToolbarComposeKt.PaymentHeader$lambda$5$lambda$1$lambda$0(onEvent);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            float f10 = 16;
            int i12 = i11;
            androidx.compose.material3.EY5bX.eszJ2B0a((Function0) objSgXstV, Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR, mY3jR2.uYRSwDm()), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), false, null, null, ComposableSingletons$CustomInstrumentToolbarComposeKt.INSTANCE.m1975getLambda1$nativesdk_release(), sFMiYaMK94T, 196608, 28);
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = (!SDKUtility.isAppInvokeFlow() || (merchantLogoUrl = uiState.getMerchantLogoUrl()) == null || merchantLogoUrl.length() == 0) ? Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null) : Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(40), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(308570247);
            boolean z12 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CustomInstrumentToolbarComposeKt.PaymentHeader$lambda$5$lambda$4$lambda$3$lambda$2(setToggleViewDetail, z10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i13 = (i12 & 14) | ((i12 >> 3) & 112);
            OffusHeader(uiState, z10, (Function0) objSgXstV2, sFMiYaMK94T, i13);
            int i14 = ((i12 << 3) & 896) | i13;
            onEvent = function1;
            PaymentSummaryDetails(uiState, z10, onEvent, sFMiYaMK94T, i14);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.PaymentHeader$lambda$6(uiState, onEvent, z10, setToggleViewDetail, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentHeader$lambda$5$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(ToolbarEvent.BackClicked.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentHeader$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentHeader$lambda$6(ToolbarUiState toolbarUiState, Function1 function1, boolean z10, Function1 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PaymentHeader(toolbarUiState, function1, z10, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void PaymentSummaryDetails(final ToolbarUiState uiState, final boolean z10, final Function1<? super ToolbarEvent, Unit> onEvent, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(311012070);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(uiState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onEvent) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(311012070, i11, -1, "net.one97.paytm.nativesdk.paymethods.widgets.PaymentSummaryDetails (CustomInstrumentToolbarCompose.kt:307)");
            }
            sFMiYaMK94T.rJCQt16(1470860020);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            if (isViewDetailVisble(uiState) && !PaymentSummaryDetails$lambda$35(fjjWA4N)) {
                PaymentSummaryDetails$lambda$36(fjjWA4N, true);
                onEvent.invoke(ToolbarEvent.feeDisplayedForFirstTime.INSTANCE);
            }
            if (z10) {
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(16));
                androidx.compose.material3.JQAVH jqavh = androidx.compose.material3.JQAVH.eszJ2B0a;
                long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384);
                int i12 = androidx.compose.material3.JQAVH.aXYSYCVY;
                androidx.compose.material3.HicDZW hicDZWAXYSYCVY = jqavh.aXYSYCVY(jM1963colorwmQWz5c, 0L, 0L, 0L, sFMiYaMK94T, i12 << 12, 14);
                androidx.compose.material3.Lx1jI lx1jIELbhX59K = jqavh.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (i12 << 18) | 6, 62);
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-121753302, true, new Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.PaymentSummaryDetails.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.NUIvmoc nUIvmoc, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                        invoke(nUIvmoc, sFMiYa3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.layout.NUIvmoc Card, androidx.compose.runtime.SFMiYa sFMiYa3, int i13) {
                        androidx.compose.ui.JQAVH jqavhUTIfLNK0;
                        Intrinsics.checkNotNullParameter(Card, "$this$Card");
                        if ((i13 & 17) == 16 && sFMiYa3.aXYSYCVY()) {
                            sFMiYa3.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-121753302, i13, -1, "net.one97.paytm.nativesdk.paymethods.widgets.PaymentSummaryDetails.<anonymous> (CustomInstrumentToolbarCompose.kt:321)");
                        }
                        if (CustomInstrumentToolbarComposeKt.isViewDetailVisble(uiState) || uiState.getFeesAndDiscountInfo().getShowLoader()) {
                            float f10 = 16;
                            jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(8));
                        } else {
                            jqavhUTIfLNK0 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        ToolbarUiState toolbarUiState = uiState;
                        Function1<ToolbarEvent, Unit> function1 = onEvent;
                        UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa3, 0);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhUTIfLNK0);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                        Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                        Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        CustomInstrumentToolbarComposeKt.FeeDiscountDetails(toolbarUiState.getFeesAndDiscountInfo(), toolbarUiState.getActualAmount(), function1, sFMiYa3, 0);
                        sFMiYa3.rJCQt16(-484375351);
                        if (toolbarUiState.isSubscriptionFlow()) {
                            CustomInstrumentToolbarComposeKt.SubscriptionDetails(toolbarUiState.getSubscriptionInfo(), function1, toolbarUiState.getFeesAndDiscountInfo(), sFMiYa3, 0);
                        }
                        sFMiYa3.uYRSwDm();
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYaMK94T, 54);
                sFMiYaMK94T = sFMiYaMK94T;
                androidx.compose.material3.Bv3FS.eszJ2B0a(jqavhOZ7qYn, w7Cnq5IvfTYNl, hicDZWAXYSYCVY, lx1jIELbhX59K, null, mY3jRIvfTYNl, sFMiYaMK94T, 196614, 16);
            }
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.PaymentSummaryDetails$lambda$37(uiState, z10, onEvent, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PaymentSummaryDetails$lambda$35(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    private static final void PaymentSummaryDetails$lambda$36(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentSummaryDetails$lambda$37(ToolbarUiState toolbarUiState, boolean z10, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PaymentSummaryDetails(toolbarUiState, z10, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void ShimmerBox(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1253908254);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1253908254, i12, -1, "net.one97.paytm.nativesdk.paymethods.widgets.ShimmerBox (CustomInstrumentToolbarCompose.kt:770)");
            }
            final QwG7ExJ qwG7ExJEszJ2B0a = O0DWnU.eszJ2B0a(O0DWnU.eLbhX59K("shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1200, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), VX4rr.Restart, 0L, 4, null), "shimmerAnim", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (QChIE25g.zDWsfFRp << 9), 0);
            long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.backgroundNeutralWeak, R.color.pg_background_neutral_weak, sFMiYaMK94T, 384);
            final List listListOf = CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(jM1963colorwmQWz5c, 0.6f, 0.0f, 0.0f, 0.0f, 14, null)), ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(jM1963colorwmQWz5c, 0.2f, 0.0f, 0.0f, 0.0f, 14, null)), ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(jM1963colorwmQWz5c, 0.6f, 0.0f, 0.0f, 0.0f, 14, null))});
            jqavh3 = jqavh4;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(jqavh3, null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130239480, true, new Function3<androidx.compose.foundation.layout.SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.ShimmerBox.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa3, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                    invoke(sFMiYa3, sFMiYa4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa3, int i14) {
                    int i15;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i14 & 6) == 0) {
                        i15 = i14 | (sFMiYa3.mTWLV(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i15 = i14;
                    }
                    if ((i15 & 19) == 18 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1130239480, i15, -1, "net.one97.paytm.nativesdk.paymethods.widgets.ShimmerBox.<anonymous> (CustomInstrumentToolbarCompose.kt:790)");
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16)), androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, listListOf, fu36n3.GU39Hcg.eszJ2B0a(CustomInstrumentToolbarComposeKt.ShimmerBox$lambda$90(qwG7ExJEszJ2B0a) - ((fxz8mb.LNd998w) sFMiYa3.gA0EO(CuakH3s9.ivfTYNl())).wsnPLH(BoxWithConstraints.ivfTYNl()), 0.0f), fu36n3.GU39Hcg.eszJ2B0a(CustomInstrumentToolbarComposeKt.ShimmerBox$lambda$90(qwG7ExJEszJ2B0a), 0.0f), 0, 8, null), null, 0.0f, 6, null), sFMiYa3, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | 3072, 6);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.ShimmerBox$lambda$91(jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ShimmerBox$lambda$90(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShimmerBox$lambda$91(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ShimmerBox(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void SubscriptionDetails(final SubscriptionInfo subscriptionInfo, final Function1<? super ToolbarEvent, Unit> onEvent, final FeesAndDiscountInfo feesAndDiscountInfo, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        boolean z10;
        String string;
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-938770705);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(subscriptionInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onEvent) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(feesAndDiscountInfo) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-938770705, i11, -1, "net.one97.paytm.nativesdk.paymethods.widgets.SubscriptionDetails (CustomInstrumentToolbarCompose.kt:482)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sendViewDetailGAEvent(feesAndDiscountInfo);
            if (subscriptionInfo != null) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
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
                sFMiYaMK94T.rJCQt16(-1675241913);
                String recurringAmount = subscriptionInfo.getRecurringAmount();
                if (recurringAmount == null || recurringAmount.length() == 0) {
                    i12 = i11;
                    mY3jR = mY3jR2;
                    z10 = false;
                } else {
                    int i13 = i11;
                    String recurringAmountText = subscriptionInfo.getRecurringAmountText();
                    String recurringAmount2 = subscriptionInfo.getRecurringAmount();
                    sFMiYaMK94T.rJCQt16(-1675238315);
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i12 = i13;
                    mY3jR = mY3jR2;
                    z10 = false;
                    FeesItem(recurringAmountText, recurringAmount2, false, null, (Function0) objSgXstV, sFMiYaMK94T, 24960, 8);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1675235736);
                String frequencyValue = subscriptionInfo.getFrequencyValue();
                if (frequencyValue != null && frequencyValue.length() != 0) {
                    String recurringFrequencyText = subscriptionInfo.getRecurringFrequencyText();
                    String frequencyValue2 = subscriptionInfo.getFrequencyValue();
                    sFMiYaMK94T.rJCQt16(-1675232107);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    FeesItem(recurringFrequencyText, frequencyValue2, false, null, (Function0) objSgXstV2, sFMiYaMK94T, 24960, 8);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                Context activity = ViewKeyboardUtils.getActivity(context);
                if (activity == null || (string = activity.getString(R.string.pg_know_more)) == null) {
                    string = "";
                }
                String str = string;
                long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(12);
                sFMiYaMK94T.rJCQt16(-1675219736);
                boolean z11 = (i12 & 112) == 32 ? true : z10;
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.NUIvmoc
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomInstrumentToolbarComposeKt.SubscriptionDetails$lambda$57$lambda$56$lambda$55$lambda$54(onEvent);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                IvVqPzQ.aXYSYCVY(str, androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR, false, null, null, (Function0) objSgXstV3, 7, null), jM1963colorwmQWz5c, jRjljd6i, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131056);
                sFMiYaMK94T = sFMiYaMK94T;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.SubscriptionDetails$lambda$58(subscriptionInfo, onEvent, feesAndDiscountInfo, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscriptionDetails$lambda$57$lambda$56$lambda$55$lambda$54(Function1 function1) {
        function1.invoke(ToolbarEvent.SubscriptionInfoClicked.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscriptionDetails$lambda$58(SubscriptionInfo subscriptionInfo, Function1 function1, FeesAndDiscountInfo feesAndDiscountInfo, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        SubscriptionDetails(subscriptionInfo, function1, feesAndDiscountInfo, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isFeesOrDiscountApplied(FeesAndDiscountInfo feesAndDiscountInfo) {
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        if (feesAndDiscountInfo.getShowPlatformFee() && feesAndDiscountInfo.getPlatformFee().length() > 0) {
            return true;
        }
        if (!feesAndDiscountInfo.getShowConvenienceFee() || feesAndDiscountInfo.getConvenienceFee().length() <= 0) {
            return feesAndDiscountInfo.getShowDiscount() && feesAndDiscountInfo.getDiscount().length() > 0;
        }
        return true;
    }

    public static final boolean isViewDetailVisble(ToolbarUiState uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        if (uiState.isSubscriptionFlow()) {
            return true;
        }
        return (uiState.getFeesAndDiscountInfo().getShowPlatformFee() && uiState.getFeesAndDiscountInfo().getPlatformFee().length() > 0) || (uiState.getFeesAndDiscountInfo().getShowConvenienceFee() && uiState.getFeesAndDiscountInfo().getConvenienceFee().length() > 0) || ((uiState.getFeesAndDiscountInfo().getShowDiscount() && uiState.getFeesAndDiscountInfo().getDiscount().length() > 0) || uiState.getFeesAndDiscountInfo().getShowAdditionalFee());
    }

    public static final Pair<Integer, Integer> purposeOfPaymentColorTokens() {
        return TuplesKt.to(Integer.valueOf(Kc.AAnYcst.textNeutralStrong), Integer.valueOf(R.color.pg_text_neutral_strong));
    }

    public static final void sendViewDetailGAEvent(FeesAndDiscountInfo feesAndDiscountInfo) {
        String str;
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        if (isFeesOrDiscountApplied(feesAndDiscountInfo) || feesAndDiscountInfo.getShowAdditionalFee()) {
            if (feesAndDiscountInfo.getShowPlatformFee() && feesAndDiscountInfo.getPlatformFee().length() > 0 && feesAndDiscountInfo.getShowConvenienceFee() && feesAndDiscountInfo.getConvenienceFee().length() > 0) {
                str = SDKConstants.PG_GA_EVENT_BOTH_FEES;
            } else if (!feesAndDiscountInfo.getShowPlatformFee() || feesAndDiscountInfo.getPlatformFee().length() <= 0) {
                str = (!feesAndDiscountInfo.getShowConvenienceFee() || feesAndDiscountInfo.getConvenienceFee().length() <= 0) ? "" : SDKConstants.PG_GA_EVENT_CF;
            } else {
                str = SDKConstants.PG_GA_EVENT_PF;
            }
            AnalyticsEventUtils.sendViewDetailExpandedEvent(str, (!feesAndDiscountInfo.getShowDiscount() || feesAndDiscountInfo.getDiscount().length() <= 0) ? SDKConstants.GA_NO : SDKConstants.GA_YES);
        }
    }

    public static final boolean shouldShowMerchantLogoBackdrop(String str, boolean z10) {
        return (str == null || StringsKt.isBlank(str) || !z10) ? false : true;
    }

    public static final void AnimatedTitleText(final String titleText, final FeesAndDiscountInfo feesAndDiscountInfo, final double d10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        DefaultConstructorMarker defaultConstructorMarker;
        int i12;
        String strSubstring;
        String strSubstring2;
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        String value;
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(feesAndDiscountInfo, "feesAndDiscountInfo");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1329083770);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(titleText) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(feesAndDiscountInfo) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.c1pvtY(d10) ? 256 : 128;
        }
        int i13 = i11;
        if ((i13 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1329083770, i13, -1, "net.one97.paytm.nativesdk.paymethods.widgets.AnimatedTitleText (CustomInstrumentToolbarCompose.kt:689)");
            }
            sFMiYaMK94T.rJCQt16(-1846383971);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Regex(RMYshdd.Ran);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Regex regex = (Regex) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1846382049);
            int i14 = i13 & 14;
            boolean z10 = i14 == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = Regex.find$default(regex, titleText, 0, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            MatchResult matchResult = (MatchResult) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            boolean z11 = matchResult != null;
            String str = (matchResult == null || (groups = matchResult.getGroups()) == null || (matchGroup = groups.get(1)) == null || (value = matchGroup.getValue()) == null) ? titleText : value;
            sFMiYaMK94T.rJCQt16(-1846376774);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Double.valueOf(d10), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            String str2 = str;
            Double dValueOf = Double.valueOf(d10);
            Boolean boolValueOf = Boolean.valueOf(feesAndDiscountInfo.getShowLoader());
            Boolean boolValueOf2 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-1846367102);
            boolean zRtsRj = sFMiYaMK94T.rtsRj(z11) | ((i13 & 112) == 32) | ((i13 & 896) == 256);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zRtsRj || objSgXstV4 == mY3jR.eszJ2B0a()) {
                defaultConstructorMarker = null;
                i12 = 1;
                CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1 customInstrumentToolbarComposeKt$AnimatedTitleText$1$1 = new CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1(z11, feesAndDiscountInfo, d10, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(customInstrumentToolbarComposeKt$AnimatedTitleText$1$1);
                objSgXstV4 = customInstrumentToolbarComposeKt$AnimatedTitleText$1$1;
            } else {
                defaultConstructorMarker = null;
                i12 = 1;
            }
            sFMiYaMK94T.uYRSwDm();
            DefaultConstructorMarker defaultConstructorMarker2 = defaultConstructorMarker;
            int i15 = i12;
            CWlPQz9u.ivfTYNl(dValueOf, boolValueOf, boolValueOf2, (Function2) objSgXstV4, sFMiYaMK94T, (i13 >> 6) & 14);
            sFMiYaMK94T.rJCQt16(-1846350282);
            if (!z11) {
                IvVqPzQ.aXYSYCVY(titleText, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(24), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, i14 | 199680, 0, 131026);
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.MY3jR
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CustomInstrumentToolbarComposeKt.AnimatedTitleText$lambda$85(titleText, feesAndDiscountInfo, d10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYaMK94T.uYRSwDm();
            String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(AnimatedTitleText$lambda$82(fjjWA4N));
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strPriceWithDecimal, '.', 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                strSubstring = strPriceWithDecimal.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = strPriceWithDecimal;
            }
            if (iIndexOf$default >= 0) {
                strSubstring2 = strPriceWithDecimal.substring(iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = "";
            }
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, i15, defaultConstructorMarker2);
            long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(24);
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR3 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            int iMTWLV = mY3jR2.mTWLV(new androidx.compose.ui.text.EY5bX(0L, jRjljd6i, mY3jR3.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65529, (DefaultConstructorMarker) null));
            try {
                mY3jR2.zPJpxWz(str2 + strSubstring);
                Unit unit = Unit.INSTANCE;
                mY3jR2.uTIfLNK0(iMTWLV);
                if (strSubstring2.length() > 0) {
                    int iMTWLV2 = mY3jR2.mTWLV(new androidx.compose.ui.text.EY5bX(0L, fxz8mb.XR9Xco.rjljd6i(12), mY3jR3.dUI84(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65529, (DefaultConstructorMarker) null));
                    try {
                        mY3jR2.zPJpxWz(strSubstring2);
                        mY3jR2.uTIfLNK0(iMTWLV2);
                    } catch (Throwable th2) {
                        mY3jR2.uTIfLNK0(iMTWLV2);
                        throw th2;
                    }
                }
                IvVqPzQ.eLbhX59K(mY3jR2.rJCQt16(), null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYaMK94T, 0, 0, 262138);
                sFMiYaMK94T = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } catch (Throwable th3) {
                mY3jR2.uTIfLNK0(iMTWLV);
                throw th3;
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomInstrumentToolbarComposeKt.AnimatedTitleText$lambda$89(titleText, feesAndDiscountInfo, d10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
