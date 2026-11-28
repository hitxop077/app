package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GBjpyZh {
    public static String aXYSYCVY(String str) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.trim().replaceAll("[^\\d+]", "");
        if (strReplaceAll.startsWith("+91")) {
            i10 = 3;
        } else if (strReplaceAll.startsWith("91")) {
            i10 = 2;
        } else {
            i10 = strReplaceAll.startsWith("0") ? 1 : 0;
        }
        return strReplaceAll.substring(i10).trim().replaceAll(" ", "");
    }

    public static boolean dUI84(String str) {
        return !TextUtils.isEmpty(str) && Character.isLetter(str.charAt(0));
    }

    public static /* synthetic */ void eLbhX59K(Activity activity, EditText editText) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 1);
                activity.getWindow().setSoftInputMode(20);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String eszJ2B0a(Context context, String str) {
        return !TextUtils.isEmpty(str) ? str.trim().replaceAll("[^\\d+]", "").replaceAll(" ", "") : "";
    }

    public static String ivfTYNl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strTrim = str.trim();
            if (TextUtils.isEmpty(strTrim)) {
                return null;
            }
            return String.valueOf(strTrim.toUpperCase().charAt(0));
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.printStackTrace();
            return null;
        }
    }

    public static boolean osx7Pl0E(String str) {
        if (!TextUtils.isEmpty(str) && Character.isDigit(str.charAt(0))) {
            try {
                if (Integer.parseInt(String.valueOf(str.charAt(0))) > 4 && str.length() == 10) {
                    return true;
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static void zDWsfFRp(final EditText editText, final Activity activity, long j10) {
        editText.requestFocus();
        editText.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.FqINAjs
            @Override // java.lang.Runnable
            public final void run() {
                GBjpyZh.eLbhX59K(activity, editText);
            }
        }, j10);
    }
}
