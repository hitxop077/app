package net.one97.paytm;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.Html;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRRoamingNotificationPublisher extends BroadcastReceiver {
    public String aXYSYCVY;
    public String eLbhX59K = SDKConstants.FALSE;
    public Context eszJ2B0a;
    public C6.AAnYcst zDWsfFRp;

    public final void aXYSYCVY(int i10) {
        Intent intent = new Intent(this.eszJ2B0a, (Class<?>) CJRRoamingNotificationPublisher.class);
        intent.setAction("net.one97.paytm.CJRRoamingNotificationPublisher");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.eszJ2B0a, 0, intent, 201326592);
        ((AlarmManager) this.eszJ2B0a.getSystemService("alarm")).set(2, SystemClock.elapsedRealtime() + ((long) i10), broadcast);
        this.zDWsfFRp.wtGiK9b(p497q7.SFMiYa.KEY_ROAMING_ALARM, "true", true);
        this.zDWsfFRp.wtGiK9b(p497q7.SFMiYa.ROAMING_SET_TWICE, "true", true);
    }

    public void eszJ2B0a() {
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this.eszJ2B0a);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.addCategory("android.intent.category.LAUNCHER");
        intentELbhX59K.setFlags(872415232);
        intentELbhX59K.setData(Uri.parse("paytmmp://mobile_prepaid?url=https://catalog.paytm.com/v1/mobile/mobile-prepaid/17$recharge_number=" + this.aXYSYCVY + "$roaming=true$utm_source=push_notification$utm_medium=push_notification$utm_campaign=roaming"));
        intentELbhX59K.putExtra(p497q7.SFMiYa.FROM_PUSH_NOTIFICATION, false);
        PendingIntent activity = PendingIntent.getActivity(this.eszJ2B0a, 0, intentELbhX59K, 67108864);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.eszJ2B0a.getResources(), R.drawable.ic_launcher);
        String strKsKCnVS = GTMLoader.pGHyP().ksKCnVS();
        if (strKsKCnVS == null) {
            strKsKCnVS = "Recharge your phone with a Roaming pack and save money #PaytmKaro";
        }
        String strHdY4U1I = GTMLoader.pGHyP().hdY4U1I();
        if (strHdY4U1I == null) {
            strHdY4U1I = "Looks like you are on Roaming!";
        }
        ypmo8tp.O5Z56VT6.RFQ3AA8 rfq3aa8OZ7qYn = new ypmo8tp.O5Z56VT6.RFQ3AA8().oZ7qYn(Html.fromHtml(strKsKCnVS));
        NotificationManager notificationManager = (NotificationManager) this.eszJ2B0a.getSystemService("notification");
        ypmo8tp.O5Z56VT6.N1vNRFSd n1vNRFSd = new ypmo8tp.O5Z56VT6.N1vNRFSd(this.eszJ2B0a);
        n1vNRFSd.dUI84(true);
        n1vNRFSd.yxejkub(strHdY4U1I);
        n1vNRFSd.uYRSwDm(strKsKCnVS);
        n1vNRFSd.uTIfLNK0(activity);
        n1vNRFSd.c1pvtY(bitmapDecodeResource);
        n1vNRFSd.ceTXybVl(rfq3aa8OZ7qYn);
        n1vNRFSd.z3luKc(R.drawable.ic_launcher_small);
        n1vNRFSd.jdF33N(1);
        n1vNRFSd.rtsRj(3);
        n1vNRFSd.eLbhX59K();
        Notification notificationIvfTYNl = n1vNRFSd.ivfTYNl();
        notificationIvfTYNl.flags |= 16;
        notificationManager.notify(0, notificationIvfTYNl);
        String strBsO5Vo = this.zDWsfFRp.bsO5Vo(p497q7.SFMiYa.ROAMING_SET_TWICE, this.eLbhX59K, true);
        int iVBYu1 = GTMLoader.pGHyP().vBYu1();
        if (iVBYu1 == 0) {
            iVBYu1 = 259200000;
        }
        if (strBsO5Vo == null || !strBsO5Vo.equalsIgnoreCase(this.eLbhX59K)) {
            return;
        }
        aXYSYCVY(iVBYu1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        String strCSLNcU;
        if (intent.getAction().equals("net.one97.paytm.CJRRoamingNotificationPublisher")) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(context.getApplicationContext());
            this.zDWsfFRp = aAnYcstAXYSYCVY;
            this.aXYSYCVY = aAnYcstAXYSYCVY.bsO5Vo(p497q7.SFMiYa.KEY_MOBILE_FOR_ROAMING, "", true);
            this.eszJ2B0a = context;
            this.zDWsfFRp.wtGiK9b(p497q7.SFMiYa.KEY_ROAMING_ALARM, this.eLbhX59K, true);
            if (telephonyManager == null || !telephonyManager.isNetworkRoaming() || (str = this.aXYSYCVY) == null || str.isEmpty() || (strCSLNcU = GTMLoader.pGHyP().cSLNcU()) == null || !strCSLNcU.equalsIgnoreCase("true")) {
                return;
            }
            String strBsO5Vo = this.zDWsfFRp.bsO5Vo("is_postpaid", "", true);
            if (strBsO5Vo.equals("")) {
                strBsO5Vo = null;
            }
            if (strBsO5Vo != null && strBsO5Vo.equalsIgnoreCase(this.eLbhX59K) && p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
                eszJ2B0a();
            }
        }
    }
}
