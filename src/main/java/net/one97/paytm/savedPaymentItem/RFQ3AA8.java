package net.one97.paytm.savedPaymentItem;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.sprint.sdk.SprintConfig;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.GAJbYy;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.widgets.JQAVH;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.TopSnackbar;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.arrowpopupmenu.ActionItem;
import net.one97.paytm.nativesdk.arrowpopupmenu.CustomPopUpMenu;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.CoFTConsentBottomSheet;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.viewmodel.TranscationStatus;
import net.one97.paytm.nativesdk.savedCardProfile.AddSavedCardBottomSheet;
import net.one97.paytm.nativesdk.savedCardProfile.DeleteSavedCardBS;
import net.one97.paytm.nativesdk.savedCardProfile.SavedCardDeleteFeedbackSheet;
import net.one97.paytm.nativesdk.savedCardProfile.models.SavedCardVault;
import net.one97.paytm.nativesdk.savedCardProfile.models.response.Head;
import net.one97.paytm.nativesdk.savedCardProfile.models.response.TokenInfo;
import net.one97.paytm.nativesdk.savedCardProfile.models.response.TokenStatusBody;
import net.one97.paytm.nativesdk.savedCardProfile.models.response.TokenStatusDetailResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p749ym.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends p562sd.MY3jR implements View.OnClickListener, GAJbYy, AddSavedCardBottomSheet.AddCardListener, DeleteSavedCardBS.DeleteCardListener, CompoundButton.OnCheckedChangeListener {
    public RadioButton aunfN;
    public ImageView bBHqyf;
    public net.one97.paytm.savedPaymentItem.LNd998w cOkM2;
    public TextView ca3iT;
    public RelativeLayout dNE3s;
    public LinearLayoutManager gzG2nSGx;
    public RelativeLayout i2VlO;
    public String jac3rpKK;
    public HashMap kEFka3;
    public p778zm.AAnYcst lw3QOa;
    public RadioButton lxTJQA;
    public RecyclerView nhkrxQ;
    public N1vNRFSd pz7TsV;
    public int qLTwSRg;
    public GridSelectedBottomSheet sRtu3PUY;
    public LottieAnimationView unpHX;
    public AXWzg4r vskcqLTQ;
    public DeleteSavedCardBS ytgMq;
    public TextView zigsCJW;
    public final String xINpNt2d = RFQ3AA8.class.getName();
    public p778zm.RFQ3AA8 fdmP9GD = new p778zm.RFQ3AA8();
    public boolean xnFvJEz = true;
    public SavedCardVault c7YX1WU9 = SavedCardVault.OCL;

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements NativeSDKRepository.Callback {
        public LNd998w() {
        }

        public final /* synthetic */ void dUI84(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
            new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, RFQ3AA8.this.getString(R.string.ps_your_card_is_successfully_secured), 10000L, null, null);
        }

        public final /* synthetic */ void oZ7qYn(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
            new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, RFQ3AA8.this.getString(R.string.ps_your_card_transaction_in_pending_state), 10000L, Integer.valueOf(R.color.pg_background_notice_strong), null);
        }

        public final /* synthetic */ void osx7Pl0E(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
            new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, RFQ3AA8.this.getString(R.string.ps_your_card_transaction_in_pending_state), 10000L, Integer.valueOf(R.color.pg_background_notice_strong), null);
        }

        @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public void onResponse(TokenStatusDetailResponse tokenStatusDetailResponse) {
            p778zm.AAnYcst aAnYcstZqnm7T;
            int i10;
            final AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) RFQ3AA8.this.getActivity();
            int i11 = 0;
            if (tokenStatusDetailResponse != null) {
                try {
                    TokenStatusBody body = tokenStatusDetailResponse.getBody();
                    Head head = tokenStatusDetailResponse.getHead();
                    String requestId = head != null ? head.getRequestId() : null;
                    JSONObject jSONObject = requestId != null ? (JSONObject) RFQ3AA8.this.kEFka3.get(requestId) : null;
                    if (jSONObject != null) {
                        aAnYcstZqnm7T = RFQ3AA8.this.zqnm7T((p778zm.AAnYcst) jSONObject.get("savedcard"));
                        try {
                            i10 = jSONObject.getInt("pos");
                        } catch (Exception unused) {
                            i10 = i11;
                            ArrayList<p778zm.AAnYcst> arrayList = new ArrayList<>(RFQ3AA8.this.fdmP9GD.getMSavedCardList());
                            arrayList.set(i10, aAnYcstZqnm7T);
                            RFQ3AA8.this.vskcqLTQ.c1pvtY(arrayList, true);
                            RFQ3AA8.this.fdmP9GD.setMSavedCardList(arrayList);
                            RFQ3AA8.this.lw3QOa = null;
                        }
                    } else {
                        aAnYcstZqnm7T = null;
                        i10 = 0;
                    }
                    if (aAnYcstZqnm7T == null) {
                        try {
                            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                            aAnYcstZqnm7T = rfq3aa8.zqnm7T(rfq3aa8.lw3QOa);
                            i10 = RFQ3AA8.this.qLTwSRg;
                        } catch (Exception unused2) {
                            i11 = i10;
                            i10 = i11;
                        }
                    }
                    if (body == null || body.getResultInfo() == null || body.getResultInfo().getResultStatus() == null || !body.getResultInfo().getResultStatus().equalsIgnoreCase("S") || body.getTokenInfo() == null) {
                        aAnYcstZqnm7T.setCardCoft(true);
                        aAnYcstZqnm7T.setProgress(false);
                        aAnYcstZqnm7T.setTokenStatus("FAILED");
                        if (aJRSavedPaymentActivity != null) {
                            aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.EY5bX
                                @Override // java.lang.Runnable
                                public final void run() throws IllegalAccessException {
                                    this.njNibPNp.rjljd6i(aJRSavedPaymentActivity);
                                }
                            });
                        }
                    } else {
                        TokenInfo tokenInfo = body.getTokenInfo();
                        aAnYcstZqnm7T.setCardCoft(true);
                        aAnYcstZqnm7T.setProgress(false);
                        aAnYcstZqnm7T.setMCardtype(tokenInfo.getCardScheme());
                        aAnYcstZqnm7T.setMCardID(tokenInfo.getTokenIndexNumber());
                        aAnYcstZqnm7T.setTokenStatus(tokenInfo.getTokenStatus());
                        if (tokenInfo.getTokenStatus() != null && tokenInfo.getTokenStatus().contains("ACTIVE")) {
                            if (aJRSavedPaymentActivity != null) {
                                aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.GMtmhHQ
                                    @Override // java.lang.Runnable
                                    public final void run() throws IllegalAccessException {
                                        this.njNibPNp.dUI84(aJRSavedPaymentActivity);
                                    }
                                });
                            }
                            if (SavedCardVault.OCL.equals(RFQ3AA8.this.c7YX1WU9)) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_ADD_NEW_CARD_TOKEN_SUCCESS, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
                            } else if (SavedCardVault.PMALL.equals(RFQ3AA8.this.c7YX1WU9)) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_TOKEN_SUCCESS_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
                            }
                        } else if (aJRSavedPaymentActivity != null) {
                            aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.ZKBAd
                                @Override // java.lang.Runnable
                                public final void run() throws IllegalAccessException {
                                    this.njNibPNp.oZ7qYn(aJRSavedPaymentActivity);
                                }
                            });
                        }
                    }
                } catch (Exception unused3) {
                    aAnYcstZqnm7T = null;
                }
            } else {
                RFQ3AA8 rfq3aa9 = RFQ3AA8.this;
                aAnYcstZqnm7T = rfq3aa9.zqnm7T(rfq3aa9.lw3QOa);
                i10 = RFQ3AA8.this.qLTwSRg;
                aAnYcstZqnm7T.setCardCoft(true);
                aAnYcstZqnm7T.setProgress(false);
                aAnYcstZqnm7T.setTokenStatus("FAILED");
                if (aJRSavedPaymentActivity != null) {
                    aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.Qq2TyU2J
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException {
                            this.njNibPNp.zPJpxWz(aJRSavedPaymentActivity);
                        }
                    });
                }
            }
            ArrayList<p778zm.AAnYcst> arrayList2 = new ArrayList<>(RFQ3AA8.this.fdmP9GD.getMSavedCardList());
            arrayList2.set(i10, aAnYcstZqnm7T);
            RFQ3AA8.this.vskcqLTQ.c1pvtY(arrayList2, true);
            RFQ3AA8.this.fdmP9GD.setMSavedCardList(arrayList2);
            RFQ3AA8.this.lw3QOa = null;
        }

        @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public void onErrorResponse(VolleyError volleyError, TokenStatusDetailResponse tokenStatusDetailResponse) {
            final AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) RFQ3AA8.this.getActivity();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            p778zm.AAnYcst aAnYcst = rfq3aa8.lw3QOa;
            if (aAnYcst != null) {
                p778zm.AAnYcst aAnYcstZqnm7T = rfq3aa8.zqnm7T(aAnYcst);
                int i10 = RFQ3AA8.this.qLTwSRg;
                aAnYcstZqnm7T.setCardCoft(true);
                aAnYcstZqnm7T.setProgress(false);
                aAnYcstZqnm7T.setTokenStatus("FAILED");
                ArrayList<p778zm.AAnYcst> arrayList = new ArrayList<>(RFQ3AA8.this.fdmP9GD.getMSavedCardList());
                arrayList.set(i10, aAnYcstZqnm7T);
                RFQ3AA8.this.vskcqLTQ.c1pvtY(arrayList, true);
                RFQ3AA8.this.fdmP9GD.setMSavedCardList(arrayList);
                RFQ3AA8.this.lw3QOa = null;
            }
            if (aJRSavedPaymentActivity != null) {
                aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.AfGFIA
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException {
                        this.njNibPNp.osx7Pl0E(aJRSavedPaymentActivity);
                    }
                });
            }
        }

        public final /* synthetic */ void rjljd6i(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
            new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, RFQ3AA8.this.getString(R.string.ps_your_card_transaction_in_pending_state), 10000L, Integer.valueOf(R.color.pg_background_notice_strong), null);
        }

        public final /* synthetic */ void zPJpxWz(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
            new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, RFQ3AA8.this.getString(R.string.ps_your_card_transaction_in_pending_state), 10000L, Integer.valueOf(R.color.pg_background_notice_strong), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TransactionListener {
        public MY3jR() {
        }

        @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
        public void onProgressStart() {
            RFQ3AA8.this.cOkM2.zECWbFJ();
        }

        @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
        public void onProgressStop() {
            RFQ3AA8.this.cOkM2.zQo6G();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void lRish();

        void rxiMtKDl(SavedCardVault savedCardVault);
    }

    /* JADX INFO: renamed from: net.one97.paytm.savedPaymentItem.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1966RFQ3AA8 implements net.one97.paytm.savedPaymentItem.AAnYcst.MY3jR {
        public final /* synthetic */ View eszJ2B0a;

        public C1966RFQ3AA8(View view) {
            this.eszJ2B0a = view;
        }

        @Override // net.one97.paytm.savedPaymentItem.AAnYcst.MY3jR
        public void eszJ2B0a(p778zm.AAnYcst aAnYcst) {
            RFQ3AA8.this.l9JoL(this.eszJ2B0a, aAnYcst.getMCardID());
        }
    }

    private String verQq() {
        return GTMLoader.pGHyP().fIz14cTt().replace("https://secure.paytm.in", GTMLoader.pGHyP().kHUok5hr(SDKConstants.PG_KEY_APP_BASEURL, SDKConstants.PG_PAYMENTS_BASE_URL));
    }

    public void aDAs2Wj() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_MERCHANT_ID_COFT_PENNY_DROP, "PTMCOF38055739190284");
        double dPIeOLUO0 = GTMLoader.pGHyP().pIeOLUO0(SDKConstants.KEY_GTM_PS_PENNY_DROP_TRANSACTION_AMOUNT, 1);
        new PaytmSDK(requireContext(), dPIeOLUO0, strKHUok5hr, p497q7.LNd998w.d3penA(getActivity()), RFQ3AA8.class.getSimpleName(), new AAnYcst(), DeviceInfoUtils.getLocale()).setShowLogin(false);
        DirectPaymentBL.getInstance().setToCreateOrderPaytmSdk(false);
        DirectPaymentBL.getInstance().setNativePlusEnabled(true);
        DirectPaymentBL.getInstance().setTransactionResponseRequired(true);
        DirectPaymentBL.getInstance().setPennyDropFlow(true);
        MerchantBL.getMerchantInstance().setMid(strKHUok5hr);
        MerchantBL.getMerchantInstance().setOrderId(null);
        MerchantBL.getMerchantInstance().setAmount(Double.valueOf(dPIeOLUO0));
        DirectPaymentBL.getInstance().setResponse(null);
        DirectPaymentBL.getInstance().setSelectedPaymentMode(null);
        MerchantBL.getMerchantInstance().setIsFromAllInOneSDK(false);
    }

    public final void aIDER(final Bundle bundle) {
        new Handler().postDelayed(new Runnable() { // from class: ym.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.bbm3Ae8Q(bundle);
            }
        }, GTMLoader.pGHyP().r5PETn(SDKConstants.KEY_GTM_DELAY_COFT_PENNY_DROP_TRANSACTION, SprintConfig.DEFAULT_CACHE_TIMEOUT));
    }

    @Override // net.one97.paytm.GAJbYy
    public void ahxwvx7() {
        o5jRF();
    }

    public final /* synthetic */ void b2Rm3GCi(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_card_is_not_successfully_secured), 10000L, Integer.valueOf(R.color.pg_background_negative_strong), null);
    }

    public final void bPMWP(String str) {
        if (!p497q7.LNd998w.dhljW(getActivity())) {
            if (getActivity() == null) {
                return;
            }
            lF33E(p601tl.LNd998w.aXYSYCVY(getActivity(), verQq(), this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new p778zm.MY3jR(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.USER_FACING));
            return;
        }
        O0DWnU.oZ7qYn(getActivity());
        HashMap map = new HashMap();
        String strVerQq = verQq();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("tokenType", SDKConstants.SSO);
            jSONObject2.put("token", O0DWnU.oZ7qYn(getActivity()));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("SavedCardId", str);
            jSONObject.put(PGzD6265.eszJ2B0a, jSONObject2);
            jSONObject.put(PGzD6265.aXYSYCVY, jSONObject3);
        } catch (JSONException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        p601tl.LNd998w.aXYSYCVY(getActivity(), strVerQq, this, null, map, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new p778zm.MY3jR(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public ArrayList cHqesYC(p778zm.AAnYcst aAnYcst) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(aAnYcst.getMCardtype());
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(aAnYcst.getMBankname());
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setCardHash(aAnYcst.getMCardID());
        cardPaymentIntentData.setBin6(aAnYcst.getMCardbin());
        return ConvenienceFeeController.getInstance().buildPaymentIntent("CC".equalsIgnoreCase(aAnYcst.getMPaymentmode()) ? "CREDIT_CARD" : "DEBIT_CARD", arrayList, arrayList2, cardPaymentIntentData, null, Double.valueOf(0.0d), null);
    }

    public void closeBottomSheet() {
        net.one97.paytm.savedPaymentItem.LNd998w lNd998w = this.cOkM2;
        if (lNd998w != null && lNd998w.isAdded()) {
            this.cOkM2.zQo6G();
            this.cOkM2.dismissAllowingStateLoss();
        }
        if (this.sRtu3PUY != null) {
            y2LsG(false);
            this.sRtu3PUY.closeBottomSheet();
            this.sRtu3PUY.hidePaymentsLoader();
            this.sRtu3PUY = null;
            FragmentActivity activity = getActivity();
            if (activity instanceof AJRSavedPaymentActivity) {
                ((AJRSavedPaymentActivity) activity).xnFvJEz();
            }
        }
        DeleteSavedCardBS deleteSavedCardBS = this.ytgMq;
        if (deleteSavedCardBS != null) {
            deleteSavedCardBS.dismiss();
            this.ytgMq.stopAnimation();
            this.ytgMq = null;
        }
    }

    public final void dtqdTx(p778zm.AAnYcst aAnYcst, String str, String str2, TransactionProcessor transactionProcessor) {
        String str3 = "CC".equalsIgnoreCase(aAnYcst.getMPaymentmode()) ? "CREDIT_CARD" : "DEBIT_CARD";
        HashMap<String, String> cardsTranscationParam = PayUtility.getCardsTranscationParam("otp", str3, str, "1", null, false);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            cardsTranscationParam.put("emiType", str3);
        } else {
            cardsTranscationParam.put(PayUtility.EMI_TYPE, str3);
        }
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(str2)) {
            paytmAssistParams.setCardType(str2);
        }
        paytmAssistParams.setPayType(aAnYcst.getMPaymentmode());
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), null, NetworkUrlUtils.addAuthDefaultParams(getContext(), NativeSdkGtmLoader.getProcessTransactionUrl(MerchantBL.getMerchantInstance().getMid())), cardsTranscationParam);
        paymentInstrument.setPayType(aAnYcst.getMPaymentmode());
        if (!TextUtils.isEmpty(str2)) {
            paymentInstrument.setCardType(str2);
        }
        paymentInstrument.setGaVisaPaymentMode("CC".equalsIgnoreCase(aAnYcst.getMPaymentmode()) ? SDKConstants.GA_SAVED_CC : SDKConstants.GA_SAVED_DC);
        paymentInstrument.setGaPaymentMethod("CC".equalsIgnoreCase(aAnYcst.getMPaymentmode()) ? "Credit Card" : "Debit Card");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setEligibleForCoFT(aAnYcst.getIsEligibleForCoft());
        transactionProcessor.setCoFTConsentGiven(true);
        transactionProcessor.setPaymentIntent(cHqesYC(aAnYcst));
        transactionProcessor.startTransaction(null);
    }

    public final /* synthetic */ void eLTtT(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_card_transaction_in_pending_state), 10000L, Integer.valueOf(R.color.pg_background_notice_strong), null);
    }

    public void eeNMl() {
        if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_DELETE_CARD_FAILED, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
        } else if (SavedCardVault.PMALL.equals(this.c7YX1WU9)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_CARD_DELETE_FAILED_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
        }
    }

    @Override // net.one97.paytm.GAJbYy
    public void fdmP9GD(View view, int i10, p778zm.AAnYcst aAnYcst) {
        new net.one97.paytm.savedPaymentItem.AAnYcst(aAnYcst, new C1966RFQ3AA8(view)).show(getChildFragmentManager(), net.one97.paytm.savedPaymentItem.AAnYcst.class.getSimpleName());
    }

    /* JADX INFO: renamed from: gPR8wSDL, reason: merged with bridge method [inline-methods] */
    public final void wfoNLtWI(IJRPaytmDataModel iJRPaytmDataModel) {
        final AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) getActivity();
        if (iJRPaytmDataModel instanceof p778zm.MY3jR) {
            p778zm.MY3jR mY3jR = (p778zm.MY3jR) iJRPaytmDataModel;
            if (mY3jR.getStatus() == null || TextUtils.isEmpty(mY3jR.getStatus())) {
                closeBottomSheet();
                if (aJRSavedPaymentActivity != null) {
                    aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.H8UuVVi
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException {
                            this.njNibPNp.ii763sXT(aJRSavedPaymentActivity);
                        }
                    });
                }
                eeNMl();
                return;
            }
            if (!mY3jR.getStatus().equalsIgnoreCase("success")) {
                eeNMl();
                closeBottomSheet();
                return;
            }
            this.pz7TsV.rxiMtKDl(this.c7YX1WU9);
            if (aJRSavedPaymentActivity != null) {
                aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException {
                        this.njNibPNp.iQdQxA(aJRSavedPaymentActivity);
                    }
                });
            }
            if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_DELETE_CARD_SUCCESSS, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
            } else if (SavedCardVault.PMALL.equals(this.c7YX1WU9)) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_CARD_DELETE_SUCCESS_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
            }
            if (aJRSavedPaymentActivity != null) {
                new SavedCardDeleteFeedbackSheet(aJRSavedPaymentActivity).show(aJRSavedPaymentActivity.getSupportFragmentManager(), SavedCardDeleteFeedbackSheet.class.getSimpleName());
            }
        }
    }

    public final void hKDYFgjB(SavedCardVault savedCardVault) {
        if (!this.unpHX.isAnimating()) {
            yuVF0a(this.unpHX);
        }
        this.nhkrxQ.setVisibility(8);
        this.c7YX1WU9 = savedCardVault;
        DirectPaymentBL.getInstance().setSavedCardVault(savedCardVault);
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SDKConstants.KEY_GTM_PG_MERCHANT_ID_COFT_PENNY_DROP, "PTMCOF38055739190284");
        SavedCardVault savedCardVault2 = this.c7YX1WU9;
        SavedCardVault savedCardVault3 = SavedCardVault.PMALL;
        if (savedCardVault2.equals(savedCardVault3) && !TextUtils.isEmpty(this.jac3rpKK)) {
            strKHUok5hr = this.jac3rpKK;
        }
        if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
            this.ca3iT.setText(R.string.pg_scs_coft_secured_card_msg_ocl_vault);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_HOME, "Home"));
        } else if (savedCardVault3.equals(this.c7YX1WU9)) {
            this.ca3iT.setText(R.string.pg_scs_coft_secured_card_msg_pmall_vault);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_USER_PROFILE_MALL, SDKConstants.GA_EVENT_PG_SCS_USER_PROFILE_MALL, "Home"));
        }
        MerchantBL.getMerchantInstance().setMid(strKHUok5hr);
        this.pz7TsV.rxiMtKDl(this.c7YX1WU9);
    }

    public final void hTBFqFPh(String str) {
        if (getActivity() == null || str == null) {
            return;
        }
        DeleteSavedCardBS deleteSavedCardBS = new DeleteSavedCardBS(str, this);
        this.ytgMq = deleteSavedCardBS;
        deleteSavedCardBS.show(getChildFragmentManager(), DeleteSavedCardBS.class.getSimpleName());
    }

    @Override // p562sd.RFQ3AA8, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) throws IllegalAccessException {
        super.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        if (!isAdded() || isRemoving()) {
            return;
        }
        if (networkCustomError == null || !(networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403)) {
            AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) getActivity();
            if (aJRSavedPaymentActivity != null) {
                new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_request_of_delete_card_failed), 10000L, Integer.valueOf(R.color.pg_background_negative_strong), null);
            }
            eeNMl();
        } else {
            UvR31Td.wtGiK9b(getActivity(), null, null, networkCustomError, false, true);
        }
        closeBottomSheet();
    }

    public final /* synthetic */ void iQdQxA(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_card_successfully_deleted), 10000L, null, null);
    }

    public final /* synthetic */ void ii763sXT(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_request_of_delete_card_failed), 10000L, Integer.valueOf(R.color.pg_background_negative_strong), null);
    }

    /* JADX INFO: renamed from: k5jtefQd, reason: merged with bridge method [inline-methods] */
    public void egPsQi(String str, boolean z10) {
        NativeSDKRepository.INSTANCE.getInstance().getFetchCOFTTokenStatusDetail(str, this.c7YX1WU9.name(), new LNd998w());
    }

    /* JADX INFO: renamed from: kNsovV, reason: merged with bridge method [inline-methods] */
    public void bbm3Ae8Q(Bundle bundle) {
        final AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) getActivity();
        final boolean z10 = false;
        y2LsG(false);
        closeBottomSheet();
        if (aJRSavedPaymentActivity != null) {
            if (bundle != null) {
                try {
                    String string = bundle.getString(SDKConstants.RESPONSE);
                    if (string != null) {
                        JSONObject jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("STATUS");
                        if (!TextUtils.isEmpty(strOptString) && strOptString.equals(TranscationStatus.TXN_SUCCESS.name())) {
                            final String strOptString2 = jSONObject.optString("ORDERID");
                            if (this.kEFka3 == null) {
                                this.kEFka3 = new HashMap();
                            }
                            p778zm.AAnYcst aAnYcst = this.lw3QOa;
                            if (aAnYcst != null) {
                                p778zm.AAnYcst aAnYcstZqnm7T = zqnm7T(aAnYcst);
                                aAnYcstZqnm7T.setProgress(true);
                                aAnYcstZqnm7T.setCardCoft(false);
                                this.kEFka3.put(strOptString2, l67YuttP(this.qLTwSRg, aAnYcstZqnm7T));
                                ArrayList<p778zm.AAnYcst> arrayList = new ArrayList<>(this.fdmP9GD.getMSavedCardList());
                                arrayList.set(this.qLTwSRg, aAnYcstZqnm7T);
                                this.vskcqLTQ.c1pvtY(arrayList, true);
                                this.fdmP9GD.setMSavedCardList(arrayList);
                                new Handler().postDelayed(new Runnable() { // from class: ym.RkdvoZ
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.njNibPNp.ujRx4Hw0(strOptString2);
                                    }
                                }, GTMLoader.pGHyP().r5PETn(SDKConstants.KEY_GTM_PS_COFT_TOKEN_STATUS_DELAY, SFMiYa.ANIM_VIEWPAGER_DELAY));
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, "existing_card_tokenization_request_success"));
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_PAYMMENT_SUCCESS));
                                return;
                            }
                            p778zm.AAnYcst aAnYcst2 = new p778zm.AAnYcst();
                            aAnYcst2.setProgress(true);
                            aAnYcst2.setMCardbin(jSONObject.optString("BIN"));
                            aAnYcst2.setCardCoft(false);
                            aAnYcst2.setEligibleForCoft(false);
                            aAnYcst2.setDisable(false);
                            aAnYcst2.setMBankname(jSONObject.optString("BANKNAME"));
                            if (TextUtils.isEmpty(jSONObject.optString("LASTFOURDIGITS"))) {
                                aAnYcst2.setMCardlastdigit(DirectPaymentBL.getInstance().getLastFour());
                            } else {
                                aAnYcst2.setMCardlastdigit(jSONObject.optString("LASTFOURDIGITS"));
                            }
                            aAnYcst2.setMCardtype(jSONObject.optString(Constants.EXTRA_BANK_SCHEME));
                            aAnYcst2.setTokenStatus(null);
                            aAnYcst2.setMPaymentmode(jSONObject.optString("PAYMENTMODE"));
                            ArrayList<p778zm.AAnYcst> arrayList2 = new ArrayList<>(this.fdmP9GD.getMSavedCardList());
                            this.pz7TsV.lRish();
                            if (zHXKq7(aAnYcst2)) {
                                aAnYcst2.setProgress(true);
                                aAnYcst2.setCardCoft(false);
                                this.kEFka3.put(strOptString2, l67YuttP(this.qLTwSRg, aAnYcst2));
                                arrayList2.set(this.qLTwSRg, aAnYcst2);
                                this.fdmP9GD.setMSavedCardList(arrayList2);
                                this.vskcqLTQ.c1pvtY(arrayList2, true);
                                z10 = true;
                            } else {
                                this.kEFka3.put(strOptString2, l67YuttP(0, aAnYcst2));
                                arrayList2.add(0, aAnYcst2);
                                this.fdmP9GD.setMSavedCardList(arrayList2);
                                this.vskcqLTQ.c1pvtY(arrayList2, true);
                                this.lw3QOa = aAnYcst2;
                                this.qLTwSRg = 0;
                            }
                            if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_HOME, "addnew_card_payment_success", SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
                            } else if (SavedCardVault.PMALL.equals(this.c7YX1WU9)) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_PAMENT_SUCCESS_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
                            }
                            new Handler().postDelayed(new Runnable() { // from class: ym.IMpOqqn
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.njNibPNp.egPsQi(strOptString2, z10);
                                }
                            }, GTMLoader.pGHyP().r5PETn(SDKConstants.KEY_GTM_PS_COFT_TOKEN_STATUS_DELAY, SFMiYa.ANIM_VIEWPAGER_DELAY));
                            return;
                        }
                        if (!TextUtils.isEmpty(strOptString) && strOptString.equals(TranscationStatus.PENDING.name())) {
                            aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.PGzD6265
                                @Override // java.lang.Runnable
                                public final void run() throws IllegalAccessException {
                                    this.njNibPNp.eLTtT(aJRSavedPaymentActivity);
                                }
                            });
                            if (this.lw3QOa != null) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, "existing_card_tokenization_request_success"));
                            }
                            this.lw3QOa = null;
                            return;
                        }
                        if (!TextUtils.isEmpty(strOptString) && strOptString.equals(TranscationStatus.TXN_FAILURE.name())) {
                            aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.AliKj1I
                                @Override // java.lang.Runnable
                                public final void run() throws IllegalAccessException {
                                    this.njNibPNp.xUx1Ru(aJRSavedPaymentActivity);
                                }
                            });
                            if (this.lw3QOa != null) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_PAYMMENT_FAILED));
                            } else {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_NEW_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_PAYMMENT_FAILED));
                            }
                            this.lw3QOa = null;
                            return;
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            aJRSavedPaymentActivity.runOnUiThread(new Runnable() { // from class: ym.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException {
                    this.njNibPNp.b2Rm3GCi(aJRSavedPaymentActivity);
                }
            });
        }
    }

    public JSONObject l67YuttP(int i10, p778zm.AAnYcst aAnYcst) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pos", i10);
            jSONObject.put("savedcard", aAnYcst);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void l9JoL(View view, String str) {
        rVUZ0kT(str);
    }

    public final /* synthetic */ void nixfT0(View view) {
        CoFTConsentBottomSheet.getInstance(Boolean.FALSE, getString(R.string.pg_coft_card_network), null).show(getChildFragmentManager(), (String) null);
    }

    public final void o5jRF() {
        if (getActivity() != null) {
            new AddSavedCardBottomSheet(getActivity(), this).show();
        }
    }

    public GridSelectedBottomSheet oTNo2() {
        return this.sRtu3PUY;
    }

    @Override // net.one97.paytm.nativesdk.savedCardProfile.AddSavedCardBottomSheet.AddCardListener
    public void onAddCardProceed() {
        AJRSavedPaymentActivity aJRSavedPaymentActivity = (AJRSavedPaymentActivity) getActivity();
        if (aJRSavedPaymentActivity != null) {
            aJRSavedPaymentActivity.sRtu3PUY();
            this.sRtu3PUY = GridSelectedBottomSheet.newInstance(DebitCreditCreditCardsView.class.getSimpleName(), getString(R.string.pg_debit_and_credit), null);
            aJRSavedPaymentActivity.getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet, this.sRtu3PUY, GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
            if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_ADD_NEW_CARD_CLICK, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
            } else if (SavedCardVault.PMALL.equals(this.c7YX1WU9)) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_NEW_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_ADD_NEW_CARD_CLICK_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
            }
        }
    }

    @Override // p562sd.RFQ3AA8, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(final IJRPaytmDataModel iJRPaytmDataModel) {
        super.onApiSuccess(iJRPaytmDataModel);
        new Handler().postDelayed(new Runnable() { // from class: ym.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.wfoNLtWI(iJRPaytmDataModel);
            }
        }, GTMLoader.pGHyP().r5PETn(SDKConstants.KEY_GTM_DELAY_DELETE_CARD_API, 2000L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p562sd.RFQ3AA8, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof N1vNRFSd) {
            this.pz7TsV = (N1vNRFSd) activity;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            compoundButton.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            compoundButton.setTypeface(Typeface.DEFAULT);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.delete_card_error_remove_icon) {
            this.dNE3s.setVisibility(8);
        } else if (view.getId() == R.id.paytmAppRadioButton) {
            hKDYFgjB(SavedCardVault.OCL);
        } else if (view.getId() == R.id.mallRadioButton) {
            hKDYFgjB(SavedCardVault.PMALL);
        }
    }

    @Override // p562sd.MY3jR, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.lyt_fragment_savedcards, (ViewGroup) null);
        this.nhkrxQ = (RecyclerView) viewInflate.findViewById(R.id.list_view_saved_cards);
        this.dNE3s = (RelativeLayout) viewInflate.findViewById(R.id.delete_card_error_slider);
        this.bBHqyf = (ImageView) viewInflate.findViewById(R.id.delete_card_error_remove_icon);
        this.zigsCJW = (TextView) viewInflate.findViewById(R.id.delete_card_error_text);
        this.i2VlO = (RelativeLayout) viewInflate.findViewById(R.id.rlSecureCoFT);
        this.unpHX = (LottieAnimationView) viewInflate.findViewById(R.id.ltv_rv_loading);
        this.ca3iT = (TextView) viewInflate.findViewById(R.id.secure_card_msg);
        this.jac3rpKK = GTMLoader.pGHyP().kHUok5hr(SDKConstants.GTM_KEY_PG_SCS_PMALL_PENNYDROP_MID, "");
        int iPIeOLUO0 = GTMLoader.pGHyP().pIeOLUO0(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED, 1);
        if (iPIeOLUO0 == 3 || iPIeOLUO0 == 2) {
            viewInflate.findViewById(R.id.radioGroup).setVisibility(0);
            this.ca3iT.setText(R.string.pg_scs_coft_secured_card_msg_ocl_vault);
            this.aunfN = (RadioButton) viewInflate.findViewById(R.id.paytmAppRadioButton);
            this.lxTJQA = (RadioButton) viewInflate.findViewById(R.id.mallRadioButton);
            this.aunfN.setOnClickListener(this);
            this.lxTJQA.setOnClickListener(this);
            this.aunfN.setOnCheckedChangeListener(this);
            this.lxTJQA.setOnCheckedChangeListener(this);
        } else {
            viewInflate.findViewById(R.id.radioGroup).setVisibility(8);
        }
        aDAs2Wj();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.gzG2nSGx = linearLayoutManager;
        this.nhkrxQ.setLayoutManager(linearLayoutManager);
        this.nhkrxQ.addItemDecoration(new JQAVH(getActivity(), SdkThemeUtils.getDrawable(requireContext(), R.drawable.grid_options_separator), Lx1jI.mTWLV(60.0f, requireContext())));
        AXWzg4r aXWzg4r = new AXWzg4r(getActivity(), this.fdmP9GD.getMSavedCardList(), this);
        this.vskcqLTQ = aXWzg4r;
        aXWzg4r.c1pvtY(this.fdmP9GD.getMSavedCardList(), true);
        this.nhkrxQ.setAdapter(this.vskcqLTQ);
        this.bBHqyf.setOnClickListener(this);
        r3XKhbvb(viewInflate);
        if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_HOME, "Home"));
        }
        return viewInflate;
    }

    @Override // net.one97.paytm.nativesdk.savedCardProfile.DeleteSavedCardBS.DeleteCardListener
    public void onDeleteCardProceed(String str) {
        bPMWP(str);
        if (SavedCardVault.OCL.equals(this.c7YX1WU9)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_HOME, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_DELETE_CARD_REQUEST, SDKConstants.GA_EVENT_PG_SCS_PAYTM_APP));
        } else if (SavedCardVault.PMALL.equals(this.c7YX1WU9)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEventsWithLabel(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_EVENT_PG_SCS_COFT_DELETE_CARD_MALL, SDKConstants.GA_EVENT_PG_SCS_COFT_CARD_DELETE_REQUEST_MALL, SDKConstants.GA_EVENT_PG_SCS_PAYTM_MALL));
        }
    }

    public final void r3XKhbvb(View view) {
        ((TextView) view.findViewById(R.id.txvKnowMore)).setOnClickListener(new View.OnClickListener() { // from class: ym.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.nixfT0(view2);
            }
        });
    }

    @Override // net.one97.paytm.GAJbYy
    public void rCZ0V(p778zm.AAnYcst aAnYcst, int i10) {
        this.lw3QOa = aAnYcst;
        this.qLTwSRg = i10;
        net.one97.paytm.savedPaymentItem.LNd998w lNd998wDxmdhl6 = net.one97.paytm.savedPaymentItem.LNd998w.dxmdhl6(aAnYcst, this);
        this.cOkM2 = lNd998wDxmdhl6;
        if (lNd998wDxmdhl6 != null) {
            lNd998wDxmdhl6.show(getChildFragmentManager(), net.one97.paytm.savedPaymentItem.LNd998w.class.getSimpleName());
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_CARD_SECURE_NOW));
    }

    public void rVUZ0kT(String str) {
        hTBFqFPh(str);
    }

    public final /* synthetic */ void ujRx4Hw0(String str) {
        egPsQi(str, true);
    }

    @Override // net.one97.paytm.GAJbYy
    public void wAaBOFLE(View view, String str) {
        CustomPopUpMenu customPopUpMenu = new CustomPopUpMenu(view.getContext());
        customPopUpMenu.addActionItem(new ActionItem(1, getString(R.string.ps_card_status_in_progress_info, CardEmiUtils.mapChannelName(str))));
        customPopUpMenu.show(view);
    }

    public final /* synthetic */ void xUx1Ru(AJRSavedPaymentActivity aJRSavedPaymentActivity) throws IllegalAccessException {
        new TopSnackbar().showSaveNewCardSnackBar(aJRSavedPaymentActivity.gmzPK, getString(R.string.ps_your_card_is_not_successfully_secured), 10000L, Integer.valueOf(R.color.pg_background_negative_strong), null);
    }

    public void y2LsG(boolean z10) {
        GridSelectedBottomSheet gridSelectedBottomSheet = this.sRtu3PUY;
        if (gridSelectedBottomSheet != null) {
            if (z10) {
                gridSelectedBottomSheet.onTransactionStart();
            } else {
                gridSelectedBottomSheet.onTransactionStop();
            }
        }
    }

    public void yuVF0a(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.setRepeatCount(100);
        lottieAnimationView.playAnimation();
    }

    public void yx4qN1St(IJRDataModel iJRDataModel) {
        DeleteSavedCardBS deleteSavedCardBS = this.ytgMq;
        if (deleteSavedCardBS != null) {
            deleteSavedCardBS.dismiss();
            this.ytgMq = null;
        }
        if (this.vskcqLTQ == null || iJRDataModel == null) {
            return;
        }
        this.fdmP9GD = (p778zm.RFQ3AA8) iJRDataModel;
        closeBottomSheet();
        zLvhw(this.unpHX);
        this.nhkrxQ.setVisibility(0);
        this.i2VlO.setVisibility(0);
        ArrayList<p778zm.AAnYcst> arrayList = new ArrayList<>(this.fdmP9GD.getMSavedCardList());
        boolean z10 = SavedCardVault.PMALL.equals(this.c7YX1WU9) && TextUtils.isEmpty(this.jac3rpKK);
        p778zm.AAnYcst aAnYcst = new p778zm.AAnYcst();
        aAnYcst.setNewCardView(true);
        aAnYcst.setDisable(z10);
        arrayList.add(aAnYcst);
        this.fdmP9GD.setMSavedCardList(arrayList);
        this.vskcqLTQ.c1pvtY(arrayList, this.xnFvJEz);
        this.xnFvJEz = false;
    }

    public final boolean zHXKq7(p778zm.AAnYcst aAnYcst) {
        for (int i10 = 0; i10 < this.fdmP9GD.getMSavedCardList().size(); i10++) {
            p778zm.AAnYcst aAnYcst2 = this.fdmP9GD.getMSavedCardList().get(i10);
            if (!aAnYcst2.getIsNewCardView() && aAnYcst2.getMCardlastdigit().equalsIgnoreCase(aAnYcst.getMCardlastdigit())) {
                this.lw3QOa = aAnYcst2;
                this.qLTwSRg = i10;
                return true;
            }
        }
        return false;
    }

    public void zLvhw(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.pauseAnimation();
        lottieAnimationView.setVisibility(8);
    }

    public p778zm.AAnYcst zqnm7T(p778zm.AAnYcst aAnYcst) {
        p778zm.AAnYcst aAnYcst2 = new p778zm.AAnYcst();
        aAnYcst2.setMCardbin(aAnYcst.getMCardbin());
        aAnYcst2.setEligibleForCoft(aAnYcst.getIsEligibleForCoft());
        aAnYcst2.setMBankname(aAnYcst.getMBankname());
        aAnYcst2.setMCardID(aAnYcst.getMCardID());
        aAnYcst2.setMCardlastdigit(aAnYcst.getMCardlastdigit());
        aAnYcst2.setMCardtype(aAnYcst.getMCardtype());
        aAnYcst2.setTokenStatus(null);
        aAnYcst2.setMPaymentmode(aAnYcst.getMPaymentmode());
        aAnYcst2.setCard2FAStatus(aAnYcst.getCard2FAStatus());
        return aAnYcst2;
    }

    @Override // net.one97.paytm.GAJbYy
    public void e6J7pX(p778zm.AAnYcst aAnYcst, String str) {
        dtqdTx(aAnYcst, aAnYcst.getMCardID() + gVZkz.uOyUMpAF + str + "|", aAnYcst.getMCardtype(), new TransactionProcessor(getContext(), new MY3jR()));
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.GA_COFT_CARD_PROFILE_SCREEN, SDKConstants.GA_COFT_CARD_PROFILE_EVENT_CATEGORY_EXISTING_CARD, SDKConstants.GA_CARD_PROFILE_EVENT_ACTION_EXISTING_AFTER_CVV));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PaytmSDKCallbackListener {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public Context getBaseContext(Context context) {
            return RFQ3AA8.this.getActivity();
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void networkError() {
            RFQ3AA8.this.closeBottomSheet();
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void onBackPressedCancelTransaction() {
            RFQ3AA8.this.aIDER(null);
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void onSessionExpire(CustomVolleyError customVolleyError) {
            NetworkCustomError networkCustomError;
            if (customVolleyError != null) {
                networkCustomError = new NetworkCustomError(customVolleyError.getErrorMsg());
                networkCustomError.setUrl(customVolleyError.getUrl());
                NetworkResponse networkResponse = customVolleyError.networkResponse;
                if (networkResponse != null) {
                    networkCustomError.setStatusCode(networkResponse.statusCode);
                } else {
                    networkCustomError.setStatusCode(401);
                }
            } else {
                networkCustomError = new NetworkCustomError(String.valueOf(401));
                networkCustomError.setStatusCode(401);
            }
            UvR31Td.wtGiK9b(RFQ3AA8.this.getActivity(), null, null, networkCustomError, false, true);
            RFQ3AA8.this.closeBottomSheet();
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void onTransactionCancel(String str) {
            RFQ3AA8.this.closeBottomSheet();
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void onTransactionResponse(Bundle bundle) {
            RFQ3AA8.this.aIDER(bundle);
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void performGAOperation(Map map) {
            try {
                map.put("user_id", p497q7.LNd998w.gOqrBax(RFQ3AA8.this.getActivity()));
                net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, RFQ3AA8.this.getActivity());
            } catch (Exception unused) {
            }
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void onBackPressedFinish() {
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void logCrashAnalytics(String str, String str2) {
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void openScreenViaDeeplink(Context context, String str) {
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void logException(String str, String str2, Throwable th2) {
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
        public void logHawkEyeEvents(String str, String str2, String str3, int i10, String str4, String str5, String str6, Context context) {
        }
    }
}
