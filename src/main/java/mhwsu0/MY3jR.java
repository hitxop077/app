package mhwsu0;

import android.util.Patterns;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static Map aXYSYCVY;
    public static Map eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static JSONObject ivfTYNl;
    public static boolean osx7Pl0E;
    public static Map zDWsfFRp;

    public static final String eLbhX59K(String buttonText, String activityName, String appName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(appName, "appName");
            String str = appName + " | " + activityName + ", " + buttonText;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return null;
        }
    }

    public static final float[] eszJ2B0a(JSONObject viewHierarchy, String appName) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(viewHierarchy, "viewHierarchy");
            Intrinsics.checkNotNullParameter(appName, "appName");
            if (!osx7Pl0E) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            try {
                String lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                JSONObject jSONObject = new JSONObject(viewHierarchy.optJSONObject(SFConstants.VIEW).toString());
                String screenName = viewHierarchy.optString(SFMiYa.KEY_OB_SCREENNAME);
                JSONArray jSONArray = new JSONArray();
                MY3jR mY3jR = eszJ2B0a;
                mY3jR.zPJpxWz(jSONObject, jSONArray);
                mY3jR.uTIfLNK0(fArr, mY3jR.rjljd6i(jSONObject));
                JSONObject jSONObjectAXYSYCVY = mY3jR.aXYSYCVY(jSONObject);
                if (jSONObjectAXYSYCVY == null) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(screenName, "screenName");
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                mY3jR.uTIfLNK0(fArr, mY3jR.oZ7qYn(jSONObjectAXYSYCVY, jSONArray, screenName, string, lowerCase));
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return null;
        }
    }

    public static final boolean osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return false;
        }
        try {
            return osx7Pl0E;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return false;
        }
    }

    public static final void zDWsfFRp(File file) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class)) {
            return;
        }
        try {
            try {
                ivfTYNl = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                ivfTYNl = new JSONObject(new String(bArr, Charsets.UTF_8));
                aXYSYCVY = MapsKt.mapOf(TuplesKt.to("ENGLISH", "1"), TuplesKt.to("GERMAN", "2"), TuplesKt.to("SPANISH", "3"), TuplesKt.to("JAPANESE", "4"));
                eLbhX59K = MapsKt.mapOf(TuplesKt.to("VIEW_CONTENT", "0"), TuplesKt.to("SEARCH", "1"), TuplesKt.to("ADD_TO_CART", "2"), TuplesKt.to("ADD_TO_WISHLIST", "3"), TuplesKt.to("INITIATE_CHECKOUT", "4"), TuplesKt.to("ADD_PAYMENT_INFO", "5"), TuplesKt.to("PURCHASE", "6"), TuplesKt.to("LEAD", "7"), TuplesKt.to("COMPLETE_REGISTRATION", "8"));
                zDWsfFRp = MapsKt.mapOf(TuplesKt.to("BUTTON_TEXT", "1"), TuplesKt.to("PAGE_TITLE", "2"), TuplesKt.to("RESOLVED_DOCUMENT_LINK", "3"), TuplesKt.to("BUTTON_ID", "4"));
                osx7Pl0E = true;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            }
        } catch (Exception unused) {
        }
    }

    public final JSONObject aXYSYCVY(JSONObject jSONObject) {
        int length;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "children.getJSONObject(i)");
                    JSONObject jSONObjectAXYSYCVY = aXYSYCVY(jSONObject2);
                    if (jSONObjectAXYSYCVY != null) {
                        return jSONObjectAXYSYCVY;
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
        return null;
    }

    public final boolean dUI84(String[] strArr, String[] strArr2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str = strArr[i10];
                i10++;
                int length2 = strArr2.length;
                int i11 = 0;
                while (i11 < length2) {
                    String str2 = strArr2[i11];
                    i11++;
                    if (StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean ivfTYNl(JSONObject jSONObject) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return ((jSONObject.optInt("classtypebitmask") & 1) << 5) > 0;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final float[] oZ7qYn(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float f10;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            int length = jSONArray.length();
            float f11 = 1.0f;
            fArr[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                if (length2 > 0) {
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        f10 = f11;
                        try {
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "siblings.getJSONObject(i)");
                            if (ivfTYNl(jSONObject2)) {
                                fArr[9] = fArr[9] + f10;
                            }
                            if (i12 >= length2) {
                                break;
                            }
                            i11 = i12;
                            f11 = f10;
                        } catch (JSONException unused) {
                        }
                    }
                } else {
                    f10 = f11;
                }
            } catch (JSONException unused2) {
            }
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            uYRSwDm(jSONObject, sb3, sb2);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "hintSB.toString()");
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "textSB.toString()");
            fArr[15] = q1ORKN("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[16] = q1ORKN("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[17] = q1ORKN("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? f10 : 0.0f;
            fArr[18] = StringsKt.contains$default((CharSequence) str2, (CharSequence) "password", false, 2, (Object) null) ? f10 : 0.0f;
            fArr[19] = qLLw0g("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? f10 : 0.0f;
            fArr[20] = qLLw0g("(?i)(sign in)|login|signIn", str2) ? f10 : 0.0f;
            fArr[21] = qLLw0g("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? f10 : 0.0f;
            fArr[22] = q1ORKN("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[24] = q1ORKN("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[25] = qLLw0g("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? f10 : 0.0f;
            fArr[27] = qLLw0g("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? f10 : 0.0f;
            fArr[28] = q1ORKN("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[29] = q1ORKN("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? f10 : 0.0f;
            return fArr;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean q1ORKN(String str, String str2, String str3, String str4) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = ivfTYNl;
            String strOptString = null;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rules");
                throw null;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
            if (jSONObjectOptJSONObject5 == null) {
                jSONObjectOptJSONObject = null;
            } else {
                Map map = aXYSYCVY;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("languageInfo");
                    throw null;
                }
                jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject((String) map.get(str));
            }
            if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                jSONObjectOptJSONObject3 = null;
            } else {
                Map map2 = eLbhX59K;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventInfo");
                    throw null;
                }
                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject((String) map2.get(str2));
            }
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                Map map3 = zDWsfFRp;
                if (map3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textTypeInfo");
                    throw null;
                }
                strOptString = jSONObjectOptJSONObject4.optString((String) map3.get(str3));
            }
            if (strOptString == null) {
                return false;
            }
            return qLLw0g(strOptString, str4);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean qLLw0g(String str, String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final float[] rjljd6i(JSONObject jSONObject) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i10 = 0;
            for (int i11 = 0; i11 < 30; i11++) {
                fArr[i11] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            String strOptString3 = jSONObject.optString("classname");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.String).toLowerCase()");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (dUI84(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (dUI84(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (dUI84(new String[]{"tel", p524r4.HicDZW.KEY_PHONE}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (dUI84(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "checkbox", false, 2, (Object) null)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (dUI84(new String[]{"complete", "confirm", "done", DirectFormItemType.SUBMIT}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "radio", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "button", false, 2, (Object) null)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i12 = i10 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "childViews.getJSONObject(i)");
                        uTIfLNK0(fArr, rjljd6i(jSONObject2));
                        if (i12 >= length) {
                            break;
                        }
                        i10 = i12;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void uTIfLNK0(float[] fArr, float[] fArr2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                fArr[i10] = fArr[i10] + fArr2[i10];
                if (i11 > length) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void uYRSwDm(JSONObject jSONObject, StringBuilder sb2, StringBuilder sb3) {
        int length;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb2.append(lowerCase);
                sb2.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb3.append(lowerCase2);
                sb3.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                try {
                    JSONObject currentChildView = jSONArrayOptJSONArray.getJSONObject(i10);
                    Intrinsics.checkNotNullExpressionValue(currentChildView, "currentChildView");
                    uYRSwDm(currentChildView, sb2, sb3);
                } catch (JSONException unused) {
                }
                if (i11 >= length) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final boolean zPJpxWz(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z10;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            if (length <= 0) {
                z10 = false;
                break;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (jSONArrayOptJSONArray.getJSONObject(i10).optBoolean("is_interacted")) {
                    z10 = true;
                    break;
                }
                if (i11 >= length) {
                    z10 = false;
                    break;
                }
                i10 = i11;
            }
            boolean z11 = z10;
            JSONArray jSONArray2 = new JSONArray();
            if (z10) {
                int length2 = jSONArrayOptJSONArray.length();
                if (length2 > 0) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i12));
                        if (i13 >= length2) {
                            break;
                        }
                        i12 = i13;
                    }
                }
                return z11;
            }
            int length3 = jSONArrayOptJSONArray.length();
            if (length3 > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    JSONObject child = jSONArrayOptJSONArray.getJSONObject(i14);
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    if (zPJpxWz(child, jSONArray)) {
                        jSONArray2.put(child);
                        z11 = true;
                    }
                    if (i15 >= length3) {
                        break;
                    }
                    i14 = i15;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z11;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
