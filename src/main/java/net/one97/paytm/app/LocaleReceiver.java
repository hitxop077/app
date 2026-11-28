package net.one97.paytm.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import net.one97.paytm.utils.PGzD6265;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LocaleReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.LOCALE_CHANGED")) {
            try {
                if (p497q7.Lx1jI.ouycaSm(Resources.getSystem().getConfiguration().locale.getLanguage())) {
                    PGzD6265.ivfTYNl(context);
                } else {
                    BgOcqi.qLLw0g(context.getApplicationContext(), BgOcqi.eLbhX59K(context.getApplicationContext()));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }
}
