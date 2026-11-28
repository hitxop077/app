package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.Pair;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.PGFPOSinglePayOptionResponse;
import net.one97.paytm.nativesdk.common.model.PGPostTxnUIModel;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PayOptionRemainingLimit;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.common.model.RiskConvFeeModel;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.TransactionInfo;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0007J\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0007J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\b\u0010\u001c\u001a\u00020\u0005H\u0007J\b\u0010\u001d\u001a\u00020\u0005H\u0007J\b\u0010\u001e\u001a\u00020\u0005H\u0007J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001bH\u0007J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0007J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0007J\u0019\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u000203H\u0007J\b\u00104\u001a\u00020\rH\u0007J\b\u00105\u001a\u00020\u0005H\u0007J\b\u00106\u001a\u00020\u0005H\u0007J\b\u00107\u001a\u00020\u0005H\u0007J\u0010\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\u0005H\u0007J\b\u00108\u001a\u00020\rH\u0007J\u0018\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\rH\u0007J\u0018\u0010=\u001a\u00020\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\rH\u0007J(\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\rH\u0007J0\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\rH\u0007J(\u0010D\u001a\u00020\r2\u0006\u0010E\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\r2\u0006\u0010F\u001a\u00020\rH\u0007J\u0012\u0010G\u001a\u00020\r2\b\u0010H\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010I\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010J\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\rH\u0007J\u0010\u0010L\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J2\u0010M\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010B\u001a\u00020\r2\b\b\u0002\u0010O\u001a\u00020\u0005H\u0007J \u0010P\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010Q\u001a\u00020\r2\u0006\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010R\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u0010S\u001a\u00020\r2\u0006\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0007J \u0010T\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\r2\u0006\u0010A\u001a\u00020\rH\u0007J\u0018\u0010V\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\rH\u0007J\b\u0010W\u001a\u00020\u0007H\u0007J\b\u0010X\u001a\u00020\u0007H\u0007J\u0012\u0010Y\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\u0012\u0010Y\u001a\u00020\u00052\b\u0010Z\u001a\u0004\u0018\u00010\u0007H\u0007J0\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J \u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J \u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J \u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J6\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\u0014\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\b\u0010c\u001a\u00020\u0005H\u0007J*\u0010d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J!\u0010e\u001a\u00020\u00052\b\u0010f\u001a\u0004\u0018\u00010\r2\b\u0010g\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010hJ\u0012\u0010e\u001a\u00020\u00052\b\u0010g\u001a\u0004\u0018\u00010\u0007H\u0007J4\u0010i\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\\2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010j\u001a\u00020\u00052\b\u0010k\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006l"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/PaymentCalcUtils;", "", "<init>", "()V", "isConvenienceFeeApplicableORFlow", "", "getNetPayableAmountOrFlow", "", "getConvenienceFeeSpannableString", "Landroid/text/SpannableStringBuilder;", "context", "Landroid/content/Context;", "convFeeAmount", "", "isRiskConvFeeApplicable", "cardHash", "getFormattedPlusGSTAmount", "amount", "checkAmountIsNonZero", "addWalletToAddMoneyOptions", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "cjrPayMethodResponse", "addGiftVoucher", "", "cjPayMethodResponse", "isGiftVoucherSufficientBalance", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "isAddMoneyPaymentFlow", "isOnlyWalletPresent", "isOnlyWalletEnabled", "isWalletLimitBreached", "paymentMode", "willWalletBeInDisabledCategory", "walletView", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView$WalletView;", "mapToCJPayMethodResponse", "pgFPOSinglePayOptionResponse", "Lnet/one97/paytm/nativesdk/common/model/PGFPOSinglePayOptionResponse;", "mapToPGPPSPostTxnModel", "Lnet/one97/paytm/nativesdk/common/model/PGPostTxnUIModel;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "getPaymentCounterFromAdditionalParams", "", "additionalParams", "(Ljava/lang/String;)Ljava/lang/Integer;", "getMerchantDisplayName", "merchantDetails", "Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;", "getDiffAmount", "isHybridCase", "isHybridCaseAndWalletUnchecked", "isHybridSupported", HawkEyeUtils.WALLET_BALANCE, "defaultBalance", "addTwoValues", "value1", "value2", "subtractTwoValues", "isPayableAmountGreaterThanOwnedMoney", "instrumentTypeBalance", "isHybrid", "convenienceFee", "platformFee", "offerInstantDiscount", "getAmountRequiredFromFD", "accountBalance", "instantDiscount", "getEffectAfterOfferAmount", "cashBackAmount", "getPayStringText", "setPayButtonStringText", "amountToPay", "getActualPaySecurelyText", "getPaySecurelyText", "totalInstantDiscount", "useSingletonAmount", "getNetPaySecurelyText", "getNetPaySecurelyAmount", "getNetPayableAmount", "getNetPayableAmountInDouble", "getNetEmiPaySecurelyText", "emiAmount", "getNetEmiPaySecurelyAmount", "getFlowTypeWallet", "getActualTransactionType", "isLimitExhaust", "remainingLimit", "isLimitExhaustUPI", "Landroid/util/Pair;", "channelCode", "isLimitExhaustedUpiCC", "isLimitExhaustedUpiPPIWallet", "isLimitExhaustedUpiCreditLine", "isLimitExhaustWithInfo", "limitInfo", "isUpiOverAllLimitExhaust", "isBhimLimitExhaust", "isLitePerTxnLimitBreached", SDKConstants.KEY_PAYABLE_AMOUNT, SDKConstants.KEY_PER_TXN_LIMIT, "(Ljava/lang/Double;Ljava/lang/String;)Z", "getSubPayModeRemainingLimit", "isUpiLimitLessThanDiffAmount", "value", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentCalcUtils {
    public static final int $stable = 0;
    public static final PaymentCalcUtils INSTANCE = new PaymentCalcUtils();

    private PaymentCalcUtils() {
    }

    @JvmStatic
    public static final void addGiftVoucher(CJPayMethodResponse cjPayMethodResponse) {
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        Object next;
        Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
        Body body = cjPayMethodResponse.getBody();
        if (body == null || (merchantPayOption = body.getMerchantPayOption()) == null || (paymentModes = merchantPayOption.getPaymentModes()) == null) {
            return;
        }
        Iterator<T> it2 = paymentModes.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((PaymentModes) next).getPaymentMode(), AddMoneyConstants.ADD_MONEY_DESTINATION_GV, true));
        PaymentModes paymentModes2 = (PaymentModes) next;
        if (paymentModes2 != null) {
            Body body2 = cjPayMethodResponse.getBody();
            if ((body2 != null ? body2.getAddMoneyPayOption() : null) != null) {
                try {
                    Object objClone = paymentModes2.clone();
                    Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
                    paymentModes2 = (PaymentModes) objClone;
                } catch (Exception e10) {
                    if (PaytmSDK.getCallbackListener() != null) {
                        PaytmSDK.getCallbackListener().logException("SDKUtils", "Cloning Exception", e10);
                    }
                }
                paymentModes2.setPriority("0");
                cjPayMethodResponse.getBody().getAddMoneyPayOption().getPaymentModes().add(0, paymentModes2);
            }
        }
    }

    @JvmStatic
    public static final double addTwoValues(double value1, double value2) {
        return BigDecimal.valueOf(value1).add(BigDecimal.valueOf(value2)).doubleValue();
    }

    @JvmStatic
    public static final CJPayMethodResponse addWalletToAddMoneyOptions(CJPayMethodResponse cjrPayMethodResponse) {
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        Object next;
        Intrinsics.checkNotNullParameter(cjrPayMethodResponse, "cjrPayMethodResponse");
        Body body = cjrPayMethodResponse.getBody();
        if (body != null && (merchantPayOption = body.getMerchantPayOption()) != null && (paymentModes = merchantPayOption.getPaymentModes()) != null) {
            Iterator<T> it2 = paymentModes.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!PaymentModeUtils.isWalletPaymode(((PaymentModes) next).getPaymentMode()));
            PaymentModes paymentModes2 = (PaymentModes) next;
            if (paymentModes2 != null) {
                Body body2 = cjrPayMethodResponse.getBody();
                if ((body2 != null ? body2.getAddMoneyPayOption() : null) != null) {
                    try {
                        Object objClone = paymentModes2.clone();
                        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PaymentModes");
                        paymentModes2 = (PaymentModes) objClone;
                    } catch (Exception e10) {
                        if (PaytmSDK.getCallbackListener() != null) {
                            PaytmSDK.getCallbackListener().logException("SDKUtils", "Cloning Exception", e10);
                        }
                    }
                    paymentModes2.setPriority("0");
                    cjrPayMethodResponse.getBody().getAddMoneyPayOption().getPaymentModes().add(0, paymentModes2);
                }
            }
        }
        return cjrPayMethodResponse;
    }

    @JvmStatic
    public static final boolean checkAmountIsNonZero(String amount) {
        if (!ExtensionsKt.isNotNullNotBlank(amount)) {
            return false;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(AmountFormatUtils.priceWithDecimal(amount));
        return (doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d) > 0.0d;
    }

    @JvmStatic
    public static final String getActualPaySecurelyText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            String string = context.getString(R.string.pg_amount_pay, MerchantBL.getMerchantInstance().getWithoutDoubleAmount(getDiffAmount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return getPayStringText(context) + MerchantBL.getMerchantInstance().getWithoutDoubleAmount(getDiffAmount());
    }

    @JvmStatic
    public static final String getActualTransactionType() {
        return (DirectPaymentBL.getInstance().isPGOverlayFlow() && DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) ? "HYBRID" : getFlowTypeWallet();
    }

    @JvmStatic
    public static final double getAmountRequiredFromFD(double accountBalance, boolean isHybrid, double convenienceFee, double instantDiscount) {
        double d10;
        if (isHybrid) {
            String differentialAmount = DirectPaymentBL.getInstance().getDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(differentialAmount, "getDifferentialAmount(...)");
            d10 = Double.parseDouble(differentialAmount);
        } else if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            String storeCashDifferentialAmount = DirectPaymentBL.getInstance().getStoreCashDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(storeCashDifferentialAmount, "getStoreCashDifferentialAmount(...)");
            d10 = Double.parseDouble(storeCashDifferentialAmount);
        } else {
            String amount = MerchantBL.getMerchantInstance().getAmount();
            if (TextUtils.isEmpty(amount)) {
                d10 = 0.0d;
            } else {
                Intrinsics.checkNotNull(amount);
                d10 = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
            }
        }
        return BigDecimal.valueOf(BigDecimal.valueOf(BigDecimal.valueOf(BigDecimal.valueOf(d10).add(BigDecimal.valueOf(VerticalFeeUtility.INSTANCE.getPlatformFee())).doubleValue()).add(BigDecimal.valueOf(convenienceFee)).doubleValue()).subtract(BigDecimal.valueOf(accountBalance)).doubleValue()).subtract(BigDecimal.valueOf(instantDiscount)).doubleValue();
    }

    @JvmStatic
    public static final SpannableStringBuilder getConvenienceFeeSpannableString(Context context, double convFeeAmount) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = context.getString(R.string.pg_con_fee_amount_text_review_screen);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{AmountFormatUtils.priceWithDecimal(convFeeAmount)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append((CharSequence) "\n");
        spannableStringBuilder.append((CharSequence) context.getString(R.string.pg_conv_fee_note));
        return spannableStringBuilder;
    }

    @JvmStatic
    public static final double getDiffAmount() {
        double storeCashRedeemPoints;
        double walletBalance = getWalletBalance();
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
            storeCashRedeemPoints = 0.0d;
        } else {
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            storeCashRedeemPoints = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
        }
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (isHybridCase() || (directPaymentBL.isSubsCriptionFlow() && Intrinsics.areEqual(directPaymentBL.getPaymentFlowAvailable(), "ADDANDPAY") && directPaymentBL.isWalletChecked())) {
            storeCashRedeemPoints -= walletBalance;
        }
        if (directPaymentBL.isPGOverlayFlow()) {
            storeCashRedeemPoints -= directPaymentBL.getStoreCashRedeemPoints();
        }
        return Math.max(0.0d, Math.round(storeCashRedeemPoints * 100.0d) / 100.0d);
    }

    @JvmStatic
    public static final double getEffectAfterOfferAmount(String cashBackAmount) {
        if (TextUtils.isEmpty(cashBackAmount)) {
            return getDiffAmount();
        }
        return getDiffAmount() - AmountFormatUtils.parseDouble(cashBackAmount);
    }

    @JvmStatic
    public static final String getFlowTypeWallet() {
        if (!DirectPaymentBL.getInstance().isPaytmWalletChecked() || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            return "NONE";
        }
        String paymentFlowAvailable = DirectPaymentBL.getInstance().getPaymentFlowAvailable();
        Intrinsics.checkNotNull(paymentFlowAvailable);
        return paymentFlowAvailable;
    }

    @JvmStatic
    public static final String getFormattedPlusGSTAmount(Context context, String amount) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ExtensionsKt.isNotNullNotBlank(amount)) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(AmountFormatUtils.priceWithDecimal(amount));
            if ((doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d) > 0.0d) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = context.getString(R.string.pg_amount_plus_gst);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{AmountFormatUtils.priceWithDecimal(amount)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String string2 = context.getString(R.string.pg_amount);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{AmountFormatUtils.priceWithDecimal("0")}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @JvmStatic
    public static final String getMerchantDisplayName(MerchantDetails merchantDetails) {
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        String merchantDisplayName = merchantDetails.getMerchantDisplayName();
        if (merchantDisplayName != null && !StringsKt.isBlank(merchantDisplayName)) {
            String merchantDisplayName2 = merchantDetails.getMerchantDisplayName();
            Intrinsics.checkNotNullExpressionValue(merchantDisplayName2, "getMerchantDisplayName(...)");
            return merchantDisplayName2;
        }
        String merchantName = merchantDetails.getMerchantName();
        if (merchantName == null || StringsKt.isBlank(merchantName)) {
            return "";
        }
        String merchantName2 = merchantDetails.getMerchantName();
        Intrinsics.checkNotNullExpressionValue(merchantName2, "getMerchantName(...)");
        return merchantName2;
    }

    @JvmStatic
    public static final double getNetEmiPaySecurelyAmount(Context context, double emiAmount) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isHybridCase() ? emiAmount - getWalletBalance() : emiAmount;
    }

    @JvmStatic
    public static final String getNetEmiPaySecurelyText(Context context, double emiAmount, double convenienceFee) {
        Intrinsics.checkNotNullParameter(context, "context");
        double walletBalance = getWalletBalance(true);
        if (isHybridCase()) {
            emiAmount -= walletBalance;
        }
        if (convenienceFee > 0.0d) {
            emiAmount += convenienceFee;
        }
        return setPayButtonStringText(context, emiAmount);
    }

    @JvmStatic
    public static final double getNetPaySecurelyAmount(double totalInstantDiscount, double convFeeAmount) {
        ConvenienceFeeController.Companion companion = ConvenienceFeeController.INSTANCE;
        return companion.getInstance().hasOverflowConvenienceFee() ? AmountFormatUtils.parseDouble(companion.getInstance().getPostConvenienceFeeDisplayAmount()) : (getDiffAmount() - totalInstantDiscount) + convFeeAmount;
    }

    @JvmStatic
    public static final String getNetPaySecurelyText(Context context, double totalInstantDiscount, double convFeeAmount) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConvenienceFeeController.Companion companion = ConvenienceFeeController.INSTANCE;
        if (!companion.getInstance().hasOverflowConvenienceFee()) {
            return setPayButtonStringText(context, (getDiffAmount() - totalInstantDiscount) + convFeeAmount);
        }
        String postConvenienceFeeDisplayAmount = companion.getInstance().getPostConvenienceFeeDisplayAmount();
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            String string = context.getString(R.string.pg_amount_pay, AmountFormatUtils.priceWithDecimal(postConvenienceFeeDisplayAmount));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return getPayStringText(context) + AmountFormatUtils.priceWithDecimal(postConvenienceFeeDisplayAmount);
    }

    @JvmStatic
    public static final String getNetPayableAmount(double totalInstantDiscount, double convFeeAmount) {
        return AmountFormatUtils.priceWithDecimal(getNetPayableAmountInDouble(totalInstantDiscount, convFeeAmount));
    }

    @JvmStatic
    public static final double getNetPayableAmountInDouble(double totalInstantDiscount, double convFeeAmount) {
        ConvenienceFeeController.Companion companion = ConvenienceFeeController.INSTANCE;
        if (companion.getInstance().hasOverflowPlatformFee()) {
            return companion.getInstance().getOverFlowPlatformFeeAmount();
        }
        double platformFee = VerticalFeeUtility.INSTANCE.getPlatformFee();
        return companion.getInstance().hasOverflowConvenienceFee() ? addTwoValues(companion.getInstance().getPostConvFeePayableAmount(), platformFee) : addTwoValues(subtractTwoValues(getDiffAmount(), totalInstantDiscount), addTwoValues(convFeeAmount, platformFee));
    }

    @JvmStatic
    public static final String getNetPayableAmountOrFlow() {
        ConvenienceFeeOrController.Companion companion = ConvenienceFeeOrController.INSTANCE;
        String totalAmount = companion.getInstance().isConvenienceFeeEnabled() ? companion.getInstance().getTotalAmount() : MerchantBL.getMerchantInstance().getAmount();
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable()) {
            totalAmount = AmountFormatUtils.priceWithDecimal(AmountFormatUtils.parseDouble(totalAmount) + verticalFeeUtility.getPlatformFee());
        }
        Intrinsics.checkNotNull(totalAmount);
        return totalAmount;
    }

    @JvmStatic
    public static final String getPaySecurelyText(Context context, double d10, double d11, double d12) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getPaySecurelyText$default(context, d10, d11, d12, false, 16, null);
    }

    public static /* synthetic */ String getPaySecurelyText$default(Context context, double d10, double d11, double d12, boolean z10, int i10, Object obj) {
        return getPaySecurelyText(context, d10, d11, d12, (i10 & 16) != 0 ? false : z10);
    }

    @JvmStatic
    public static final String getPayStringText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_PAY_PRE_TEXT, context.getString(R.string.pg_native_pay)) + " " + context.getString(R.string.pg_native_rupees_sign);
    }

    @JvmStatic
    public static final Integer getPaymentCounterFromAdditionalParams(String additionalParams) {
        String strOptString;
        if (additionalParams != null && additionalParams.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(new Regex("\\\\").replace(additionalParams, "")).optJSONObject("merchantInfo");
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("currentTxnCount")) != null) {
                    return Integer.valueOf(Integer.parseInt(strOptString));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @JvmStatic
    public static final Pair<String, String> getSubPayModeRemainingLimit(PaymentModes paymentModes, String channelCode, Context context) {
        String str;
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = null;
        if (paymentModes == null) {
            return null;
        }
        String paymentFlowAvailable = DirectPaymentBL.getInstance().getPaymentFlowAvailable();
        ArrayList<PayOptionRemainingLimit> subPayModeRemainingLimits = paymentModes.getSubPayModeRemainingLimits();
        if (subPayModeRemainingLimits == null || subPayModeRemainingLimits.isEmpty()) {
            return null;
        }
        Iterator<PayOptionRemainingLimit> it2 = subPayModeRemainingLimits.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PayOptionRemainingLimit next = it2.next();
            if (StringsKt.equals(channelCode, next.getLimitType(), true)) {
                if (next.getUserErrorMessage() != null) {
                    string = next.getUserErrorMessage();
                } else if (Intrinsics.areEqual(next.getLimitType(), "CREDIT")) {
                    string = !UpiUtils.getCcOnUpiAllowed(paymentFlowAvailable) ? context.getString(R.string.pg_upi_note_cc) : context.getString(R.string.pg_upi_limit_exhausted_cc);
                } else if (Intrinsics.areEqual(next.getLimitType(), SDKConstants.PPIWALLET)) {
                    string = !UpiUtils.isAllowed(SDKConstants.UPI_PPIWALLET) ? context.getString(R.string.pg_upi_note_wallet) : context.getString(R.string.pg_upi_limit_exhausted_wallet);
                } else if (Intrinsics.areEqual(next.getLimitType(), "LITE")) {
                    string = context.getString(R.string.pg_upi_wallet_limit_breached);
                } else if (Intrinsics.areEqual(next.getLimitType(), SDKConstants.CREDIT_LINE_SUB)) {
                    string = !UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE) ? context.getString(R.string.pg_upi_note_credit_line) : context.getString(R.string.pg_upi_limit_exhausted_credit_line);
                }
                String str2 = string;
                string = next.getRemainingLimit();
                str = str2;
                return new Pair<>(string, str);
            }
        }
        str = null;
        return new Pair<>(string, str);
    }

    @JvmStatic
    public static final double getWalletBalance(boolean defaultBalance) {
        double d10 = AmountFormatUtils.parseDouble(DirectPaymentBL.getInstance().getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey()));
        if (!defaultBalance) {
            if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && DirectPaymentBL.getInstance().isWalletChecked() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                String amount = MerchantBL.getMerchantInstance().getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                double d11 = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
                if (subtractTwoValues(addTwoValues(d11, addTwoValues(VerticalFeeUtility.INSTANCE.getPlatformFee(), ConvenienceFeeController.INSTANCE.getInstance().getCurrentConvFee())), d10) < 1.0d) {
                    DirectPaymentBL.getInstance().setNeedToAddOneRupee(true);
                    return subtractTwoValues(d10, subtractTwoValues(1.0d, subtractTwoValues(d11, d10)));
                }
            }
            DirectPaymentBL.getInstance().setNeedToAddOneRupee(false);
        }
        return d10;
    }

    @JvmStatic
    public static final boolean isAddMoneyPaymentFlow() {
        return false;
    }

    @JvmStatic
    public static final Pair<String, String> isBhimLimitExhaust(PaymentModes paymentModes, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (paymentModes == null) {
            return new Pair<>(null, null);
        }
        String remainingLimit = paymentModes.getRemainingLimit();
        String userErrorMessage = paymentModes.getUserErrorMessage();
        if (userErrorMessage == null) {
            userErrorMessage = context.getString(R.string.pg_upi_limit_exhaust_error_msg);
            Intrinsics.checkNotNullExpressionValue(userErrorMessage, "getString(...)");
        }
        return new Pair<>(remainingLimit, userErrorMessage);
    }

    @JvmStatic
    public static final boolean isConvenienceFeeApplicableORFlow() {
        ConvenienceFeeOrController.Companion companion = ConvenienceFeeOrController.INSTANCE;
        return companion.getInstance().isConvenienceFeeEnabled() && companion.getInstance().getCurrentConvFee() > 0.0d;
    }

    @JvmStatic
    public static final boolean isGiftVoucherSufficientBalance(PaymentModes paymentModes) {
        PayChannelOptions payChannelOptions;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        String value;
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        ArrayList<PayChannelOptions> payChannelOptions2 = paymentModes.getPayChannelOptions();
        Double doubleOrNull = (payChannelOptions2 == null || (payChannelOptions = (PayChannelOptions) CollectionsKt.firstOrNull((List) payChannelOptions2)) == null || (balanceInfo = payChannelOptions.getBalanceInfo()) == null || (accountBalance = balanceInfo.getAccountBalance()) == null || (value = accountBalance.getValue()) == null) ? null : StringsKt.toDoubleOrNull(value);
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            if (AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null)) <= dDoubleValue) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isHybridCase() {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (directPaymentBL.isWalletEnabledOnMerchant() && !directPaymentBL.isWalletAmountSufficientToPay() && ((StringsKt.equals("HYBRID", directPaymentBL.getPaymentFlowAvailable(), true) || StringsKt.equals("ADDANDPAY", directPaymentBL.getPaymentFlowAvailable(), true)) && directPaymentBL.isPaytmWalletChecked())) {
            return (directPaymentBL.isAddMoneyPcfEnabled() && Intrinsics.areEqual(getFlowTypeWallet(), "ADDANDPAY") && directPaymentBL.isSubsCriptionFlow() && directPaymentBL.isPaytmOtpValidated()) || !directPaymentBL.isSubsCriptionFlow();
        }
        return false;
    }

    @JvmStatic
    public static final boolean isHybridCaseAndWalletUnchecked() {
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        return directPaymentBL.isWalletEnabledOnMerchant() && !directPaymentBL.isWalletAmountSufficientToPay() && (StringsKt.equals("HYBRID", directPaymentBL.getPaymentFlowAvailable(), true) || StringsKt.equals("ADDANDPAY", directPaymentBL.getPaymentFlowAvailable(), true)) && !directPaymentBL.isSubsCriptionFlow();
    }

    @JvmStatic
    public static final boolean isHybridSupported() {
        if (getWalletBalance() <= 0.0d || DirectPaymentBL.getInstance().isRemainingAmountInDecimals()) {
            return false;
        }
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        return directPaymentBL.isWalletEnabledOnMerchant() && !directPaymentBL.isWalletAmountSufficientToPay() && StringsKt.equals("HYBRID", directPaymentBL.getPaymentFlowAvailable(), true);
    }

    @JvmStatic
    public static final boolean isLimitExhaust(PaymentModes paymentModes) {
        if (paymentModes == null) {
            return false;
        }
        return isLimitExhaust(paymentModes.getRemainingLimit());
    }

    @JvmStatic
    public static final Pair<Boolean, String> isLimitExhaustUPI(PaymentModes paymentModes, String channelCode, Context context) {
        String str;
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(context, "context");
        String remainingLimit = null;
        if (paymentModes == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        ArrayList<PayOptionRemainingLimit> payOptionRemainingLimits = paymentModes.getPayOptionRemainingLimits();
        if (payOptionRemainingLimits == null || payOptionRemainingLimits.isEmpty()) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Iterator<PayOptionRemainingLimit> it2 = payOptionRemainingLimits.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PayOptionRemainingLimit next = it2.next();
            if (StringsKt.equals(channelCode, next.getLimitType(), true)) {
                String userErrorMessage = next.getUserErrorMessage();
                if (userErrorMessage == null) {
                    userErrorMessage = context.getString(R.string.pg_upi_limit_exhaust_error_msg);
                    Intrinsics.checkNotNullExpressionValue(userErrorMessage, "getString(...)");
                }
                remainingLimit = next.getRemainingLimit();
                str = userErrorMessage;
                return new Pair<>(Boolean.valueOf(isLimitExhaust(remainingLimit)), str);
            }
        }
        str = null;
        return new Pair<>(Boolean.valueOf(isLimitExhaust(remainingLimit)), str);
    }

    @JvmStatic
    public static final Pair<Boolean, String> isLimitExhaustWithInfo(Pair<String, String> limitInfo, PaymentModes paymentModes) {
        Object obj;
        if (limitInfo != null && (obj = limitInfo.first) != null && isLimitExhaust((String) obj) && limitInfo.second != null) {
            return new Pair<>(Boolean.TRUE, limitInfo.second);
        }
        if (isLimitExhaust(paymentModes)) {
            return new Pair<>(Boolean.TRUE, paymentModes != null ? paymentModes.getUserErrorMessage() : null);
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    @JvmStatic
    public static final Pair<Boolean, String> isLimitExhaustedUpiCC(PaymentModes paymentModes) {
        return isLimitExhaustWithInfo(DirectPaymentBL.getInstance().getUpiCCLimitInfo(), paymentModes);
    }

    @JvmStatic
    public static final Pair<Boolean, String> isLimitExhaustedUpiCreditLine(PaymentModes paymentModes) {
        return isLimitExhaustWithInfo(DirectPaymentBL.getInstance().getUpiCreditLineRemainingLimit(), paymentModes);
    }

    @JvmStatic
    public static final Pair<Boolean, String> isLimitExhaustedUpiPPIWallet(PaymentModes paymentModes) {
        return isLimitExhaustWithInfo(DirectPaymentBL.getInstance().getUpiPPIRemainingLimit(), paymentModes);
    }

    @JvmStatic
    public static final boolean isLitePerTxnLimitBreached(Double payableAmount, String perTxnLimit) {
        String str = DirectPaymentBL.getInstance().getUpiLiteLimitInfo() != null ? (String) DirectPaymentBL.getInstance().getUpiLiteLimitInfo().first : null;
        if (!TextUtils.isEmpty(str)) {
            perTxnLimit = str;
        }
        if (TextUtils.isEmpty(perTxnLimit) || !ValidationUtils.isValidDouble(perTxnLimit)) {
            return true;
        }
        return (payableAmount != null ? payableAmount.doubleValue() : getDiffAmount()) > AmountFormatUtils.parseDouble(perTxnLimit);
    }

    @JvmStatic
    public static final boolean isOnlyWalletEnabled() {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        ArrayList<PaymentModes> paymentModes = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null) ? null : merchantPayOption.getPaymentModes();
        if (paymentModes == null) {
            return true;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            String paymentMode = paymentModes2.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode, "getPaymentMode(...)");
            Locale locale = Locale.ROOT;
            String lowerCase = paymentMode.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!PaymentModeUtils.isWalletPaymode(lowerCase) && ((paymentModes2.getIsDisabled() != null && !paymentModes2.getIsDisabled().getStatus()) || paymentModes2.getIsDisabled() == null)) {
                return false;
            }
            String paymentMode2 = paymentModes2.getPaymentMode();
            Intrinsics.checkNotNullExpressionValue(paymentMode2, "getPaymentMode(...)");
            String lowerCase2 = paymentMode2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (PaymentModeUtils.isWalletPaymode(lowerCase2) && paymentModes2.getIsDisabled() != null && paymentModes2.getIsDisabled().getStatus()) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean isOnlyWalletPresent() {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        CJPayMethodResponse cjPayMethodResponse2;
        Body body2;
        GroupedMerchantPayOption merchantPayOption2;
        ArrayList<SavedInstruments> savedInstruments;
        return (!DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() || (cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (paymentModes = merchantPayOption.getPaymentModes()) == null || paymentModes.size() != 1 || ((cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse()) != null && (body2 = cjPayMethodResponse2.getBody()) != null && (merchantPayOption2 = body2.getMerchantPayOption()) != null && (savedInstruments = merchantPayOption2.getSavedInstruments()) != null && savedInstruments.size() != 0) || !StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) ? false : true;
    }

    @JvmStatic
    public static final boolean isPayableAmountGreaterThanOwnedMoney(String instrumentTypeBalance, boolean isHybrid, double convenienceFee, double platformFee) {
        double d10;
        Intrinsics.checkNotNullParameter(instrumentTypeBalance, "instrumentTypeBalance");
        double d11 = AmountFormatUtils.parseDouble(instrumentTypeBalance);
        if (isHybrid) {
            String differentialAmount = DirectPaymentBL.getInstance().getDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(differentialAmount, "getDifferentialAmount(...)");
            d10 = Double.parseDouble(differentialAmount);
        } else if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            String storeCashDifferentialAmount = DirectPaymentBL.getInstance().getStoreCashDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(storeCashDifferentialAmount, "getStoreCashDifferentialAmount(...)");
            d10 = Double.parseDouble(storeCashDifferentialAmount);
        } else if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
            d10 = 0.0d;
        } else {
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            d10 = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
        }
        return Double.compare(d11, (d10 + platformFee) + convenienceFee) >= 0;
    }

    @JvmStatic
    public static final boolean isRiskConvFeeApplicable(String cardHash) {
        List<RiskConvFeeModel> riskConvFeeModel;
        Object next;
        if (cardHash != null && !StringsKt.isBlank(cardHash) && (riskConvFeeModel = DirectPaymentBL.getInstance().getRiskConvFeeModel()) != null) {
            Iterator<T> it2 = riskConvFeeModel.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.equals(cardHash, ((RiskConvFeeModel) next).getCardHash(), true));
            RiskConvFeeModel riskConvFeeModel2 = (RiskConvFeeModel) next;
            if (riskConvFeeModel2 != null && !TextUtils.isEmpty(riskConvFeeModel2.getConvFee()) && Double.compare(AmountFormatUtils.parseDouble(riskConvFeeModel2.getConvFee()), 0.0d) > 0) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isUpiLimitLessThanDiffAmount(String value) {
        double d10;
        if (value == null) {
            return true;
        }
        try {
            try {
                d10 = Double.parseDouble(value);
            } catch (Exception unused) {
                return true;
            }
        } catch (NumberFormatException unused2) {
            String strReplace$default = StringsKt.replace$default(value, ",", "", false, 4, (Object) null);
            if (strReplace$default == null) {
                return true;
            }
            d10 = Double.parseDouble(strReplace$default);
        }
        return d10 < getDiffAmount();
    }

    @JvmStatic
    public static final boolean isUpiOverAllLimitExhaust() {
        Object obj;
        Pair<String, String> bhimUpiLimitInfoRemainingLimit = DirectPaymentBL.getInstance().getBhimUpiLimitInfoRemainingLimit();
        return (bhimUpiLimitInfoRemainingLimit == null || (obj = bhimUpiLimitInfoRemainingLimit.first) == null || !isLimitExhaust((String) obj)) ? false : true;
    }

    @JvmStatic
    public static final boolean isWalletLimitBreached(PaymentModes paymentMode) {
        IsActive isActive;
        Boolean isLimitApplicable;
        if (paymentMode == null || (isActive = paymentMode.getIsActive()) == null || (isLimitApplicable = isActive.getIsLimitApplicable()) == null) {
            return false;
        }
        return isLimitApplicable.booleanValue();
    }

    @JvmStatic
    public static final CJPayMethodResponse mapToCJPayMethodResponse(PGFPOSinglePayOptionResponse pgFPOSinglePayOptionResponse) {
        Intrinsics.checkNotNullParameter(pgFPOSinglePayOptionResponse, "pgFPOSinglePayOptionResponse");
        CJPayMethodResponse cJPayMethodResponse = new CJPayMethodResponse();
        Body body = new Body();
        ResultInfo resultInfo = new ResultInfo();
        resultInfo.setResultStatus("S");
        resultInfo.setResultCode("0000");
        resultInfo.setResultMsg("Success");
        body.setResultInfo(resultInfo);
        PaymentModes paymentModes = pgFPOSinglePayOptionResponse.getPaymentModes();
        if (pgFPOSinglePayOptionResponse.getBalanceInfo() != null) {
            paymentModes.getPayChannelOptions().get(0).setBalanceInfo(pgFPOSinglePayOptionResponse.getBalanceInfo());
        }
        paymentModes.getPayChannelOptions().get(0).setOnboarded(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(paymentModes);
        body.setGroupedMerchantPayOption(new GroupedMerchantPayOption(arrayList, null, 2, 0 == true ? 1 : 0));
        body.setMerchantDetails(pgFPOSinglePayOptionResponse.getMerchantDetails());
        body.setUserDetails(pgFPOSinglePayOptionResponse.getUserDetails());
        body.setNativeJsonRequestSupported(true);
        cJPayMethodResponse.setBody(body);
        return cJPayMethodResponse;
    }

    @JvmStatic
    public static final PGPostTxnUIModel mapToPGPPSPostTxnModel(Bundle bundle, Intent intent) {
        String str;
        TransactionInfo transactionInfo;
        String merchantDisplayName;
        String str2;
        String merchantLogo;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String string = bundle.getString(SDKConstants.RESPONSE);
        Date date = null;
        if (string == null) {
            string = null;
        }
        TransactionInfo transactionInfo2 = (TransactionInfo) new Gson().fromJson(string, TransactionInfo.class);
        try {
            date = new SimpleDateFormat(CJRConstants.BANK_TIME_FORMAT_GENERIC).parse(transactionInfo2 != null ? transactionInfo2.getTXNDATE() : null);
        } catch (Exception unused) {
        }
        Long lValueOf = date != null ? Long.valueOf(date.getTime()) : DirectPaymentBL.getInstance().txnStartTimestamp;
        String parentOrderId = MerchantBL.getMerchantInstance().getParentOrderId();
        String mid = MerchantBL.getMerchantInstance().getMid();
        if (transactionInfo2 == null) {
            str = parentOrderId;
            transactionInfo = new TransactionInfo(null, str, "PENDING", "", null, "", "", "PENDING", null, mid, null, null, "", "", "", "", "", null, null);
        } else {
            str = parentOrderId;
            transactionInfo = transactionInfo2;
        }
        String txnamount = transactionInfo.getTXNAMOUNT();
        if (TextUtils.isEmpty(txnamount) && intent.hasExtra("price")) {
            txnamount = String.valueOf(intent.getStringExtra("price"));
        } else {
            double d10 = AmountFormatUtils.parseDouble(txnamount == null ? "0" : txnamount);
            String stringExtra = intent.getStringExtra("price");
            if (d10 < AmountFormatUtils.parseDouble(stringExtra != null ? stringExtra : "0")) {
                txnamount = String.valueOf(intent.getStringExtra("price"));
            }
        }
        String str3 = txnamount;
        if (lValueOf == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        MerchantDetails merchantDetails = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getMerchantDetails();
        String mobile = "";
        if (merchantDetails != null) {
            merchantDisplayName = getMerchantDisplayName(merchantDetails);
            String merchantBankName = merchantDetails.getMerchantBankName() != null ? merchantDetails.getMerchantBankName() : "";
            merchantLogo = merchantDetails.getMerchantLogo() != null ? merchantDetails.getMerchantLogo() : "";
            str2 = merchantBankName;
        } else {
            merchantDisplayName = "";
            str2 = merchantDisplayName;
            merchantLogo = str2;
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getUserDetails() != null) {
            mobile = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getUserDetails().getMobile();
        }
        return new PGPostTxnUIModel(str, merchantDisplayName, str2, merchantLogo, "", str3, lValueOf.toString(), transactionInfo.getSTATUS(), transactionInfo, null, getPaymentCounterFromAdditionalParams(transactionInfo.getADDITIONAL_PARAM()), mobile, transactionInfo.getRESPMSG(), "PAYTM_EMI");
    }

    @JvmStatic
    public static final String setPayButtonStringText(Context context, double amountToPay) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            String string = context.getString(R.string.pg_amount_pay, AmountFormatUtils.priceWithDecimal(amountToPay));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return getPayStringText(context) + AmountFormatUtils.priceWithDecimal(amountToPay);
    }

    @JvmStatic
    public static final double subtractTwoValues(double value1, double value2) {
        return BigDecimal.valueOf(value1).subtract(BigDecimal.valueOf(value2)).doubleValue();
    }

    @JvmStatic
    public static final boolean willWalletBeInDisabledCategory(PaymentInstrumentView.WalletView walletView) {
        PayChannelOptions payChannelOptions;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        String value;
        PayChannelOptions payChannelOptions2;
        BalanceInfo balanceInfo2;
        AccountBalance accountBalance2;
        String value2;
        Intrinsics.checkNotNullParameter(walletView, "walletView");
        Double doubleOrNull = null;
        if (isHybridCaseAndWalletUnchecked()) {
            ArrayList<PayChannelOptions> payChannelOptions3 = walletView.getPaymentModes().getPayChannelOptions();
            if (payChannelOptions3 != null && (payChannelOptions2 = payChannelOptions3.get(0)) != null && (balanceInfo2 = payChannelOptions2.getBalanceInfo()) != null && (accountBalance2 = balanceInfo2.getAccountBalance()) != null && (value2 = accountBalance2.getValue()) != null) {
                doubleOrNull = StringsKt.toDoubleOrNull(value2);
            }
            if (Intrinsics.areEqual(doubleOrNull, 0.0d)) {
                return true;
            }
        } else {
            ArrayList<PayChannelOptions> payChannelOptions4 = walletView.getPaymentModes().getPayChannelOptions();
            if (payChannelOptions4 != null && (payChannelOptions = payChannelOptions4.get(0)) != null && (balanceInfo = payChannelOptions.getBalanceInfo()) != null && (accountBalance = balanceInfo.getAccountBalance()) != null && (value = accountBalance.getValue()) != null) {
                doubleOrNull = StringsKt.toDoubleOrNull(value);
            }
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            Double doubleOrNull2 = StringsKt.toDoubleOrNull(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
            double dDoubleValue = doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d;
            if (doubleOrNull != null && doubleOrNull.doubleValue() < dDoubleValue) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final String getPaySecurelyText(Context context, double totalInstantDiscount, double convFeeAmount, double platformFee, boolean useSingletonAmount) {
        Intrinsics.checkNotNullParameter(context, "context");
        String textFromMerchantConfigMap = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_PAY_POST_TEXT, context.getString(R.string.pg_to_subscribe));
        double dCalculateTotalAmount = useSingletonAmount ? FeesAndDiscountsManager.INSTANCE.calculateTotalAmount() : (((AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) - totalInstantDiscount) + convFeeAmount) + platformFee) - DirectPaymentBL.getInstance().getStoreCashRedeemPoints();
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            if (PaymentModeUtils.isUpiCollectFlowWithoutSubscription()) {
                String string = context.getString(R.string.pg_amount_proceed, AmountFormatUtils.priceWithDecimal(dCalculateTotalAmount));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(R.string.pg_amount_pay, AmountFormatUtils.priceWithDecimal(dCalculateTotalAmount));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && DirectPaymentBL.getInstance().isWalletChecked() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            return context.getString(R.string.pg_add_subs) + AmountFormatUtils.priceWithDecimal((getDiffAmount() - totalInstantDiscount) + convFeeAmount + platformFee) + " " + textFromMerchantConfigMap;
        }
        if (!(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView)) {
            return (getPayStringText(context) + AmountFormatUtils.priceWithDecimal(dCalculateTotalAmount)) + " " + textFromMerchantConfigMap;
        }
        if (!(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiPushView) || !DirectPaymentBL.getInstance().getFromSubscriptionBottomSheet()) {
            return "";
        }
        String str = (getPayStringText(context) + AmountFormatUtils.priceWithDecimal(dCalculateTotalAmount)) + " " + textFromMerchantConfigMap;
        DirectPaymentBL.getInstance().setFromSubscriptionBottomSheet(false);
        return str;
    }

    @JvmStatic
    public static final boolean isLimitExhaust(String remainingLimit) {
        if (!TextUtils.isEmpty(remainingLimit) && ValidationUtils.isValidDouble(remainingLimit)) {
            String amount = MerchantBL.getMerchantInstance().getAmount();
            if (!TextUtils.isEmpty(amount) && AmountFormatUtils.parseDouble(amount) > AmountFormatUtils.parseDouble(remainingLimit)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isLitePerTxnLimitBreached(String perTxnLimit) {
        return isLitePerTxnLimitBreached(null, perTxnLimit);
    }

    @JvmStatic
    public static final boolean isRiskConvFeeApplicable() {
        List<RiskConvFeeModel> riskConvFeeModel = DirectPaymentBL.getInstance().getRiskConvFeeModel();
        Object obj = null;
        if (riskConvFeeModel != null) {
            for (Object obj2 : riskConvFeeModel) {
                RiskConvFeeModel riskConvFeeModel2 = (RiskConvFeeModel) obj2;
                if (riskConvFeeModel2.getCardHash() != null && AmountFormatUtils.parseDouble(riskConvFeeModel2.getConvFee()) > 0.0d) {
                    obj = obj2;
                    break;
                }
            }
            obj = (RiskConvFeeModel) obj;
        }
        return obj != null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0071 A[RETURN] */
    @JvmStatic
    public static final boolean isPayableAmountGreaterThanOwnedMoney(String instrumentTypeBalance, double offerInstantDiscount, boolean isHybrid, double convenienceFee, double platformFee) {
        double d10;
        double d11;
        Intrinsics.checkNotNullParameter(instrumentTypeBalance, "instrumentTypeBalance");
        double d12 = Double.parseDouble(instrumentTypeBalance);
        if (isHybrid) {
            String differentialAmount = DirectPaymentBL.getInstance().getDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(differentialAmount, "getDifferentialAmount(...)");
            d11 = Double.parseDouble(differentialAmount);
        } else if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            String storeCashDifferentialAmount = DirectPaymentBL.getInstance().getStoreCashDifferentialAmount();
            Intrinsics.checkNotNullExpressionValue(storeCashDifferentialAmount, "getStoreCashDifferentialAmount(...)");
            d11 = Double.parseDouble(storeCashDifferentialAmount);
        } else {
            if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
                d10 = 0.0d;
            } else {
                String amount = MerchantBL.getMerchantInstance().getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                d11 = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
            }
            if (Double.compare(d12, d10 + platformFee + convenienceFee) >= 0) {
                return true;
            }
            return false;
        }
        d10 = d11 - offerInstantDiscount;
        if (Double.compare(d12, d10 + platformFee + convenienceFee) >= 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final SpannableStringBuilder getConvenienceFeeSpannableString(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = context.getString(R.string.pg_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new StyleSpan(1), 0, string.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) context.getString(R.string.pg_conv_fee_note_2));
        return spannableStringBuilder;
    }

    @JvmStatic
    public static final double getWalletBalance() {
        return getWalletBalance(false);
    }
}
