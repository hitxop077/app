package net.one97.paytm.flyout.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/flyout/utils/ShareUPIReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "p0", "Landroid/content/Context;", "p1", "Landroid/content/Intent;", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareUPIReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context p10, Intent p11) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        String string = null;
        String string2 = (p11 == null || (extras3 = p11.getExtras()) == null) ? null : extras3.getString("UPI_ID");
        String string3 = (p11 == null || (extras2 = p11.getExtras()) == null) ? null : extras2.getString(SFMiYa.KEY_OB_SCREENNAME);
        if (p11 != null && (extras = p11.getExtras()) != null) {
            string = extras.getString("eventcategory");
        }
        String str = string;
        if (string2 == null || StringsKt.isBlank(string2)) {
            return;
        }
        RFQ3AA8.aXYSYCVY().sendCustomGTMEvents(p10, str, "Shared_UPI", string2, null, string3, "/");
    }
}
