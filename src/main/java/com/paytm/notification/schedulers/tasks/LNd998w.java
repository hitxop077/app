package com.paytm.notification.schedulers.tasks;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.notification.models.response.PushNotificationResponse;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final void eszJ2B0a(Context context, String httpRequest, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        new CJRCommonNetworkCallBuilder().addJsonNetworkCallData(httpRequest).setContext(context).setScreenName("NotificationWorker").setVerticalId(CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK).setModel(new PushNotificationResponse(null, null, null, null, 15, null)).setPaytmCommonApiListener(paytmCommonApiListener).build().performNetworkRequest();
    }
}
