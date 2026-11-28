package net.one97.paytm.nativesdk.instruments;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/paytm/nativesdk/instruments/PGBaseView$registerWalletEventFlux$subscriber$1", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "onStatusReceived", "", "payload", "Lnet/one97/paytm/eventflux/model/KYCDataUpdateModel;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGBaseView$registerWalletEventFlux$subscriber$1 implements OnWalletReactivationListener {
    final /* synthetic */ OnWalletReactivationInternalListener $onWalletReactivationInternalListener;
    final /* synthetic */ PGBaseView this$0;

    public PGBaseView$registerWalletEventFlux$subscriber$1(PGBaseView pGBaseView, OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        this.this$0 = pGBaseView;
        this.$onWalletReactivationInternalListener = onWalletReactivationInternalListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatusReceived$lambda$0(KYCDataUpdateModel kYCDataUpdateModel, PGBaseView pGBaseView, OnWalletReactivationInternalListener onWalletReactivationInternalListener) {
        if (kYCDataUpdateModel.getStatus()) {
            pGBaseView.bringPgPageToFrontInternal();
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_SUCCESS, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
            Intent intent = new Intent();
            intent.setAction(SDKConstants.ACTIVATE_WALLET_H5_SUCCESS);
            aedbszp.MY3jR.aXYSYCVY(pGBaseView.context).ivfTYNl(intent);
            onWalletReactivationInternalListener.onStatusReceived(true);
            DirectPaymentBL.getInstance().setIsReactivated(true);
        } else {
            if (DirectPaymentBL.getInstance().isWalletOnly()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable() + " isWalletOnly"));
                pGBaseView.bringPgPageToFrontInternal();
                return;
            }
            pGBaseView.bringPgPageToFrontInternal();
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_FAILURE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
            Intent intent2 = new Intent();
            intent2.setAction(SDKConstants.DESELECT_WALLET_H5_FAILED);
            aedbszp.MY3jR.aXYSYCVY(pGBaseView.context).ivfTYNl(intent2);
            DirectPaymentBL.getInstance().setIsReactivated(false);
            DirectPaymentBL.getInstance().setShouldContinueReactivation(false);
            onWalletReactivationInternalListener.onStatusReceived(false);
        }
        IDClkQ0 subscribeJob = pGBaseView.getSubscribeJob();
        if (subscribeJob != null) {
            subscribeJob.dUI84(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener
    public void onStatusReceived(final KYCDataUpdateModel payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        payload.getStatus();
        if (this.this$0.getIsEventReceived()) {
            return;
        }
        this.this$0.setEventReceived(true);
        Handler handler = new Handler(Looper.getMainLooper());
        final PGBaseView pGBaseView = this.this$0;
        final OnWalletReactivationInternalListener onWalletReactivationInternalListener = this.$onWalletReactivationInternalListener;
        handler.post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                PGBaseView$registerWalletEventFlux$subscriber$1.onStatusReceived$lambda$0(payload, pGBaseView, onWalletReactivationInternalListener);
            }
        });
    }
}
