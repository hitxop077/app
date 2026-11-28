package net.one97.paytm.nativesdk.orflow.promo.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"net/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "onSuccess", "", "onError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1 implements PaytmSDKRequestClient.ApplyAnotherOfferListener {
    final /* synthetic */ PromoPayOptionsBottomSheet this$0;

    public PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        this.this$0 = promoPayOptionsBottomSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$3$lambda$2(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        Context context = promoPayOptionsBottomSheet.getContext();
        promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_default_promo_payoption_error_msg) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$1$lambda$0(PromoPayOptionsBottomSheet promoPayOptionsBottomSheet) {
        Context context = promoPayOptionsBottomSheet.getContext();
        promoPayOptionsBottomSheet.onPromoCodeRemoved(context != null ? context.getString(R.string.pg_default_promo_payoption_error_msg) : null);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
    public void onError(PaytmSDKRequestClient.ApiResponseError error) {
        if (this.this$0.getContext() != null) {
            final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = this.this$0;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1.onError$lambda$3$lambda$2(promoPayOptionsBottomSheet);
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
    public void onSuccess() {
        if (this.this$0.getContext() != null) {
            final PromoPayOptionsBottomSheet promoPayOptionsBottomSheet = this.this$0;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.Gyx10a
                @Override // java.lang.Runnable
                public final void run() {
                    PromoPayOptionsBottomSheet$checkBalanceObserver$1$onChanged$1.onSuccess$lambda$1$lambda$0(promoPayOptionsBottomSheet);
                }
            });
        }
    }
}
