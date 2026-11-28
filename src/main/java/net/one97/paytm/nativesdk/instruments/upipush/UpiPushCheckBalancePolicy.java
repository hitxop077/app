package net.one97.paytm.nativesdk.instruments.upipush;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0007¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/UpiPushCheckBalancePolicy;", "", "<init>", "()V", "shouldEvaluateSufficientBalance", "", "isBankOffersAvailable", "isChargesAndOfferFetched", "shouldDisableForInsufficientBalance", PayUtility.AVAILABLE_BALANCE, "", "isBalanceFetchHit", "isAmountSufficient", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPushCheckBalancePolicy {
    public static final int $stable = 0;
    public static final UpiPushCheckBalancePolicy INSTANCE = new UpiPushCheckBalancePolicy();

    private UpiPushCheckBalancePolicy() {
    }

    @JvmStatic
    public static final boolean shouldDisableForInsufficientBalance(double availableBalance, boolean isBalanceFetchHit, boolean isAmountSufficient) {
        if (availableBalance >= 0.0d && isBalanceFetchHit) {
            return !isAmountSufficient;
        }
        return false;
    }

    @JvmStatic
    public static final boolean shouldEvaluateSufficientBalance(boolean isBankOffersAvailable, boolean isChargesAndOfferFetched) {
        return true;
    }
}
