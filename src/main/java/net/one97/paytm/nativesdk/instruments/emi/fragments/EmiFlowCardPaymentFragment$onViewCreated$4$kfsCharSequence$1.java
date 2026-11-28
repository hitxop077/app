package net.one97.paytm.nativesdk.instruments.emi.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.WebViewActivity;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment$onViewCreated$4$kfsCharSequence$1", "Lnet/one97/paytm/nativesdk/common/listeners/OnKfsClickListener;", "onKfsClicked", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiFlowCardPaymentFragment$onViewCreated$4$kfsCharSequence$1 implements OnKfsClickListener {
    final /* synthetic */ String $loanAmountIncludingPcf;
    final /* synthetic */ boolean $showLendingConsent;
    final /* synthetic */ EmiFlowCardPaymentFragment this$0;

    public EmiFlowCardPaymentFragment$onViewCreated$4$kfsCharSequence$1(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment, String str, boolean z10) {
        this.this$0 = emiFlowCardPaymentFragment;
        this.$loanAmountIncludingPcf = str;
        this.$showLendingConsent = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onKfsClicked$lambda$1(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment) {
        if (emiFlowCardPaymentFragment.getContext() != null) {
            EmiViewModel emiViewModel = emiFlowCardPaymentFragment.emiViewModel;
            Intrinsics.checkNotNull(emiViewModel);
            emiViewModel.updateProceedButtonState(false);
            emiFlowCardPaymentFragment.isKfsShown = true;
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener
    public void onKfsClicked() {
        if (this.this$0.getContext() != null) {
            try {
                String mid = MerchantBL.getMerchantInstance().getMid();
                EmiViewModel emiViewModel = this.this$0.emiViewModel;
                Intrinsics.checkNotNull(emiViewModel);
                String emiChannelCode = emiViewModel.getEmiChannelCode();
                EmiDetailsModel emiDetailsModel = this.this$0.emiDetailsModel;
                Intrinsics.checkNotNull(emiDetailsModel);
                String strValueOf = String.valueOf(emiDetailsModel.getInterval());
                String str = this.$loanAmountIncludingPcf;
                String currentTokenType = SDKUtils.getCurrentTokenType();
                String currentToken = SDKUtils.getCurrentToken();
                EmiDetailsModel emiDetailsModel2 = this.this$0.emiDetailsModel;
                Intrinsics.checkNotNull(emiDetailsModel2);
                String strCreateKfsRequestBody = APIReqtGenerator.createKfsRequestBody(mid, emiChannelCode, strValueOf, str, currentTokenType, currentToken, AmountFormatUtils.priceWithDecimal(emiDetailsModel2.getTotalInterest()), this.$showLendingConsent);
                Intent intent = new Intent(this.this$0.getContext(), (Class<?>) WebViewActivity.class);
                intent.putExtra(Constants.WEB_URL, NativeSdkGtmLoader.getKfsUrl());
                intent.putExtra(WebViewActivity.POST_DATA, strCreateKfsRequestBody);
                intent.putExtra("show_cross_button", true);
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNull(context);
                context.startActivity(intent);
                Handler handler = new Handler(Looper.getMainLooper());
                final EmiFlowCardPaymentFragment emiFlowCardPaymentFragment = this.this$0;
                handler.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.fragments.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        EmiFlowCardPaymentFragment$onViewCreated$4$kfsCharSequence$1.onKfsClicked$lambda$1(emiFlowCardPaymentFragment);
                    }
                }, 1000L);
            } catch (UnsupportedEncodingException e10) {
                LogUtility.printStackTrace("EmiFlowCardPaymentFragment", e10);
                EmiViewModel emiViewModel2 = this.this$0.emiViewModel;
                Intrinsics.checkNotNull(emiViewModel2);
                emiViewModel2.updateProceedButtonState(false);
                this.this$0.isKfsShown = true;
            }
        }
    }
}
