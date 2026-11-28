package net.one97.paytm.recharge.widgets.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p422nm.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lnm/MY3jR;", "listener", "<init>", "(Lnm/MY3jR;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "eszJ2B0a", "Lnm/MY3jR;", "()Lnm/MY3jR;", "recharge_widgets_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJREmptyBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final MY3jR listener;

    public CJREmptyBroadcastReceiver(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final MY3jR getListener() {
        return this.listener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.listener.cn2fu(context, intent);
    }
}
