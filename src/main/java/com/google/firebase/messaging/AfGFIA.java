package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AfGFIA {
    public final Bundle eszJ2B0a;

    public AfGFIA(Bundle bundle) {
        if (bundle == null) {
            throw new NullPointerException("data");
        }
        this.eszJ2B0a = new Bundle(bundle);
    }

    public static String bsO5Vo(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    public static String mK94T(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public static boolean n84TFkA9(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    public static boolean oyaOvpOs(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(bsO5Vo("gcm.n.e")));
    }

    public static boolean rtsRj(String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    public static int zDWsfFRp(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    public Integer aXYSYCVY(String str) {
        String strMTWLV = mTWLV(str);
        if (TextUtils.isEmpty(strMTWLV)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strMTWLV));
        } catch (NumberFormatException unused) {
            mK94T(str);
            return null;
        }
    }

    public Bundle c1pvtY() {
        Bundle bundle = new Bundle(this.eszJ2B0a);
        for (String str : this.eszJ2B0a.keySet()) {
            if (!rtsRj(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public Object[] dUI84(String str) {
        JSONArray jSONArrayELbhX59K = eLbhX59K(str + "_loc_args");
        if (jSONArrayELbhX59K == null) {
            return null;
        }
        int length = jSONArrayELbhX59K.length();
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = jSONArrayELbhX59K.optString(i10);
        }
        return strArr;
    }

    public Bundle eImdmIyv() {
        Bundle bundle = new Bundle(this.eszJ2B0a);
        for (String str : this.eszJ2B0a.keySet()) {
            if (n84TFkA9(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public JSONArray eLbhX59K(String str) {
        String strMTWLV = mTWLV(str);
        if (TextUtils.isEmpty(strMTWLV)) {
            return null;
        }
        try {
            return new JSONArray(strMTWLV);
        } catch (JSONException unused) {
            mK94T(str);
            return null;
        }
    }

    public boolean eszJ2B0a(String str) {
        String strMTWLV = mTWLV(str);
        return "1".equals(strMTWLV) || Boolean.parseBoolean(strMTWLV);
    }

    public int[] ivfTYNl() {
        JSONArray jSONArrayELbhX59K = eLbhX59K("gcm.n.light_settings");
        if (jSONArrayELbhX59K == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayELbhX59K.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = zDWsfFRp(jSONArrayELbhX59K.optString(0));
            iArr[1] = jSONArrayELbhX59K.optInt(1);
            iArr[2] = jSONArrayELbhX59K.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e10) {
            jSONArrayELbhX59K.toString();
            e10.getMessage();
            return null;
        } catch (JSONException unused) {
            jSONArrayELbhX59K.toString();
            return null;
        }
    }

    public Integer jAM6dcNA() {
        Integer numAXYSYCVY = aXYSYCVY("gcm.n.visibility");
        if (numAXYSYCVY != null && numAXYSYCVY.intValue() >= -1 && numAXYSYCVY.intValue() <= 1) {
            return numAXYSYCVY;
        }
        return null;
    }

    public String mTWLV(String str) {
        return this.eszJ2B0a.getString(sMxPLer(str));
    }

    public String oZ7qYn(String str) {
        return mTWLV(str + "_loc_key");
    }

    public Uri osx7Pl0E() {
        String strMTWLV = mTWLV("gcm.n.link_android");
        if (TextUtils.isEmpty(strMTWLV)) {
            strMTWLV = mTWLV("gcm.n.link");
        }
        if (TextUtils.isEmpty(strMTWLV)) {
            return null;
        }
        return Uri.parse(strMTWLV);
    }

    public Integer q1ORKN() {
        Integer numAXYSYCVY = aXYSYCVY("gcm.n.notification_count");
        if (numAXYSYCVY != null && numAXYSYCVY.intValue() >= 0) {
            return numAXYSYCVY;
        }
        return null;
    }

    public String qLLw0g() {
        return mTWLV("gcm.n.android_channel_id");
    }

    public long[] rJCQt16() {
        JSONArray jSONArrayELbhX59K = eLbhX59K("gcm.n.vibrate_timings");
        if (jSONArrayELbhX59K == null) {
            return null;
        }
        try {
            if (jSONArrayELbhX59K.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayELbhX59K.length();
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = jSONArrayELbhX59K.optLong(i10);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            jSONArrayELbhX59K.toString();
            return null;
        }
    }

    public String rjljd6i(Resources resources, String str, String str2) {
        String strOZ7qYn = oZ7qYn(str2);
        if (TextUtils.isEmpty(strOZ7qYn)) {
            return null;
        }
        int identifier = resources.getIdentifier(strOZ7qYn, "string", str);
        if (identifier == 0) {
            mK94T(str2 + "_loc_key");
            return null;
        }
        Object[] objArrDUI84 = dUI84(str2);
        if (objArrDUI84 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrDUI84);
        } catch (MissingFormatArgumentException unused) {
            mK94T(str2);
            Arrays.toString(objArrDUI84);
            return null;
        }
    }

    public final String sMxPLer(String str) {
        if (!this.eszJ2B0a.containsKey(str) && str.startsWith("gcm.n.")) {
            String strBsO5Vo = bsO5Vo(str);
            if (this.eszJ2B0a.containsKey(strBsO5Vo)) {
                return strBsO5Vo;
            }
        }
        return str;
    }

    public Integer uTIfLNK0() {
        Integer numAXYSYCVY = aXYSYCVY("gcm.n.notification_priority");
        if (numAXYSYCVY != null && numAXYSYCVY.intValue() >= -2 && numAXYSYCVY.intValue() <= 2) {
            return numAXYSYCVY;
        }
        return null;
    }

    public String uYRSwDm(Resources resources, String str, String str2) {
        String strMTWLV = mTWLV(str2);
        return !TextUtils.isEmpty(strMTWLV) ? strMTWLV : rjljd6i(resources, str, str2);
    }

    public String yxejkub() {
        String strMTWLV = mTWLV("gcm.n.sound2");
        return TextUtils.isEmpty(strMTWLV) ? mTWLV("gcm.n.sound") : strMTWLV;
    }

    public Long zPJpxWz(String str) {
        String strMTWLV = mTWLV(str);
        if (TextUtils.isEmpty(strMTWLV)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strMTWLV));
        } catch (NumberFormatException unused) {
            mK94T(str);
            return null;
        }
    }
}
