package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5AuthDataProvider implements PhoenixAuthProvider {
    /* JADX INFO: Access modifiers changed from: private */
    public PaytmCommonApiListener createCallbackForSignOutAPI(Activity activity, String str) {
        return new AnonymousClass1(str, activity);
    }

    public static /* synthetic */ void eszJ2B0a(JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(activity, "paytmmp://login?screen=signOutLogin", null);
    }

    private void showPopUp(final Activity activity) {
        final JmXmcSi jmXmcSi = new JmXmcSi(activity);
        jmXmcSi.setTitle("Session Time Out");
        jmXmcSi.zDWsfFRp("You've been logged out of Paytm. Don't worry, just login again to continue");
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, "OK", new View.OnClickListener() { // from class: net.one97.paytm.phoenix.provider.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                H5AuthDataProvider.eszJ2B0a(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthProvider
    public Intent login(Activity activity, HashMap<String, Object> map) {
        if (activity != null) {
            return new Intent(activity, (Class<?>) AJRAuthActivity.class);
        }
        return null;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthProvider
    public boolean logout(Activity activity, HashMap<String, Object> map) {
        Object obj;
        if (activity == null) {
            return false;
        }
        OauthModule.osx7Pl0E(null, createCallbackForSignOutAPI(activity, (map == null || !map.containsKey("aId") || (obj = map.get("aId")) == null) ? "" : obj.toString()), Boolean.FALSE);
        return true;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthProvider
    public boolean logoutAllDevices(Activity activity, HashMap<String, Object> map) {
        if (activity == null) {
            return false;
        }
        O0DWnU.eszJ2B0a.q1ORKN(p497q7.Lx1jI.iQPti(activity));
        p227hc.LNd998w.jAM6dcNA(activity);
        OauthModule.ivfTYNl();
        return true;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthProvider
    public PhoenixAuthProvider.AuthData provideAuthToken(Activity activity) {
        if (activity != null) {
            return new PhoenixAuthProvider.AuthData(UjGBKKw.uTIfLNK0(activity), UjGBKKw.oZ7qYn(activity), net.one97.paytm.utils.O0DWnU.rjljd6i(activity));
        }
        return null;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthProvider
    public boolean sessionExpired(Activity activity, HashMap<String, Object> map) {
        if (activity == null) {
            return false;
        }
        p227hc.LNd998w.jAM6dcNA(activity);
        if (!map.containsKey("isShowSessionExpirePopUp")) {
            return true;
        }
        showPopUp(activity);
        return true;
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.H5AuthDataProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public class AnonymousClass1 implements PaytmCommonApiListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$finalAID;

        public AnonymousClass1(String str, Activity activity) {
            this.val$finalAID = str;
            this.val$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleErrorCode$0(Activity activity, String str, DialogInterface dialogInterface, int i10) {
            OauthModule.osx7Pl0E(null, H5AuthDataProvider.this.createCallbackForSignOutAPI(activity, str), Boolean.FALSE);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("paytm_logout_bridge_invoked", "", "logout_api_failure", "statusCode:" + i10, "", 200, CJRCommonNetworkCall.VerticalId.AUTH.name(), this.val$finalAID, ""));
            if (i10 == 400) {
                p227hc.LNd998w.jAM6dcNA(this.val$activity);
                return;
            }
            Activity activity = this.val$activity;
            String string = activity.getString(R.string.error_4XX_title);
            String string2 = this.val$activity.getString(R.string.error_4XX_text);
            final Activity activity2 = this.val$activity;
            final String str = this.val$finalAID;
            OAuthUtils.gOqrBax(activity, string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.phoenix.provider.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.njNibPNp.lambda$handleErrorCode$0(activity2, str, dialogInterface, i11);
                }
            }, new DialogInterface.OnCancelListener() { // from class: net.one97.paytm.phoenix.provider.RFQ3AA8
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    H5AuthDataProvider.AnonymousClass1.aXYSYCVY(dialogInterface);
                }
            });
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("paytm_logout_bridge_invoked", "", "logout_api_success", "", "", 200, CJRCommonNetworkCall.VerticalId.AUTH.name(), this.val$finalAID, ""));
            p227hc.LNd998w.jAM6dcNA(this.val$activity);
        }

        public static /* synthetic */ void aXYSYCVY(DialogInterface dialogInterface) {
        }
    }
}
