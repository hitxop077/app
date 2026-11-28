package com.paytmbank.walletnew.utils;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.CpUzy;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.wallet.FeeDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import org.json.JSONArray;
import org.json.JSONException;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u00020\r2\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00192\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b+\u0010,JE\u00103\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010-2\u000e\u0010/\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u0001002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b3\u00104J%\u00105\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d2\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d¢\u0006\u0004\b5\u00106J%\u00109\u001a\u0002082\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u00107\u001a\u00020\u0012¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001e\u0010/\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010I¨\u0006J"}, d2 = {"Lcom/paytmbank/walletnew/utils/PgUtils;", "", "Landroid/app/Activity;", "mActivity", "Lcom/paytmbank/walletnew/CpUzy;", "pgListener", "<init>", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/CpUzy;)V", "Lnet/one97/paytm/common/entity/wallet/FeeDetails;", "Lcom/paytmbank/walletnew/walletlibalias/WalletFeeDetails;", SFMiYa.KEY_DETAILS, "", "mAddMoneyAmount", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "createVerifyResponseData", "(Lnet/one97/paytm/common/entity/wallet/FeeDetails;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", EMIConstants.PAYMENT_INTENT, "", "isConvfeeApplicableForSelectedModel", "(Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;)Z", "", "value", "getFormattedDoubleString", "(D)Ljava/lang/String;", "", "sendUpiOnboardingBroadcast", "()V", "Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargeCart;", "cart", "setCartValue", "(Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;)V", "promoStatus", "callPgSuccessCallback", "(Z)V", "s", "onVerifyPromoError", "(Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "custverifyPromoResultListener", "setVerifyPromoResultListener", "(Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;)V", "getmAddMoneyAmount", "(Ljava/lang/String;)Ljava/lang/String;", "Lorg/json/JSONArray;", "mPaymentIntents", "mCart", "Lcom/google/gson/JsonObject;", "savedPaymentInfo", "savedPaymentInstrument", "applyConvienceFee", "(Lorg/json/JSONArray;Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "getVerifyCardResponse", "(Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;)Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "isToShowUpiOnboardingFlow", "Landroid/text/SpannableString;", "getConvFeeMessage", "(Lnet/one97/paytm/common/entity/wallet/FeeDetails;Z)Landroid/text/SpannableString;", "getBankOfferKey", "()Ljava/lang/String;", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "setMActivity", "(Landroid/app/Activity;)V", "Lcom/paytmbank/walletnew/CpUzy;", "getPgListener", "()Lcom/paytmbank/walletnew/CpUzy;", "setPgListener", "(Lcom/paytmbank/walletnew/CpUzy;)V", "verifyPromoResultListener", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "Lcom/paytmbank/walletnew/coreModel/PBRechargeCart;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PgUtils {
    private Activity mActivity;
    private PBRechargeCart mCart;
    private CpUzy pgListener;
    private VerifyPromoResultListener verifyPromoResultListener;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public MY3jR() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            PgUtils.this.sendUpiOnboardingBroadcast();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Resources resources;
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            Activity mActivity = PgUtils.this.getMActivity();
            if (mActivity == null || (resources = mActivity.getResources()) == null) {
                return;
            }
            ds2.setColor(resources.getColor(GOEop.paytm_blue));
        }
    }

    public PgUtils(Activity activity, CpUzy cpUzy) {
        this.mActivity = activity;
        this.pgListener = cpUzy;
    }

    private final PaytmSDKRequestClient.VerifyResponseData createVerifyResponseData(FeeDetails details, String mAddMoneyAmount) {
        CpUzy cpUzy;
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
        if (details != null) {
            convFeeResponse.setConvFeeLabel(details.getMsg());
            convFeeResponse.setTotalAmtIncConvFee(details.getPayableAmount());
            convFeeResponse.setFeePercent(details.getFeePercent());
            convFeeResponse.setAggregatePGConvFee(details.getFeeAmount());
            convFeeResponse.setTotalAmtExConvFee(details.getOrderAmount());
            convFeeResponse.setOfferMsg(details.getOfferMsg());
            convFeeResponse.setSpannableConvFeeText(getConvFeeMessage(details, SDKUtils.isToShowUpiOnboardingView()));
            if (!TextUtils.isEmpty(details.getDisplayMsg())) {
                convFeeResponse.setPayText(new SpannableString(details.getDisplayMsg()));
            }
            try {
                if (!TextUtils.isEmpty(details.getFeeAmount()) && (cpUzy = this.pgListener) != null) {
                    String feeAmount = details.getFeeAmount();
                    Intrinsics.checkNotNullExpressionValue(feeAmount, "getFeeAmount(...)");
                    cpUzy.savedConvienenceFee(Double.valueOf(Double.parseDouble(feeAmount)));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            convFeeResponse.setTotalAmtIncConvFee(getmAddMoneyAmount(mAddMoneyAmount));
            convFeeResponse.setAggregatePGConvFee("0");
            convFeeResponse.setTotalAmtExConvFee(getmAddMoneyAmount(mAddMoneyAmount));
        }
        verifyResponseData.setConvFeeResponse(convFeeResponse);
        return verifyResponseData;
    }

    private final String getFormattedDoubleString(double value) {
        int i10 = (int) value;
        if (value > i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(value);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i10);
        return sb3.toString();
    }

    private final boolean isConvfeeApplicableForSelectedModel(PaymentIntent paymentIntent) {
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("addMoneyConvFeeSupportedMode", "CREDIT_CARD,NET_BANKING");
        String mode = paymentIntent.getMode();
        Intrinsics.checkNotNullExpressionValue(mode, "getMode(...)");
        return StringsKt.contains$default((CharSequence) stringfromGTM, (CharSequence) mode, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendUpiOnboardingBroadcast() {
        Activity activity = this.mActivity;
        if (activity != null) {
            aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(new Intent("ONBOARDING_BROADCAST"));
        }
    }

    public final void applyConvienceFee(JSONArray mPaymentIntents, PBRechargeCart mCart, JsonObject savedPaymentInfo, JsonObject savedPaymentInstrument, String mAddMoneyAmount) {
        CJRCart cart;
        String paytmDiscount;
        String paytmCashBack;
        try {
            if (this.mActivity == null || mPaymentIntents == null || mPaymentIntents.length() <= 0) {
                return;
            }
            Object objFromJson = new Gson().fromJson(mPaymentIntents.getJSONObject(0).toString(), (Class<Object>) PaymentIntent.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            if (isConvfeeApplicableForSelectedModel((PaymentIntent) objFromJson)) {
                PBRechargeCart verifyCardResponse = getVerifyCardResponse(mCart);
                JsonObject paymentInstruments = null;
                CJRCart cart2 = verifyCardResponse != null ? verifyCardResponse.getCart() : null;
                if ((verifyCardResponse != null ? verifyCardResponse.getCart() : null) == null || verifyCardResponse.getCart().getFee_details() == null || verifyCardResponse.getCart().getFee_details().get(0) == null) {
                    return;
                }
                PaytmSDKRequestClient.VerifyResponseData verifyResponseDataCreateVerifyResponseData = createVerifyResponseData(verifyCardResponse.getCart().getFee_details().get(0), mAddMoneyAmount);
                verifyResponseDataCreateVerifyResponseData.setVerifyModel(mCart);
                verifyResponseDataCreateVerifyResponseData.setOfferText(cart2 != null ? cart2.getPromoText() : null);
                verifyResponseDataCreateVerifyResponseData.setPromoCode(cart2 != null ? cart2.getPromoCode() : null);
                JsonObject paymentInfo = cart2 != null ? cart2.getPaymentInfo() : null;
                if (paymentInfo != null) {
                    savedPaymentInfo = paymentInfo;
                }
                if ((savedPaymentInfo != null ? savedPaymentInfo.get("mid") : null) != null && !IJQvNt.aXYSYCVY(savedPaymentInfo.get("mid").getAsString())) {
                    verifyResponseDataCreateVerifyResponseData.setMid(savedPaymentInfo.get("mid").getAsString());
                }
                if ((cart2 != null ? cart2.getPromoMetaData() : null) != null && cart2.getPromoMetaData().get("is8Digitbin") != null && !IJQvNt.aXYSYCVY(cart2.getPromoMetaData().get("is8Digitbin").toString())) {
                    verifyResponseDataCreateVerifyResponseData.setIs8DigitBin(Boolean.valueOf(cart2.getPromoMetaData().get("is8Digitbin").getAsBoolean()));
                }
                String str = "0";
                if (!IJQvNt.aXYSYCVY(cart2 != null ? cart2.getPaytmCashBack() : null)) {
                    if (cart2 == null || (paytmCashBack = cart2.getPaytmCashBack()) == null) {
                        paytmCashBack = "0";
                    }
                    verifyResponseDataCreateVerifyResponseData.setPaytmCashBack(Double.parseDouble(paytmCashBack));
                }
                if (!IJQvNt.aXYSYCVY(cart2 != null ? cart2.getPaytmDiscount() : null)) {
                    if (cart2 != null && (paytmDiscount = cart2.getPaytmDiscount()) != null) {
                        str = paytmDiscount;
                    }
                    verifyResponseDataCreateVerifyResponseData.setPaytmDiscount(Double.parseDouble(str));
                }
                if (mCart != null && (cart = mCart.getCart()) != null) {
                    paymentInstruments = cart.getPaymentInstruments();
                }
                if (paymentInstruments != null) {
                    savedPaymentInstrument = paymentInstruments;
                }
                VerifyPromoResultListener verifyPromoResultListener = this.verifyPromoResultListener;
                if (verifyPromoResultListener != null) {
                    verifyPromoResultListener.onVerifyPromoSuccess((CJPayMethodResponse) new Gson().fromJson((JsonElement) savedPaymentInstrument, CJPayMethodResponse.class), true, verifyResponseDataCreateVerifyResponseData);
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public final void callPgSuccessCallback(boolean promoStatus) {
        PBRechargeCart pBRechargeCart = this.mCart;
        CJRCart cart = pBRechargeCart != null ? pBRechargeCart.getCart() : null;
        if (cart != null) {
            PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
            if (!TextUtils.isEmpty(cart.getAggregatePGConvFee())) {
                convFeeResponse.setAggregatePGConvFee(cart.getAggregatePGConvFee());
            }
            if (!TextUtils.isEmpty(cart.getFinalPrice())) {
                convFeeResponse.setTotalAmtIncConvFee(cart.getFinalPrice());
            }
            if (!IJQvNt.aXYSYCVY(cart.getPgConvFeeLabel())) {
                convFeeResponse.setConvFeeLabel(cart.getPgConvFeeLabel());
            }
            PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
            verifyResponseData.setConvFeeResponse(convFeeResponse);
            verifyResponseData.setVerifyModel(this.mCart);
            verifyResponseData.setOfferText(cart.getPromoText());
            verifyResponseData.setPromoCode(cart.getPromoCode());
            if (cart.getPaymentInfo() != null && cart.getPaymentInfo().get("mid") != null && !IJQvNt.aXYSYCVY(cart.getPaymentInfo().get("mid").getAsString())) {
                verifyResponseData.setMid(cart.getPaymentInfo().get("mid").getAsString());
            }
            if (cart.getPromoMetaData() != null && cart.getPromoMetaData().get("is8Digitbin") != null && !IJQvNt.aXYSYCVY(cart.getPromoMetaData().get("is8Digitbin").toString())) {
                verifyResponseData.setIs8DigitBin(Boolean.valueOf(cart.getPromoMetaData().get("is8Digitbin").getAsBoolean()));
            }
            if (!IJQvNt.aXYSYCVY(cart.getPaytmCashBack())) {
                String paytmCashBack = cart.getPaytmCashBack();
                Intrinsics.checkNotNullExpressionValue(paytmCashBack, "getPaytmCashBack(...)");
                verifyResponseData.setPaytmCashBack(Double.parseDouble(paytmCashBack));
            }
            if (!IJQvNt.aXYSYCVY(cart.getPaytmDiscount())) {
                String paytmDiscount = cart.getPaytmDiscount();
                Intrinsics.checkNotNullExpressionValue(paytmDiscount, "getPaytmDiscount(...)");
                verifyResponseData.setPaytmDiscount(Double.parseDouble(paytmDiscount));
            }
            VerifyPromoResultListener verifyPromoResultListener = this.verifyPromoResultListener;
            if (verifyPromoResultListener != null) {
                verifyPromoResultListener.onVerifyPromoSuccess((CJPayMethodResponse) new Gson().fromJson((JsonElement) cart.getPaymentInstruments(), CJPayMethodResponse.class), promoStatus, verifyResponseData);
            }
        }
    }

    public final String getBankOfferKey() {
        return SDKConstants.IS_BANK_OFFER;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e A[PHI: r2
  0x002e: PHI (r2v57 java.lang.String) = (r2v50 java.lang.String), (r2v50 java.lang.String), (r2v60 java.lang.String), (r2v60 java.lang.String) binds: [B:54:0x0217, B:56:0x021f, B:10:0x0024, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0234  */
    public final SpannableString getConvFeeMessage(FeeDetails details, boolean isToShowUpiOnboardingFlow) {
        String str;
        String string;
        String str2;
        Activity activity;
        Resources resources;
        String msg;
        String string2;
        String string3;
        String string4;
        String string5;
        Resources resources2;
        String string6;
        String str3;
        String string7;
        String string8;
        boolean booleanfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBooleanfromGTM(AddMoneyGTMConstants.AM_IS_PG_TEXT_FROM_BE, true);
        String str4 = "";
        if ((details != null ? details.getFeeDetailsBreakupList() : null) != null) {
            if (booleanfromGTM) {
                msg = details.getMsg();
                Activity activity2 = this.mActivity;
                if (activity2 == null || (string = activity2.getString(KOcix7AQ.am_common_fee_text)) == null) {
                    string = "";
                }
            } else {
                if (details.getFeeDetailsBreakupList().size() == 1) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    Activity activity3 = this.mActivity;
                    if (activity3 == null || (string5 = activity3.getString(KOcix7AQ.am_no_slab_fee_text)) == null) {
                        string5 = "";
                    }
                    Double slabFeePercentage = details.getFeeDetailsBreakupList().get(0).getSlabFeePercentage();
                    Intrinsics.checkNotNullExpressionValue(slabFeePercentage, "getSlabFeePercentage(...)");
                    msg = String.format(string5, Arrays.copyOf(new Object[]{getFormattedDoubleString(slabFeePercentage.doubleValue())}, 1));
                    Intrinsics.checkNotNullExpressionValue(msg, "format(...)");
                } else if (details.getFeeDetailsBreakupList().size() != 2) {
                    msg = "";
                } else if (Double.compare(details.getFeeDetailsBreakupList().get(0).getSlabFeePercentage().doubleValue(), 0.0d) != 0 && Double.compare(details.getFeeDetailsBreakupList().get(1).getSlabFeePercentage().doubleValue(), 0.0d) != 0) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    Activity activity4 = this.mActivity;
                    if (activity4 == null || (string4 = activity4.getString(KOcix7AQ.am_two_slab_fee_text)) == null) {
                        string4 = "";
                    }
                    Double slabFeePercentage2 = details.getFeeDetailsBreakupList().get(0).getSlabFeePercentage();
                    Intrinsics.checkNotNullExpressionValue(slabFeePercentage2, "getSlabFeePercentage(...)");
                    String formattedDoubleString = getFormattedDoubleString(slabFeePercentage2.doubleValue());
                    Double slabTxnAmount = details.getFeeDetailsBreakupList().get(0).getSlabTxnAmount();
                    Intrinsics.checkNotNullExpressionValue(slabTxnAmount, "getSlabTxnAmount(...)");
                    String formattedDoubleString2 = getFormattedDoubleString(slabTxnAmount.doubleValue());
                    Double slabFeePercentage3 = details.getFeeDetailsBreakupList().get(1).getSlabFeePercentage();
                    Intrinsics.checkNotNullExpressionValue(slabFeePercentage3, "getSlabFeePercentage(...)");
                    String formattedDoubleString3 = getFormattedDoubleString(slabFeePercentage3.doubleValue());
                    Double slabTxnAmount2 = details.getFeeDetailsBreakupList().get(1).getSlabTxnAmount();
                    Intrinsics.checkNotNullExpressionValue(slabTxnAmount2, "getSlabTxnAmount(...)");
                    msg = String.format(string4, Arrays.copyOf(new Object[]{formattedDoubleString, formattedDoubleString2, formattedDoubleString3, getFormattedDoubleString(slabTxnAmount2.doubleValue())}, 4));
                    Intrinsics.checkNotNullExpressionValue(msg, "format(...)");
                } else if (Double.compare(details.getFeeDetailsBreakupList().get(0).getSlabFeePercentage().doubleValue(), 0.0d) != 0) {
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    Activity activity5 = this.mActivity;
                    if (activity5 == null || (string3 = activity5.getString(KOcix7AQ.am_one_slab_fee_text)) == null) {
                        string3 = "";
                    }
                    Double slabFeePercentage4 = details.getFeeDetailsBreakupList().get(0).getSlabFeePercentage();
                    Intrinsics.checkNotNullExpressionValue(slabFeePercentage4, "getSlabFeePercentage(...)");
                    String formattedDoubleString4 = getFormattedDoubleString(slabFeePercentage4.doubleValue());
                    Double slabTxnAmount3 = details.getFeeDetailsBreakupList().get(0).getSlabTxnAmount();
                    Intrinsics.checkNotNullExpressionValue(slabTxnAmount3, "getSlabTxnAmount(...)");
                    msg = String.format(string3, Arrays.copyOf(new Object[]{formattedDoubleString4, getFormattedDoubleString(slabTxnAmount3.doubleValue())}, 2));
                    Intrinsics.checkNotNullExpressionValue(msg, "format(...)");
                } else {
                    if (Double.compare(details.getFeeDetailsBreakupList().get(1).getSlabFeePercentage().doubleValue(), 0.0d) == 0) {
                        return new SpannableString("");
                    }
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    Activity activity6 = this.mActivity;
                    if (activity6 == null || (string2 = activity6.getString(KOcix7AQ.am_one_slab_fee_text)) == null) {
                        string2 = "";
                    }
                    Double slabFeePercentage5 = details.getFeeDetailsBreakupList().get(1).getSlabFeePercentage();
                    Intrinsics.checkNotNullExpressionValue(slabFeePercentage5, "getSlabFeePercentage(...)");
                    String formattedDoubleString5 = getFormattedDoubleString(slabFeePercentage5.doubleValue());
                    Double slabTxnAmount4 = details.getFeeDetailsBreakupList().get(1).getSlabTxnAmount();
                    Intrinsics.checkNotNullExpressionValue(slabTxnAmount4, "getSlabTxnAmount(...)");
                    msg = String.format(string2, Arrays.copyOf(new Object[]{formattedDoubleString5, getFormattedDoubleString(slabTxnAmount4.doubleValue())}, 2));
                    Intrinsics.checkNotNullExpressionValue(msg, "format(...)");
                }
                Activity activity7 = this.mActivity;
                if (activity7 == null || (string = activity7.getString(KOcix7AQ.am_common_fee_text_part_1)) == null) {
                    string = "";
                }
            }
            if (isToShowUpiOnboardingFlow) {
                Activity activity8 = this.mActivity;
                if (activity8 == null || (string7 = activity8.getString(KOcix7AQ.am_common_fee_text_part_2)) == null) {
                    string7 = "";
                    str3 = string7;
                } else {
                    str3 = "";
                }
            } else {
                Activity activity9 = this.mActivity;
                if (activity9 == null || (resources2 = activity9.getResources()) == null || (string6 = resources2.getString(KOcix7AQ.am_please)) == null) {
                    string7 = "";
                    str3 = string7;
                } else {
                    str3 = string6;
                    string7 = "";
                }
            }
            Activity activity10 = this.mActivity;
            if (activity10 != null && (string8 = activity10.getString(KOcix7AQ.am_common_fee_text_part_3)) != null) {
                str4 = string8;
            }
            str4 = msg;
            str = ((Object) str3) + str4;
            str2 = string7;
        } else {
            str = "";
            string = str;
            str2 = string;
        }
        SpannableString spannableString = new SpannableString(((Object) str4) + ((Object) string) + str2 + ((Object) str));
        if (!TextUtils.isEmpty(str2)) {
            String string9 = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
            int iIndexOf$default = (StringsKt.indexOf$default((CharSequence) string9, str2, 0, false, 6, (Object) null) + str2.length()) - 1;
            StyleSpan styleSpan = new StyleSpan(1);
            String string10 = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
            spannableString.setSpan(styleSpan, StringsKt.indexOf$default((CharSequence) string10, str2, 0, false, 6, (Object) null), iIndexOf$default, 17);
            MY3jR mY3jR = new MY3jR();
            String string11 = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
            spannableString.setSpan(mY3jR, StringsKt.indexOf$default((CharSequence) string11, str2, 0, false, 6, (Object) null), iIndexOf$default, 17);
        }
        if (!booleanfromGTM && (activity = this.mActivity) != null && (resources = activity.getResources()) != null) {
            spannableString.setSpan(new ForegroundColorSpan(resources.getColor(GOEop.black)), 0, str4.length(), 17);
            int i10 = GOEop.color_747D84;
            spannableString.setSpan(new ForegroundColorSpan(resources.getColor(i10)), str4.length(), str4.length() + string.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(resources.getColor(i10)), spannableString.length() - str.length(), spannableString.length(), 17);
        }
        return spannableString;
    }

    public final Activity getMActivity() {
        return this.mActivity;
    }

    public final CpUzy getPgListener() {
        return this.pgListener;
    }

    public final PBRechargeCart getVerifyCardResponse(PBRechargeCart cart) {
        this.mCart = cart;
        return cart;
    }

    public final void onVerifyPromoError(String s10) {
        VerifyPromoResultListener verifyPromoResultListener = this.verifyPromoResultListener;
        if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoError(s10);
        }
    }

    public final void setCartValue(PBRechargeCart cart) {
        this.mCart = cart;
    }

    public final void setMActivity(Activity activity) {
        this.mActivity = activity;
    }

    public final void setPgListener(CpUzy cpUzy) {
        this.pgListener = cpUzy;
    }

    public final void setVerifyPromoResultListener(VerifyPromoResultListener custverifyPromoResultListener) {
        this.verifyPromoResultListener = custverifyPromoResultListener;
    }

    public final String getmAddMoneyAmount(String mAddMoneyAmount) {
        return mAddMoneyAmount;
    }
}
