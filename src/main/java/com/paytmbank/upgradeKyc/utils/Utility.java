package com.paytmbank.upgradeKyc.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Utility {
    private static volatile Utility utility;

    public static String decryptToPlainText(String str) {
        try {
            return new String(Base64.decode(new String(Base64.decode(str.getBytes(), 2)).getBytes(), 2));
        } catch (Exception unused) {
            return str;
        }
    }

    private static String getBase64Encoded(String str) {
        try {
            return new String(Base64.encode(new String(Base64.encode(str.getBytes(), 2)).getBytes(), 2));
        } catch (Exception unused) {
            return str;
        }
    }

    public static String getEncryptedData(String str) {
        try {
            return getBase64Encoded(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static Utility getSingletonInstance() {
        if (utility == null) {
            synchronized (Utility.class) {
                try {
                    if (utility == null) {
                        utility = new Utility();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return utility;
    }

    public void openNavigationChooser(String str, String str2, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("google.navigation:q=" + str + "," + str2));
        intent.setPackage(TransactionDetailsV2Fragment.GOOGLE_MAP_PKG);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }
}
