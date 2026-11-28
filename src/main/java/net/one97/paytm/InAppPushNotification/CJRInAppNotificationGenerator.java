package net.one97.paytm.InAppPushNotification;

import C6.AAnYcst;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashSet;
import java.util.Set;
import net.one97.paytm.R;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.YcaGN;
import p497q7.IJQvNt;
import p497q7.SFMiYa;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CJRInAppNotificationGenerator {

    /* JADX INFO: renamed from: net.one97.paytm.InAppPushNotification.CJRInAppNotificationGenerator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    class AnonymousClass1 extends TypeToken<Set<Integer>> {
    }

    public static void aXYSYCVY(Context context, int i10) {
        Set hashSet = new HashSet();
        try {
            AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
            Gson gson = new Gson();
            String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(SFMiYa.UserDropVerticalList, "", true);
            if (!TextUtils.isEmpty(strBsO5Vo)) {
                hashSet = (Set) gson.fromJson(strBsO5Vo, new TypeToken<Set<Integer>>() { // from class: net.one97.paytm.InAppPushNotification.CJRInAppNotificationGenerator.2
                }.getType());
            }
            hashSet.remove(Integer.valueOf(i10));
            aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.UserDropVerticalList, gson.toJson(hashSet), true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static Intent eLbhX59K(Context context, String str, String str2, String str3, String str4) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.addCategory("android.intent.category.LAUNCHER");
        intentELbhX59K.setFlags(872415232);
        intentELbhX59K.setData(eszJ2B0a(str, str2, str3, str4));
        intentELbhX59K.putExtra(SFMiYa.FROM_PUSH_NOTIFICATION, false);
        return intentELbhX59K;
    }

    public static Uri eszJ2B0a(String str, String str2, String str3, String str4) {
        return Uri.parse(IJQvNt.eszJ2B0a("paytmmp://", str, "?", "utm_medium", SFMiYa.EQUAL_TO, "push", "$", "utm_source", SFMiYa.EQUAL_TO, str3, "$", "utm_term", SFMiYa.EQUAL_TO, str4, "$", "utm_campaign", SFMiYa.EQUAL_TO, str2));
    }

    public static Notification zDWsfFRp(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_launcher);
        O5Z56VT6.RFQ3AA8 rfq3aa8OZ7qYn = new O5Z56VT6.RFQ3AA8().oZ7qYn(Html.fromHtml(str3));
        PendingIntent activity = PendingIntent.getActivity(context, 0, eLbhX59K(context, str, str2, str5, str6), 67108864);
        O5Z56VT6.N1vNRFSd n1vNRFSd = new O5Z56VT6.N1vNRFSd(context);
        n1vNRFSd.dUI84(true);
        n1vNRFSd.yxejkub(str4);
        n1vNRFSd.uYRSwDm(str3);
        n1vNRFSd.uTIfLNK0(activity);
        n1vNRFSd.c1pvtY(bitmapDecodeResource);
        n1vNRFSd.ceTXybVl(rfq3aa8OZ7qYn);
        n1vNRFSd.z3luKc(R.drawable.ic_launcher_small);
        n1vNRFSd.jdF33N(1);
        n1vNRFSd.rtsRj(3);
        return n1vNRFSd.eLbhX59K();
    }
}
