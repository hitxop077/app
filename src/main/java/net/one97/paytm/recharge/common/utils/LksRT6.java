package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJRCheckoutRequestModel;
import net.one97.paytm.recharge.model.ContactItemModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LksRT6 implements PaytmSDKRequestClient {
    public JSONObject fdmP9GD;
    public CJRRechargeCart gmzPK;
    public final Context njNibPNp;
    public JSONObject vo5p9AUA;
    public String xINpNt2d;
    public final Dl.MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ PaytmSDKRequestClient.OnCheckoutResponse vo5p9AUA;

        public AAnYcst(PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
            this.vo5p9AUA = onCheckoutResponse;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (networkCustomError != null) {
                LksRT6.this.uYRSwDm(networkCustomError, this.vo5p9AUA, obj);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(str, lLImZ.RBn);
            if (iJRPaytmDataModel instanceof CJRRechargePayment) {
                LksRT6.this.yxejkub((CJRRechargePayment) iJRPaytmDataModel, this.vo5p9AUA, obj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Ml.JQAVH {
        public final /* synthetic */ PaytmSDKRequestClient.ApplyAnotherOfferListener njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        public LNd998w(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener, LksRT6 lksRT6) {
            this.njNibPNp = applyAnotherOfferListener;
            this.vo5p9AUA = lksRT6;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener;
            String strValueOf;
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (networkCustomError != null && CJRRechargeUtilities.INSTANCE.isAuthError(networkCustomError)) {
                PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = this.njNibPNp;
                if (applyAnotherOfferListener2 != null) {
                    PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                    apiResponseError.setStatusCode(networkCustomError.getStatusCode());
                    apiResponseError.setErrorTitle(networkCustomError.getAlertTitle());
                    apiResponseError.setErrorMsg(networkCustomError.getAlertMessage());
                    apiResponseError.setShouldClosePG(true);
                    apiResponseError.setClosePgWithoutError(true);
                    applyAnotherOfferListener2.onError(apiResponseError);
                }
                ZQB7k.eszJ2B0a.zPJpxWz();
            } else if (networkCustomError != null && (applyAnotherOfferListener = this.njNibPNp) != null) {
                PaytmSDKRequestClient.ApiResponseError apiResponseError2 = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError2.setStatusCode(networkCustomError.getStatusCode());
                apiResponseError2.setErrorTitle(networkCustomError.getAlertTitle());
                apiResponseError2.setErrorMsg(networkCustomError.getAlertMessage());
                applyAnotherOfferListener.onError(apiResponseError2);
            }
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                if (networkCustomError == null || (strValueOf = Integer.valueOf(networkCustomError.getStatusCode()).toString()) == null) {
                    strValueOf = String.valueOf(i10);
                }
                aAnYcst.rJCQt16(strValueOf);
                aAnYcst.jAM6dcNA(networkCustomError != null ? networkCustomError.getAlertMessage() : null);
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRRechargeCart) {
                ZQB7k zQB7k = ZQB7k.eszJ2B0a;
                CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) iJRPaytmDataModel;
                Bundle bundleIvfTYNl = zQB7k.ivfTYNl(this.vo5p9AUA.rjljd6i(), cJRRechargeCart, false, false);
                boolean z10 = bundleIvfTYNl.getBoolean("extra.has.error");
                String string = bundleIvfTYNl.getString("extra.error.title");
                String string2 = bundleIvfTYNl.getString("extra.error.msg");
                if (!z10) {
                    zQB7k.zPJpxWz();
                    this.vo5p9AUA.gA0EO(cJRRechargeCart);
                    PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener = this.njNibPNp;
                    if (applyAnotherOfferListener != null) {
                        applyAnotherOfferListener.onSuccess();
                        return;
                    }
                    return;
                }
                PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = this.njNibPNp;
                if (applyAnotherOfferListener2 != null) {
                    PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                    apiResponseError.setStatusCode(cJRRechargeCart.getNetworkResponse().statusCode);
                    apiResponseError.setErrorMsg(string2);
                    apiResponseError.setErrorTitle(string);
                    applyAnotherOfferListener2.onError(apiResponseError);
                }
                if (obj instanceof p451om.AAnYcst) {
                    zQB7k.eTQUrp((p451om.AAnYcst) obj);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ml.JQAVH {
        public final /* synthetic */ PaytmSDKRequestClient.OnCheckoutResponse vo5p9AUA;

        public MY3jR(PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
            this.vo5p9AUA = onCheckoutResponse;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (networkCustomError != null) {
                LksRT6.this.uYRSwDm(networkCustomError, this.vo5p9AUA, obj);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) throws JSONException {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRPGTokenList) {
                LksRT6.this.jAM6dcNA((CJRPGTokenList) iJRPaytmDataModel, this.vo5p9AUA, obj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ml.JQAVH {
        public final /* synthetic */ JSONObject gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;
        public final /* synthetic */ PaytmSDKRequestClient.OnVerifyResponse zYD7SXW6;

        public N1vNRFSd(int i10, LksRT6 lksRT6, JSONObject jSONObject, PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse) {
            this.njNibPNp = i10;
            this.vo5p9AUA = lksRT6;
            this.gmzPK = jSONObject;
            this.zYD7SXW6 = onVerifyResponse;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            int i11 = this.njNibPNp;
            if (i11 >= 3) {
                if (networkCustomError != null) {
                    this.vo5p9AUA.mTWLV(networkCustomError, this.zYD7SXW6, obj);
                }
            } else {
                this.vo5p9AUA.jdF33N(this.gmzPK, i11 + 1, this.zYD7SXW6);
                if (obj instanceof p451om.AAnYcst) {
                    ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
                }
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            LksRT6 lksRT6 = this.vo5p9AUA;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.CJRRechargeCart");
            lksRT6.rJCQt16((CJRRechargeCart) iJRPaytmDataModel, this.zYD7SXW6, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ml.JQAVH {
        public final /* synthetic */ PaytmSDKRequestClient.OtherPayOptionsListener njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        public RFQ3AA8(PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, LksRT6 lksRT6) {
            this.njNibPNp = otherPayOptionsListener;
            this.vo5p9AUA = lksRT6;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener;
            String strValueOf;
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (networkCustomError != null && CJRRechargeUtilities.INSTANCE.isAuthError(networkCustomError)) {
                PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener2 = this.njNibPNp;
                if (otherPayOptionsListener2 != null) {
                    PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                    apiResponseError.setStatusCode(networkCustomError.getStatusCode());
                    apiResponseError.setErrorTitle(networkCustomError.getAlertTitle());
                    apiResponseError.setErrorMsg(networkCustomError.getAlertMessage());
                    apiResponseError.setShouldClosePG(true);
                    apiResponseError.setClosePgWithoutError(true);
                    otherPayOptionsListener2.onError(apiResponseError);
                }
                ZQB7k.eszJ2B0a.zPJpxWz();
            } else if (networkCustomError != null && (otherPayOptionsListener = this.njNibPNp) != null) {
                PaytmSDKRequestClient.ApiResponseError apiResponseError2 = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError2.setStatusCode(networkCustomError.getStatusCode());
                apiResponseError2.setErrorTitle(networkCustomError.getAlertTitle());
                apiResponseError2.setErrorMsg(networkCustomError.getAlertMessage());
                otherPayOptionsListener.onError(apiResponseError2);
            }
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                if (networkCustomError == null || (strValueOf = Integer.valueOf(networkCustomError.getStatusCode()).toString()) == null) {
                    strValueOf = String.valueOf(i10);
                }
                aAnYcst.rJCQt16(strValueOf);
                aAnYcst.jAM6dcNA(networkCustomError != null ? networkCustomError.getAlertMessage() : null);
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRRechargeCart) {
                CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) iJRPaytmDataModel;
                CJPayMethodResponse cJPayMethodResponse = (cJRRechargeCart.getCart().getPaymentInstruments() == null || TextUtils.isEmpty(cJRRechargeCart.getCart().getPaymentInstruments().toString())) ? null : (CJPayMethodResponse) new Gson().fromJson(cJRRechargeCart.getCart().getPaymentInstruments().toString(), CJPayMethodResponse.class);
                if (cJPayMethodResponse != null) {
                    ZQB7k.eszJ2B0a.zPJpxWz();
                    PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener = this.njNibPNp;
                    if (otherPayOptionsListener != null) {
                        otherPayOptionsListener.setFetchPayOptionsResponse(cJPayMethodResponse, this.vo5p9AUA.q1ORKN(cJRRechargeCart));
                    }
                }
                this.vo5p9AUA.gA0EO(cJRRechargeCart);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Ml.JQAVH {
        public final /* synthetic */ PaytmSDKRequestClient.OnVerifyResponse vo5p9AUA;

        public XbU7b(PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse) {
            this.vo5p9AUA = onVerifyResponse;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            LksRT6 lksRT6 = LksRT6.this;
            lksRT6.jdF33N(lksRT6.uTIfLNK0(), 1, this.vo5p9AUA);
            if (obj instanceof p451om.AAnYcst) {
                ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            LksRT6 lksRT6 = LksRT6.this;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.CJRRechargeCart");
            lksRT6.rJCQt16((CJRRechargeCart) iJRPaytmDataModel, this.vo5p9AUA, obj);
        }
    }

    public LksRT6(Context context, JSONObject verifyJsonCart, CJRRechargeCart rechargeCart) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verifyJsonCart, "verifyJsonCart");
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        this.njNibPNp = context;
        this.vo5p9AUA = verifyJsonCart;
        this.gmzPK = rechargeCart;
        this.zYD7SXW6 = Dl.AAnYcst.eszJ2B0a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void eImdmIyv(Ref.ObjectRef objectRef, final LksRT6 lksRT6, String str, final String str2, final PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) throws UnsupportedEncodingException {
        O5Z56VT6 o5z56vt6 = O5Z56VT6.njNibPNp;
        T t10 = objectRef.element;
        Intrinsics.checkNotNull(t10);
        ContactItemModel contactItemModelELbhX59K = o5z56vt6.eLbhX59K((String) t10);
        String name = contactItemModelELbhX59K != null ? contactItemModelELbhX59K.getName() : null;
        if (TextUtils.isEmpty(name)) {
            name = Qq2TyU2J.eszJ2B0a(lksRT6.njNibPNp, (String) objectRef.element);
        }
        final CJRCheckoutRequestModel cJRCheckoutRequestModelAXYSYCVY = YcaGN.eszJ2B0a.aXYSYCVY(lksRT6.gmzPK, name, str);
        final String strBsO5Vo = p481pm.AAnYcst.eszJ2B0a.bsO5Vo(lksRT6.njNibPNp, name, (String) objectRef.element);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.recharge.common.utils.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                LksRT6.mK94T(this.njNibPNp, str2, cJRCheckoutRequestModelAXYSYCVY, onCheckoutResponse, strBsO5Vo);
            }
        });
    }

    public static final void mK94T(LksRT6 lksRT6, String str, CJRCheckoutRequestModel cJRCheckoutRequestModel, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, String str2) throws JSONException {
        lksRT6.c1pvtY(str, cJRCheckoutRequestModel, onCheckoutResponse, str2);
    }

    public static /* synthetic */ void oyaOvpOs(LksRT6 lksRT6, Integer num, String str, String str2, boolean z10, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, Object obj, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        lksRT6.rtsRj(num, str, str2, z10, onCheckoutResponse, obj);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void applyAnotherOffer(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) throws JSONException {
        JSONObject jSONObjectWtGiK9b = wtGiK9b(this.vo5p9AUA);
        this.vo5p9AUA = jSONObjectWtGiK9b;
        nyeBEo(jSONObjectWtGiK9b, applyAnotherOfferListener);
    }

    public final boolean bsO5Vo() throws JSONException {
        String strRjljd6i = ZQB7k.eszJ2B0a.rjljd6i(this.vo5p9AUA);
        if (strRjljd6i != null) {
            return ZQB7k.mTWLV(this.njNibPNp, strRjljd6i, this.gmzPK, true);
        }
        return false;
    }

    public final void c1pvtY(String str, CJRCheckoutRequestModel cJRCheckoutRequestModel, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, String str2) throws JSONException {
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_CHECKOUT;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        String strSMxPLer = aAnYcst.sMxPLer(cJRCheckoutRequestModel.getMetaData());
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.mTWLV(strSMxPLer);
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        JSONObject metaData = cJRCheckoutRequestModel.getMetaData();
        String str3 = this.xINpNt2d;
        if (str3 != null && metaData != null) {
            metaData.put("payment_intent", str3);
        }
        JSONObject jSONObject = this.fdmP9GD;
        if (jSONObject != null && metaData != null) {
            metaData.put("payment_offers_applied", jSONObject);
        }
        Dl.MY3jR mY3jR2 = this.zYD7SXW6;
        AAnYcst aAnYcst2 = new AAnYcst(onCheckoutResponse);
        String rechargeNumber = cJRCheckoutRequestModel.getRechargeNumber();
        String rechargeUserName = cJRCheckoutRequestModel.getRechargeUserName();
        Intrinsics.checkNotNull(metaData);
        mY3jR2.dUI84("doCheckout", str, aAnYcst2, rechargeNumber, rechargeUserName, false, metaData, false, str2, aAnYcstOyaOvpOs);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void createOrderInfoFragment(PaytmSDKRequestClient.ShowOrderInfoFragment showOrderInfoFragment, Object obj) {
        if (obj instanceof CJRRechargeCart) {
            if (showOrderInfoFragment != null) {
                showOrderInfoFragment.showFragment(SFMiYa.INSTANCE.eszJ2B0a((CJRRechargeCart) obj));
            }
        } else if (showOrderInfoFragment != null) {
            showOrderInfoFragment.showFragment(SFMiYa.INSTANCE.eszJ2B0a(this.gmzPK));
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void doCheckout(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnCheckoutResponse checkoutListener) {
        Intrinsics.checkNotNullParameter(checkoutListener, "checkoutListener");
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_WALLET_TOKEN;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        this.fdmP9GD = null;
        if (callbackData != null && callbackData.getPaymentIntents() != null) {
            this.xINpNt2d = new Gson().toJson(callbackData.getPaymentIntents());
        }
        if (callbackData != null && callbackData.getOfferBody() != null) {
            this.fdmP9GD = callbackData.getOfferBody();
        }
        this.zYD7SXW6.eszJ2B0a(p497q7.SFMiYa.KEY_WALLET_TOKEN, new MY3jR(checkoutListener), aAnYcstOyaOvpOs);
    }

    public final void eTQUrp(JSONObject verifyJsonCart, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener) {
        Intrinsics.checkNotNullParameter(verifyJsonCart, "verifyJsonCart");
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_PROMO_VERIFY;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        String strSMxPLer = aAnYcst.sMxPLer(verifyJsonCart);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.mTWLV(strSMxPLer);
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        Dl.MY3jR mY3jR2 = this.zYD7SXW6;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(otherPayOptionsListener, this);
        String simpleName = this.njNibPNp.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mY3jR2.zDWsfFRp("promo_verify_other_paymode_selected", rfq3aa8, verifyJsonCart, simpleName, CJRCommonNetworkCall.UserFacing.USER_FACING, aAnYcstOyaOvpOs, 1, true);
    }

    public final void fk0tr(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.vo5p9AUA = jSONObject;
    }

    public final void gA0EO(CJRRechargeCart cJRRechargeCart) {
        Intrinsics.checkNotNullParameter(cJRRechargeCart, "<set-?>");
        this.gmzPK = cJRRechargeCart;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public boolean isConvFeeEnabled() {
        return bsO5Vo();
    }

    public final void jAM6dcNA(CJRPGTokenList cJRPGTokenList, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, Object obj) throws JSONException {
        String pgToken = CJRRechargeUtilities.INSTANCE.getPgToken(cJRPGTokenList);
        if (pgToken == null || pgToken.length() == 0) {
            uYRSwDm(new VX4rr(new NetworkCustomError()), onCheckoutResponse, obj);
        } else {
            sMxPLer(pgToken, onCheckoutResponse);
        }
    }

    public final void jdF33N(JSONObject verifyJsonCart, int i10, PaytmSDKRequestClient.OnVerifyResponse verifyListener) {
        Intrinsics.checkNotNullParameter(verifyJsonCart, "verifyJsonCart");
        Intrinsics.checkNotNullParameter(verifyListener, "verifyListener");
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_VERIFY;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        String strSMxPLer = aAnYcst.sMxPLer(verifyJsonCart);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.mTWLV(strSMxPLer);
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        Dl.MY3jR mY3jR2 = this.zYD7SXW6;
        N1vNRFSd n1vNRFSd = new N1vNRFSd(i10, this, verifyJsonCart, verifyListener);
        String simpleName = this.njNibPNp.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mY3jR2.zDWsfFRp("verify", n1vNRFSd, verifyJsonCart, simpleName, CJRCommonNetworkCall.UserFacing.USER_FACING, aAnYcstOyaOvpOs, 1, false);
    }

    public final void mTWLV(NetworkCustomError error, PaytmSDKRequestClient.OnVerifyResponse verifyListener, Object obj) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(verifyListener, "verifyListener");
        Triple tripleZPJpxWz = zPJpxWz(error);
        n84TFkA9((Integer) tripleZPJpxWz.getFirst(), (String) tripleZPJpxWz.getSecond(), (String) tripleZPJpxWz.getThird(), false, verifyListener, obj);
    }

    public final void n84TFkA9(Integer num, String str, String str2, boolean z10, PaytmSDKRequestClient.OnVerifyResponse verifyListener, Object obj) {
        Intrinsics.checkNotNullParameter(verifyListener, "verifyListener");
        verifyListener.onVerifyError(qLLw0g(num, str, str2, z10));
        if (obj instanceof p451om.AAnYcst) {
            ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
        }
    }

    public final void nyeBEo(JSONObject jSONObject, PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_PROMO_VERIFY;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        String strSMxPLer = aAnYcst.sMxPLer(jSONObject);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.mTWLV(strSMxPLer);
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        Dl.MY3jR mY3jR2 = this.zYD7SXW6;
        LNd998w lNd998w = new LNd998w(applyAnotherOfferListener, this);
        String simpleName = this.njNibPNp.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mY3jR2.zDWsfFRp("promo_apply_another_offer_verify", lNd998w, jSONObject, simpleName, CJRCommonNetworkCall.UserFacing.USER_FACING, aAnYcstOyaOvpOs, 1, true);
    }

    public final String oZ7qYn() throws JSONException {
        String string;
        JSONObject jSONObject = this.fdmP9GD;
        if (jSONObject != null && jSONObject != null && jSONObject.has("offerBreakup")) {
            JSONObject jSONObject2 = this.fdmP9GD;
            JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("offerBreakup") : null;
            if (jSONArray == null) {
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                Object obj = jSONArray.get(0);
                JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                return (jSONObject3 == null || !jSONObject3.has("promocodeApplied") || (string = jSONObject3.getString("promocodeApplied")) == null) ? "" : string;
            }
        }
        return "";
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void onOtherPayModeSelected(boolean z10, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener) throws JSONException {
        JSONObject jSONObjectWtGiK9b = wtGiK9b(this.vo5p9AUA);
        this.vo5p9AUA = jSONObjectWtGiK9b;
        eTQUrp(jSONObjectWtGiK9b, otherPayOptionsListener);
    }

    public final double q1ORKN(CJRRechargeCart cJRRechargeCart) {
        ArrayList<CJRCartProduct> cartItems;
        CJRCartProduct cJRCartProduct;
        Map<String, String> configurationList;
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        CJRCart cart = cJRRechargeCart.getCart();
        String finalPrice = null;
        if (aAnYcst.uTIfLNK0((cart == null || (cartItems = cart.getCartItems()) == null || (cJRCartProduct = cartItems.get(0)) == null || (configurationList = cJRCartProduct.getConfigurationList()) == null) ? null : configurationList.get("platform_fee")) > 0.0d) {
            CJRCart cart2 = cJRRechargeCart.getCart();
            if (cart2 != null) {
                finalPrice = cart2.getmAggregatePrice();
            }
        } else {
            CJRCart cart3 = cJRRechargeCart.getCart();
            if (cart3 != null) {
                finalPrice = cart3.getFinalPrice();
            }
        }
        double dUTIfLNK0 = aAnYcst.uTIfLNK0(finalPrice);
        if (dUTIfLNK0 >= 0.0d) {
            return dUTIfLNK0;
        }
        return 0.0d;
    }

    public final PaytmSDKRequestClient.ApiResponseError qLLw0g(Integer num, String str, String str2, boolean z10) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setStatusCode(num != null ? num.intValue() : -1);
        apiResponseError.setErrorMsg(str);
        apiResponseError.setErrorTitle(str2);
        apiResponseError.setShouldClosePG(z10);
        return apiResponseError;
    }

    public final void rJCQt16(CJRRechargeCart cJRRechargeCart, PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse, Object obj) {
        Bundle bundleIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl(this.njNibPNp, cJRRechargeCart, false, false);
        boolean z10 = bundleIvfTYNl.getBoolean("extra.has.error");
        String string = bundleIvfTYNl.getString("extra.error.title");
        String string2 = bundleIvfTYNl.getString("extra.error.msg");
        if (z10) {
            n84TFkA9(Integer.valueOf(cJRRechargeCart.getNetworkResponse().statusCode), string2, string, false, onVerifyResponse, obj);
            return;
        }
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.gmzPK, cJRRechargeCart);
        ycaGN.zDWsfFRp(this.gmzPK, cJRRechargeCart);
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
        convFeeResponse.setAggregatePGConvFee(cJRRechargeCart.getCart().getAggregatePGConvFee());
        convFeeResponse.setTotalAmtIncConvFee(cJRRechargeCart.getCart().getFinalPrice());
        if (convFeeResponse.getAggregatePGConvFee() != null && !TextUtils.isEmpty(cJRRechargeCart.getCart().getPgConvFeeLabel())) {
            convFeeResponse.setConvFeeLabel(cJRRechargeCart.getCart().getPgConvFeeLabel());
        }
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        verifyResponseData.setConvFeeResponse(convFeeResponse);
        verifyResponseData.setVerifyModel(cJRRechargeCart);
        onVerifyResponse.onVerifySuccess(verifyResponseData);
    }

    public final Context rjljd6i() {
        return this.njNibPNp;
    }

    public final void rtsRj(Integer num, String str, String str2, boolean z10, PaytmSDKRequestClient.OnCheckoutResponse checkoutListener, Object obj) {
        Intrinsics.checkNotNullParameter(checkoutListener, "checkoutListener");
        checkoutListener.onCheckoutError(qLLw0g(num, str, str2, z10));
        if (obj instanceof p451om.AAnYcst) {
            ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    public final void sMxPLer(final String str, final PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) throws JSONException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = this.gmzPK.getCart().getCartItems().get(0).getConfigurationList().get("recharge_number");
        } catch (Exception unused) {
        }
        final String strOZ7qYn = oZ7qYn();
        if (p497q7.Lx1jI.nuVNgEgU((String) objectRef.element)) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.recharge.common.utils.XR9Xco
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    LksRT6.eImdmIyv(objectRef, this, strOZ7qYn, str, onCheckoutResponse);
                }
            });
        } else {
            c1pvtY(str, YcaGN.eLbhX59K(YcaGN.eszJ2B0a, this.gmzPK, null, strOZ7qYn, 2, null), onCheckoutResponse, p481pm.AAnYcst.eszJ2B0a.bsO5Vo(this.njNibPNp, null, null));
        }
    }

    public final JSONObject uTIfLNK0() {
        return this.vo5p9AUA;
    }

    public final void uYRSwDm(NetworkCustomError networkCustomError, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, Object obj) {
        Triple tripleZPJpxWz = zPJpxWz(networkCustomError);
        rtsRj((Integer) tripleZPJpxWz.getFirst(), (String) tripleZPJpxWz.getSecond(), (String) tripleZPJpxWz.getThird(), false, onCheckoutResponse, obj);
        ZQB7k.eszJ2B0a.zPJpxWz();
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void verifyCart(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnVerifyResponse verifyListener) throws JSONException {
        ArrayList<PaymentIntent> paymentIntents;
        Intrinsics.checkNotNullParameter(verifyListener, "verifyListener");
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        p451om.MY3jR mY3jR = p451om.MY3jR.DEFFER_VERIFY;
        p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.qLLw0g("PROCEED_TO_PG");
        }
        String strSMxPLer = aAnYcst.sMxPLer(this.vo5p9AUA);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.mTWLV(strSMxPLer);
        }
        aAnYcst.ivfTYNl(aAnYcstOyaOvpOs, mY3jR);
        aAnYcst.aXYSYCVY(aAnYcstOyaOvpOs, mY3jR);
        this.fdmP9GD = null;
        if (callbackData != null && callbackData.getOfferBody() != null) {
            this.fdmP9GD = callbackData.getOfferBody();
        }
        String json = (callbackData == null || (paymentIntents = callbackData.getPaymentIntents()) == null) ? null : new Gson().toJson(paymentIntents);
        String strOZ7qYn = oZ7qYn();
        if (!TextUtils.isEmpty(strOZ7qYn) && this.vo5p9AUA.has("cart_items")) {
            JSONArray jSONArray = this.vo5p9AUA.getJSONArray("cart_items");
            if (jSONArray == null) {
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    Object obj = jSONArray.get(i10);
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject != null) {
                        jSONObject.put("bank_promocode", strOZ7qYn);
                    }
                }
            }
        }
        YcaGN.eszJ2B0a.osx7Pl0E(this.vo5p9AUA, this.gmzPK);
        if (json != null) {
            this.vo5p9AUA.put("payment_intent", json);
        }
        JSONObject jSONObject2 = this.fdmP9GD;
        if (jSONObject2 != null) {
            this.vo5p9AUA.put("payment_offers_applied", jSONObject2);
        }
        Dl.MY3jR mY3jR2 = this.zYD7SXW6;
        XbU7b xbU7b = new XbU7b(verifyListener);
        JSONObject jSONObject3 = this.vo5p9AUA;
        String simpleName = this.njNibPNp.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mY3jR2.zDWsfFRp("verify", xbU7b, jSONObject3, simpleName, CJRCommonNetworkCall.UserFacing.USER_FACING, aAnYcstOyaOvpOs, 1, false);
    }

    public final JSONObject wtGiK9b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("promocode")) {
            jSONObject.put("promocode", "");
        }
        if (jSONObject.has("payment_intent")) {
            jSONObject.put("payment_intent", (Object) null);
        }
        if (jSONObject.has("paymentFilters")) {
            jSONObject.put("paymentFilters", (Object) null);
        }
        return jSONObject;
    }

    public final void yxejkub(CJRRechargePayment cJRRechargePayment, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, Object obj) {
        CJRError error = cJRRechargePayment.getError();
        if (error != null) {
            oyaOvpOs(this, Integer.valueOf(cJRRechargePayment.getNetworkResponse().statusCode), error.getMessage(), error.getTitle(), false, onCheckoutResponse, obj, 8, null);
            return;
        }
        CreateOrderResponse createOrderResponse = new CreateOrderResponse();
        createOrderResponse.setORDER_ID(cJRRechargePayment.getOrderId());
        createOrderResponse.setMID(cJRRechargePayment.getMID());
        createOrderResponse.setStatus(cJRRechargePayment.getStatus());
        createOrderResponse.setMessage("");
        createOrderResponse.setTXN_AMOUNT(cJRRechargePayment.getTxnAmount());
        CreateOrderResponse.NativeWithdrawDetails nativeWithdrawDetails = new CreateOrderResponse.NativeWithdrawDetails();
        nativeWithdrawDetails.setTxnToken(cJRRechargePayment.getmTxnToken());
        nativeWithdrawDetails.setAuthenticated(true);
        createOrderResponse.setNative_withdraw_details(nativeWithdrawDetails);
        createOrderResponse.setNative_withdraw(cJRRechargePayment.isNativeEnabled());
        PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData = new PaytmSDKRequestClient.CheckoutResponseData();
        checkoutResponseData.setCreateOrderResponse(createOrderResponse);
        onCheckoutResponse.onCheckoutSuccess(checkoutResponseData);
    }

    public final Triple zPJpxWz(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof QChIE25g) {
            return new Triple(Integer.valueOf(((QChIE25g) error).getStatusCode()), this.njNibPNp.getResources().getString(net.one97.paytm.recharge.Gyx10a.msg_invalid_url), this.njNibPNp.getResources().getString(net.one97.paytm.recharge.Gyx10a.error));
        }
        if (error instanceof UvR31Td) {
            return new Triple(Integer.valueOf(((UvR31Td) error).getStatusCode()), this.njNibPNp.getResources().getString(net.one97.paytm.recharge.Gyx10a.no_internet), this.njNibPNp.getResources().getString(net.one97.paytm.recharge.Gyx10a.no_connection));
        }
        if (error instanceof VX4rr) {
            return new Triple(410, null, null);
        }
        return error instanceof net.one97.paytm.recharge.common.utils.RFQ3AA8 ? new Triple(410, null, null) : new Triple(Integer.valueOf(error.getStatusCode()), ExtensionsKt.aXYSYCVY(error.getAlertMessage(), error.getMessage()), error.getAlertTitle());
    }
}
