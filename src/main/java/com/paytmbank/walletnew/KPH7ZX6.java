package com.paytmbank.walletnew;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utils.PgUtils;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class KPH7ZX6 implements AddMoneyPromoCallbackListener {
    public x0 aXYSYCVY;
    public String eLbhX59K;
    public FragmentActivity eszJ2B0a;
    public VerifyPromoResultListener zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ PaytmSDKRequestClient.ApplyAnotherOfferListener njNibPNp;

        public MY3jR(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
            this.njNibPNp = applyAnotherOfferListener;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError != null) {
                PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError.setStatusCode(pBNetworkCustomError.getStatusCode());
                apiResponseError.setErrorTitle(pBNetworkCustomError.getAlertTitle());
                apiResponseError.setErrorMsg(pBNetworkCustomError.getAlertMessage());
                PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener = this.njNibPNp;
                if (applyAnotherOfferListener != null) {
                    applyAnotherOfferListener.onError(apiResponseError);
                }
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PBRechargeCart) {
                Object objFromJson = new Gson().fromJson((JsonElement) ((PBRechargeCart) pBNetworkDataModel).getCart().getPaymentInstruments(), (Class<Object>) CJPayMethodResponse.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener = this.njNibPNp;
                if (applyAnotherOfferListener != null) {
                    applyAnotherOfferListener.onSuccess();
                }
            }
        }
    }

    public KPH7ZX6(FragmentActivity fragmentActivity, String amountEntered) {
        Intrinsics.checkNotNullParameter(amountEntered, "amountEntered");
        this.eszJ2B0a = fragmentActivity;
        this.eLbhX59K = amountEntered;
        FragmentActivity fragmentActivity2 = this.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivity2);
        PUGL0nwi.MY3jR mY3jR = PUGL0nwi.zDWsfFRp;
        FragmentActivity fragmentActivity3 = this.eszJ2B0a;
        this.aXYSYCVY = (x0) new androidx.lifecycle.KpPYc30(fragmentActivity2, mY3jR.eszJ2B0a(fragmentActivity3 != null ? fragmentActivity3.getApplication() : null, null)).eszJ2B0a(x0.class);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener
    public void clearPromoCode(String str, PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        FragmentManager supportFragmentManager;
        x0 x0Var = this.aXYSYCVY;
        if (x0Var != null) {
            x0Var.n40GqHTQ();
        }
        FragmentActivity fragmentActivity = this.eszJ2B0a;
        Fragment fragmentYRhi0ouT = (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.yRhi0ouT(IN53Wicu.wallet_Fragment_container);
        if (fragmentYRhi0ouT instanceof c7) {
            c7 c7Var = (c7) fragmentYRhi0ouT;
            c7Var.v0f69u99(null);
            c7Var.wt5kWWR(null);
        }
        x0 x0Var2 = this.aXYSYCVY;
        if (x0Var2 != null && (cJRAddMoneyHelperVZVj6pRS2 = x0Var2.vZVj6pRS()) != null) {
            cJRAddMoneyHelperVZVj6pRS2.updateUiFroAppliedPromo();
        }
        x0 x0Var3 = this.aXYSYCVY;
        if (x0Var3 == null || (cJRAddMoneyHelperVZVj6pRS = x0Var3.vZVj6pRS()) == null) {
            return;
        }
        cJRAddMoneyHelperVZVj6pRS.verifyCart(new MY3jR(applyAnotherOfferListener));
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener
    public void onPaymentIntentSelected(String str, ArrayList arrayList, String str2, VerifyPromoResultListener verifyPromoResultListener) {
        PaymentIntent paymentIntent;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        PgUtils pgutils;
        this.zDWsfFRp = verifyPromoResultListener;
        x0 x0Var = this.aXYSYCVY;
        if (x0Var != null) {
            x0Var.ytuWpJ(false);
        }
        x0 x0Var2 = this.aXYSYCVY;
        if (x0Var2 != null && (cJRAddMoneyHelperVZVj6pRS2 = x0Var2.vZVj6pRS()) != null && (pgutils = cJRAddMoneyHelperVZVj6pRS2.getPgutils()) != null) {
            pgutils.setVerifyPromoResultListener(verifyPromoResultListener);
        }
        Double dValueOf = null;
        JSONArray jSONArray = (arrayList == null || arrayList.size() <= 0) ? null : new JSONArray(new Gson().toJson(arrayList));
        x0 x0Var3 = this.aXYSYCVY;
        if (x0Var3 != null && (cJRAddMoneyHelperVZVj6pRS = x0Var3.vZVj6pRS()) != null) {
            cJRAddMoneyHelperVZVj6pRS.promoAppliedFromNewFlow(str, 0, this.eLbhX59K, null, jSONArray, false, true);
        }
        x0 x0Var4 = this.aXYSYCVY;
        if (x0Var4 != null) {
            x0Var4.p9kPGd(this.eLbhX59K);
        }
        x0 x0Var5 = this.aXYSYCVY;
        if (x0Var5 != null) {
            x0Var5.eeLOeo0r(new Gson().toJson(arrayList));
        }
        x0 x0Var6 = this.aXYSYCVY;
        if (x0Var6 != null) {
            if (arrayList != null && (paymentIntent = (PaymentIntent) arrayList.get(0)) != null) {
                dValueOf = Double.valueOf(paymentIntent.getConvFee());
            }
            x0Var6.mnnFu(dValueOf);
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener
    public void onPromoSelected(String str, int i10, String str2, VerifyPromoResultListener verifyPromoResultListener) {
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS;
        CJRAddMoneyHelper cJRAddMoneyHelperVZVj6pRS2;
        PgUtils pgutils;
        this.zDWsfFRp = verifyPromoResultListener;
        x0 x0Var = this.aXYSYCVY;
        if (x0Var != null) {
            x0Var.ytuWpJ(false);
        }
        x0 x0Var2 = this.aXYSYCVY;
        if (x0Var2 != null) {
            x0Var2.n40GqHTQ();
        }
        x0 x0Var3 = this.aXYSYCVY;
        if (x0Var3 != null && (cJRAddMoneyHelperVZVj6pRS2 = x0Var3.vZVj6pRS()) != null && (pgutils = cJRAddMoneyHelperVZVj6pRS2.getPgutils()) != null) {
            pgutils.setVerifyPromoResultListener(verifyPromoResultListener);
        }
        x0 x0Var4 = this.aXYSYCVY;
        if (x0Var4 == null || (cJRAddMoneyHelperVZVj6pRS = x0Var4.vZVj6pRS()) == null) {
            return;
        }
        cJRAddMoneyHelperVZVj6pRS.promoAppliedFromNewFlow(str, i10, this.eLbhX59K, str2, null, true, false);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener
    public void onPromoSearchActivityDestroy(boolean z10) {
    }
}
