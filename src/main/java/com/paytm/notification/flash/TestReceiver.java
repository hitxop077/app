package com.paytm.notification.flash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.paytm.notification.models.PushMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/paytm/notification/flash/TestReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/paytm/notification/models/PushMessage;", "pushMessage", "eszJ2B0a", "(Landroid/content/Context;Lcom/paytm/notification/models/PushMessage;)V", "aXYSYCVY", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class TestReceiver extends BroadcastReceiver {
    public final void aXYSYCVY(Context context, Intent intent) {
        Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification Received", new Object[0]);
        eszJ2B0a(context, new PushMessage());
    }

    public void eszJ2B0a(Context context, PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Received Intent " + (intent != null ? intent.getAction() : null), new Object[0]);
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == 2130531210 && action.equals("com.paytm.notification.RECEIVED")) {
            aXYSYCVY(context, intent);
        }
    }
}
