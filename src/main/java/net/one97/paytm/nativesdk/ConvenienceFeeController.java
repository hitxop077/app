package net.one97.paytm.nativesdk;

import android.text.SpannableString;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0017\u0018\u0000 O2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0017\u001a\u00020\u0018J\u0087\u0001\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u0006\u0010\u001a\u001a\u00020\u00072\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00132\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0002Jy\u0010%\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00072\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00132\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0012H\u0002J\u0006\u0010)\u001a\u00020\u0018J<\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00132\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\b\b\u0002\u0010,\u001a\u00020\u0018JF\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00132\b\u0010.\u001a\u0004\u0018\u00010/2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\b\u00100\u001a\u0004\u0018\u00010\u0001J@\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u0006\u00101\u001a\u0002022\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\b\u00100\u001a\u0004\u0018\u00010\u0001J \u00104\u001a\u00020$2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013H\u0002J\b\u00105\u001a\u00020\u0005H\u0002J\b\u00106\u001a\u00020\u0005H\u0002J\b\u00107\u001a\u00020\u0005H\u0002J\u0012\u00108\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u0005H\u0002J\b\u0010:\u001a\u00020\u0005H\u0002J\u0006\u0010;\u001a\u00020\u0005J\b\u0010<\u001a\u00020\u0005H\u0002J\u0006\u0010=\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020\u0018J\u0006\u0010?\u001a\u00020\u0018J\u0006\u0010@\u001a\u00020\u0005J\u0006\u0010A\u001a\u00020\u0007J.\u0010B\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00052\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013J\u0006\u0010D\u001a\u00020\u0005J\b\u0010E\u001a\u0004\u0018\u00010\u0007J\u0006\u0010F\u001a\u00020$J$\u0010G\u001a\u0004\u0018\u00010\u00012\u001a\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013J\u0010\u0010G\u001a\u0004\u0018\u00010\u00012\u0006\u0010H\u001a\u00020\u0007J\u000e\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0005J\u0006\u0010K\u001a\u00020$J\b\u0010L\u001a\u0004\u0018\u00010\u0007J\u001a\u0010M\u001a\u00020$2\b\u0010N\u001a\u0004\u0018\u00010\u00072\b\u00100\u001a\u0004\u0018\u00010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000RR\u0010\u000f\u001aF\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00130\u0010j\"\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lnet/one97/paytm/nativesdk/ConvenienceFeeController;", "", "<init>", "()V", "currentConvFee", "", "currentLabel", "", "overFlowConvenienceAmount", "walletConvenienceFee", "overFlowPlatformFeeAmount", "walletPlatformFee", "df", "Ljava/text/DecimalFormat;", "baseTxnAmount", "convFeeCacheMap", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "verifyModelCache", "convenienceFeeText", "isConvenienceFeeEnabled", "", "buildPaymentIntent", "mode", "channel", "banks", "cardPaymentIntentData", "Lnet/one97/paytm/nativesdk/common/model/CardPaymentIntentData;", "emiType", "totalInstantDiscount", SDKConstants.PG_PAY_OPTION, "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/common/model/CardPaymentIntentData;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Ljava/util/ArrayList;", "calculatePlatformFee", "", "getPayModePaymentIntent", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/common/model/CardPaymentIntentData;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "getStoreCashPaymentIntent", "getWalletPaymentIntent", "isConvenienceFeeHybridCase", "getCachedConvenienceFeeIntent", "paymentIntents", "checkoutRequest", "setConvFeeResponse", "data", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "verifyResponseModel", "convFeeResponse", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ConvFeeResponse;", "oldPaymentIntents", "setConvFeeForBalance", "getConvFeeCheckedAmount", "getPlatformFeeCheckedAmount", HawkEyeUtils.WALLET_BALANCE, "calculateBaseTxnAmount", "getInstrumentPayableAmount", "getMerchantPayableAmount", "getPostConvFeePayableAmount", "getTotalPayableAmount", "getTotalAmount", "hasOverflowConvenienceFee", "hasOverflowPlatformFee", "getOverflowPlatformFee", "getPostConvenienceFeeDisplayAmount", "checkConvenienceFeeOverFlow", "instrumentBalance", "getTotalConvenienceFeePayable", "getConvenienceFeeLabel", "resetConvenienceFee", "getVerifyResponseModel", "cacheKey", "formatWithoutComma", "price", "resetCurrentConvFee", "getConvenienceFeeText", "cacheVerifyResponseModelForEmiPlansOnly", "convFeeCachingKey", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ConvenienceFeeController {
    private static ConvenienceFeeController INSTANCE;
    private double baseTxnAmount;
    private String convenienceFeeText;
    private double currentConvFee;
    private double overFlowConvenienceAmount;
    private double overFlowPlatformFeeAmount;
    private double walletConvenienceFee;
    private double walletPlatformFee;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String currentLabel = "";
    private DecimalFormat df = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US));
    private final HashMap<String, ArrayList<PaymentIntent>> convFeeCacheMap = new HashMap<>();
    private final HashMap<String, Object> verifyModelCache = new HashMap<>();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/ConvenienceFeeController$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/nativesdk/ConvenienceFeeController;", "getInstance", "destroyInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void destroyInstance() {
            ConvenienceFeeController.INSTANCE = null;
        }

        @JvmStatic
        public final ConvenienceFeeController getInstance() {
            if (ConvenienceFeeController.INSTANCE == null) {
                ConvenienceFeeController.INSTANCE = new ConvenienceFeeController();
            }
            ConvenienceFeeController convenienceFeeController = ConvenienceFeeController.INSTANCE;
            Intrinsics.checkNotNull(convenienceFeeController);
            return convenienceFeeController;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ ArrayList buildPaymentIntent$default(ConvenienceFeeController convenienceFeeController, String str, ArrayList arrayList, ArrayList arrayList2, CardPaymentIntentData cardPaymentIntentData, String str2, Double d10, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildPaymentIntent");
        }
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        if ((i10 & 64) != 0) {
            str3 = null;
        }
        return convenienceFeeController.buildPaymentIntent(str, arrayList, arrayList2, cardPaymentIntentData, str2, d10, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cacheVerifyResponseModelForEmiPlansOnly$lambda$19(PaytmSDKRequestClient.VerifyResponseData verifyResponseData, ConvenienceFeeController convenienceFeeController, String str, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (verifyResponseData != null) {
            convenienceFeeController.verifyModelCache.put(str, verifyResponseData);
        }
        return Unit.INSTANCE;
    }

    private final double calculateBaseTxnAmount(double totalInstantDiscount) {
        double merchantPayableAmount = getMerchantPayableAmount() - totalInstantDiscount;
        this.baseTxnAmount = merchantPayableAmount;
        return merchantPayableAmount;
    }

    public static /* synthetic */ double calculateBaseTxnAmount$default(ConvenienceFeeController convenienceFeeController, double d10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBaseTxnAmount");
        }
        if ((i10 & 1) != 0) {
            d10 = 0.0d;
        }
        return convenienceFeeController.calculateBaseTxnAmount(d10);
    }

    private final void calculatePlatformFee() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable()) {
            this.walletPlatformFee = 0.0d;
            this.overFlowPlatformFeeAmount = 0.0d;
            double platformFee = verticalFeeUtility.getPlatformFee();
            double walletBalance = getWalletBalance();
            if (!PaymentCalcUtils.isHybridCase()) {
                this.walletPlatformFee = platformFee;
                return;
            }
            double d10 = this.baseTxnAmount;
            if (d10 < walletBalance) {
                double d11 = walletBalance - d10;
                this.walletPlatformFee = d11;
                this.overFlowPlatformFeeAmount = platformFee - d11;
            }
        }
    }

    @JvmStatic
    public static final void destroyInstance() {
        INSTANCE.destroyInstance();
    }

    public static /* synthetic */ ArrayList getCachedConvenienceFeeIntent$default(ConvenienceFeeController convenienceFeeController, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCachedConvenienceFeeIntent");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return convenienceFeeController.getCachedConvenienceFeeIntent(arrayList, z10);
    }

    private final double getConvFeeCheckedAmount() {
        double d10 = this.overFlowConvenienceAmount;
        if (d10 > 0.0d) {
            return d10;
        }
        if (this.overFlowPlatformFeeAmount > 0.0d) {
            return 0.0d;
        }
        return this.currentConvFee;
    }

    @JvmStatic
    public static final ConvenienceFeeController getInstance() {
        return INSTANCE.getInstance();
    }

    private final double getInstrumentPayableAmount() {
        return isConvenienceFeeHybridCase() ? Double.parseDouble(formatWithoutComma(this.baseTxnAmount - getWalletBalance())) : this.baseTxnAmount;
    }

    private final double getMerchantPayableAmount() {
        String amount = MerchantBL.getMerchantInstance().getAmount();
        Intrinsics.checkNotNull(amount);
        return AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
    }

    private final PaymentIntent getPayModePaymentIntent(String mode, ArrayList<String> channel, ArrayList<String> banks, CardPaymentIntentData cardPaymentIntentData, String emiType, Double totalInstantDiscount, String payOption) {
        Boolean upiCreditLine;
        String accountType;
        String bin9;
        String savedInstrumentId;
        PaymentIntent paymentIntent = new PaymentIntent();
        paymentIntent.setMode(mode);
        paymentIntent.setCardHash(cardPaymentIntentData != null ? cardPaymentIntentData.getCardHash() : null);
        paymentIntent.setBin6(cardPaymentIntentData != null ? cardPaymentIntentData.getBin6() : null);
        paymentIntent.setBin8(cardPaymentIntentData != null ? cardPaymentIntentData.getBin8() : null);
        paymentIntent.setPrepaidCard(cardPaymentIntentData != null ? cardPaymentIntentData.isPrepaidCard() : false);
        paymentIntent.setCorporateCard(cardPaymentIntentData != null ? cardPaymentIntentData.isCorporateCard() : false);
        paymentIntent.setChannels(channel);
        paymentIntent.setBanks(banks);
        paymentIntent.setPayOption(payOption);
        if (cardPaymentIntentData != null && (savedInstrumentId = cardPaymentIntentData.getSavedInstrumentId()) != null && savedInstrumentId.length() > 0) {
            paymentIntent.setSavedInstrumentId(savedInstrumentId);
        }
        if (cardPaymentIntentData != null && (bin9 = cardPaymentIntentData.getBin9()) != null && bin9.length() > 0) {
            paymentIntent.setBin9(bin9);
        }
        if (!TextUtils.isEmpty(emiType)) {
            paymentIntent.setMode_type(emiType);
        }
        if (cardPaymentIntentData != null && (accountType = cardPaymentIntentData.getAccountType()) != null && accountType.length() > 0) {
            paymentIntent.setAccountType(accountType);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(UpiUtils.getSubModeForORUpi(accountType, cardPaymentIntentData.getUpiCreditLine()));
            paymentIntent.setSubMode(arrayList);
        }
        if (cardPaymentIntentData != null && (upiCreditLine = cardPaymentIntentData.getUpiCreditLine()) != null) {
            paymentIntent.setUpiCreditLine(upiCreditLine.booleanValue());
        }
        if (isConvenienceFeeEnabled()) {
            double instrumentPayableAmount = getInstrumentPayableAmount() + (totalInstantDiscount != null ? totalInstantDiscount.doubleValue() : 0.0d);
            if (instrumentPayableAmount > 0.0d) {
                paymentIntent.setTxnAmount(instrumentPayableAmount);
            } else {
                paymentIntent.setTxnAmount(0.0d);
            }
        } else {
            paymentIntent.setTxnAmount(PaymentCalcUtils.getDiffAmount());
        }
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable()) {
            if (this.overFlowPlatformFeeAmount > 0.0d) {
                paymentIntent.setTxnAmount(0.0d);
                paymentIntent.setPlatformFee(this.overFlowPlatformFeeAmount);
                return paymentIntent;
            }
            paymentIntent.setPlatformFee(verticalFeeUtility.getPlatformFee());
        }
        return paymentIntent;
    }

    public static /* synthetic */ PaymentIntent getPayModePaymentIntent$default(ConvenienceFeeController convenienceFeeController, String str, ArrayList arrayList, ArrayList arrayList2, CardPaymentIntentData cardPaymentIntentData, String str2, Double d10, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayModePaymentIntent");
        }
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        if ((i10 & 64) != 0) {
            str3 = null;
        }
        return convenienceFeeController.getPayModePaymentIntent(str, arrayList, arrayList2, cardPaymentIntentData, str2, d10, str3);
    }

    private final double getPlatformFeeCheckedAmount() {
        double d10 = this.overFlowPlatformFeeAmount;
        return d10 > 0.0d ? d10 : VerticalFeeUtility.INSTANCE.getPlatformFee();
    }

    private final PaymentIntent getStoreCashPaymentIntent() {
        PaymentIntent paymentIntent = new PaymentIntent();
        paymentIntent.setMode(BaseViewModel.PaymentType.STORE_CASH);
        paymentIntent.setTxnAmount(DirectPaymentBL.getInstance().getStoreCashRedeemPoints());
        return paymentIntent;
    }

    private final double getTotalPayableAmount() {
        if (!isConvenienceFeeHybridCase()) {
            return getMerchantPayableAmount() + getCurrentConvFee();
        }
        double d10 = this.overFlowConvenienceAmount;
        return d10 > 0.0d ? d10 : Double.parseDouble(formatWithoutComma(getMerchantPayableAmount() + getCurrentConvFee()));
    }

    private final double getWalletBalance() {
        return PaymentCalcUtils.getWalletBalance(true);
    }

    private final PaymentIntent getWalletPaymentIntent() {
        PaymentIntent paymentIntent = new PaymentIntent();
        double storeCashRedeemPoints = this.baseTxnAmount;
        if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
            storeCashRedeemPoints -= DirectPaymentBL.getInstance().getStoreCashRedeemPoints();
        }
        paymentIntent.setMode(PaymentModeUtils.getWalletPaymodeKey().name());
        if (PaymentCalcUtils.isHybridCase()) {
            double walletBalance = getWalletBalance();
            if (storeCashRedeemPoints > walletBalance) {
                storeCashRedeemPoints = walletBalance;
            }
        }
        paymentIntent.setTxnAmount(storeCashRedeemPoints);
        if (VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable()) {
            paymentIntent.setPlatformFee(this.walletPlatformFee);
        }
        return paymentIntent;
    }

    private final void setConvFeeForBalance(ArrayList<PaymentIntent> paymentIntents) {
        for (PaymentIntent paymentIntent : paymentIntents) {
            if (PaymentModeUtils.isWalletPaymode(paymentIntent.getMode())) {
                double txnAmount = paymentIntent.getTxnAmount();
                double walletBalance = getWalletBalance();
                double d10 = this.currentConvFee;
                if (txnAmount + d10 > walletBalance) {
                    double d11 = Double.parseDouble(formatWithoutComma(walletBalance - txnAmount));
                    this.walletConvenienceFee = d11;
                    if (this.baseTxnAmount <= walletBalance) {
                        this.overFlowConvenienceAmount = Double.parseDouble(formatWithoutComma(this.currentConvFee - d11));
                    }
                } else {
                    VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
                    if (d10 + txnAmount + verticalFeeUtility.getPlatformFee() > this.walletPlatformFee) {
                        double d12 = this.currentConvFee;
                        this.walletConvenienceFee = d12;
                        this.walletPlatformFee = Double.parseDouble(formatWithoutComma(walletBalance - (txnAmount + d12)));
                        if (this.baseTxnAmount <= walletBalance) {
                            this.overFlowPlatformFeeAmount = verticalFeeUtility.getPlatformFee() - this.walletPlatformFee;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConvFeeResponse$lambda$15$lambda$6(ConvenienceFeeController convenienceFeeController, PaymentIntent paymentIntent, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        convenienceFeeController.currentLabel = it2;
        paymentIntent.setNativeConvFeeText(it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConvFeeResponse$lambda$15$lambda$7(PaymentIntent paymentIntent, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        paymentIntent.setFeePercent(it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConvFeeResponse$lambda$15$lambda$8(PaymentIntent paymentIntent, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        paymentIntent.setOfferMsg(it2);
        return Unit.INSTANCE;
    }

    public final ArrayList<PaymentIntent> buildPaymentIntent(String mode, ArrayList<String> channel, ArrayList<String> banks, CardPaymentIntentData cardPaymentIntentData, String emiType, Double totalInstantDiscount, String payOption) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        ArrayList<PaymentIntent> arrayList = new ArrayList<>();
        if (isConvenienceFeeEnabled()) {
            this.baseTxnAmount = calculateBaseTxnAmount(totalInstantDiscount != null ? totalInstantDiscount.doubleValue() : 0.0d);
        } else {
            this.baseTxnAmount = calculateBaseTxnAmount(0.0d);
        }
        calculatePlatformFee();
        if (DirectPaymentBL.getInstance().isPGOverlayFlow() && DirectPaymentBL.getInstance().getStoreCashRedeemPoints() > 0.0d) {
            arrayList.add(getStoreCashPaymentIntent());
        }
        if (PaymentModeUtils.isWalletPaymode(mode)) {
            arrayList.add(getWalletPaymentIntent());
            return arrayList;
        }
        if (PaymentCalcUtils.isHybridCase()) {
            arrayList.add(getWalletPaymentIntent());
        }
        arrayList.add(getPayModePaymentIntent(mode, channel, banks, cardPaymentIntentData, emiType, totalInstantDiscount, payOption));
        return arrayList;
    }

    public final void cacheVerifyResponseModelForEmiPlansOnly(final String convFeeCachingKey, final PaytmSDKRequestClient.VerifyResponseData verifyResponseModel) {
        if (convFeeCachingKey != null) {
            ExtensionsKt.isNotNullNotBlank(convFeeCachingKey, new Function1() { // from class: net.one97.paytm.nativesdk.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConvenienceFeeController.cacheVerifyResponseModelForEmiPlansOnly$lambda$19(verifyResponseModel, this, convFeeCachingKey, (String) obj);
                }
            });
        }
    }

    public final boolean checkConvenienceFeeOverFlow(String mode, double instrumentBalance, ArrayList<PaymentIntent> paymentIntents) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(paymentIntents, "paymentIntents");
        if (!isConvenienceFeeHybridCase() || PaymentModeUtils.isWalletPaymode(mode)) {
            return (this.baseTxnAmount + getCurrentConvFee()) + VerticalFeeUtility.INSTANCE.getPlatformFee() > instrumentBalance;
        }
        for (PaymentIntent paymentIntent : paymentIntents) {
            if (Intrinsics.areEqual(paymentIntent.getMode(), mode)) {
                if (paymentIntent.getTxnAmount() + paymentIntent.getConvFee() + paymentIntent.getPlatformFee() > instrumentBalance) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String formatWithoutComma(double price) {
        String str = this.df.format(price);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.replace$default(str, ",", "", false, 4, (Object) null);
    }

    public final ArrayList<PaymentIntent> getCachedConvenienceFeeIntent(ArrayList<PaymentIntent> paymentIntents, boolean checkoutRequest) {
        String str;
        String str2;
        String convenienceFeeInfo;
        Intrinsics.checkNotNullParameter(paymentIntents, "paymentIntents");
        Gson gson = new Gson();
        ArrayList<PaymentIntent> arrayList = this.convFeeCacheMap.get(gson.toJson(paymentIntents));
        gson.toJson(arrayList);
        double d10 = 0.0d;
        if (arrayList != null) {
            double convFee = 0.0d;
            for (PaymentIntent paymentIntent : arrayList) {
                convFee += paymentIntent.getConvFee();
                this.convenienceFeeText = paymentIntent.getConvenienceFeeText();
                if (checkoutRequest && SDKUtility.isOnusAndPcfDisabledAndAddMoneyEnabled()) {
                    paymentIntent.setConvFee(0.0d);
                }
                Double dValueOf = Double.valueOf(paymentIntent.getPlatformFee());
                String platformFeeInfo = paymentIntent.platFormFeeText;
                if (platformFeeInfo != null) {
                    str = platformFeeInfo;
                } else {
                    VerticalFeeDisplayModel verticalFeeDisplayModel = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
                    if (verticalFeeDisplayModel != null) {
                        platformFeeInfo = verticalFeeDisplayModel.getPlatformFeeInfo();
                        str = platformFeeInfo;
                    } else {
                        str = null;
                    }
                }
                String convenienceFeeLabel = paymentIntent.getConvenienceFeeLabel();
                if (convenienceFeeLabel != null) {
                    str2 = convenienceFeeLabel;
                } else {
                    VerticalFeeDisplayModel verticalFeeDisplayModel2 = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
                    if (verticalFeeDisplayModel2 != null) {
                        convenienceFeeLabel = verticalFeeDisplayModel2.getConvenienceFeeLabel();
                        str2 = convenienceFeeLabel;
                    } else {
                        str2 = null;
                    }
                }
                String convenienceFeeText = paymentIntent.getConvenienceFeeText();
                if (convenienceFeeText == null) {
                    VerticalFeeDisplayModel verticalFeeDisplayModel3 = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
                    convenienceFeeInfo = verticalFeeDisplayModel3 != null ? verticalFeeDisplayModel3.getConvenienceFeeInfo() : null;
                } else {
                    convenienceFeeInfo = convenienceFeeText;
                }
                MerchantBL.getMerchantInstance().setVerticalFeeDisplayModel(new VerticalFeeDisplayModel(dValueOf, null, str, str2, convenienceFeeInfo, null, paymentIntent.upiSubPayModeConvFee));
            }
            d10 = convFee;
        }
        this.currentConvFee = d10;
        if (arrayList != null) {
            gson.toJson(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: getConvenienceFeeLabel, reason: from getter */
    public final String getCurrentLabel() {
        return this.currentLabel;
    }

    public final String getConvenienceFeeText() {
        return this.convenienceFeeText;
    }

    /* JADX INFO: renamed from: getOverflowPlatformFee, reason: from getter */
    public final double getOverFlowPlatformFeeAmount() {
        return this.overFlowPlatformFeeAmount;
    }

    public final double getPostConvFeePayableAmount() {
        if (!isConvenienceFeeHybridCase()) {
            return this.baseTxnAmount + getCurrentConvFee();
        }
        double d10 = this.overFlowConvenienceAmount;
        return d10 > 0.0d ? d10 : Double.parseDouble(formatWithoutComma(getInstrumentPayableAmount() + getCurrentConvFee()));
    }

    public final String getPostConvenienceFeeDisplayAmount() {
        return AmountFormatUtils.priceWithDecimal(getPostConvFeePayableAmount());
    }

    public final String getTotalAmount() {
        return AmountFormatUtils.priceWithDecimal(getTotalPayableAmount());
    }

    /* JADX INFO: renamed from: getTotalConvenienceFeePayable, reason: from getter */
    public final double getCurrentConvFee() {
        return this.currentConvFee;
    }

    public final Object getVerifyResponseModel(ArrayList<PaymentIntent> paymentIntents) {
        if (paymentIntents == null) {
            return null;
        }
        String json = new Gson().toJson(paymentIntents);
        Intrinsics.checkNotNull(json);
        return getVerifyResponseModel(json);
    }

    public final boolean hasOverflowConvenienceFee() {
        return isConvenienceFeeEnabled() && this.overFlowConvenienceAmount > 0.0d;
    }

    public final boolean hasOverflowPlatformFee() {
        return VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable() && this.overFlowPlatformFeeAmount > 0.0d;
    }

    public final boolean isConvenienceFeeEnabled() {
        PaytmSDKRequestClient requestClient = DirectPaymentBL.getInstance().getRequestClient();
        return (requestClient != null ? requestClient.isConvFeeEnabled() : false) || SDKUtility.isAddMoneyPcfFlow();
    }

    public final boolean isConvenienceFeeHybridCase() {
        if (isConvenienceFeeEnabled()) {
            return PaymentCalcUtils.isHybridCase();
        }
        return false;
    }

    public final void resetConvenienceFee() {
        this.walletConvenienceFee = 0.0d;
        this.overFlowConvenienceAmount = 0.0d;
        this.currentConvFee = 0.0d;
        this.convenienceFeeText = null;
    }

    public final void resetCurrentConvFee() {
        this.currentConvFee = 0.0d;
        this.convenienceFeeText = null;
    }

    public final ArrayList<PaymentIntent> setConvFeeResponse(PaytmSDKRequestClient.VerifyResponseData data, ArrayList<PaymentIntent> paymentIntents, Object verifyResponseModel) {
        Intrinsics.checkNotNullParameter(paymentIntents, "paymentIntents");
        if (data == null || data.getConvFeeResponse() == null) {
            return null;
        }
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = data.getConvFeeResponse();
        Intrinsics.checkNotNullExpressionValue(convFeeResponse, "getConvFeeResponse(...)");
        return setConvFeeResponse(convFeeResponse, paymentIntents, verifyResponseModel);
    }

    public final ArrayList<PaymentIntent> setConvFeeResponse(PaytmSDKRequestClient.ConvFeeResponse convFeeResponse, ArrayList<PaymentIntent> oldPaymentIntents, Object verifyResponseModel) {
        String convenienceFeeText;
        Intrinsics.checkNotNullParameter(convFeeResponse, "convFeeResponse");
        Intrinsics.checkNotNullParameter(oldPaymentIntents, "oldPaymentIntents");
        ArrayList<PaymentIntent> arrayList = new ArrayList<>();
        Iterator<T> it2 = oldPaymentIntents.iterator();
        while (it2.hasNext()) {
            arrayList.add(((PaymentIntent) it2.next()).clone());
        }
        Gson gson = new Gson();
        String json = gson.toJson(arrayList);
        this.currentConvFee = AmountFormatUtils.parseDouble(convFeeResponse.getAggregatePGConvFee());
        this.overFlowConvenienceAmount = 0.0d;
        this.overFlowPlatformFeeAmount = 0.0d;
        this.walletPlatformFee = 0.0d;
        this.walletConvenienceFee = 0.0d;
        if (isConvenienceFeeHybridCase()) {
            setConvFeeForBalance(arrayList);
        } else {
            this.walletConvenienceFee = this.currentConvFee;
            this.walletPlatformFee = VerticalFeeUtility.INSTANCE.getPlatformFee();
        }
        for (final PaymentIntent paymentIntent : arrayList) {
            if (PaymentModeUtils.isWalletPaymode(paymentIntent.getMode())) {
                paymentIntent.setConvFee(this.walletConvenienceFee);
                paymentIntent.setPlatformFee(this.walletPlatformFee);
            } else {
                paymentIntent.setConvFee(getConvFeeCheckedAmount());
                paymentIntent.setPlatformFee(getPlatformFeeCheckedAmount());
            }
            ExtensionsKt.isNotNullNotBlank(convFeeResponse.getConvFeeLabel(), new Function1() { // from class: net.one97.paytm.nativesdk.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConvenienceFeeController.setConvFeeResponse$lambda$15$lambda$6(this.njNibPNp, paymentIntent, (String) obj);
                }
            });
            SpannableString spannableConvFeeText = convFeeResponse.getSpannableConvFeeText();
            if (spannableConvFeeText != null && !StringsKt.isBlank(spannableConvFeeText)) {
                paymentIntent.setSpannableConvFeeText(convFeeResponse.getSpannableConvFeeText());
            }
            ExtensionsKt.isNotNullNotBlank(convFeeResponse.getFeePercent(), new Function1() { // from class: net.one97.paytm.nativesdk.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConvenienceFeeController.setConvFeeResponse$lambda$15$lambda$7(paymentIntent, (String) obj);
                }
            });
            ExtensionsKt.isNotNullNotBlank(convFeeResponse.getOfferMsg(), new Function1() { // from class: net.one97.paytm.nativesdk.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConvenienceFeeController.setConvFeeResponse$lambda$15$lambda$8(paymentIntent, (String) obj);
                }
            });
            VerticalFeeDisplayModel verticalFeeDisplayModel = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
            String platFormFeeText = null;
            if (verticalFeeDisplayModel != null) {
                String convenienceFeeLabel = verticalFeeDisplayModel.getConvenienceFeeLabel();
                if (convenienceFeeLabel != null && !StringsKt.isBlank(convenienceFeeLabel)) {
                    paymentIntent.setConvenienceFeeLabel(convenienceFeeLabel);
                }
                if (ExtensionsKt.isNotNullNotBlank(verticalFeeDisplayModel.getConvenienceFeeInfo())) {
                    convenienceFeeText = verticalFeeDisplayModel.getConvenienceFeeInfo();
                } else {
                    convenienceFeeText = ExtensionsKt.isNotNullNotBlank(convFeeResponse.getConvenienceFeeText()) ? convFeeResponse.getConvenienceFeeText() : null;
                }
                paymentIntent.setConvenienceFeeText(convenienceFeeText);
                String convenienceFeeText2 = paymentIntent.getConvenienceFeeText();
                if (convenienceFeeText2 != null) {
                    this.convenienceFeeText = convenienceFeeText2;
                }
                if (ExtensionsKt.isNotNullNotBlank(verticalFeeDisplayModel.getPlatformFeeInfo())) {
                    platFormFeeText = verticalFeeDisplayModel.getPlatformFeeInfo();
                } else if (ExtensionsKt.isNotNullNotBlank(convFeeResponse.getPlatFormFeeText())) {
                    platFormFeeText = convFeeResponse.getPlatFormFeeText();
                }
                paymentIntent.platFormFeeText = platFormFeeText;
            } else {
                String convenienceFeeText3 = convFeeResponse.getConvenienceFeeText();
                if (!ExtensionsKt.isNotNullNotBlank(convenienceFeeText3)) {
                    convenienceFeeText3 = null;
                }
                if (convenienceFeeText3 != null) {
                    this.convenienceFeeText = convenienceFeeText3;
                    paymentIntent.setConvenienceFeeText(convenienceFeeText3);
                }
                String platFormFeeText2 = convFeeResponse.getPlatFormFeeText();
                platFormFeeText = ExtensionsKt.isNotNullNotBlank(platFormFeeText2) ? platFormFeeText2 : null;
                if (platFormFeeText != null) {
                    paymentIntent.platFormFeeText = platFormFeeText;
                }
            }
            if (convFeeResponse.getUpiConvFeeSubMode() != null) {
                paymentIntent.upiSubPayModeConvFee = convFeeResponse.getUpiConvFeeSubMode();
            }
        }
        String json2 = gson.toJson(arrayList);
        this.convFeeCacheMap.put(json, arrayList);
        this.verifyModelCache.put(json2, verifyResponseModel);
        return arrayList;
    }

    public final Object getVerifyResponseModel(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        return this.verifyModelCache.get(cacheKey);
    }
}
