package net.one97.paytm.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CJRSmsReceiver extends BroadcastReceiver {
    public BcXKTU eszJ2B0a;

    public void eszJ2B0a(BcXKTU bcXKTU) {
        this.eszJ2B0a = bcXKTU;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (intent.getAction().equals("android.provider.Telephony.SMS_RECEIVED")) {
                Bundle extras = intent.getExtras();
                String originatingAddress = "";
                StringBuilder sb2 = new StringBuilder();
                if (extras != null) {
                    Object[] objArr = (Object[]) extras.get("pdus");
                    int length = objArr.length;
                    SmsMessage[] smsMessageArr = new SmsMessage[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) objArr[i10]);
                        smsMessageArr[i10] = smsMessageCreateFromPdu;
                        originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                        sb2.append(smsMessageArr[i10].getMessageBody());
                    }
                    BcXKTU bcXKTU = this.eszJ2B0a;
                    if (bcXKTU != null) {
                        bcXKTU.onSmsReceived(originatingAddress, sb2.toString());
                    }
                }
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }
}
