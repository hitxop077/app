package com.paytm.network.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.paytm.network.errorlogging.Device;
import java.util.List;
import java.util.Objects;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ErrorUtility {
    public static final String AUTH = "AUTH";
    public static final String BUS = "bus";
    public static final String CST = "cst";
    public static final String FLIGHTS = "flights";
    public static final String GOLD = "gold";
    public static final String HOTELS = "hotels";
    public static final String KYC = "kyc";
    public static final String MARKETPLACE = "marketplace";
    public static final String MOVIES = "movies";
    public static final String NEARBY = "nearby";
    public static final String OTHERS = "others";
    public static final String PASSBOOK = "passbook";
    public static final String RECHARGE = "recharge";
    private static final String TAG = "ErrorUtility";
    public static final String TRAIN = "train";
    public static final String WALLET = "wallet";

    public static boolean checkIfVerticalIsPresent(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Objects.toString(list);
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2) && str.toLowerCase().contains(str2.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public static Device getDeviceInformation(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str = Build.MODEL;
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        return new Device(string, p497q7.LNd998w.oyaOvpOs(), str, p497q7.LNd998w.yxejkub(context), p497q7.LNd998w.z3luKc(context), null, strValueOf, Lx1jI.aNB31q(context), p497q7.LNd998w.mK94T(context), p497q7.LNd998w.gA0EO(context), p497q7.LNd998w.c1pvtY(context));
    }

    public static String getVerticalNameFromUrl(String str) {
        if (str.contains("bus")) {
            return "bus";
        }
        if (str.contains("flights")) {
            return "flights";
        }
        if (str.contains("movies")) {
            return "movies";
        }
        if (str.contains("recharge")) {
            return "recharge";
        }
        if (str.contains("hotels")) {
            return "hotels";
        }
        if (str.contains("train")) {
            return "train";
        }
        if (str.contains("marketplace")) {
            return "marketplace";
        }
        if (str.contains("passbook")) {
            return "passbook";
        }
        if (str.contains("cst")) {
            return "cst";
        }
        if (str.contains("nearby")) {
            return "nearby";
        }
        if (str.contains("kyc")) {
            return "kyc";
        }
        if (str.contains(AUTH)) {
            return AUTH;
        }
        if (str.contains("gold")) {
            return "gold";
        }
        return str.contains("wallet") ? "wallet" : "others";
    }

    public static String getVerticalUrl(String str) {
        if (str != null) {
            return str;
        }
        return null;
    }
}
