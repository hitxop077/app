package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.Context;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"net/one97/paytm/nativesdk/Utils/UpiUtils$proceedWithUPIOnboarding$1$upiIntentEventListener$1", "Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", H5BroadcastPlugin.KEY_EVENT_DATA, "", "onStatusReceived", "(Lcom/paytm/eventflux/sdk/GU39Hcg;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiUtils$proceedWithUPIOnboarding$1$upiIntentEventListener$1 implements PGUpiEventListener {
    final /* synthetic */ Context $context;

    public UpiUtils$proceedWithUPIOnboarding$1$upiIntentEventListener$1(Context context) {
        this.$context = context;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener
    public void onStatusReceived(com.paytm.eventflux.sdk.GU39Hcg eventData) {
        new Gson().toJson(eventData);
        try {
            int i10 = UpiUtils.isUpiProfileCreated() ? 1139 : SDKConstants.REQUEST_CODE_UPI_ONBOARDING;
            UpiProfileEventFluxModel upiProfileEventFluxModel = eventData instanceof UpiProfileEventFluxModel ? (UpiProfileEventFluxModel) eventData : null;
            int i11 = 0;
            if (upiProfileEventFluxModel != null) {
                final Context context = this.$context;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.RkdvoZ
                        @Override // java.lang.Runnable
                        public final void run() {
                            SDKUtility.bringPgPageToFront(context);
                        }
                    });
                }
                ProfileState profileState = upiProfileEventFluxModel.getProfileState();
                if (profileState instanceof ProfileState.BankAccountAdded) {
                    ProfileState profileState2 = upiProfileEventFluxModel.getProfileState();
                    Intrinsics.checkNotNull(profileState2, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.ProfileState.BankAccountAdded");
                    if (((ProfileState.BankAccountAdded) profileState2).getValue()) {
                        i11 = -1;
                    }
                } else if (profileState instanceof ProfileState.UpiCreditCardAdded) {
                    ProfileState profileState3 = upiProfileEventFluxModel.getProfileState();
                    Intrinsics.checkNotNull(profileState3, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.ProfileState.UpiCreditCardAdded");
                    if (((ProfileState.UpiCreditCardAdded) profileState3).getValue()) {
                        i11 = -1;
                    }
                }
            }
            Context context2 = this.$context;
            BaseActivity baseActivity = context2 instanceof BaseActivity ? (BaseActivity) context2 : null;
            if (baseActivity != null) {
                baseActivity.resultFromActivity(i10, i11, null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
