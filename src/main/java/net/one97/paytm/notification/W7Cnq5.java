package net.one97.paytm.notification;

import android.os.Handler;
import android.os.Looper;
import com.paytm.notification.models.callback.ChannelProviderCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements ChannelProviderCallback {
    public boolean aXYSYCVY;
    public final Object eLbhX59K = new Object();
    public String eszJ2B0a;

    public static final void eLbhX59K(W7Cnq5 w7Cnq5) {
        boolean z10 = w7Cnq5.aXYSYCVY;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.paytm.notification.models.callback.ChannelProviderCallback
    public void onChannelCreated(String str) {
        this.eszJ2B0a = str;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.notification.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                W7Cnq5.eLbhX59K(this.njNibPNp);
            }
        });
    }
}
