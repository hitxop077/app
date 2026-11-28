package net.one97.paytm.scanner.receiver;

import Ac.RFQ3AA8;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import net.one97.paytm.scanner.utils.AXWzg4r;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class InstallReceiver extends BroadcastReceiver {
    public static void eszJ2B0a(Context context, boolean z10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eImdmIyv(SFMiYa.INSTALL_REFERRER, z10, true);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("referrer");
        if (TextUtils.isEmpty(stringExtra) || !stringExtra.contains(SFMiYa.PUSH_QRID)) {
            return;
        }
        eszJ2B0a(context, true);
        String[] strArrSplit = stringExtra.split(RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (strArrSplit.length >= 2) {
            String str = strArrSplit[1];
            if (str.length() == 24) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(SFMiYa.SCAN_DEEP_LINKING_URL + "&qrid=" + str));
                intent2.addFlags(268435456);
                context.startActivity(intent2);
                return;
            }
            if (Lx1jI.xh7Miikf(str, context, false)) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("paytmmp://cash_wallet?featuretype=sendmoneymobile&recipient=" + str));
                intent3.addFlags(268435456);
                context.startActivity(intent3);
                return;
            }
            Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(SFMiYa.SCAN_DEEP_LINKING_URL + "&qrid=" + str));
            intent4.addFlags(268435456);
            context.startActivity(intent4);
        }
    }
}
