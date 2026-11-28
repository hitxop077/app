package com.paytm.notification.carousel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.PushMessage;
import com.paytm.paicommon.JmXmcSi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/paytm/notification/carousel/PaytmCarouselNavigationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "eszJ2B0a", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCarouselNavigationReceiver extends BroadcastReceiver {
    public static final void aXYSYCVY(int i10, int i11, boolean z10, String str) {
        try {
            GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp().rJCQt16(i10, i11, z10);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i10;
        final boolean zAreEqual;
        final String str;
        PushMessage pushMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null) {
            return;
        }
        try {
            final int intExtra = intent.getIntExtra("notification_id", -1);
            final int intExtra2 = intent.getIntExtra("current_index", -1);
            int intExtra3 = intent.getIntExtra("total_images", -1);
            String stringExtra = intent.getStringExtra("push_message");
            if (intExtra != -1 && intExtra2 != -1 && intExtra3 != -1) {
                intent.getAction();
                XbU7b.eszJ2B0a.eLbhX59K(intExtra);
                MY3jR.eszJ2B0a.eszJ2B0a(context, intExtra);
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -549196183) {
                        if (iHashCode == -549124695 && action.equals("com.paytm.notification.CAROUSEL_PREV")) {
                            i10 = intExtra2 == 0 ? intExtra3 - 1 : intExtra2 - 1;
                            zAreEqual = Intrinsics.areEqual(intent.getAction(), "com.paytm.notification.CAROUSEL_PREV");
                            if (zAreEqual) {
                                str = "Prev";
                            } else {
                                str = "Next";
                            }
                            JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.carousel.LNd998w
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PaytmCarouselNavigationReceiver.aXYSYCVY(intExtra, intExtra2, zAreEqual, str);
                                }
                            });
                            pushMessage = null;
                            if (stringExtra != null) {
                                try {
                                    pushMessage = (PushMessage) new Gson().fromJson(stringExtra, PushMessage.class);
                                } catch (Exception e10) {
                                    e10.getMessage();
                                }
                            }
                            N1vNRFSd.eszJ2B0a.dUI84(context, pushMessage, intExtra, i10, intExtra3, (448 & 32) != 0, (448 & 64) != 0 ? false : false, (448 & 128) != 0 ? false : false, (448 & 256) != 0 ? false : false);
                            return;
                        }
                    } else if (action.equals("com.paytm.notification.CAROUSEL_NEXT")) {
                        i10 = (intExtra2 + 1) % intExtra3;
                        zAreEqual = Intrinsics.areEqual(intent.getAction(), "com.paytm.notification.CAROUSEL_PREV");
                        if (zAreEqual) {
                            str = "Prev";
                        } else {
                            str = "Next";
                        }
                        JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.carousel.LNd998w
                            @Override // java.lang.Runnable
                            public final void run() {
                                PaytmCarouselNavigationReceiver.aXYSYCVY(intExtra, intExtra2, zAreEqual, str);
                            }
                        });
                        pushMessage = null;
                        if (stringExtra != null) {
                            pushMessage = (PushMessage) new Gson().fromJson(stringExtra, PushMessage.class);
                        }
                        N1vNRFSd.eszJ2B0a.dUI84(context, pushMessage, intExtra, i10, intExtra3, (448 & 32) != 0, (448 & 64) != 0 ? false : false, (448 & 128) != 0 ? false : false, (448 & 256) != 0 ? false : false);
                        return;
                    }
                }
                intent.getAction();
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
    }
}
