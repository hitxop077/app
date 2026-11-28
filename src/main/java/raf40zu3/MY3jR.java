package raf40zu3;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import besgcl9a.U080F;
import com.facebook.GraphRequest;
import dwu4u.IMpOqqn;
import dwu4u.RkdvoZ;
import java.util.Iterator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.HicDZW;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final String dUI84 = "raf40zu3.MY3jR";
    public Uri aXYSYCVY;
    public JSONObject eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public JSONObject osx7Pl0E;
    public Bundle zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a(MY3jR mY3jR);
    }

    /* JADX INFO: renamed from: raf40zu3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC2216MY3jR implements Runnable {
        public final /* synthetic */ AAnYcst gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RunnableC2216MY3jR(Context context, String str, AAnYcst aAnYcst) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                MY3jR.ivfTYNl(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }
    }

    public static MY3jR aXYSYCVY(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString("method").equals(SDKConstants.KEY_APPLINK) && string.equals("2")) {
                MY3jR mY3jR = new MY3jR();
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                mY3jR.eLbhX59K = jSONObject2;
                if (jSONObject2.has("ref")) {
                    mY3jR.eszJ2B0a = mY3jR.eLbhX59K.getString("ref");
                } else if (mY3jR.eLbhX59K.has("referer_data")) {
                    JSONObject jSONObject3 = mY3jR.eLbhX59K.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        mY3jR.eszJ2B0a = jSONObject3.getString("fb_ref");
                    }
                }
                if (mY3jR.eLbhX59K.has("target_url")) {
                    Uri uri = Uri.parse(mY3jR.eLbhX59K.getString("target_url"));
                    mY3jR.aXYSYCVY = uri;
                    mY3jR.osx7Pl0E = osx7Pl0E(uri);
                }
                if (mY3jR.eLbhX59K.has(SFMiYa.EXTRAS)) {
                    JSONObject jSONObject4 = mY3jR.eLbhX59K.getJSONObject(SFMiYa.EXTRAS);
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            mY3jR.ivfTYNl = jSONObject5.getString("promo_code");
                        }
                    }
                }
                mY3jR.zDWsfFRp = oZ7qYn(mY3jR.eLbhX59K);
                return mY3jR;
            }
        } catch (JSONException e10) {
            RkdvoZ.oqgjooY(dUI84, "Unable to parse AppLink JSON", e10);
        } catch (HicDZW e11) {
            RkdvoZ.oqgjooY(dUI84, "Unable to parse AppLink JSON", e11);
        }
        return null;
    }

    public static void eLbhX59K(Context context, String str, AAnYcst aAnYcst) {
        IMpOqqn.dUI84(context, "context");
        IMpOqqn.dUI84(aAnYcst, "completionHandler");
        if (str == null) {
            str = RkdvoZ.egsKh(context);
        }
        IMpOqqn.dUI84(str, "applicationId");
        O5Z56VT6.rtsRj().execute(new RunnableC2216MY3jR(context.getApplicationContext(), str, aAnYcst));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0092 A[Catch: JSONException -> 0x009d, Exception -> 0x00bf, TRY_ENTER, TryCatch #4 {JSONException -> 0x009d, blocks: (B:23:0x008c, B:26:0x0092, B:27:0x0095, B:29:0x0099), top: B:56:0x008c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099 A[Catch: JSONException -> 0x009d, Exception -> 0x00bf, TRY_LEAVE, TryCatch #4 {JSONException -> 0x009d, blocks: (B:23:0x008c, B:26:0x0092, B:27:0x0095, B:29:0x0099), top: B:56:0x008c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac A[Catch: JSONException -> 0x00b7, Exception -> 0x00bf, TRY_ENTER, TryCatch #2 {JSONException -> 0x00b7, blocks: (B:33:0x00a6, B:36:0x00ac, B:37:0x00af, B:39:0x00b3), top: B:52:0x00a6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[Catch: JSONException -> 0x00b7, Exception -> 0x00bf, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00b7, blocks: (B:33:0x00a6, B:36:0x00ac, B:37:0x00af, B:39:0x00b3), top: B:52:0x00a6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void ivfTYNl(Context context, String str, AAnYcst aAnYcst) {
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(GAUtil.EVENT, "DEFERRED_APP_LINK");
            RkdvoZ.ajI4U(jSONObject3, dwu4u.MY3jR.qLLw0g(context), U080F.aXYSYCVY(context), O5Z56VT6.sMxPLer(context), context);
            RkdvoZ.yRhi0ouT(jSONObject3, O5Z56VT6.q1ORKN());
            jSONObject3.put("application_package_name", context.getPackageName());
            String str2 = String.format("%s/activities", str);
            MY3jR mY3jRAXYSYCVY = null;
            try {
                JSONObject jSONObjectELbhX59K = GraphRequest.nyeBEo(null, str2, jSONObject3, null).qLLw0g().eLbhX59K();
                if (jSONObjectELbhX59K != null) {
                    String strOptString = jSONObjectELbhX59K.optString("applink_args");
                    long jOptLong = jSONObjectELbhX59K.optLong("click_time", -1L);
                    String strOptString2 = jSONObjectELbhX59K.optString("applink_class");
                    String strOptString3 = jSONObjectELbhX59K.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (mY3jRAXYSYCVY = aXYSYCVY(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject4 = mY3jRAXYSYCVY.eLbhX59K;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle3 = mY3jRAXYSYCVY.zDWsfFRp;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                    if (strOptString2 != null) {
                                        try {
                                            jSONObject = mY3jRAXYSYCVY.eLbhX59K;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = mY3jRAXYSYCVY.zDWsfFRp;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    try {
                                                        jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    } catch (JSONException unused) {
                                                        RkdvoZ.akPTh9t(dUI84, "Unable to put app link URL in AppLinkData.arguments");
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } catch (JSONException unused2) {
                                            RkdvoZ.akPTh9t(dUI84, "Unable to put app link class name in AppLinkData.arguments");
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString2 != null) {
                                    jSONObject = mY3jRAXYSYCVY.eLbhX59K;
                                    if (jSONObject != null) {
                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    }
                                    bundle = mY3jRAXYSYCVY.zDWsfFRp;
                                    if (bundle != null) {
                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                        if (strOptString3 != null) {
                                            jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } catch (JSONException unused3) {
                                RkdvoZ.akPTh9t(dUI84, "Unable to put tap time in AppLinkData.arguments");
                            }
                        } else if (strOptString2 != null) {
                            jSONObject = mY3jRAXYSYCVY.eLbhX59K;
                            if (jSONObject != null) {
                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                            }
                            bundle = mY3jRAXYSYCVY.zDWsfFRp;
                            if (bundle != null) {
                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                if (strOptString3 != null) {
                                    jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        } else if (strOptString3 != null) {
                            jSONObject2 = mY3jRAXYSYCVY.eLbhX59K;
                            if (jSONObject2 != null) {
                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                            bundle2 = mY3jRAXYSYCVY.zDWsfFRp;
                            if (bundle2 != null) {
                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                RkdvoZ.akPTh9t(dUI84, "Unable to fetch deferred applink from server");
            }
            aAnYcst.eszJ2B0a(mY3jRAXYSYCVY);
        } catch (JSONException e10) {
            throw new HicDZW("An error occurred while preparing deferred app link", e10);
        }
    }

    public static Bundle oZ7qYn(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, oZ7qYn((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i10 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            bundleArr[i10] = oZ7qYn(jSONArray.getJSONObject(i10));
                            i10++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new HicDZW("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            strArr[i10] = jSONArray.get(i10).toString();
                            i10++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    public static JSONObject osx7Pl0E(Uri uri) {
        if (btgy23u.MY3jR.zDWsfFRp(MY3jR.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, MY3jR.class);
            return null;
        }
    }

    public static void zDWsfFRp(Context context, AAnYcst aAnYcst) {
        eLbhX59K(context, null, aAnYcst);
    }

    public Uri dUI84() {
        return this.aXYSYCVY;
    }
}
