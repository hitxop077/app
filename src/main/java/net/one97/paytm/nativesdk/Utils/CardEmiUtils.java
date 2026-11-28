package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanks;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.MerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.Gratifications;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiChannelInfo;
import net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.FlowType;
import net.one97.paytm.nativesdk.orflow.promo.model.BinDetails;
import net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J6\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0017j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u00182\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0007J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0007J.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0006\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0007H\u0007J\u0010\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0007H\u0007J\"\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u0005H\u0007J\u001a\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u00101\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u00102\u001a\u00020\u0005H\u0007J\u001a\u00103\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00104\u001a\u00020\u000fH\u0007J\u0018\u00105\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u000fH\u0007J\b\u00106\u001a\u00020\u0005H\u0007J\u0010\u00107\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0007H\u0007J\u001f\u00108\u001a\u00020\u000f2\u0010\u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010:H\u0007¢\u0006\u0002\u0010;J\u0012\u0010<\u001a\u00020\u000f2\b\u0010=\u001a\u0004\u0018\u00010>H\u0007J\u0012\u0010<\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010@H\u0007J9\u0010A\u001a\u00020\u00132\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u001f2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0002\u0010IJ*\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u00072\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020GH\u0007J\"\u0010Q\u001a\u00020\u00072\u0010\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010\u001f2\u0006\u0010T\u001a\u00020UH\u0007J\u001a\u0010V\u001a\u00020\u00072\u0010\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010\u001fH\u0007J\u0014\u0010W\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0007J\u001c\u0010[\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010L\u001a\u0004\u0018\u00010\u0007H\u0007J\u001a\u0010\\\u001a\u00020G2\u0010\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010\u001fH\u0002J\u0012\u0010]\u001a\u0004\u0018\u00010\u00072\u0006\u0010^\u001a\u00020_H\u0007J\u0010\u0010`\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010`\u001a\u00020\u00072\b\u0010a\u001a\u0004\u0018\u00010bH\u0007J\u0012\u0010`\u001a\u00020\u00072\b\u0010c\u001a\u0004\u0018\u00010&H\u0007J\u0012\u0010d\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010e\u001a\u00020\u000fH\u0007J\u0010\u0010f\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020gH\u0007J\u0018\u0010h\u001a\u00020\u00072\u0006\u0010T\u001a\u00020U2\u0006\u0010R\u001a\u00020\u0007H\u0007J:\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u00072\b\u0010l\u001a\u0004\u0018\u00010\u00072\b\u0010m\u001a\u0004\u0018\u00010\u00072\b\u0010n\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010o\u001a\u00020\u0005H\u0007J&\u0010p\u001a\u00020j2\b\u0010c\u001a\u0004\u0018\u00010&2\b\u0010n\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010o\u001a\u00020\u0005H\u0007J\u0014\u0010q\u001a\u0004\u0018\u00010\u00072\b\u0010r\u001a\u0004\u0018\u00010&H\u0007J\u0014\u0010s\u001a\u0004\u0018\u00010\u00072\b\u0010r\u001a\u0004\u0018\u00010&H\u0007J$\u0010t\u001a\b\u0012\u0004\u0012\u00020&0\u001f2\b\u0010l\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001e\u0010u\u001a\u0004\u0018\u00010\u00072\b\u0010l\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010v\u001a\u00020G2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010\u001fH\u0007¨\u0006w"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/CardEmiUtils;", "", "<init>", "()V", "getCardImage", "", "cardType", "", "getCardTypeDisplayText", "initialCardType", "mapChannelName", "channelName", "getCardType", "paymentMode", "hasAValidBin", "", "newCard", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "validateCardExpiryDate", "", "characters", "Landroid/text/Editable;", "getMaskedCardParameters", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "lastFourDigits", "cnMax", "cardNumberStream", "cardSize", "lastFour", "filterCard", "", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/SectionWrapper;", "selectedList", "Lnet/one97/paytm/nativesdk/instruments/netbanking/adapter/AllNetBankingListAdapter$CardTypeForFiltration;", "textFilter", "generateCardInfo", "savedCard", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "cvv", "applyLuhnCheck", "ccNumber", "isCardNumberLengthValid", "rawCardNumber", "cardSizeMax", "cardSizeMin", "cardCount", SDKConstants.PG_PAY_OPTION, "Lnet/one97/paytm/nativesdk/common/model/MerchantPayOption;", "countSavedCardInstruments", "getTotalSavedCardCountForEvent", "UPICount", "mpinSet", "countSavedUpiWithMpinSet", "countSavedUpiWithMpinSetForEvent", "countSavedMandateBanks", "checkIfCorporateCard", "cardSubType", "", "([Ljava/lang/String;)Z", "isEmiAvailable", "cardDetails", "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "binResponse", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "calculateEMIPerMonth", "emiChannelInfoList", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/EmiChannelInfo;", "paymentOffer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "convFee", "", "platformFee", "(Ljava/util/List;Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;Ljava/lang/Double;D)V", "prepareBankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "subventionType", "issuingBankCode", "issuingBank", "getIntervalValue", p497q7.SFMiYa.AUTOMATIC_INTERVAL, "getCashbackType", "gratifications", "Lnet/one97/paytm/nativesdk/emiSubvention/models/Gratifications;", "context", "Landroid/content/Context;", "getTotalCashBack", "checkSubventionType", "Lnet/one97/paytm/nativesdk/Constants/SDKConstants$EmiSubventionType;", "planDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;", "labelOnPlanAccordingToSubventionType", "getTotalGratification", "getBankNameToShow", "payChannelOption", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "getEmiType", "cardDetailsResponse", "Lnet/one97/paytm/nativesdk/orflow/promo/model/GetCardDetailsResponse;", "selectedSavedCard", "getEmiTypeBasedOnCardType", "hasSubventionBanks", "isToShowPaytmEMIPayOption", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getGratificationLabel", "buildBasicPaymentOptionsForEmi", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", SDKConstants.PAY_METHOD, SDKConstants.KEY_BANK_CODE, "issuingCardNetwork", "txnAmount", "flowType", "buildPaymentOptionForSavedCardEmi", "getBankCode", "selectedSavedCardForEmi", "getIssuingCardNetwork", "getEmiEnabledCardListOfBank", "getEligibleMobileNumberForDcEmi", "getEMICashbackValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardEmiUtils {
    public static final int $stable = 0;
    public static final CardEmiUtils INSTANCE = new CardEmiUtils();

    private CardEmiUtils() {
    }

    @JvmStatic
    public static final int UPICount(MerchantPayOption payOption, boolean mpinSet) {
        int i10;
        UpiProfile upiProfile;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        int i11 = 0;
        if (UpiUtils.isPayOptionUPIBankAccountsNull(payOption) || payOption == null || (upiProfile = payOption.getUpiProfile()) == null || (respDetails = upiProfile.getRespDetails()) == null || (profileDetail = respDetails.getProfileDetail()) == null || (bankAccounts = profileDetail.getBankAccounts()) == null) {
            i10 = 0;
        } else {
            int i12 = 0;
            for (VpaBankAccountDetail vpaBankAccountDetail : bankAccounts) {
                if (UpiUtils.isUPIMpinSet(vpaBankAccountDetail) && !Intrinsics.areEqual(vpaBankAccountDetail.getPgBankCode(), "PAYTM")) {
                    i11++;
                } else if (!UpiUtils.isUPIMpinSet(vpaBankAccountDetail) && !Intrinsics.areEqual(vpaBankAccountDetail.getPgBankCode(), "PAYTM")) {
                    i12++;
                }
            }
            i10 = i11;
            i11 = i12;
        }
        return mpinSet ? i10 : i11;
    }

    @JvmStatic
    public static final boolean applyLuhnCheck(String ccNumber) {
        Intrinsics.checkNotNullParameter(ccNumber, "ccNumber");
        if (!Pattern.compile("^[0-9]\\d*$").matcher(ccNumber).matches()) {
            return false;
        }
        int i10 = 0;
        boolean z10 = false;
        for (int length = ccNumber.length() - 1; -1 < length; length--) {
            String strSubstring = ccNumber.substring(length, length + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i11 = Integer.parseInt(strSubstring);
            if (z10 && (i11 = i11 * 2) > 9) {
                i11 = (i11 % 10) + 1;
            }
            i10 += i11;
            z10 = !z10;
        }
        return i10 % 10 == 0;
    }

    @JvmStatic
    public static final ApplyPromoRequest.PaymentOption buildBasicPaymentOptionsForEmi(String payMethod, String bankCode, String issuingCardNetwork, String txnAmount, @FlowType int flowType) {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(txnAmount);
        paymentOption.setPayMethod(payMethod);
        paymentOption.setBankCode(bankCode);
        paymentOption.setIssuingBank(bankCode);
        paymentOption.setIssuingNetworkCode(issuingCardNetwork);
        paymentOption.setApplyBankOffer(flowType == 1 ? false : OfferPromoUtils.applyBankOffer());
        paymentOption.setApplySubvention(OfferPromoUtils.applySubvention());
        paymentOption.setSubventionAmount(OfferPromoUtils.getSubventionAmount());
        paymentOption.setBoEligibleAmount(OfferPromoUtils.getBoEligibleAmount());
        return paymentOption;
    }

    @JvmStatic
    public static final ApplyPromoRequest.PaymentOption buildPaymentOptionForSavedCardEmi(SavedInstruments selectedSavedCard, String txnAmount, @FlowType int flowType) {
        if (selectedSavedCard == null) {
            return new ApplyPromoRequest.PaymentOption();
        }
        ApplyPromoRequest.PaymentOption paymentOptionBuildBasicPaymentOptionsForEmi = buildBasicPaymentOptionsForEmi(getEmiType(selectedSavedCard), getBankCode(selectedSavedCard), getIssuingCardNetwork(selectedSavedCard), txnAmount, flowType);
        CardDetails cardDetails = selectedSavedCard.getCardDetails();
        paymentOptionBuildBasicPaymentOptionsForEmi.setSavedCardId(cardDetails != null ? cardDetails.getCardId() : null);
        return paymentOptionBuildBasicPaymentOptionsForEmi;
    }

    @JvmStatic
    public static final void calculateEMIPerMonth(List<? extends EmiChannelInfo> emiChannelInfoList, ApplyPromoResponse.PaymentOffer paymentOffer, Double convFee, double platformFee) {
        ArrayList<ApplyPromoResponse.OfferBreakup> offerBreakup;
        ApplyPromoResponse.OfferBreakup offerBreakup2;
        ArrayList<String> applicableTenures;
        Double effectivePromoDeduction;
        List<? extends EmiChannelInfo> list = emiChannelInfoList;
        if (list == null || list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        double dDoubleValue = (paymentOffer == null || (effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction()) == null) ? 0.0d : effectivePromoDeduction.doubleValue();
        if (OfferPromoUtils.isOfferValid(paymentOffer) && dDoubleValue > 0.0d && paymentOffer != null && (offerBreakup = paymentOffer.getOfferBreakup()) != null && (offerBreakup2 = (ApplyPromoResponse.OfferBreakup) CollectionsKt.first((List) offerBreakup)) != null && (applicableTenures = offerBreakup2.getApplicableTenures()) != null && ExtensionsKt.isNotNullNotEmpty(applicableTenures)) {
            hashSet.addAll(applicableTenures);
        }
        int i10 = 0;
        for (Object obj : emiChannelInfoList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (hashSet.size() > 0 && !hashSet.contains(emiChannelInfoList.get(i10).getOfMonths())) {
                dDoubleValue = 0.0d;
            }
            emiChannelInfoList.get(i10).calculateEmiPerMonth(String.valueOf(dDoubleValue), convFee != null ? convFee.toString() : null, platformFee);
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    @JvmStatic
    public static final int cardCount(MerchantPayOption payOption, String cardType) {
        int i10;
        ArrayList<SavedInstruments> savedInstruments;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        int i11 = 0;
        if (payOption == null || (savedInstruments = payOption.getSavedInstruments()) == null) {
            i10 = 0;
        } else {
            if (savedInstruments.isEmpty()) {
                savedInstruments = null;
            }
            if (savedInstruments != null) {
                int i12 = 0;
                for (SavedInstruments savedInstruments2 : savedInstruments) {
                    if (StringsKt.equals(savedInstruments2.getCardType(), "Credit Card", true)) {
                        i11++;
                    } else if (StringsKt.equals(savedInstruments2.getCardType(), "Debit Card", true)) {
                        i12++;
                    }
                }
                i10 = i11;
                i11 = i12;
            } else {
                i10 = 0;
            }
        }
        return StringsKt.equals(cardType, "Credit Card", true) ? i10 : i11;
    }

    @JvmStatic
    public static final String cardNumberStream(Editable characters, String cardSize, String lastFour) {
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(cardSize, "cardSize");
        Intrinsics.checkNotNullParameter(lastFour, "lastFour");
        String strReplace$default = StringsKt.replace$default(characters.toString(), SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null);
        int length = strReplace$default.length();
        String str = "";
        for (int i10 = 0; i10 < length && strReplace$default.charAt(i10) != 'X'; i10++) {
            str = str + strReplace$default.charAt(i10);
        }
        if (str.length() != Integer.parseInt(cardSize) - 4) {
            return str;
        }
        return str + lastFour;
    }

    @JvmStatic
    public static final boolean checkIfCorporateCard(String[] cardSubType) {
        List listFilterNotNull;
        if (cardSubType != null && (listFilterNotNull = ArraysKt.filterNotNull(cardSubType)) != null) {
            List list = listFilterNotNull;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((String) it2.next(), SDKConstants.CORPORATE_CARD)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final SDKConstants.EmiSubventionType checkSubventionType(PlanDetail planDetail) {
        Double interest;
        if (planDetail != null && Intrinsics.areEqual(planDetail.getEmiType(), SDKConstants.SUBVENTION) && (interest = planDetail.getInterest()) != null) {
            double dDoubleValue = interest.doubleValue();
            double totalGratification = INSTANCE.getTotalGratification(planDetail.getGratifications());
            if (totalGratification <= 0.0d) {
                return null;
            }
            if (dDoubleValue > totalGratification) {
                return SDKConstants.EmiSubventionType.LOW_COST;
            }
            if (totalGratification >= dDoubleValue) {
                return SDKConstants.EmiSubventionType.ZERO_COST;
            }
        }
        return null;
    }

    @JvmStatic
    public static final int countSavedCardInstruments(String payOption, String cardType) {
        Intrinsics.checkNotNullParameter(payOption, "payOption");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        try {
            return cardCount(DirectPaymentBL.getInstance().getMerchantPayMethod(), cardType);
        } catch (Exception unused) {
            return 0;
        }
    }

    @JvmStatic
    public static final int countSavedMandateBanks(String payOption) {
        MerchantPayOption merchantPayMethod;
        List<SavedMandateBanksItem> savedMandateBanks;
        List<SavedMandateBanksItem> list;
        List<SavedMandateBanksItem> savedMandateBanks2;
        Intrinsics.checkNotNullParameter(payOption, "payOption");
        try {
            if (StringsKt.equals(payOption, "ADD_MONEY", true)) {
                MerchantPayOption addMoneyPayMethod = DirectPaymentBL.getInstance().getAddMoneyPayMethod();
                if (addMoneyPayMethod != null && (savedMandateBanks2 = addMoneyPayMethod.getSavedMandateBanks()) != null) {
                    list = savedMandateBanks2.isEmpty() ? null : savedMandateBanks2;
                    if (list != null) {
                        return list.size();
                    }
                }
                return 0;
            }
            if (StringsKt.equals(payOption, "MERCHANT", true) && (merchantPayMethod = DirectPaymentBL.getInstance().getMerchantPayMethod()) != null && (savedMandateBanks = merchantPayMethod.getSavedMandateBanks()) != null) {
                list = savedMandateBanks.isEmpty() ? null : savedMandateBanks;
                if (list != null) {
                    return list.size();
                }
            }
            return 0;
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final int countSavedUpiWithMpinSet(String payOption, boolean mpinSet) {
        Intrinsics.checkNotNullParameter(payOption, "payOption");
        try {
            return UPICount(DirectPaymentBL.getInstance().getMerchantPayMethod(), mpinSet);
        } catch (Exception unused) {
            return 0;
        }
    }

    @JvmStatic
    public static final int countSavedUpiWithMpinSetForEvent() {
        return Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY") ? countSavedUpiWithMpinSet("ADD_MONEY", true) : countSavedUpiWithMpinSet("MERCHANT", true);
    }

    @JvmStatic
    public static final List<SectionWrapper> filterCard(List<? extends SectionWrapper> selectedList, AllNetBankingListAdapter.CardTypeForFiltration cardType, String textFilter) {
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        ArrayList arrayList = new ArrayList();
        for (SectionWrapper sectionWrapper : selectedList) {
            if (StringsKt.equals(cardType.name(), sectionWrapper.childSections.getEmiType(), true)) {
                if (ExtensionsKt.isNotNullNotBlank(textFilter)) {
                    String string = sectionWrapper.childSections.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = string.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Intrinsics.checkNotNull(textFilter);
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = textFilter.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        arrayList.add(sectionWrapper);
                    }
                } else {
                    arrayList.add(sectionWrapper);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final String generateCardInfo(SavedInstruments savedCard, String cvv) {
        Intrinsics.checkNotNullParameter(savedCard, "savedCard");
        Intrinsics.checkNotNullParameter(cvv, "cvv");
        return savedCard.getCardDetails().getCardId() + "||" + cvv + "|";
    }

    @JvmStatic
    public static final String getBankCode(SavedInstruments selectedSavedCardForEmi) {
        String issuingBank;
        return (selectedSavedCardForEmi == null || (issuingBank = selectedSavedCardForEmi.getIssuingBank()) == null) ? "" : issuingBank;
    }

    @JvmStatic
    public static final String getBankNameToShow(PayChannelOptions payChannelOption) {
        Intrinsics.checkNotNullParameter(payChannelOption, "payChannelOption");
        StringBuilder sb2 = new StringBuilder(payChannelOption.getChannelName());
        if (StringsKt.equals("CREDIT_CARD", payChannelOption.getEmiType(), true)) {
            sb2.append(" Credit Card");
            return sb2.toString();
        }
        if (!StringsKt.equals("DEBIT_CARD", payChannelOption.getEmiType(), true)) {
            return null;
        }
        sb2.append(" Debit Card");
        return sb2.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final int getCardImage(String cardType) {
        if (cardType == null || cardType.length() == 0) {
            return -1;
        }
        String upperCase = cardType.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -2027938206:
                if (upperCase.equals("MASTER")) {
                    return R.drawable.master_card;
                }
                return -1;
            case -1934718846:
                if (upperCase.equals(SDKConstants.VISA_NEW)) {
                    return R.drawable.native_visa_logo;
                }
                return -1;
            case 73257:
                if (upperCase.equals("JCB")) {
                    return R.drawable.jcb;
                }
                return -1;
            case 2012639:
                if (upperCase.equals("AMEX")) {
                    return R.drawable.amex_logo;
                }
                return -1;
            case 2634817:
                if (upperCase.equals("VISA")) {
                    return SdkThemeUtils.themedDrawableRes(R.drawable.visa_new, R.drawable.visa_new_dark);
                }
                return -1;
            case 78339941:
                if (upperCase.equals("RUPAY")) {
                    return SdkThemeUtils.themedDrawableRes(R.drawable.rupay_new, R.drawable.rupay_new_dark);
                }
                return -1;
            case 1055811561:
                if (upperCase.equals("DISCOVER")) {
                    return R.drawable.discover;
                }
                return -1;
            case 1545480463:
                if (upperCase.equals("MAESTRO")) {
                    return R.drawable.maestro;
                }
                return -1;
            case 2016591933:
                if (upperCase.equals("DINERS")) {
                    return R.drawable.native_diners;
                }
                return -1;
            default:
                return -1;
        }
    }

    @JvmStatic
    public static final String getCardType(String paymentMode) {
        if (!TextUtils.isEmpty(paymentMode)) {
            if (Intrinsics.areEqual("CREDIT_CARD", paymentMode)) {
                return "Credit Card";
            }
            if (Intrinsics.areEqual("DEBIT_CARD", paymentMode)) {
                return "Debit Card";
            }
            if (Intrinsics.areEqual(SDKConstants.NBFC, paymentMode)) {
                return SDKConstants.NBFC_CARD;
            }
        }
        return "";
    }

    @JvmStatic
    public static final String getCardTypeDisplayText(String initialCardType) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        Body body2;
        GroupedMerchantPayOption addMoneyPayOption;
        Intrinsics.checkNotNullParameter(initialCardType, "initialCardType");
        ArrayList<PaymentModes> paymentModes = null;
        if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "ADDANDPAY")) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse != null && (body2 = cjPayMethodResponse.getBody()) != null && (addMoneyPayOption = body2.getAddMoneyPayOption()) != null) {
                paymentModes = addMoneyPayOption.getPaymentModes();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2 != null && (body = cjPayMethodResponse2.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null) {
                paymentModes = merchantPayOption.getPaymentModes();
            }
        }
        if (paymentModes == null) {
            return initialCardType;
        }
        String str = initialCardType;
        for (PaymentModes paymentModes2 : paymentModes) {
            if (Intrinsics.areEqual(paymentModes2.getPaymentMode(), "CREDIT_CARD") && !Intrinsics.areEqual(initialCardType, "Credit Card")) {
                str = "Credit Card";
            } else if (Intrinsics.areEqual(paymentModes2.getPaymentMode(), "DEBIT_CARD") && !Intrinsics.areEqual(initialCardType, "Debit Card")) {
                str = "Debit Card";
            }
        }
        return str;
    }

    @JvmStatic
    public static final String getCashbackType(List<? extends Gratifications> gratifications, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb2 = new StringBuilder();
        if (gratifications != null) {
            int i10 = 0;
            for (Object obj : gratifications) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Gratifications gratifications2 = (Gratifications) obj;
                sb2.append(context.getString(R.string.pg_native_emi));
                sb2.append(" ");
                sb2.append(gratifications2 != null ? gratifications2.getLabel() : null);
                if (i10 != gratifications.size() - 1 && sb2.length() > 0) {
                    sb2.append(ku.XbU7b.ANY_NON_NULL_MARKER);
                }
                i10 = i11;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final double getEMICashbackValue(List<? extends Gratifications> gratifications) {
        double dDoubleValue = 0.0d;
        if (gratifications != null) {
            for (Gratifications gratifications2 : gratifications) {
                if (Intrinsics.areEqual(gratifications2.getType(), "CASHBACK")) {
                    Double value = gratifications2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    dDoubleValue += value.doubleValue();
                }
            }
        }
        return dDoubleValue;
    }

    @JvmStatic
    public static final String getEligibleMobileNumberForDcEmi(String bankCode, String cardType) {
        DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility;
        if (bankCode == null || bankCode.length() == 0 || !StringsKt.equals("DEBIT_CARD", cardType, true) || (dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility = ApiSession.getInstance().checkDcEmiCachedEligibility(bankCode)) == null || !ExtensionsKt.isNotNullNotBlank(dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility.getEligibleMobileNumber())) {
            return null;
        }
        return dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility.getEligibleMobileNumber();
    }

    @JvmStatic
    public static final List<SavedInstruments> getEmiEnabledCardListOfBank(String str) {
        return getEmiEnabledCardListOfBank$default(str, null, 2, null);
    }

    public static /* synthetic */ List getEmiEnabledCardListOfBank$default(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return getEmiEnabledCardListOfBank(str, str2);
    }

    @JvmStatic
    public static final String getEmiType(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (StringsKt.equals("Credit Card", cardType, true)) {
            return PayMethodType.CREDIT_CARD.toString();
        }
        return StringsKt.equals("Debit Card", cardType, true) ? PayMethodType.DEBIT_CARD.toString() : "";
    }

    @JvmStatic
    public static final String getEmiTypeBasedOnCardType(String cardType) {
        if (cardType == null) {
            return "";
        }
        if (Intrinsics.areEqual(SDKConstants.NBFC, cardType)) {
            return SDKConstants.EMI_CARDLESS;
        }
        return Intrinsics.areEqual("DEBIT_CARD", cardType) ? SDKConstants.EMI_DC : "EMI";
    }

    @JvmStatic
    public static final String getGratificationLabel(Context context, String gratifications) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gratifications, "gratifications");
        if (StringsKt.equals(gratifications, "DISCOUNT", true)) {
            String string = context.getString(R.string.pg_paytm_emi_discount_applicable);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.pg_paytm_emi_cashback_applicable);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @JvmStatic
    public static final String getIntervalValue(double interval) {
        String str = new DecimalFormat("##,##,##0", new DecimalFormatSymbols(Locale.US)).format(interval);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String getIssuingCardNetwork(SavedInstruments selectedSavedCardForEmi) {
        String channelCode;
        return (selectedSavedCardForEmi == null || (channelCode = selectedSavedCardForEmi.getChannelCode()) == null) ? "" : channelCode;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00cf, please report this as an issue */
    @JvmStatic
    public static final HashMap<String, String> getMaskedCardParameters(String lastFourDigits, String cnMax) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(lastFourDigits, "lastFourDigits");
        HashMap<String, String> map = new HashMap<>();
        if (cnMax != null) {
            switch (cnMax.hashCode()) {
                case 1571:
                    if (!cnMax.equals("14")) {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### #### ####";
                        str2 = "XXXXXXXXXXXX";
                    } else {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### ######";
                        str2 = "XXXXXXXXXX";
                    }
                    break;
                case 1572:
                    if (!cnMax.equals("15")) {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### #### ####";
                        str2 = "XXXXXXXXXXXX";
                    } else {
                        str = "#### ###### #";
                        str2 = "XXXXXXXXXXX";
                    }
                    break;
                case 1573:
                default:
                    lastFourDigits = " " + lastFourDigits;
                    str = "#### #### ####";
                    str2 = "XXXXXXXXXXXX";
                    break;
                case 1574:
                    if (!cnMax.equals("17")) {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### #### ####";
                        str2 = "XXXXXXXXXXXX";
                    } else {
                        String strSubstring = lastFourDigits.substring(0, 3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        lastFourDigits = strSubstring + " " + lastFourDigits.charAt(3);
                        str = "#### #### #### #";
                        str2 = "XXXXXXXXXXXXX";
                    }
                    break;
                case 1575:
                    if (!cnMax.equals("18")) {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### #### ####";
                        str2 = "XXXXXXXXXXXX";
                    } else {
                        String strSubstring2 = lastFourDigits.substring(0, 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        String strSubstring3 = lastFourDigits.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        lastFourDigits = strSubstring2 + " " + strSubstring3;
                        str = "#### #### #### ##";
                        str2 = "XXXXXXXXXXXXXX";
                    }
                    break;
                case 1576:
                    if (!cnMax.equals("19")) {
                        lastFourDigits = " " + lastFourDigits;
                        str = "#### #### ####";
                        str2 = "XXXXXXXXXXXX";
                    } else {
                        char cCharAt = lastFourDigits.charAt(0);
                        String strSubstring4 = lastFourDigits.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        lastFourDigits = cCharAt + " " + strSubstring4;
                        str = "#### #### #### ###";
                        str2 = "XXXXXXXXXXXXXXX";
                    }
                    break;
            }
        } else {
            lastFourDigits = " " + lastFourDigits;
            str = "#### #### ####";
            str2 = "XXXXXXXXXXXX";
        }
        map.put(SDKConstants.MASK, str);
        map.put(SDKConstants.HINT, str2);
        map.put(SDKConstants.LAST_FOUR, lastFourDigits);
        return map;
    }

    @JvmStatic
    public static final String getTotalCashBack(List<? extends Gratifications> gratifications) {
        Double value;
        if (gratifications == null) {
            return "";
        }
        double dDoubleValue = 0.0d;
        for (Gratifications gratifications2 : gratifications) {
            dDoubleValue += (gratifications2 == null || (value = gratifications2.getValue()) == null) ? 0.0d : value.doubleValue();
        }
        return String.valueOf(dDoubleValue);
    }

    private final double getTotalGratification(List<? extends Gratifications> gratifications) {
        if (gratifications == null) {
            return 0.0d;
        }
        double dDoubleValue = 0.0d;
        for (Gratifications gratifications2 : gratifications) {
            if (gratifications2 != null) {
                Double value = gratifications2.getValue();
                dDoubleValue += value != null ? value.doubleValue() : 0.0d;
            }
        }
        return dDoubleValue;
    }

    @JvmStatic
    public static final int getTotalSavedCardCountForEvent() {
        int iCountSavedCardInstruments;
        int iCountSavedCardInstruments2;
        if (Intrinsics.areEqual(PaymentCalcUtils.getFlowTypeWallet(), "ADDANDPAY")) {
            iCountSavedCardInstruments = countSavedCardInstruments("ADD_MONEY", "Credit Card");
            iCountSavedCardInstruments2 = countSavedCardInstruments("ADD_MONEY", "Debit Card");
        } else {
            iCountSavedCardInstruments = countSavedCardInstruments("MERCHANT", "Credit Card");
            iCountSavedCardInstruments2 = countSavedCardInstruments("MERCHANT", "Debit Card");
        }
        return iCountSavedCardInstruments + iCountSavedCardInstruments2;
    }

    @JvmStatic
    public static final boolean hasAValidBin(EmiListNewCardModel newCard) {
        BinResponse binResponse;
        Body body;
        return ((newCard == null || (binResponse = newCard.getBinResponse()) == null || (body = binResponse.getBody()) == null) ? null : body.getBinDetail()) != null;
    }

    @JvmStatic
    public static final boolean hasSubventionBanks() {
        CJPayMethodResponse cjPayMethodResponse;
        List<EmiSubventionBanks> emiBanks;
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (directPaymentBL == null || (cjPayMethodResponse = directPaymentBL.getCjPayMethodResponse()) == null || (emiBanks = ExtensionsKt.getEmiBanks(cjPayMethodResponse)) == null) {
            return false;
        }
        Iterator<T> it2 = emiBanks.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((EmiSubventionBanks) it2.next()).getType(), SDKConstants.SUBVENTION)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isCardNumberLengthValid(String rawCardNumber, int i10) {
        Intrinsics.checkNotNullParameter(rawCardNumber, "rawCardNumber");
        return isCardNumberLengthValid$default(rawCardNumber, i10, 0, 4, null);
    }

    public static /* synthetic */ boolean isCardNumberLengthValid$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return isCardNumberLengthValid(str, i10, i11);
    }

    @JvmStatic
    public static final boolean isEmiAvailable(FetchCardDetailsResponse cardDetails) {
        FetchCardDetailsResponse.Body body;
        FetchCardDetailsResponse.CardDetails cardDetails2;
        if (cardDetails == null || (body = cardDetails.getBody()) == null || (cardDetails2 = body.getCardDetails()) == null) {
            return false;
        }
        return cardDetails2.isEmiAvailable();
    }

    @JvmStatic
    public static final boolean isToShowPaytmEMIPayOption(PaymentModes paymentMode) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        IsDisabled isDisabled = paymentMode.getIsDisabled();
        if (isDisabled == null || !isDisabled.getStatus()) {
            return (paymentMode.getPayChannelOptions() != null && paymentMode.getPayChannelOptions().size() > 0 && paymentMode.getPayChannelOptions().get(0).isOnboarded()) || paymentMode.getPayChannelOptions() == null || paymentMode.getPayChannelOptions().size() <= 0 || !paymentMode.getPayChannelOptions().get(0).isWhitelisted();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r4.equals(net.one97.paytm.nativesdk.Constants.SDKConstants.KEY_NO_COST) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r4.equals("ZERO_COST") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        r3 = r3.getString(net.one97.paytm.nativesdk.R.string.pg_no_cost_emi);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        return r3;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String labelOnPlanAccordingToSubventionType(android.content.Context r3, java.lang.String r4) {
        /*
            if (r3 == 0) goto L4a
            if (r4 != 0) goto L5
            goto L4a
        L5:
            int r0 = r4.hashCode()
            r1 = -1649913084(0xffffffff9da85304, float:-4.4555066E-21)
            java.lang.String r2 = "getString(...)"
            if (r0 == r1) goto L37
            r1 = -1437644917(0xffffffffaa4f478b, float:-1.8410115E-13)
            if (r0 == r1) goto L2e
            r1 = -1011508744(0xffffffffc3b599f8, float:-363.20288)
            if (r0 == r1) goto L1b
            goto L3f
        L1b:
            java.lang.String r0 = "LOW_COST"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L24
            goto L3f
        L24:
            int r4 = net.one97.paytm.nativesdk.R.string.pg_low_cost_emi
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            return r3
        L2e:
            java.lang.String r0 = "NO_COST"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L40
            goto L3f
        L37:
            java.lang.String r0 = "ZERO_COST"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L40
        L3f:
            return r4
        L40:
            int r4 = net.one97.paytm.nativesdk.R.string.pg_no_cost_emi
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            return r3
        L4a:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.Utils.CardEmiUtils.labelOnPlanAccordingToSubventionType(android.content.Context, java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final String mapChannelName(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        if (StringsKt.contains((CharSequence) channelName, (CharSequence) UtilsConstants.VISA, true)) {
            return SDKConstants.PG_VALUE_VISA;
        }
        if (StringsKt.contains((CharSequence) channelName, (CharSequence) UtilsConstants.MASTER, true)) {
            return SDKConstants.PG_VALUE_MASTERCARD;
        }
        if (StringsKt.contains((CharSequence) channelName, (CharSequence) "rupay", true)) {
            return SDKConstants.PG_VALUE_RUPAY;
        }
        if (StringsKt.contains((CharSequence) channelName, (CharSequence) "American", true)) {
            return SDKConstants.PG_VALUE_AMERICAN_EXPRESS;
        }
        return StringsKt.contains((CharSequence) channelName, (CharSequence) "Diners", true) ? "Diners" : channelName;
    }

    @JvmStatic
    public static final BankData prepareBankData(String subventionType, String issuingBankCode, String issuingBank, String cardType) {
        Intrinsics.checkNotNullParameter(issuingBankCode, "issuingBankCode");
        Intrinsics.checkNotNullParameter(issuingBank, "issuingBank");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        BankData bankData = new BankData();
        if (subventionType == null) {
            subventionType = "";
        }
        bankData.setType(subventionType);
        bankData.setBankCode(issuingBankCode);
        bankData.setBankName(issuingBank);
        bankData.setCardType(cardType);
        return bankData;
    }

    @JvmStatic
    public static final void validateCardExpiryDate(Editable characters) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(characters, "characters");
        if (characters.length() > 0 && characters.length() == 3) {
            if (characters.charAt(characters.length() - 1) == '/') {
                characters.delete(characters.length() - 1, characters.length());
            }
            if (!StringsKt.contains$default((CharSequence) characters.toString(), (CharSequence) String.valueOf('/'), false, 2, (Object) null)) {
                characters.insert(characters.length() - 1, String.valueOf('/'));
            }
        }
        if (characters.length() > 0 && characters.length() >= 3 && StringsKt.contains$default((CharSequence) characters.toString(), (CharSequence) String.valueOf('/'), false, 2, (Object) null) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) characters.toString(), '/', 0, false, 6, (Object) null)) != 2) {
            characters.delete(iIndexOf$default, iIndexOf$default + 1);
        }
        if (characters.length() <= 0 || characters.length() != 4 || StringsKt.contains$default((CharSequence) characters.toString(), (CharSequence) String.valueOf('/'), false, 2, (Object) null)) {
            return;
        }
        characters.insert(2, String.valueOf('/'));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    @JvmStatic
    public static final List<SavedInstruments> getEmiEnabledCardListOfBank(String bankCode, String cardType) {
        ArrayList<SavedInstruments> savedInstruments;
        if (bankCode == null) {
            return CollectionsKt.emptyList();
        }
        if (StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse.getBody() == null || cjPayMethodResponse.getBody().getAddMoneyPayOption() == null || cjPayMethodResponse.getBody().getAddMoneyPayOption().getSavedInstruments() == null) {
                savedInstruments = null;
            } else {
                savedInstruments = cjPayMethodResponse.getBody().getAddMoneyPayOption().getSavedInstruments();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2.getBody() == null || cjPayMethodResponse2.getBody().getMerchantPayOption() == null || cjPayMethodResponse2.getBody().getMerchantPayOption().getSavedInstruments() == null) {
                savedInstruments = null;
            } else {
                savedInstruments = cjPayMethodResponse2.getBody().getMerchantPayOption().getSavedInstruments();
            }
        }
        if (savedInstruments == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : savedInstruments) {
            SavedInstruments savedInstruments2 = (SavedInstruments) obj;
            if (bankCode.length() == 0 || Intrinsics.areEqual(savedInstruments2.getIssuingBank(), bankCode)) {
                if (cardType == null || cardType.length() == 0 || Intrinsics.areEqual(savedInstruments2.getCardDetails().getCardType(), cardType)) {
                    if (savedInstruments2.isEmiAvailable()) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean isCardNumberLengthValid(String rawCardNumber, int cardSizeMax, int cardSizeMin) {
        Intrinsics.checkNotNullParameter(rawCardNumber, "rawCardNumber");
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(rawCardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null)).toString();
        int length = string.length();
        if (cardSizeMin <= 0) {
            cardSizeMin = cardSizeMax;
        }
        if ((cardSizeMax == 0 || (length >= cardSizeMin && length <= cardSizeMax)) && length >= 13) {
            return applyLuhnCheck(string);
        }
        return false;
    }

    @JvmStatic
    public static final boolean isEmiAvailable(BinResponse binResponse) {
        Body body;
        Boolean emiAvailable;
        if (binResponse == null || (body = binResponse.getBody()) == null || (emiAvailable = body.getEmiAvailable()) == null) {
            return false;
        }
        return emiAvailable.booleanValue();
    }

    @JvmStatic
    public static final String getEmiType(GetCardDetailsResponse cardDetailsResponse) {
        net.one97.paytm.nativesdk.orflow.promo.model.Body body;
        net.one97.paytm.nativesdk.orflow.promo.model.CardDetails cardDetails;
        BinDetails binDetail;
        String paymentMode;
        if (cardDetailsResponse != null && (body = cardDetailsResponse.getBody()) != null && (cardDetails = body.getCardDetails()) != null && (binDetail = cardDetails.getBinDetail()) != null && (paymentMode = binDetail.getPaymentMode()) != null) {
            if (StringsKt.equals("DEBIT_CARD", paymentMode, true)) {
                return SDKConstants.EMI_DC;
            }
            return StringsKt.equals("CREDIT_CARD", paymentMode, true) ? "EMI" : "";
        }
        return "";
    }

    @JvmStatic
    public static final String getEmiType(SavedInstruments selectedSavedCard) {
        if (selectedSavedCard != null && selectedSavedCard.getCardDetails() != null) {
            if (Intrinsics.areEqual(SDKConstants.NBFC, selectedSavedCard.getCardDetails().getCardType())) {
                return SDKConstants.EMI_CARDLESS;
            }
            if (Intrinsics.areEqual("DEBIT_CARD", selectedSavedCard.getCardDetails().getCardType())) {
                return SDKConstants.EMI_DC;
            }
            return "EMI";
        }
        return "";
    }
}
