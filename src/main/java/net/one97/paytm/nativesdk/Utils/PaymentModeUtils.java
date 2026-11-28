package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.DeviceBindingConfig;
import net.one97.paytm.nativesdk.common.model.GeoLocationConfig;
import net.one97.paytm.nativesdk.common.model.IsActive;
import net.one97.paytm.nativesdk.common.model.MerchantPayOption;
import net.one97.paytm.nativesdk.common.model.OneClickResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.PostpaidRules;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.SecurityShield;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.common.model.UserWalletFreezeDetails;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiView;
import net.one97.paytm.nativesdk.instruments.giftVoucher.GiftVoucherView;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.paytmIntent.view.PaytmIntentView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PaytmPaymentsBankView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.upi_wallet.view.UpiWalletView;
import net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.instruments.upionboarding.UpiOnboardingView;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.view.UpiPushView;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u001c\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0007J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0005H\u0007J\b\u0010\u0013\u001a\u00020\u0005H\u0007J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0007J\b\u0010\u0014\u001a\u00020\u0005H\u0007J\b\u0010\u0016\u001a\u00020\u0005H\u0007J\b\u0010\u0017\u001a\u00020\u0005H\u0007J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0007J\b\u0010\u0018\u001a\u00020\u0005H\u0007J\b\u0010\u0019\u001a\u00020\u0005H\u0007J\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0007J\u001a\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0007J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0007J\b\u0010&\u001a\u00020\u0005H\u0007J\b\u0010'\u001a\u00020\u0005H\u0007J\b\u0010(\u001a\u00020\u0005H\u0007J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0007J\u0012\u0010*\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\u0012\u0010+\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J*\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0007J\u0012\u00102\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\b\u00103\u001a\u00020\u0005H\u0007J1\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0007¢\u0006\u0002\u0010;J\u0012\u0010<\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010>H\u0007J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u000208H\u0007J\u0012\u0010B\u001a\u00020\u00052\b\u0010C\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010D\u001a\u00020EH\u0007J!\u0010F\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u000108H\u0007¢\u0006\u0002\u0010JJ\u001c\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010O\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010P\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010NH\u0007J\u0012\u0010Q\u001a\u00020\u00052\b\u0010M\u001a\u0004\u0018\u00010NH\u0007J\u0018\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020T2\u0006\u0010A\u001a\u000208H\u0007J\u0018\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020W2\u0006\u0010A\u001a\u000208H\u0007J\u0018\u0010X\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020Z2\u0006\u0010A\u001a\u000208H\u0007J(\u0010[\u001a\u00020\u00052\u0006\u0010A\u001a\u0002082\u0016\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_H\u0007J\u0018\u0010`\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010a\u001a\u00020\"H\u0007¨\u0006b"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/PaymentModeUtils;", "", "<init>", "()V", "isPPBLPaymodePresent", "", "isWalletPresent", "isPayMethodPresentInPayOption", SDKConstants.PG_PAY_OPTION, "Lnet/one97/paytm/nativesdk/common/model/MerchantPayOption;", SDKConstants.PAY_METHOD, "", "isPaytmPostpaidActive", "isPPBLPaymodeActive", "isPPBLActiveAsPayMode", "toShowEmiOption", "payChannelOptions", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "isUpiPushEnabled", "isUpiPushEnabledOnMerchant", "isUpiCollectEnabled", "merchantPayOption", "isUpiCollectDisable", "isUpiIntentEnabled", "isBHIMUpiPresent", "isUpiCollectFlowWithoutSubscription", "getEmiAvailableText", "context", "Landroid/content/Context;", "emiType", "getEmiAvailableCheckBoxText", "getEmiTypeLabel", "disabledDueToBalance", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "disabledWalletDueToDeviceBinding", "isTwoFAFlow", "isWalletInActive", "is_NONE_FLOW", "is_ADDNPAY_FLOW", "isAllowReactivation", "isCreditFreezed", "isDebitCreditFrozen", "isWalletForReactivation", "getOneClickInfoResponse", "Lnet/one97/paytm/nativesdk/common/model/OneClickResponse;", "previousEnrollmentState", "currentEnrollmentState", "isEnrollmentOpted", "isStepUp", "isPayModeDisabled", "isNetBankingTransactionProcessing", "isEmiOptionToBeShown", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "emiConvenienceFee", "", "min", "max", "(Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;Ljava/lang/Double;DD)Z", "getPaymentModeName", "paymentInstrumentView", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "getSavedCardType", "isUpiCollectEnabledForAmount", "amount", "isWalletPaymode", "mode", "getWalletPaymodeKey", "Lnet/one97/paytm/nativesdk/Utils/PayMethodType;", "isTwoFaRequired", SDKConstants.TWOFA_CONFIG, "Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;", "txnAmount", "(Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;Ljava/lang/Double;)Z", "updatePaymentOptionChangedHashmap", "", "instrument", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "paymodeType", "getPaymentInstrumentType", "isInstrumentDefault", "getSecurityShieldRequiredStatus", "securityShield", "Lnet/one97/paytm/nativesdk/common/model/SecurityShield;", "getDeviceBindingRequiredStatus", "deviceBinding", "Lnet/one97/paytm/nativesdk/common/model/DeviceBindingConfig;", "getGeoLocationRequiredStatus", "geoLocation", "Lnet/one97/paytm/nativesdk/common/model/GeoLocationConfig;", "checkIfPostpaidRulesAreSatisfied", "rules", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PostpaidRules;", "Lkotlin/collections/ArrayList;", "getConfigurableDisplayName", "paymentMode", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentModeUtils {
    public static final int $stable = 0;
    public static final PaymentModeUtils INSTANCE = new PaymentModeUtils();

    private PaymentModeUtils() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final boolean checkIfPostpaidRulesAreSatisfied(double amount, ArrayList<PostpaidRules> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        Iterator<PostpaidRules> it2 = rules.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PostpaidRules next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PostpaidRules postpaidRules = next;
            if (postpaidRules.getField() != null && StringsKt.equals(postpaidRules.getField(), "amount", true) && postpaidRules.getOperator() != null && postpaidRules.getValue() != null) {
                double d10 = Double.parseDouble(postpaidRules.getValue().toString());
                String lowerCase = postpaidRules.getOperator().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                switch (lowerCase.hashCode()) {
                    case -1295482945:
                        if (lowerCase.equals(SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS) && amount != d10) {
                            return false;
                        }
                        break;
                    case 926100635:
                        if (lowerCase.equals(SDKConstants.POSTPAID_VERIFICATION_OPERATOR_GREATER_THAN) && amount <= d10) {
                            return false;
                        }
                        break;
                    case 1949033337:
                        if (lowerCase.equals(SDKConstants.POSTPAID_VERIFICATION_OPERATOR_GREATER_THAN_EQUAL) && amount < d10) {
                            return false;
                        }
                        break;
                    case 2001309882:
                        if (lowerCase.equals(SDKConstants.POSTPAID_VERIFICATION_OPERATOR_LESS_THAN_EQUAL) && amount > d10) {
                            return false;
                        }
                        break;
                    case 2090629818:
                        if (lowerCase.equals(SDKConstants.POSTPAID_VERIFICATION_OPERATOR_LESS_THAN) && amount >= d10) {
                            return false;
                        }
                        break;
                }
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean disabledDueToBalance(PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null) {
            if (!StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true) && !StringsKt.equals("HYBRID", DirectPaymentBL.getInstance().getPaymentFlowAvailable(), true)) {
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    return (paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null || Double.valueOf(paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()).doubleValue() >= 0.0d) ? false : true;
                }
                return (paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null || Double.valueOf(paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()).doubleValue() >= 1.0d) ? false : true;
            }
            if (paymentModes.getPayChannelOptions().get(0).getBalanceInfo() != null && paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() != null && Intrinsics.areEqual(Double.valueOf(paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()), 0.0d)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean disabledWalletDueToDeviceBinding(boolean isTwoFAFlow) {
        if (!StringsKt.equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "HYBRID", true) || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            return false;
        }
        return !DirectPaymentBL.getInstance().isDeviceBindingExist() || isTwoFAFlow;
    }

    @JvmStatic
    public static final String getConfigurableDisplayName(Context context, PaymentModes paymentMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        if (StringsKt.equals(paymentMode.getPaymentMode(), "PAYTM_DIGITAL_CREDIT", true)) {
            String string = context.getString(R.string.pg_configured_postpaid_display_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals(paymentMode.getPaymentMode(), "BALANCE", true) || StringsKt.equals(paymentMode.getPaymentMode(), "WALLET", true)) {
            String string2 = context.getString(R.string.pg_configured_balance_display_name);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (StringsKt.equals(paymentMode.getPaymentMode(), "PPBL", true)) {
            String string3 = context.getString(R.string.pg_configured_ppbl_display_name);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String displayNameRegional = paymentMode.getDisplayNameRegional();
        Intrinsics.checkNotNullExpressionValue(displayNameRegional, "getDisplayNameRegional(...)");
        return displayNameRegional;
    }

    @JvmStatic
    public static final boolean getDeviceBindingRequiredStatus(DeviceBindingConfig deviceBinding, double amount) {
        Intrinsics.checkNotNullParameter(deviceBinding, "deviceBinding");
        if (deviceBinding.getStatus() != null) {
            if (StringsKt.equals(deviceBinding.getStatus(), SDKConstants.POSTPAID_VERIFICATION_REQUIRED, true)) {
                if (deviceBinding.getRules() == null || deviceBinding.getRules().isEmpty()) {
                    return true;
                }
                return checkIfPostpaidRulesAreSatisfied(amount, deviceBinding.getRules());
            }
            StringsKt.equals(deviceBinding.getStatus(), SDKConstants.POSTPAID_VERIFICATION_NOT_REQUIRED, true);
        }
        return false;
    }

    @JvmStatic
    public static final String getEmiAvailableCheckBoxText(Context context, String emiType) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("ZERO_COST", emiType, true) || StringsKt.equals(SDKConstants.KEY_NO_COST, emiType, true)) {
            String string = context.getString(R.string.pg_covert_to_zero_cost_subvention_emi_checkbox);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals("LOW_COST", emiType, true)) {
            String string2 = context.getString(R.string.pg_covert_to_low_cost_subvention_emi_checkbox);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.pg_emi_option_available_checkbox);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @JvmStatic
    public static final String getEmiAvailableText(Context context, String emiType) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("ZERO_COST", emiType, true) || StringsKt.equals(SDKConstants.KEY_NO_COST, emiType, true)) {
            String string = context.getString(R.string.pg_emi_zero_cost_subvention);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals("LOW_COST", emiType, true)) {
            String string2 = context.getString(R.string.pg_emi_low_cost_subvention);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.pg_emi_option);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @JvmStatic
    public static final String getEmiTypeLabel(Context context, String emiType) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("ZERO_COST", emiType, true)) {
            String string = context.getString(R.string.pg_no_cost_emi);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!StringsKt.equals("LOW_COST", emiType, true)) {
            return "";
        }
        String string2 = context.getString(R.string.pg_low_cost_emi);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @JvmStatic
    public static final boolean getGeoLocationRequiredStatus(GeoLocationConfig geoLocation, double amount) {
        Intrinsics.checkNotNullParameter(geoLocation, "geoLocation");
        if (GTMLoader.getBoolean(SDKConstants.PG_GEOLOCATION_REQUIRED_TAG, true) && geoLocation.getStatus() != null) {
            if (StringsKt.equals(geoLocation.getStatus(), SDKConstants.POSTPAID_VERIFICATION_REQUIRED, true)) {
                if (geoLocation.getRules() == null || geoLocation.getRules().isEmpty()) {
                    return true;
                }
                return checkIfPostpaidRulesAreSatisfied(amount, geoLocation.getRules());
            }
            StringsKt.equals(geoLocation.getStatus(), SDKConstants.POSTPAID_VERIFICATION_NOT_REQUIRED, true);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @JvmStatic
    public static final OneClickResponse getOneClickInfoResponse(boolean previousEnrollmentState, boolean currentEnrollmentState, boolean isEnrollmentOpted, boolean isStepUp) {
        int i10;
        int i11 = 100;
        if (isStepUp) {
            if (isEnrollmentOpted) {
                if (previousEnrollmentState && currentEnrollmentState) {
                    i10 = 104;
                } else if (!previousEnrollmentState || currentEnrollmentState) {
                    i10 = (previousEnrollmentState || !currentEnrollmentState) ? 102 : 101;
                } else {
                    i11 = 103;
                }
                i11 = i10;
            }
        } else if (isEnrollmentOpted) {
            if (previousEnrollmentState && currentEnrollmentState) {
                i10 = 105;
            } else if (!previousEnrollmentState || currentEnrollmentState) {
                i10 = 0;
            } else {
                i11 = 103;
            }
            i11 = i10;
        }
        if (i11 == 0) {
            return null;
        }
        return new OneClickResponse(i11, "");
    }

    @JvmStatic
    public static final String getPaymentInstrumentType(PaytmBaseView instrument) {
        if (instrument instanceof WalletView) {
            return SDKConstants.GA_KEY_BALANCE;
        }
        if (instrument instanceof PaytmPaymentsBankView) {
            return ((PaytmPaymentsBankView) instrument).isBaseViewPostPaid() ? "Paytm Postpaid" : "Payments Bank";
        }
        if (instrument instanceof UpiOnboardingView) {
            return SDKConstants.GA_KEY_UPI;
        }
        if (instrument instanceof UpiPushView) {
            return UpiUtils.getUpiGaPaymethodType(((UpiPushView) instrument).getVpaDetail());
        }
        if (instrument instanceof UpiCollectViewNew) {
            return ((UpiCollectViewNew) instrument).isUpiIntentEnabled() ? SDKConstants.GA_KEY_UPI_INTENT : SDKConstants.GA_KEY_UPI_COllECT;
        }
        if (instrument instanceof UpiWalletView) {
            return SDKConstants.GA_KEY_UPI_WALLET;
        }
        if (instrument instanceof SavedCardView) {
            return ((SavedCardView) instrument).isCreditCardLayout() ? "Credit Card" : "Debit Card";
        }
        if (instrument instanceof DebitCreditCreditCardsView) {
            String payMode = ((DebitCreditCreditCardsView) instrument).getPayMode();
            if (Intrinsics.areEqual(payMode, "EMI")) {
                return SDKConstants.GA_KEY_EMI;
            }
            return Intrinsics.areEqual(payMode, "DEBIT_CARD") ? "Debit Card" : "Credit Card";
        }
        if (instrument instanceof SavedBankMandateView) {
            return SDKConstants.GA_KEY_BANK_MANDATE;
        }
        if (instrument instanceof EmiView) {
            return "EMI";
        }
        if (instrument instanceof NetBankingView) {
            return SDKConstants.GA_KEY_NETBANKING;
        }
        if (instrument instanceof GiftVoucherView) {
            return "Gift Voucher";
        }
        if (instrument instanceof PaytmIntentView) {
            return SDKConstants.GA_KEY_UPI_INTENT;
        }
        return instrument instanceof UpiCircleView ? SDKConstants.GA_KEY_UPI_CIRCLE : "";
    }

    @JvmStatic
    public static final String getPaymentModeName(PaymentInstrumentView paymentInstrumentView) {
        if (paymentInstrumentView instanceof PaymentInstrumentView.WalletView) {
            return "WALLET";
        }
        if (paymentInstrumentView instanceof PaymentInstrumentView.PaytmBankView) {
            return "PPBL";
        }
        if (paymentInstrumentView instanceof PaymentInstrumentView.PostpaidView) {
            return SDKConstants.AI_KEY_POSTPAID;
        }
        if (paymentInstrumentView instanceof PaymentInstrumentView.SavedCardView) {
            return INSTANCE.getSavedCardType(paymentInstrumentView);
        }
        return paymentInstrumentView instanceof PaymentInstrumentView.UPIPushView ? "UPI" : "";
    }

    private final String getSavedCardType(PaymentInstrumentView paymentInstrumentView) {
        if (paymentInstrumentView instanceof PaymentInstrumentView.SavedCardView) {
            PaymentInstrumentView.SavedCardView savedCardView = (PaymentInstrumentView.SavedCardView) paymentInstrumentView;
            SavedInstruments savedInstrument = savedCardView.getSavedInstrument();
            if ((savedInstrument != null ? savedInstrument.getCardDetails() : null) != null) {
                return StringsKt.equals("DEBIT_CARD", savedCardView.getSavedInstrument().getCardDetails().getCardType(), true) ? SDKConstants.AI_KEY_SAVED_DC : SDKConstants.AI_KEY_SAVED_CC;
            }
        }
        return "";
    }

    @JvmStatic
    public static final boolean getSecurityShieldRequiredStatus(SecurityShield securityShield, double amount) {
        Intrinsics.checkNotNullParameter(securityShield, "securityShield");
        if (securityShield.getStatus() != null) {
            if (StringsKt.equals(securityShield.getStatus(), SDKConstants.POSTPAID_VERIFICATION_REQUIRED, true)) {
                if (securityShield.getRules() == null || securityShield.getRules().isEmpty()) {
                    return true;
                }
                return checkIfPostpaidRulesAreSatisfied(amount, securityShield.getRules());
            }
            StringsKt.equals(securityShield.getStatus(), SDKConstants.POSTPAID_VERIFICATION_NOT_REQUIRED, true);
        }
        return false;
    }

    @JvmStatic
    public static final PayMethodType getWalletPaymodeKey() {
        Body body;
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        return (((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) ? null : body.getMerchantDetails()) == null || !cjPayMethodResponse.getBody().getMerchantDetails().getIsAOAMerchant()) ? PayMethodType.BALANCE : PayMethodType.WALLET;
    }

    @JvmStatic
    public static final boolean isAllowReactivation() {
        if (is_NONE_FLOW() && DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            return true;
        }
        return is_ADDNPAY_FLOW();
    }

    @JvmStatic
    public static final boolean isBHIMUpiPresent() {
        try {
            if (!MerchantBL.getMerchantInstance().getBossPreference(SDKConstants.KEY_ENABLE_UPI_COLLECT_ANDROID, false) && MerchantBL.getMerchantInstance().getSupressUpiAppsFlag()) {
                return false;
            }
            MerchantPayOption merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod();
            if ((merchantPayMethod != null ? merchantPayMethod.getPaymentModes() : null) != null && merchantPayMethod.getPaymentModes().size() > 0) {
                Iterator<PaymentModes> it2 = merchantPayMethod.getPaymentModes().iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    PaymentModes next = it2.next();
                    if (StringsKt.equals(next.getPaymentMode(), "UPI", true) && next.getPayChannelOptions() != null && next.getPayChannelOptions().size() > 0) {
                        Iterator<PayChannelOptions> it3 = next.getPayChannelOptions().iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            PayChannelOptions next2 = it3.next();
                            if ((StringsKt.equals(next2.getChannelCode(), "UPIPUSH", true) && DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) || StringsKt.equals(next2.getChannelCode(), "UPI", true)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @JvmStatic
    public static final boolean isCreditFreezed(PaymentModes paymentModes) {
        UserWalletFreezeDetails userWalletFreezeDetails;
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        IsActive isActive = paymentModes.getIsActive();
        return (isActive == null || (userWalletFreezeDetails = isActive.getUserWalletFreezeDetails()) == null || userWalletFreezeDetails.getFreezeStatus() != 1) ? false : true;
    }

    @JvmStatic
    public static final boolean isDebitCreditFrozen(PaymentModes paymentModes) {
        IsActive isActive;
        UserWalletFreezeDetails userWalletFreezeDetails;
        int freezeStatus;
        return (paymentModes == null || (isActive = paymentModes.getIsActive()) == null || (userWalletFreezeDetails = isActive.getUserWalletFreezeDetails()) == null || 1 > (freezeStatus = userWalletFreezeDetails.getFreezeStatus()) || freezeStatus >= 4) ? false : true;
    }

    @JvmStatic
    public static final boolean isEmiOptionToBeShown(ApplyPromoResponse.PaymentOffer offer, Double emiConvenienceFee, double min, double max) {
        double diffAmount = PaymentCalcUtils.getDiffAmount();
        String string = (offer != null ? offer.getEffectivePromoDeduction() : null) != null ? offer.getEffectivePromoDeduction().toString() : null;
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            diffAmount -= Double.parseDouble(string);
        }
        if (emiConvenienceFee != null && !Intrinsics.areEqual(emiConvenienceFee, 0.0d)) {
            diffAmount += emiConvenienceFee.doubleValue();
        }
        return min <= diffAmount && diffAmount <= max;
    }

    @JvmStatic
    public static final boolean isInstrumentDefault(PaytmBaseView instrument) {
        PaytmBaseView defaultPaymentInstrument = DirectPaymentBL.getInstance().getDefaultPaymentInstrument();
        return (instrument == null || defaultPaymentInstrument == null || instrument != defaultPaymentInstrument) ? false : true;
    }

    @JvmStatic
    public static final boolean isNetBankingTransactionProcessing() {
        return DirectPaymentBL.getInstance().isTransactionProcessing() && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof NetBankingView);
    }

    @JvmStatic
    public static final boolean isPPBLActiveAsPayMode() {
        try {
            if (Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY")) {
                if (isPayMethodPresentInPayOption(DirectPaymentBL.getInstance().getAddMoneyPayMethod(), "PPBL")) {
                    return true;
                }
            } else if (isPayMethodPresentInPayOption(DirectPaymentBL.getInstance().getMerchantPayMethod(), "PPBL")) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isPPBLPaymodeActive(String payOption) {
        ResponseDetails respDetails;
        ProfileData profileDetail;
        ResponseDetails respDetails2;
        ProfileData profileDetail2;
        try {
            List<VpaBankAccountDetail> listEmptyList = null;
            if (StringsKt.equals(payOption, "ADD_MONEY", true)) {
                MerchantPayOption addMoneyPayMethod = DirectPaymentBL.getInstance().getAddMoneyPayMethod();
                if (isPayMethodPresentInPayOption(addMoneyPayMethod, "PPBL")) {
                    return true;
                }
                if (UpiUtils.isPayOptionUPIBankAccountsNull(addMoneyPayMethod)) {
                    return false;
                }
                UpiProfile upiProfile = addMoneyPayMethod.getUpiProfile();
                if (upiProfile != null && (respDetails2 = upiProfile.getRespDetails()) != null && (profileDetail2 = respDetails2.getProfileDetail()) != null) {
                    listEmptyList = profileDetail2.getBankAccounts();
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                for (VpaBankAccountDetail vpaBankAccountDetail : listEmptyList) {
                    if (Intrinsics.areEqual(vpaBankAccountDetail.getPgBankCode(), "PAYTM") && UpiUtils.isUPIMpinSet(vpaBankAccountDetail)) {
                        return true;
                    }
                }
                return false;
            }
            if (!StringsKt.equals(payOption, "MERCHANT", true)) {
                return false;
            }
            MerchantPayOption merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod();
            if (isPayMethodPresentInPayOption(merchantPayMethod, "PPBL")) {
                return true;
            }
            if (UpiUtils.isPayOptionUPIBankAccountsNull(merchantPayMethod)) {
                return false;
            }
            UpiProfile upiProfile2 = merchantPayMethod.getUpiProfile();
            if (upiProfile2 != null && (respDetails = upiProfile2.getRespDetails()) != null && (profileDetail = respDetails.getProfileDetail()) != null) {
                listEmptyList = profileDetail.getBankAccounts();
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            for (VpaBankAccountDetail vpaBankAccountDetail2 : listEmptyList) {
                if (Intrinsics.areEqual(vpaBankAccountDetail2.getPgBankCode(), "PAYTM") && UpiUtils.isUPIMpinSet(vpaBankAccountDetail2)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isPPBLPaymodePresent() {
        try {
            MerchantPayOption merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod();
            if ((merchantPayMethod != null ? merchantPayMethod.getPaymentModes() : null) == null || merchantPayMethod.getPaymentModes().size() <= 0) {
                return false;
            }
            Iterator<PaymentModes> it2 = merchantPayMethod.getPaymentModes().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                if (StringsKt.equals(it2.next().getPaymentMode(), "PPBL", true)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isPayMethodPresentInPayOption(MerchantPayOption payOption, String payMethod) {
        if ((payOption != null ? payOption.getPaymentModes() : null) == null || payOption.getPaymentModes().size() <= 0) {
            return false;
        }
        Iterator<PaymentModes> it2 = payOption.getPaymentModes().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PaymentModes next = it2.next();
            if (StringsKt.equals(next.getPaymentMode(), payMethod, true) && (next.getIsDisabled() == null || !next.getIsDisabled().getStatus())) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isPayModeDisabled(PaymentModes paymentModes) {
        return (paymentModes == null || paymentModes.getPayChannelOptions() == null || paymentModes.getPayChannelOptions().size() <= 0 || paymentModes.getPayChannelOptions().get(0) == null || paymentModes.getPayChannelOptions().get(0).getIsDisabled() == null || !paymentModes.getPayChannelOptions().get(0).getIsDisabled().getStatus()) ? false : true;
    }

    @JvmStatic
    public static final boolean isPaytmPostpaidActive(String payOption) {
        try {
            if (StringsKt.equals(payOption, "ADD_MONEY", true)) {
                if (isPayMethodPresentInPayOption(DirectPaymentBL.getInstance().getAddMoneyPayMethod(), "PAYTM_DIGITAL_CREDIT")) {
                    return true;
                }
            } else if (StringsKt.equals(payOption, "MERCHANT", true) && isPayMethodPresentInPayOption(DirectPaymentBL.getInstance().getMerchantPayMethod(), "PAYTM_DIGITAL_CREDIT")) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isTwoFaRequired(TwoFAConfig twoFAConfig, Double txnAmount) {
        if (twoFAConfig != null) {
            try {
                if (twoFAConfig.getAmount() != null && txnAmount != null && AmountFormatUtils.parseDouble(twoFAConfig.getAmount()) < txnAmount.doubleValue() && twoFAConfig.getTwoFAEnabled() != null && twoFAConfig.getTwoFAEnabled().booleanValue()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isUpiCollectDisable() {
        try {
            if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount()) && AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) > SDKUtility.getUpiLimitForNonVerifiedMerchants() && !SDKUtility.isMerchantUpiVerified()) {
                return true;
            }
            MerchantPayOption merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod();
            if ((merchantPayMethod != null ? merchantPayMethod.getPaymentModes() : null) == null || merchantPayMethod.getPaymentModes().size() <= 0) {
                return false;
            }
            Iterator<PaymentModes> it2 = merchantPayMethod.getPaymentModes().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PaymentModes next = it2.next();
                if (StringsKt.equals(next.getPaymentMode(), "UPI", true) && next.getPayChannelOptions() != null && next.getPayChannelOptions().size() > 0) {
                    Iterator<PayChannelOptions> it3 = next.getPayChannelOptions().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        PayChannelOptions next2 = it3.next();
                        if (StringsKt.equals(next2.getChannelCode(), "UPI", true) && next2.getIsDisabled() != null && next2.getIsDisabled().getStatus()) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isUpiCollectEnabled(MerchantPayOption merchantPayOption) {
        if (!MerchantBL.getMerchantInstance().getBossPreference(SDKConstants.KEY_ENABLE_UPI_COLLECT_ANDROID, false)) {
            return false;
        }
        if ((merchantPayOption != null ? merchantPayOption.getPaymentModes() : null) != null && merchantPayOption.getPaymentModes().size() > 0) {
            Iterator<PaymentModes> it2 = merchantPayOption.getPaymentModes().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PaymentModes next = it2.next();
                if (StringsKt.equals(next.getPaymentMode(), "UPI", true) && next.getPayChannelOptions() != null && next.getPayChannelOptions().size() > 0) {
                    Iterator<PayChannelOptions> it3 = next.getPayChannelOptions().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        PayChannelOptions next2 = it3.next();
                        if (StringsKt.equals(next2.getChannelCode(), "UPI", true) && (next2.getIsDisabled() == null || !next2.getIsDisabled().getStatus())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isUpiCollectEnabledForAmount(double amount) {
        if (!MerchantBL.getMerchantInstance().getBossPreference(SDKConstants.KEY_ENABLE_UPI_COLLECT_ANDROID, false)) {
            return false;
        }
        if (amount > SDKUtility.getUpiLimitForNonVerifiedMerchants()) {
            return SDKUtility.isMerchantUpiVerified();
        }
        return true;
    }

    @JvmStatic
    public static final boolean isUpiCollectFlowWithoutSubscription() {
        if (!(DirectPaymentBL.getInstance().getPaytmBaseView() instanceof UpiCollectViewNew) || DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return false;
        }
        PaytmBaseView paytmBaseView = DirectPaymentBL.getInstance().getPaytmBaseView();
        Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
        return ((UpiCollectViewNew) paytmBaseView).isUpiAddressSelected();
    }

    @JvmStatic
    public static final boolean isUpiIntentEnabled() {
        try {
            return isUpiIntentEnabled(DirectPaymentBL.getInstance().getMerchantPayMethod());
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isUpiPushEnabled() {
        return MerchantBL.getMerchantInstance().isTpapUpiFlow();
    }

    @JvmStatic
    public static final boolean isUpiPushEnabledOnMerchant() {
        return MerchantBL.getMerchantInstance().isTpapUpiFlow();
    }

    @JvmStatic
    public static final boolean isWalletForReactivation(PaymentModes paymentModes) {
        IsActive isActive;
        Boolean userWalletReactivation;
        return (paymentModes == null || (isActive = paymentModes.getIsActive()) == null || (userWalletReactivation = isActive.getUserWalletReactivation()) == null || !userWalletReactivation.booleanValue()) ? false : true;
    }

    @JvmStatic
    public static final boolean isWalletInActive(PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        IsActive isActive = paymentModes.getIsActive();
        return (isActive == null || isActive.getStatus().booleanValue()) ? false : true;
    }

    @JvmStatic
    public static final boolean isWalletPaymode(String mode) {
        if (mode == null) {
            return false;
        }
        return StringsKt.equals(mode, "BALANCE", true) || StringsKt.equals(mode, "WALLET", true);
    }

    @JvmStatic
    public static final boolean isWalletPresent() {
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(getWalletPaymodeKey());
        return (instrument == null || isWalletInActive(instrument)) ? false : true;
    }

    @JvmStatic
    public static final boolean is_ADDNPAY_FLOW() {
        return StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable(), true);
    }

    @JvmStatic
    public static final boolean is_NONE_FLOW() {
        return StringsKt.equals("NONE", DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable(), true);
    }

    @JvmStatic
    public static final boolean toShowEmiOption(PayChannelOptions payChannelOptions) {
        if (payChannelOptions != null && payChannelOptions.getMinAmount() != null && payChannelOptions.getMaxAmount() != null) {
            double d10 = AmountFormatUtils.parseDouble(payChannelOptions.getMinAmount().getValue());
            double d11 = AmountFormatUtils.parseDouble(payChannelOptions.getMaxAmount().getValue());
            double diffAmount = PaymentCalcUtils.getDiffAmount();
            if (d10 <= diffAmount && diffAmount <= d11) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void updatePaymentOptionChangedHashmap(PaytmBaseView instrument, String paymodeType) {
        if (instrument == null || DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT) == null) {
            return;
        }
        Pair<PaytmBaseView, String> pair = DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT);
        Intrinsics.checkNotNull(pair);
        if (Intrinsics.areEqual(instrument, pair.first)) {
            return;
        }
        HashMap<String, Pair<PaytmBaseView, String>> paymentOptionChangedHashMap = DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap();
        Intrinsics.checkNotNullExpressionValue(paymentOptionChangedHashMap, "getPaymentOptionChangedHashMap(...)");
        paymentOptionChangedHashMap.put(SDKConstants.SOURCE_PAYMENT_INSTRUMENT, DirectPaymentBL.getInstance().getPaymentOptionChangedHashMap().get(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT));
        if (DirectPaymentBL.getInstance().getDefaultPaymentInstrument() == instrument) {
            DirectPaymentBL.getInstance().setPaymentOptionChangedHashMap(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT, instrument, "Default");
        } else {
            DirectPaymentBL.getInstance().setPaymentOptionChangedHashMap(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT, instrument, paymodeType);
        }
    }

    @JvmStatic
    public static final boolean isUpiIntentEnabled(MerchantPayOption merchantPayOption) {
        ArrayList<PaymentModes> paymentModes;
        if (!DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            return false;
        }
        if (merchantPayOption != null) {
            try {
                paymentModes = merchantPayOption.getPaymentModes();
            } catch (Exception unused) {
            }
        } else {
            paymentModes = null;
        }
        if (paymentModes != null && merchantPayOption.getPaymentModes().size() > 0) {
            Iterator<PaymentModes> it2 = merchantPayOption.getPaymentModes().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PaymentModes next = it2.next();
                if (StringsKt.equals(next.getPaymentMode(), "UPI", true) && next.getPayChannelOptions() != null && next.getPayChannelOptions().size() > 0) {
                    Iterator<PayChannelOptions> it3 = next.getPayChannelOptions().iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        PayChannelOptions next2 = it3.next();
                        if (StringsKt.equals(next2.getChannelCode(), "UPIPUSH", true) && (next2.getIsDisabled() == null || !next2.getIsDisabled().getStatus())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isUpiCollectEnabled() {
        try {
            if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount()) || AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) <= SDKUtility.getUpiLimitForNonVerifiedMerchants() || SDKUtility.isMerchantUpiVerified()) {
                return isUpiCollectEnabled(DirectPaymentBL.getInstance().getMerchantPayMethod());
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
