package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Qq2TyU2J {
    public static String aXYSYCVY = "category_id";
    public static String eszJ2B0a = "utility";

    public static String aXYSYCVY(String str, String str2, String str3) {
        try {
            return new SimpleDateFormat(str3).format(new SimpleDateFormat(str2).parse(str));
        } catch (Exception unused) {
            return str;
        }
    }

    public static String dUI84(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.contains("?")) {
            return str + "&native_withdraw=1";
        }
        return str + "?native_withdraw=1";
    }

    public static String eLbhX59K(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        try {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2);
            simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (Exception unused) {
            return str;
        }
    }

    public static String eszJ2B0a(Context context, String str) {
        Cursor cursorQuery;
        String string = null;
        try {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") != 0 || (cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null)) == null) {
                return null;
            }
            if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
            }
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return string;
        } catch (Exception e10) {
            e10.getMessage();
            return string;
        }
    }

    public static String ivfTYNl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.contains("?")) {
            return str + "&subscribe_v2=1";
        }
        return str + "?subscribe_v2=1";
    }

    public static boolean oZ7qYn(CJRRechargePayment cJRRechargePayment) {
        return cJRRechargePayment != null && "1".equalsIgnoreCase(cJRRechargePayment.isNativeEnabled());
    }

    public static void osx7Pl0E(CJRRechargePayment cJRRechargePayment, Intent intent) {
        if (!oZ7qYn(cJRRechargePayment)) {
            intent.putExtra("nativeSdkEnabled", false);
            return;
        }
        intent.putExtra("txnToken", cJRRechargePayment.getmTxnToken());
        intent.putExtra("mid", cJRRechargePayment.getMID());
        intent.putExtra("orderid", cJRRechargePayment.getOrderId());
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra("price", cJRRechargePayment.getTxnAmount());
    }

    public static Date zDWsfFRp(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        try {
            return simpleDateFormat.parse(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
