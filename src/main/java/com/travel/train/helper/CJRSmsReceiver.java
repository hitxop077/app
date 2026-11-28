package com.travel.train.helper;

import L9.AAnYcst;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRSmsReceiver extends BroadcastReceiver {
    public String aXYSYCVY = "CJRSmsReceiver";
    public AAnYcst eszJ2B0a;

    public void eszJ2B0a(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        try {
            if (!intent.getAction().equals("android.provider.Telephony.SMS_RECEIVED") || (extras = intent.getExtras()) == null) {
                return;
            }
            Object[] objArr = (Object[]) extras.get("pdus");
            int length = objArr.length;
            SmsMessage[] smsMessageArr = new SmsMessage[length];
            String originatingAddress = "";
            String str = "";
            for (int i10 = 0; i10 < length; i10++) {
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) objArr[i10]);
                smsMessageArr[i10] = smsMessageCreateFromPdu;
                originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                str = str + smsMessageArr[i10].getMessageBody();
            }
            AAnYcst aAnYcst = this.eszJ2B0a;
            if (aAnYcst != null) {
                aAnYcst.onSmsReceived(originatingAddress, str);
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }
}
