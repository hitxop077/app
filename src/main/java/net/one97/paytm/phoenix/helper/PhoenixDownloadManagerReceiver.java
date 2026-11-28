package net.one97.paytm.phoenix.helper;

import aedbszp.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/helper/PhoenixDownloadManagerReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixDownloadManagerReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixDownloadManagerHelper", "PhoenixDownloadManagerReceiver  " + (intent != null ? intent.getAction() : null) + "  received");
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.DOWNLOAD_COMPLETE")) {
            intent.setAction("android.intent.action.DOWNLOAD_COMPLETE_PHOENIX");
            if (context != null) {
                MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
            }
        }
    }
}
