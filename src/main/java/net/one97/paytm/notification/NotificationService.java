package net.one97.paytm.notification;

import Ac.HicDZW;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerLib;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.PushMessage;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.utils.CPitRVD;
import p381mc.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NotificationService extends PaytmNotificationService {
    public boolean vo5p9AUA = false;

    @Override // com.paytm.notification.fcm.PaytmNotificationService, com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (remoteMessage.qLLw0g().containsKey("af-uinstall-tracking")) {
            return;
        }
        if (remoteMessage.qLLw0g().containsKey("sendbird")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("remote_message", remoteMessage);
            Gyx10a.eszJ2B0a.rjljd6i(this, ChatDeepLinkHandler.eszJ2B0a.oyaOvpOs(), bundle);
        } else {
            H8UuVVi h8UuVVi = H8UuVVi.eszJ2B0a;
            if (h8UuVVi.aXYSYCVY(remoteMessage)) {
                h8UuVVi.eszJ2B0a(getApplicationContext(), remoteMessage);
            } else {
                try {
                    if (remoteMessage.qLLw0g() != null && !remoteMessage.qLLw0g().isEmpty()) {
                        PushMessage pushMessageEszJ2B0a = p100d6.LNd998w.eszJ2B0a.eszJ2B0a(remoteMessage.qLLw0g());
                        if (pushMessageEszJ2B0a != null && pushMessageEszJ2B0a.getNotification() != null && pushMessageEszJ2B0a.getNotification().getExtras() != null) {
                            pushMessageEszJ2B0a.getNotification().getExtras().get("type").toString();
                        }
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    HicDZW.zDWsfFRp(e10);
                }
                super.onMessageReceived(remoteMessage);
            }
        }
        p497q7.LNd998w.rE2D9ww(getApplicationContext());
        Bi.LNd998w lNd998w = Bi.LNd998w.eszJ2B0a;
        lNd998w.mTWLV(Bi.LNd998w.MY3jR.NOTIFICATION);
        lNd998w.qLLw0g(getApplicationContext(), "notification", System.currentTimeMillis() - jCurrentTimeMillis, 0L, false);
    }

    @Override // com.paytm.notification.fcm.PaytmNotificationService, com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        final C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(this);
        if (TextUtils.isEmpty(aAnYcstEszJ2B0a.bsO5Vo("appsflyer_fcm_token", "", false))) {
            FirebaseMessaging.yxejkub().jAM6dcNA().oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.notification.LNd998w
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.eszJ2B0a.oyaOvpOs(aAnYcstEszJ2B0a, (String) obj);
                }
            });
        }
    }

    public final /* synthetic */ void oyaOvpOs(C6.AAnYcst aAnYcst, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aAnYcst.wtGiK9b("appsflyer_fcm_token", str, false);
        AppsFlyerLib.getInstance().updateServerUninstallToken(this, str);
    }
}
