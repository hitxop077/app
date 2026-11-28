package net.one97.paytm.nativesdk.instruments.upicircle;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/UpiCircleInstrumentRules;", "", "<init>", "()V", "isPerTxnLimitBreached", "", "detail", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "shouldHideInstrumentCompletely", "isTotalBalanceInsufficientForTxn", "totalInstantDiscount", "", "instrumentConvenienceFee", "isBalanceInsufficientForOrdering", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleInstrumentRules {
    public static final int $stable = 0;
    public static final UpiCircleInstrumentRules INSTANCE = new UpiCircleInstrumentRules();

    private UpiCircleInstrumentRules() {
    }

    public final boolean isBalanceInsufficientForOrdering(VpaBankAccountDetail detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        return isTotalBalanceInsufficientForTxn(detail, 0.0d, 0.0d);
    }

    public final boolean isPerTxnLimitBreached(VpaBankAccountDetail detail, PaymentModes paymentModes) {
        String circleLimit;
        Intrinsics.checkNotNullParameter(detail, "detail");
        SourceMeta sourceMeta = detail.getSourceMeta();
        if (sourceMeta == null || (circleLimit = sourceMeta.getCircleLimit()) == null || StringsKt.isBlank(circleLimit)) {
            return false;
        }
        return PaymentCalcUtils.isUpiLimitLessThanDiffAmount(circleLimit);
    }

    public final boolean isTotalBalanceInsufficientForTxn(VpaBankAccountDetail detail, double totalInstantDiscount, double instrumentConvenienceFee) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Double totalBalance = detail.getTotalBalance();
        if (totalBalance != null) {
            return !PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(String.valueOf(totalBalance.doubleValue()), totalInstantDiscount, false, instrumentConvenienceFee, VerticalFeeUtility.INSTANCE.getPlatformFee());
        }
        return false;
    }

    public final boolean shouldHideInstrumentCompletely(VpaBankAccountDetail detail, PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        return isPerTxnLimitBreached(detail, paymentModes);
    }
}
