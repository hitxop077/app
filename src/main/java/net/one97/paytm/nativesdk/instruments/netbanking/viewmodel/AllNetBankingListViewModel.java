package net.one97.paytm.nativesdk.instruments.netbanking.viewmodel;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableInt;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.Body;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NbPayOption;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AllNetBankingListViewModel extends BaseViewModel implements Response.Listener, Response.ErrorListener {
    private static final String TAG = "net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel";
    public ObservableInt cancelTextVisibility;
    private boolean isEmiBanks;
    private boolean isMandateBanks;
    private PayChannelOptions lastSelectedChannel;
    private NetBankingProviderListner listener;
    private Context mContext;
    public ObservableInt netbakingRecyclerVisiblity;
    private String payMode;
    public ObservableInt progressBarVisiblity;
    public ObservableInt searchBarVisiblity;
    private String selectedChannelCode;
    private SelectedInstrument selectedInstrument;

    public AllNetBankingListViewModel(final Context context, boolean z10, boolean z11, final NetBankingProviderListner netBankingProviderListner, BaseViewActions baseViewActions) {
        super(context, baseViewActions);
        this.progressBarVisiblity = new ObservableInt();
        this.netbakingRecyclerVisiblity = new ObservableInt();
        this.searchBarVisiblity = new ObservableInt();
        this.cancelTextVisibility = new ObservableInt(8);
        this.mContext = context;
        this.isEmiBanks = z10;
        this.isMandateBanks = z11;
        this.listener = netBankingProviderListner;
        this.netbakingRecyclerVisiblity.set(8);
        this.searchBarVisiblity.set(8);
        setPaySecurelyText();
        if (this.isEmiBanks) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel.1
                @Override // java.lang.Runnable
                public void run() {
                    NbPayOption nbPayOption;
                    PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.EMI);
                    if (instrument == null || instrument.getPayChannelOptions() == null || instrument.getPayChannelOptions().size() <= 0) {
                        nbPayOption = null;
                    } else {
                        nbPayOption = (NbPayOption) new Gson().fromJson(new Gson().toJson(instrument), NbPayOption.class);
                    }
                    AllNetBankingListViewModel.this.setProceedBtnText(context.getString(R.string.pg_proceed));
                    AllNetBankingListViewModel.this.setPaySecurelyText();
                    AllNetBankingListViewModel.this.progressBarVisiblity.set(8);
                    AllNetBankingListViewModel.this.netbakingRecyclerVisiblity.set(0);
                    AllNetBankingListViewModel.this.searchBarVisiblity.set(0);
                    netBankingProviderListner.onNetBankingListReceived(nbPayOption);
                }
            });
        } else if (this.isMandateBanks) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel.2
                @Override // java.lang.Runnable
                public void run() {
                    NbPayOption nbPayOption;
                    PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.BANK_MANDATE);
                    if (instrument == null || instrument.getPayChannelOptions() == null || instrument.getPayChannelOptions().size() <= 0) {
                        nbPayOption = null;
                    } else {
                        nbPayOption = (NbPayOption) new Gson().fromJson(new Gson().toJson(instrument), NbPayOption.class);
                    }
                    if (nbPayOption != null) {
                        nbPayOption.setPayChannelOptions(SDKUtils.getBankMandatePayChannelOptions(nbPayOption.getPayChannelOptions()));
                    }
                    AllNetBankingListViewModel.this.progressBarVisiblity.set(8);
                    AllNetBankingListViewModel.this.netbakingRecyclerVisiblity.set(0);
                    AllNetBankingListViewModel.this.searchBarVisiblity.set(0);
                    netBankingProviderListner.onNetBankingListReceived(nbPayOption);
                }
            });
        } else {
            callNBAPI();
        }
    }

    private void callNBAPI() {
        if (ApiSession.getInstance().getNetbankingResponse() != null) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel.3
                @Override // java.lang.Runnable
                public void run() {
                    AllNetBankingListViewModel.this.onResponse(ApiSession.getInstance().getNetbankingResponse());
                }
            });
        } else {
            NativeSDKRepository.INSTANCE.getInstance().fetchNBDetails(("ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getSelectedPaymentMode()) && DirectPaymentBL.getInstance().isWalletChecked()) ? "ADD_MONEY" : "MERCHANT", new NativeSDKRepository.Callback<NBResponse>() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel.4
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, NBResponse nBResponse) {
                    if (volleyError instanceof CustomVolleyError) {
                        CustomVolleyError customVolleyError = (CustomVolleyError) volleyError;
                        if (customVolleyError.getUrl().contains(NativeSdkGtmLoader.getNBList(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()))) {
                            AllNetBankingListViewModel.this.listener.onNetBankingListReceived(null);
                        }
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, customVolleyError.getUrl(), customVolleyError.getUrl()));
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(NBResponse nBResponse) {
                    AllNetBankingListViewModel.this.onResponse(nBResponse);
                }
            });
        }
    }

    private void goForTransaction(View view) {
        if (checkValidatePromoText()) {
            return;
        }
        HashMap<String, String> nBTranscationParam = PayUtility.getNBTranscationParam(this.payMode, this.selectedChannelCode);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), nBTranscationParam);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_NETBANKING);
        new TransactionProcessor(this.mContext, "Net banking", paymentInstrument).startTransaction(view);
    }

    public static void loadImage(ImageView imageView, String str) {
        LogUtility.d(TAG, "Image - " + str);
        VVpVRy.zPJpxWz(imageView.getContext()).pIeOLUO0(str).oFBLnx7(imageView);
    }

    private void setProceedButtonTextfromMap(String str, String str2) {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setProceedBtnText(SDKUtility.setTextFromMerchantConfigMap(str, str2));
        } else {
            setProceedBtnText(str2);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(this.selectedChannelCode);
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.NET_BANKING.name(), null, arrayList, null, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(PaymentCalcUtils.getDiffAmount() + "");
        paymentOption.setPayMethod(PayMethodType.NET_BANKING.name());
        paymentOption.setBankCode(this.selectedChannelCode);
        paymentOption.setIssuingBank(this.selectedChannelCode);
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
        goForTransaction(null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.NET_BANKING.name();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        return (this.isMandateBanks || this.isEmiBanks || this.selectedChannelCode == null) ? false : true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isOfferFetchAble() {
        return (this.isMandateBanks || this.isEmiBanks || this.selectedChannelCode == null) ? false : true;
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        if (volleyError instanceof CustomVolleyError) {
            CustomVolleyError customVolleyError = (CustomVolleyError) volleyError;
            if (customVolleyError.getUrl().contains(NativeSdkGtmLoader.getNBList(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()))) {
                this.listener.onNetBankingListReceived(null);
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.API_TIME_OUT, customVolleyError.getUrl(), customVolleyError.getUrl()));
        }
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        if (obj instanceof NBResponse) {
            this.progressBarVisiblity.set(8);
            this.netbakingRecyclerVisiblity.set(0);
            this.searchBarVisiblity.set(0);
            NBResponse nBResponse = (NBResponse) obj;
            ApiSession.getInstance().setNetbankingResponse(nBResponse);
            Body body = nBResponse.getBody();
            if (body == null || body.getNbPayOption() == null || body.getNbPayOption().getPayChannelOptions() == null || body.getNbPayOption().getPayChannelOptions().size() <= 0) {
                this.listener.onNetBankingListReceived(null);
            } else {
                this.listener.onNetBankingListReceived(body.getNbPayOption());
            }
        }
    }

    public void setPayMode(String str) {
        this.payMode = str;
    }

    public void setSelectedInstrument(PayChannelOptions payChannelOptions) {
        if (payChannelOptions == null || this.lastSelectedChannel == payChannelOptions) {
            return;
        }
        SelectedInstrument selectedInstrument = new SelectedInstrument();
        this.selectedInstrument = selectedInstrument;
        selectedInstrument.setPrimaryName(SDKConstants.NET_BANKING);
        this.selectedInstrument.setSecondaryName(payChannelOptions.getChannelNameRegional());
        this.selectedInstrument.setBaseViewModel(this);
        this.selectedChannelCode = payChannelOptions.getChannelCode();
        DirectPaymentBL.getInstance().setSelectedInstrument(this.selectedInstrument);
        this.lastSelectedChannel = payChannelOptions;
        setProceedBtnText(null);
        setPaySecurelyText();
        setSelected(true);
        if (this.isMandateBanks) {
            DirectPaymentBL.getInstance().setSelectedMandateBank(payChannelOptions.getChannelCode());
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }
}
