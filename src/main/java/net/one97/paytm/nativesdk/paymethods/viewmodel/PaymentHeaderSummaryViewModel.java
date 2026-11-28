package net.one97.paytm.nativesdk.paymethods.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.android.volley.VolleyError;
import com.paytm.network.utils.RedirectTrail;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.FeesAndDiscountsManager;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.Details;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.model.VerticalAdditionalInfoModel;
import net.one97.paytm.nativesdk.common.model.merchantStatus.CashierAdditionalInfoModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.linkPayments.models.LinkInfoResponse;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo;
import net.one97.paytm.nativesdk.paymethods.model.SubscriptionInfo;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarEvent;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarUiState;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010\bJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020!¢\u0006\u0004\b'\u0010$J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\bJ\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\bJ\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\bR\"\u00102\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u000100000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000200048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020(0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020(048\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\"\u0010<\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010!0!0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00103R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020!048\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u00108R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020!0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020!0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010B¨\u0006G"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/PaymentHeaderSummaryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "observeFeesManager", "()V", "updateFeesInUiState", "Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;", "getSubscriptionInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/SubscriptionInfo;", "", "totalValue", "getDisplayedAmountValue", "(D)D", "Lnet/one97/paytm/nativesdk/linkPayments/models/LinkInfoResponse;", "response", "applyLinkInfoResponse", "(Lnet/one97/paytm/nativesdk/linkPayments/models/LinkInfoResponse;)V", "", "value", "decodeLinkDescription", "(Ljava/lang/String;)Ljava/lang/String;", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "getTitleText", "getMerchantName", "()Ljava/lang/String;", "getMerchantLogoUrl", "getTotalAmount", "getLinkDescription", "getPurposeOfPaymentText", "", "show", "setShowDetails", "(Z)V", "onCleared", "isSubscriptionFlow", "updateSubscriptionState", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", GAUtil.EVENT, "handleEvent", "(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;)V", "initializeToolbarValue", "syncLinkDescriptionFromMerchant", "fetchLinkInfoIfNeeded", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarUiState;", "kotlin.jvm.PlatformType", "_uiState", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "uiState", "Landroidx/lifecycle/ZKBAd;", "getUiState", "()Landroidx/lifecycle/ZKBAd;", "_events", "events", "getEvents", "_showDetails", "showDetails", "getShowDetails", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/nativesdk/Utils/FeesAndDiscountsManager$FeeValue;", "convenienceFeeObserver", "Landroidx/lifecycle/RNKsLmd;", "platformFeeObserver", "discountObserver", "additionalFeesObserver", "isLoadingObserver", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentHeaderSummaryViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final AfGFIA _events;
    private final AfGFIA _showDetails;
    private final AfGFIA _uiState;
    private final RNKsLmd additionalFeesObserver;
    private final RNKsLmd convenienceFeeObserver;
    private final RNKsLmd discountObserver;
    private final ZKBAd events;
    private final RNKsLmd isLoadingObserver;
    private final RNKsLmd platformFeeObserver;
    private final ZKBAd showDetails;
    private final ZKBAd uiState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentHeaderSummaryViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        AfGFIA afGFIA = new AfGFIA(new ToolbarUiState(null, null, null, null, 0.0d, 0.0d, null, null, null, null, false, null, false, false, false, 32767, null));
        this._uiState = afGFIA;
        this.uiState = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        this._events = afGFIA2;
        this.events = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA(Boolean.FALSE);
        this._showDetails = afGFIA3;
        this.showDetails = afGFIA3;
        this.convenienceFeeObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaymentHeaderSummaryViewModel.convenienceFeeObserver$lambda$0(this.njNibPNp, (FeesAndDiscountsManager.FeeValue) obj);
            }
        };
        this.platformFeeObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaymentHeaderSummaryViewModel.platformFeeObserver$lambda$1(this.njNibPNp, (FeesAndDiscountsManager.FeeValue) obj);
            }
        };
        this.discountObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaymentHeaderSummaryViewModel.discountObserver$lambda$2(this.njNibPNp, (FeesAndDiscountsManager.FeeValue) obj);
            }
        };
        this.additionalFeesObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = this.njNibPNp;
                ((Boolean) obj).booleanValue();
                paymentHeaderSummaryViewModel.updateFeesInUiState();
            }
        };
        this.isLoadingObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.JQAVH
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel = this.njNibPNp;
                ((Boolean) obj).booleanValue();
                paymentHeaderSummaryViewModel.updateFeesInUiState();
            }
        };
        observeFeesManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyLinkInfoResponse(LinkInfoResponse response) {
        String str = response.linkDescription;
        if (str != null && !StringsKt.isBlank(str)) {
            MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
            String linkDescription = response.linkDescription;
            Intrinsics.checkNotNullExpressionValue(linkDescription, "linkDescription");
            merchantInstance.setLinkDescription(decodeLinkDescription(linkDescription));
        }
        String str2 = response.merchantName;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            MerchantBL.getMerchantInstance().setMerchantName(response.merchantName);
        }
        syncLinkDescriptionFromMerchant();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convenienceFeeObserver$lambda$0(PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel, FeesAndDiscountsManager.FeeValue it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        paymentHeaderSummaryViewModel.updateFeesInUiState();
    }

    private final String decodeLinkDescription(String value) {
        try {
            String strDecode = URLDecoder.decode(value, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNull(strDecode);
            return strDecode;
        } catch (Exception unused) {
            return value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void discountObserver$lambda$2(PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel, FeesAndDiscountsManager.FeeValue it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        paymentHeaderSummaryViewModel.updateFeesInUiState();
    }

    private final double getDisplayedAmountValue(double totalValue) {
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            if (DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) {
                return 0.0d;
            }
            return PaymentCalcUtils.getDiffAmount();
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            return 0.0d;
        }
        return totalValue;
    }

    private final String getLinkDescription() {
        String linkDescription = MerchantBL.getMerchantInstance().getLinkDescription();
        if (TextUtils.isEmpty(linkDescription)) {
            return null;
        }
        return linkDescription;
    }

    private final String getMerchantLogoUrl() {
        String merchantLogoUrl = MerchantBL.getMerchantInstance().getMerchantLogoUrl();
        if (merchantLogoUrl != null) {
            return merchantLogoUrl;
        }
        return null;
    }

    private final String getMerchantName() {
        String safeString = ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), MerchantBL.getMerchantInstance().getMerchantName());
        return safeString == null ? "" : safeString;
    }

    private final String getPurposeOfPaymentText() {
        String purposeOfPaymentText;
        Body body;
        String purposeOfPaymentText2;
        VerticalAdditionalInfoModel verticalAdditionalInfoModel = MerchantBL.getMerchantInstance().getVerticalAdditionalInfoModel();
        if (verticalAdditionalInfoModel != null && (purposeOfPaymentText2 = verticalAdditionalInfoModel.getPurposeOfPaymentText()) != null && purposeOfPaymentText2.length() != 0) {
            return verticalAdditionalInfoModel.getPurposeOfPaymentText();
        }
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        CashierAdditionalInfoModel cashierAdditionalInfo = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) ? null : body.getCashierAdditionalInfo();
        return (cashierAdditionalInfo == null || (purposeOfPaymentText = cashierAdditionalInfo.getPurposeOfPaymentText()) == null || purposeOfPaymentText.length() == 0) ? "" : cashierAdditionalInfo.getPurposeOfPaymentText();
    }

    private final SubscriptionInfo getSubscriptionInfo() {
        String strCapitalize;
        Body body;
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (!directPaymentBL.isSubsCriptionFlow()) {
            return null;
        }
        CJPayMethodResponse cjPayMethodResponse = directPaymentBL.getCjPayMethodResponse();
        SubscriptionDetailsInfo subscriptionDetailsInfo = (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null) ? null : body.getSubscriptionDetailsInfo();
        Details details = subscriptionDetailsInfo != null ? subscriptionDetailsInfo.getDetails() : null;
        String frequencyKey = details != null ? details.getFrequencyKey() : null;
        String str = "";
        if (frequencyKey == null) {
            frequencyKey = "";
        }
        String frequencyValue = details != null ? details.getFrequencyValue() : null;
        if (frequencyValue == null) {
            frequencyValue = "";
        }
        String subsType = subscriptionDetailsInfo != null ? subscriptionDetailsInfo.getSubsType() : null;
        if (subsType == null) {
            subsType = "";
        }
        String textFromMerchantConfigMap = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_AMOUNT, getApplication().getString(R.string.pg_subs_recurring_bill_amount_text_fixed));
        Intrinsics.checkNotNullExpressionValue(textFromMerchantConfigMap, "setTextFromMerchantConfigMap(...)");
        String textFromMerchantConfigMap2 = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_FREQUENCY, getApplication().getString(R.string.pg_subs_recurring_frequency));
        Intrinsics.checkNotNullExpressionValue(textFromMerchantConfigMap2, "setTextFromMerchantConfigMap(...)");
        String string = Intrinsics.areEqual(subsType, SDKConstants.PG_SUBS_TYPE_VARIABLE) ? getApplication().getString(R.string.pg_native_upto_amount, frequencyValue) : getApplication().getString(R.string.pg_native_mandate_max_amount, frequencyValue);
        Intrinsics.checkNotNull(string);
        if (frequencyKey.length() > 0 && (strCapitalize = SDKUtils.capitalize(frequencyKey)) != null) {
            str = strCapitalize;
        }
        return new SubscriptionInfo(string, str, textFromMerchantConfigMap, textFromMerchantConfigMap2);
    }

    private final String getTitleText(String totalAmount) {
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            if (DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) {
                String string = getApplication().getString(R.string.pg_pay_remaining_overlay);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            getApplication().getString(R.string.pg_header_payment_info, AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount()));
        } else if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            String string2 = getApplication().getString(R.string.pg_select_emi_plan_for);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = getApplication().getString(R.string.pg_header_payment_info, totalAmount);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final String getTotalAmount() {
        return AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount());
    }

    private final void observeFeesManager() {
        FeesAndDiscountsManager feesAndDiscountsManager = FeesAndDiscountsManager.INSTANCE;
        feesAndDiscountsManager.getConvenienceFee().observeForever(this.convenienceFeeObserver);
        feesAndDiscountsManager.getPlatformFee().observeForever(this.platformFeeObserver);
        feesAndDiscountsManager.getDiscount().observeForever(this.discountObserver);
        feesAndDiscountsManager.getAdditionalFees().observeForever(this.additionalFeesObserver);
        feesAndDiscountsManager.isLoading().observeForever(this.isLoadingObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void platformFeeObserver$lambda$1(PaymentHeaderSummaryViewModel paymentHeaderSummaryViewModel, FeesAndDiscountsManager.FeeValue it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        paymentHeaderSummaryViewModel.updateFeesInUiState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFeesInUiState() {
        String amount;
        String label;
        String amount2;
        String label2;
        String label3;
        String amount3;
        ToolbarUiState toolbarUiState = (ToolbarUiState) this._uiState.getValue();
        if (toolbarUiState == null) {
            return;
        }
        FeesAndDiscountsManager feesAndDiscountsManager = FeesAndDiscountsManager.INSTANCE;
        FeesAndDiscountsManager.FeeValue feeValue = (FeesAndDiscountsManager.FeeValue) feesAndDiscountsManager.getConvenienceFee().getValue();
        FeesAndDiscountsManager.FeeValue feeValue2 = (FeesAndDiscountsManager.FeeValue) feesAndDiscountsManager.getPlatformFee().getValue();
        FeesAndDiscountsManager.FeeValue feeValue3 = (FeesAndDiscountsManager.FeeValue) feesAndDiscountsManager.getDiscount().getValue();
        Boolean bool = (Boolean) feesAndDiscountsManager.getAdditionalFees().getValue();
        Boolean bool2 = (Boolean) feesAndDiscountsManager.isLoading().getValue();
        if (feeValue == null || (amount = feeValue.getAmount()) == null) {
            amount = "";
        }
        if (feeValue == null || (label = feeValue.getLabel()) == null) {
            label = "";
        }
        boolean zIsVisible = feeValue != null ? feeValue.isVisible() : false;
        if (feeValue2 == null || (amount2 = feeValue2.getAmount()) == null) {
            amount2 = "";
        }
        if (feeValue2 == null || (label2 = feeValue2.getLabel()) == null) {
            label2 = "";
        }
        FeesAndDiscountInfo feesAndDiscountInfo = new FeesAndDiscountInfo(amount, label, zIsVisible, amount2, label2, feeValue2 != null ? feeValue2.isVisible() : false, (feeValue3 == null || (amount3 = feeValue3.getAmount()) == null) ? "" : amount3, (feeValue3 == null || (label3 = feeValue3.getLabel()) == null) ? "" : label3, feeValue3 != null ? feeValue3.isVisible() : false, bool != null ? bool.booleanValue() : false, bool2 != null ? bool2.booleanValue() : false);
        double dCalculateTotalAmount = feesAndDiscountsManager.calculateTotalAmount();
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(dCalculateTotalAmount);
        String titleText = getTitleText(strPriceWithDecimal);
        this._uiState.setValue(toolbarUiState.copy((8003 & 1) != 0 ? toolbarUiState.merchantName : null, (8003 & 2) != 0 ? toolbarUiState.merchantLogoUrl : null, (8003 & 4) != 0 ? toolbarUiState.feesAndDiscountInfo : feesAndDiscountInfo, (8003 & 8) != 0 ? toolbarUiState.totalAmount : strPriceWithDecimal, (8003 & 16) != 0 ? toolbarUiState.totalAmountValue : getDisplayedAmountValue(dCalculateTotalAmount), (8003 & 32) != 0 ? toolbarUiState.totalFeesValue : AmountFormatUtils.parseDouble(feesAndDiscountInfo.getPlatformFee()) + AmountFormatUtils.parseDouble(feesAndDiscountInfo.getConvenienceFee()), (8003 & 64) != 0 ? toolbarUiState.linkDescription : null, (8003 & 128) != 0 ? toolbarUiState.titleText : titleText, (8003 & 256) != 0 ? toolbarUiState.purposeOfPaymentText : null, (8003 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? toolbarUiState.subscriptionInfo : null, (8003 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? toolbarUiState.isMandate : false, (8003 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? toolbarUiState.actualAmount : null, (8003 & 4096) != 0 ? toolbarUiState.isSubscriptionFlow : false, (8003 & 8192) != 0 ? toolbarUiState.isFeeFetchedForDefaultInstrument : toolbarUiState.isFeeFetchedForDefaultInstrument() || (feesAndDiscountsManager.hasAnyVisibleFees() && !toolbarUiState.isFeeFetchedForDefaultInstrument()), (8003 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? toolbarUiState.hasFirstLoaderRun : toolbarUiState.getHasFirstLoaderRun() || (feesAndDiscountInfo.getShowLoader() && !toolbarUiState.getHasFirstLoaderRun())));
    }

    public final void fetchLinkInfoIfNeeded() {
        String linkId;
        String linkName;
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        if (!SDKUtility.isLinkPaymentUiFlow() || (linkId = merchantInstance.getLinkId()) == null || StringsKt.isBlank(linkId) || (linkName = merchantInstance.getLinkName()) == null || StringsKt.isBlank(linkName)) {
            return;
        }
        String linkDescription = getLinkDescription();
        if (linkDescription == null || StringsKt.isBlank(linkDescription)) {
            try {
                NativeSDKRepository.INSTANCE.getInstance().getLinkInfo("", new NativeSDKRepository.Callback<LinkInfoResponse>() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.PaymentHeaderSummaryViewModel.fetchLinkInfoIfNeeded.1
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(LinkInfoResponse response) {
                        if (response != null) {
                            PaymentHeaderSummaryViewModel.this.applyLinkInfoResponse(response);
                        }
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError error, LinkInfoResponse errorInfo) {
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    public final ZKBAd getEvents() {
        return this.events;
    }

    public final ZKBAd getShowDetails() {
        return this.showDetails;
    }

    public final ZKBAd getUiState() {
        return this.uiState;
    }

    public final void handleEvent(ToolbarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._events.setValue(event);
    }

    public final void initializeToolbarValue() {
        SDKUtility.applyLinkQueryMetadata();
        boolean z10 = DirectPaymentBL.getInstance().isSubsCriptionFlow() && MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedBankMandateView);
        String merchantName = getMerchantName();
        String merchantLogoUrl = getMerchantLogoUrl();
        String str = merchantLogoUrl == null ? "" : merchantLogoUrl;
        String totalAmount = getTotalAmount();
        double displayedAmountValue = getDisplayedAmountValue(PaymentCalcUtils.getDiffAmount());
        String titleText = getTitleText(AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount()));
        String linkDescription = getLinkDescription();
        this._uiState.setValue(new ToolbarUiState(merchantName, str, null, totalAmount, displayedAmountValue, 0.0d, linkDescription == null ? "" : linkDescription, titleText, getPurposeOfPaymentText(), getSubscriptionInfo(), z10, getTotalAmount(), DirectPaymentBL.getInstance().isSubsCriptionFlow(), false, false, 24612, null));
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        FeesAndDiscountsManager feesAndDiscountsManager = FeesAndDiscountsManager.INSTANCE;
        feesAndDiscountsManager.getConvenienceFee().removeObserver(this.convenienceFeeObserver);
        feesAndDiscountsManager.getPlatformFee().removeObserver(this.platformFeeObserver);
        feesAndDiscountsManager.getDiscount().removeObserver(this.discountObserver);
        feesAndDiscountsManager.getAdditionalFees().removeObserver(this.additionalFeesObserver);
        feesAndDiscountsManager.isLoading().removeObserver(this.isLoadingObserver);
    }

    public final void setShowDetails(boolean show) {
        this._showDetails.setValue(Boolean.valueOf(show));
    }

    public final void syncLinkDescriptionFromMerchant() {
        ToolbarUiState toolbarUiState = (ToolbarUiState) this._uiState.getValue();
        if (toolbarUiState == null) {
            return;
        }
        AfGFIA afGFIA = this._uiState;
        String linkDescription = getLinkDescription();
        if (linkDescription == null) {
            linkDescription = "";
        }
        afGFIA.postValue(toolbarUiState.copy((8003 & 1) != 0 ? toolbarUiState.merchantName : getMerchantName(), (8003 & 2) != 0 ? toolbarUiState.merchantLogoUrl : null, (8003 & 4) != 0 ? toolbarUiState.feesAndDiscountInfo : null, (8003 & 8) != 0 ? toolbarUiState.totalAmount : null, (8003 & 16) != 0 ? toolbarUiState.totalAmountValue : 0.0d, (8003 & 32) != 0 ? toolbarUiState.totalFeesValue : 0.0d, (8003 & 64) != 0 ? toolbarUiState.linkDescription : linkDescription, (8003 & 128) != 0 ? toolbarUiState.titleText : null, (8003 & 256) != 0 ? toolbarUiState.purposeOfPaymentText : null, (8003 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? toolbarUiState.subscriptionInfo : null, (8003 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? toolbarUiState.isMandate : false, (8003 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? toolbarUiState.actualAmount : null, (8003 & 4096) != 0 ? toolbarUiState.isSubscriptionFlow : false, (8003 & 8192) != 0 ? toolbarUiState.isFeeFetchedForDefaultInstrument : false, (8003 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? toolbarUiState.hasFirstLoaderRun : false));
    }

    public final void updateSubscriptionState(boolean isSubscriptionFlow) {
        ToolbarUiState toolbarUiState = (ToolbarUiState) this._uiState.getValue();
        if (toolbarUiState == null) {
            return;
        }
        this._uiState.setValue(toolbarUiState.copy((8003 & 1) != 0 ? toolbarUiState.merchantName : null, (8003 & 2) != 0 ? toolbarUiState.merchantLogoUrl : null, (8003 & 4) != 0 ? toolbarUiState.feesAndDiscountInfo : null, (8003 & 8) != 0 ? toolbarUiState.totalAmount : null, (8003 & 16) != 0 ? toolbarUiState.totalAmountValue : 0.0d, (8003 & 32) != 0 ? toolbarUiState.totalFeesValue : 0.0d, (8003 & 64) != 0 ? toolbarUiState.linkDescription : null, (8003 & 128) != 0 ? toolbarUiState.titleText : null, (8003 & 256) != 0 ? toolbarUiState.purposeOfPaymentText : null, (8003 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? toolbarUiState.subscriptionInfo : getSubscriptionInfo(), (8003 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? toolbarUiState.isMandate : false, (8003 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? toolbarUiState.actualAmount : null, (8003 & 4096) != 0 ? toolbarUiState.isSubscriptionFlow : isSubscriptionFlow, (8003 & 8192) != 0 ? toolbarUiState.isFeeFetchedForDefaultInstrument : false, (8003 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? toolbarUiState.hasFirstLoaderRun : false));
    }
}
