package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferUiState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ChargesAndOfferDetailComposeView$createComposeView$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ChargesAndOfferDetailViewModel $viewModel;

    public ChargesAndOfferDetailComposeView$createComposeView$1$1(ChargesAndOfferDetailViewModel chargesAndOfferDetailViewModel, Context context) {
        this.$viewModel = chargesAndOfferDetailViewModel;
        this.$context = context;
    }

    private static final ChargesAndOfferUiState invoke$lambda$0(QwG7ExJ qwG7ExJ) {
        return (ChargesAndOfferUiState) qwG7ExJ.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Context context, QwG7ExJ qwG7ExJ) {
        VerticalFeeUtility.showChargesInfoDetailBottomSheet$default(VerticalFeeUtility.INSTANCE, context, invoke$lambda$0(qwG7ExJ).isConvenienceFeeVisible(), (String) null, (String) null, 12, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Context context, String tncUrl) {
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        ChargesAndOfferDetailComposeView.INSTANCE.openTncBottomSheet(context, tncUrl);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(Context context, QwG7ExJ qwG7ExJ) {
        ChargesAndOfferDetailComposeView.INSTANCE.openItemWiseDiscountSheet(context, invoke$lambda$0(qwG7ExJ));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(76775591, i10, -1, "net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailComposeView.createComposeView.<anonymous>.<anonymous> (ChargesAndOfferDetailComposeView.kt:114)");
        }
        final QwG7ExJ qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(this.$viewModel.getUiState(), null, null, null, sFMiYa, 0, 7);
        ChargesAndOfferUiState chargesAndOfferUiStateInvoke$lambda$0 = invoke$lambda$0(qwG7ExJELbhX59K);
        sFMiYa.rJCQt16(1101436948);
        boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJELbhX59K) | sFMiYa.aNB31q(this.$context);
        final Context context = this.$context;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChargesAndOfferDetailComposeView$createComposeView$1$1.invoke$lambda$2$lambda$1(context, qwG7ExJELbhX59K);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        Function0 function0 = (Function0) objSgXstV;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1101447523);
        boolean zANB31q = sFMiYa.aNB31q(this.$context);
        final Context context2 = this.$context;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChargesAndOfferDetailComposeView$createComposeView$1$1.invoke$lambda$4$lambda$3(context2, (String) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        Function1 function1 = (Function1) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(1101452161);
        boolean zANB31q2 = sFMiYa.aNB31q(this.$context) | sFMiYa.mTWLV(qwG7ExJELbhX59K);
        final Context context3 = this.$context;
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChargesAndOfferDetailComposeView$createComposeView$1$1.invoke$lambda$6$lambda$5(context3, qwG7ExJELbhX59K);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        ChargesAndOfferDetailScreenKt.ChargesAndOfferDetailScreen(chargesAndOfferUiStateInvoke$lambda$0, function0, function1, (Function0) objSgXstV3, sFMiYa, 0, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
