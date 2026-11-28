package com.paytm.notification.carousel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.pairip.VMRunner;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.HicDZW;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/paytm/notification/carousel/PaytmCarouselImageClickReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "eLbhX59K", "(Landroid/content/Context;)V", "eszJ2B0a", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCarouselImageClickReceiver extends BroadcastReceiver {
    public static final void aXYSYCVY(int i10, boolean z10) {
        try {
            HicDZW.MY3jR.eszJ2B0a(GU39Hcg.aXYSYCVY.uYRSwDm().zDWsfFRp(), Integer.valueOf(i10), z10, null, 4, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void eLbhX59K(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(335544320);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        VMRunner.invoke("OHN9yhfPuMwom5f3", new Object[]{this, context, intent});
    }
}
