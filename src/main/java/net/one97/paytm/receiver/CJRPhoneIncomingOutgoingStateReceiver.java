package net.one97.paytm.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import net.one97.paytm.common.entity.RiskAnalysis.Contact;
import net.one97.paytm.utils.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRPhoneIncomingOutgoingStateReceiver extends BroadcastReceiver {
    public int aXYSYCVY;
    public int eszJ2B0a = 0;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(String str, Context context) {
            this.vo5p9AUA = str;
            this.gmzPK = context;
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.vo5p9AUA;
            if (str != null) {
                if (str.startsWith("0", 0)) {
                    this.njNibPNp = this.vo5p9AUA.substring(1);
                } else if (this.vo5p9AUA.startsWith("91") && this.vo5p9AUA.length() > 10) {
                    this.njNibPNp = this.vo5p9AUA.substring(2);
                } else if (this.vo5p9AUA.startsWith("+91")) {
                    this.njNibPNp = this.vo5p9AUA.substring(3);
                }
            }
            Contact contactN84TFkA9 = PGzD6265.n84TFkA9(this.gmzPK, this.njNibPNp);
            net.one97.paytm.controller.MY3jR.eLbhX59K().qLLw0g(this.njNibPNp, contactN84TFkA9 == null ? false : contactN84TFkA9.isContactExits(), false);
            net.one97.paytm.controller.MY3jR.eLbhX59K().mTWLV();
        }
    }

    public void eszJ2B0a(Context context, int i10, String str) {
        int i11 = this.eszJ2B0a;
        if (i11 == i10) {
            return;
        }
        if (i10 == 2) {
            if (i11 == 1) {
                new Thread(new MY3jR(str, context)).start();
            } else {
                net.one97.paytm.controller.MY3jR.eLbhX59K().uTIfLNK0(str);
            }
        }
        this.eszJ2B0a = i10;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !intent.getAction().equals("android.intent.action.PHONE_STATE")) {
            return;
        }
        this.aXYSYCVY = 0;
        String stringExtra = intent.getStringExtra("state");
        String stringExtra2 = intent.getStringExtra("incoming_number");
        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        if (stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
            this.aXYSYCVY = 0;
        } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
            this.aXYSYCVY = 2;
        } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
            this.aXYSYCVY = 1;
        }
        eszJ2B0a(context, this.aXYSYCVY, stringExtra2);
    }
}
