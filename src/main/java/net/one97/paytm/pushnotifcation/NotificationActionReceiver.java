package net.one97.paytm.pushnotifcation;

import Bi.LNd998w;
import C6.AAnYcst;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.notification.PaytmNotificationReceiver;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.PushMessage;
import java.util.Objects;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.paytm.notification.NotificationDeeplinkHandler;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.ZnYtB8l;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NotificationActionReceiver extends PaytmNotificationReceiver {
    public NotificationDeeplinkHandler eszJ2B0a;

    @Override // com.paytm.notification.PaytmNotificationReceiver
    public void dUI84(Context context, PushMessage pushMessage) {
        mTWLV().osx7Pl0E(context.getApplicationContext(), new p450ol.MY3jR(pushMessage));
        LNd998w.eszJ2B0a.mTWLV(LNd998w.MY3jR.NOTIFICATION);
        if (pushMessage.getBundle() != null) {
            String strValueOf = String.valueOf(pushMessage.getBundle().get("url"));
            if (!TextUtils.isEmpty(strValueOf) && strValueOf.contains("featuretype=getpendingrequests")) {
                CJRJarvisApplication.getAppContext().setShowCollectPopup(false);
            } else {
                if (TextUtils.isEmpty(strValueOf) || !strValueOf.contains("paytmmp://upi_mandate_landing")) {
                    return;
                }
                CJRJarvisApplication.getAppContext().setShowCollectPopup(false);
            }
        }
    }

    @Override // com.paytm.notification.PaytmNotificationReceiver
    public void ivfTYNl(Context context, PushMessage pushMessage) {
        super.ivfTYNl(context, pushMessage);
        if (pushMessage.getBundle() != null) {
            String strValueOf = String.valueOf(pushMessage.getBundle().get("url"));
            if (!TextUtils.isEmpty(strValueOf) && strValueOf.contains("featuretype=getpendingrequests")) {
                new Lx1jI(-1, "", "").z3luKc("");
                if (CJRJarvisApplication.getAppContext().getIsMainActivityCreated()) {
                    rJCQt16();
                }
            } else if (!TextUtils.isEmpty(strValueOf) && strValueOf.contains("paytmmp://upi_mandate_landing") && CJRJarvisApplication.getAppContext().getIsMainActivityCreated()) {
                rJCQt16();
            }
            Bundle bundle = pushMessage.getBundle();
            String string = bundle.getString("deeplinkInvokeConfig");
            if (string != null) {
                PaytmDebugDeeplinkHandler.eszJ2B0a.eTQUrp(context, string, PaytmDebugDeeplinkHandler.MY3jR.NOTIFICATION_RECEIVED);
            }
            bundle.toString();
            if (bundle.getString("enable_churned_timer") != null) {
                bundle.toString();
                if (Objects.equals(bundle.getString("enable_churned_timer"), "enable")) {
                    if (context != null) {
                        bundle.toString();
                        net.one97.paytm.home.LNd998w.eszJ2B0a.eTQUrp(context);
                    }
                } else if (Objects.equals(bundle.getString("enable_churned_timer"), "disable") && context != null) {
                    bundle.toString();
                    net.one97.paytm.home.LNd998w.eszJ2B0a.ivfTYNl(context);
                }
            }
            if (bundle.getString("update_app_icon_to") != null) {
                bundle.toString();
                String string2 = bundle.getString("update_app_icon_to");
                if (context == null || TextUtils.isEmpty(string2)) {
                    return;
                }
                bundle.toString();
                net.one97.paytm.home.LNd998w.eszJ2B0a.dUI84(context, string2, true);
            }
        }
    }

    public final NotificationDeeplinkHandler mTWLV() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new NotificationDeeplinkHandler();
        }
        return this.eszJ2B0a;
    }

    public final void rJCQt16() {
        if (!p480pl.MY3jR.oZ7qYn()) {
            CJRJarvisApplication.getAppContext().setShowCollectPopup(true);
            ZnYtB8l.dUI84();
        } else {
            if (AAnYcst.mTWLV(CJRJarvisApplication.getAppContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g("disable_lighter_api_call_push", false, false)) {
                return;
            }
            CJRJarvisApplication.getAppContext().setShowCollectPopup(true);
            ZnYtB8l.dUI84();
        }
    }

    @Override // com.paytm.notification.PaytmNotificationReceiver
    public void uTIfLNK0(Context context, PushMessage pushMessage) {
        if (pushMessage == null || pushMessage.getBundle() == null) {
            return;
        }
        pushMessage.toString();
        if ("true".equalsIgnoreCase(pushMessage.getBundle().getString(SFMiYa.OAUTH_EXTRA_REFRESH_OAUTH_CONTEXT))) {
            yxejkub(context);
        }
    }

    public final void yxejkub(Context context) {
        OauthModule.rjljd6i(new MY3jR(context), "DEFAULT,USERID,USER_TYPE,USER_ATTRIBUTE,password_status,kyc_state,enc_user_id,psp_deb_info,external_user_id_b62");
    }

    @Override // com.paytm.notification.PaytmNotificationReceiver
    public void zDWsfFRp(Context context, Buttons buttons) {
        super.zDWsfFRp(context, buttons);
        if (context != null) {
            String type = buttons.getType();
            String value = buttons.getValue();
            if (buttons.getExtraInfo() == null || buttons.getExtraInfo().getUrl() == null) {
                if (!type.equals("deep_link") || value.trim().length() == 0) {
                    return;
                }
                mTWLV().ivfTYNl(context.getApplicationContext(), value);
                return;
            }
            String string = buttons.getExtraInfo().getHttpRequest() != null ? buttons.getExtraInfo().getHttpRequest().toString() : null;
            Bundle bundle = new Bundle();
            bundle.putString("httpRequest", string);
            bundle.putBoolean(SFMiYa.KEY_DEEPLINK_IS_INTERNAL, true);
            Gyx10a.eszJ2B0a.rjljd6i(context, buttons.getExtraInfo().getUrl(), bundle);
        }
    }

    @Override // com.paytm.notification.PaytmNotificationReceiver
    public void osx7Pl0E(Context context, PushMessage pushMessage) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRUserInfoV2) {
                PGzD6265.fk0tr((CJRUserInfoV2) iJRPaytmDataModel, this.njNibPNp);
                aedbszp.MY3jR.aXYSYCVY(this.njNibPNp).zDWsfFRp(new Intent(SFMiYa.ACTION_REFRESH_PSA));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }
}
