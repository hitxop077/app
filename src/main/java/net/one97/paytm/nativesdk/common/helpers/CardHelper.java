package net.one97.paytm.nativesdk.common.helpers;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\nJ*\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015JB\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\"\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\u0006\u0010\u001f\u001a\u00020\u0003J\u0006\u0010 \u001a\u00020\u0003J\u0006\u0010!\u001a\u00020\u0003J\u0006\u0010\"\u001a\u00020\u0003J\u0006\u0010#\u001a\u00020\u0003J\u000e\u0010$\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/CardHelper;", "", "cardType", "", "isNewCard", "", "cardId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "setPriTickCOFTConsent", "", "isPreTick", "isPreTickConsent", "isConsentLimitReached", "setConsentNotGivenCount", "showCoFTKnowMoreSheet", "context", "Landroid/content/Context;", "isSecureUnChecked", "channelName", "listener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;", "getPaymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", "channelCode", SDKConstants.KEY_BANK_CODE, "pgParam", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getAssistParams", "Lnet/one97/paytm/nativesdk/paymethods/model/PaytmAssistParams;", "getPaymentMode", "getGACardType", "getCardTypeName", "getCardMode", "getEmiType", "setCardType", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardHelper {
    private static final String TAG = "CardHelper";
    private String cardId;
    private String cardType;
    private boolean isNewCard;
    public static final int $stable = 8;

    public CardHelper(String cardType, boolean z10, String cardId) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.cardType = cardType;
        this.isNewCard = z10;
        this.cardId = cardId;
    }

    public static /* synthetic */ void showCoFTKnowMoreSheet$default(CardHelper cardHelper, Context context, boolean z10, String str, CoFTConsentBottomSheet.ICoFTConsent iCoFTConsent, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            iCoFTConsent = null;
        }
        cardHelper.showCoFTKnowMoreSheet(context, z10, str, iCoFTConsent);
    }

    public final PaytmAssistParams getAssistParams(String channelCode, String bankCode) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        paytmAssistParams.setBankCode(bankCode);
        paytmAssistParams.setPayType(getCardMode());
        if (!TextUtils.isEmpty(channelCode)) {
            paytmAssistParams.setCardType(channelCode);
        }
        return paytmAssistParams;
    }

    public final String getCardMode() {
        if (StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) {
            return "CC";
        }
        return StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) SDKConstants.NBFC, false, 2, (Object) null) ? SDKConstants.NBFC : "DC";
    }

    public final String getCardTypeName() {
        if (StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) {
            return "Credit Card";
        }
        return StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) SDKConstants.NBFC, false, 2, (Object) null) ? SDKConstants.NBFC_CARD : "Debit Card";
    }

    public final String getEmiType() {
        if (StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) {
            return "EMI";
        }
        return StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) SDKConstants.NBFC, false, 2, (Object) null) ? SDKConstants.EMI_CARDLESS : SDKConstants.EMI_DC;
    }

    public final String getGACardType() {
        if (this.isNewCard) {
            if (StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) {
                return SDKConstants.GA_NEW_CC;
            }
            return StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) SDKConstants.NBFC, false, 2, (Object) null) ? SDKConstants.GA_NEW_NBFC : SDKConstants.GA_NEW_DC;
        }
        if (StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) {
            return SDKConstants.GA_SAVED_CC;
        }
        return StringsKt.contains$default((CharSequence) this.cardType, (CharSequence) SDKConstants.NBFC, false, 2, (Object) null) ? SDKConstants.GA_NBFC_CC : SDKConstants.GA_SAVED_DC;
    }

    public final PaymentInstrument getPaymentInstrument(Context context, String channelCode, String bankCode, HashMap<String, String> pgParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(pgParam, "pgParam");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), pgParam);
        paymentInstrument.setBankCode(bankCode);
        paymentInstrument.setPayType(getCardMode());
        if (!TextUtils.isEmpty(channelCode)) {
            paymentInstrument.setCardType(channelCode);
        }
        paymentInstrument.setGaPaymentMethod(getCardTypeName());
        if (this.isNewCard) {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
            return paymentInstrument;
        }
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
            return paymentInstrument;
        }
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        return paymentInstrument;
    }

    /* JADX INFO: renamed from: getPaymentMode, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    public final boolean isConsentLimitReached() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(SharedPreferenceWrapper.getInstance(), SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false, 4, null);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_CONSENT_COFT_LIMITED_VALUE);
        if (num == null) {
            num = 2;
        }
        if (strSMxPLer == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strSMxPLer);
            return jSONObject.has(this.cardId) && jSONObject.getInt(this.cardId) == num.intValue();
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return false;
        }
    }

    public final boolean isPreTickConsent() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(SharedPreferenceWrapper.getInstance(), SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false, 4, null);
        boolean z10 = GTMLoader.getBoolean(SDKConstants.KEY_GTM_COFT_PRE_TICK_CONSENT, true);
        if (strSMxPLer != null) {
            try {
                JSONObject jSONObject = new JSONObject(strSMxPLer);
                String str = this.cardId + "_preTick";
                if (jSONObject.has(str)) {
                    return jSONObject.getBoolean(str) && z10;
                }
            } catch (JSONException e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
        return z10;
    }

    public final void setCardType(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.cardType = cardType;
    }

    public final void setConsentNotGivenCount() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(SharedPreferenceWrapper.getInstance(), SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false, 4, null);
        try {
            JSONObject jSONObject = strSMxPLer != null ? new JSONObject(strSMxPLer) : new JSONObject();
            if (jSONObject.has(this.cardId)) {
                int i10 = jSONObject.getInt(this.cardId);
                if (i10 == 1) {
                    i10 = 2;
                }
                jSONObject.put(this.cardId, i10);
            } else {
                jSONObject.put(this.cardId, 1);
            }
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, jSONObject.toString(), false);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final void setPriTickCOFTConsent(boolean isPreTick) {
        String strSMxPLer = C6.AAnYcst.sMxPLer(SharedPreferenceWrapper.getInstance(), SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, null, false, 4, null);
        try {
            JSONObject jSONObject = strSMxPLer != null ? new JSONObject(strSMxPLer) : new JSONObject();
            jSONObject.put(this.cardId + "_preTick", isPreTick);
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.COFT_CONSENT_SHOWED_CARD_DATA, jSONObject.toString(), false);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final void showCoFTKnowMoreSheet(Context context, boolean isSecureUnChecked, String channelName, CoFTConsentBottomSheet.ICoFTConsent listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        CoFTConsentBottomSheet companion = CoFTConsentBottomSheet.INSTANCE.getInstance(Boolean.valueOf(isSecureUnChecked), channelName, listener);
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.show(supportFragmentManager, CoFTConsentBottomSheet.class.getSimpleName());
    }

    public /* synthetic */ CardHelper(String str, boolean z10, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, (i10 & 4) != 0 ? "" : str2);
    }
}
