package com.paytm.notification.flash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/notification/flash/FlashReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/paytm/notification/flash/FlashMessage;", "flashMessage", "eszJ2B0a", "(Landroid/content/Context;Lcom/paytm/notification/flash/FlashMessage;)V", "aXYSYCVY", "eLbhX59K", "(Landroid/content/Intent;)Lcom/paytm/notification/flash/FlashMessage;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FlashReceiver extends BroadcastReceiver {
    public final void aXYSYCVY(Context context, Intent intent) {
        Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("flash Received", new Object[0]);
        eszJ2B0a(context, eLbhX59K(intent));
    }

    public final FlashMessage eLbhX59K(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            FlashMessage flashMessage = (FlashMessage) new Gson().fromJson(extras != null ? extras.getString("EXTRA_FLASH_SERIALIZED") : null, FlashMessage.class);
            flashMessage.aXYSYCVY(flashMessage.eszJ2B0a());
            return flashMessage;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return new FlashMessage();
        }
    }

    public void eszJ2B0a(Context context, FlashMessage flashMessage) {
        Intrinsics.checkNotNullParameter(flashMessage, "flashMessage");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Received Intent " + (intent != null ? intent.getAction() : null), new Object[0]);
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == -514446726 && action.equals("com.paytm.notification.flash.DISPLAYED")) {
            aXYSYCVY(context, intent);
        }
    }
}
