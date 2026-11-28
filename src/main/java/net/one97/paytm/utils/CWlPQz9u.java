package net.one97.paytm.utils;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import org.json.JSONArray;
import org.json.JSONObject;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class CWlPQz9u {
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();
    public static ArrayList aXYSYCVY = new ArrayList();
    public static String eLbhX59K = "";
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AppsFlyerRequestListener {
        public final /* synthetic */ Context eszJ2B0a;

        public AAnYcst(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onError(int i10, String p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            CWlPQz9u.eszJ2B0a.ivfTYNl(this.eszJ2B0a, "Failure : p0 -> " + i10 + " p1 -> " + p10);
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onSuccess() {
            CWlPQz9u.eszJ2B0a.ivfTYNl(this.eszJ2B0a, "success");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AppsFlyerRequestListener {
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onError(int i10, String p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            CWlPQz9u.eszJ2B0a.ivfTYNl(this.eszJ2B0a, "Failure : p0 -> " + i10 + " p1 -> " + p10);
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onSuccess() {
            CWlPQz9u.eszJ2B0a.ivfTYNl(this.eszJ2B0a, "success");
        }
    }

    public static /* synthetic */ void qLLw0g(CWlPQz9u cWlPQz9u, Context context, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8, String str9, int i10, Object obj) {
        cWlPQz9u.zPJpxWz(context, str, str2, str3, str4, str5, arrayList, str6, str7, str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str9);
    }

    public final void dUI84(Context context, String str, Map map, String str2) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1("cashback");
        n1vNRFSd.pIeOLUO0(str);
        n1vNRFSd.cNOKsX(String.valueOf(map));
        n1vNRFSd.qTUhfZ("AppsFlyer");
        n1vNRFSd.xAepMXB(str2);
        PI2oT3rO.qLLw0g(n1vNRFSd, str2, context);
    }

    public final void eLbhX59K(Context context) {
        if (context != null) {
            C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
            String strMdZSo = p497q7.Lx1jI.mdZSo(context);
            if (TextUtils.isEmpty(strMdZSo) || StringsKt.equals("success", aAnYcstEszJ2B0a.bsO5Vo("appsflyerEventResponse", "", false), true)) {
                return;
            }
            boolean zQLLw0g = aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.IS_FROM_SIGNUP, false, false);
            CWlPQz9u cWlPQz9u = eszJ2B0a;
            if (zQLLw0g) {
                cWlPQz9u.q1ORKN(context, strMdZSo);
            } else {
                cWlPQz9u.oZ7qYn(context, strMdZSo);
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zQLLw0g);
            arrayList.add(sb2.toString());
            arrayList.add(strMdZSo);
            net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, "CentralAppsFlyer", "appsflyer_retry_auth_action", arrayList, "", "Paytm landing", "growth");
        }
    }

    public final void ivfTYNl(Context context, String str) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("appsflyerEventResponse", str, false);
    }

    public final void oZ7qYn(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                if (p497q7.FtRxP0tp.dUI84() && Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    throw new IllegalAccessError("customerId is null in case of sendLoginEvent");
                }
                Ac.HicDZW.zDWsfFRp(new IllegalAccessError("Customer Id is null in case of sendLoginEvent"));
            }
            HashMap map = new HashMap();
            if (str == null) {
                str = "";
            }
            map.put(AFInAppEventParameterName.CUSTOMER_USER_ID, str);
            map.put("afVerifier", "central");
            uYRSwDm(context, AFInAppEventType.LOGIN, map);
            if (context != null) {
                Ac.Bv3FS.eszJ2B0a.dUI84(context, "login", map, "release");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void osx7Pl0E(Context context) {
        if (context != null) {
            C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
            if (aAnYcstEszJ2B0a.qLLw0g("af_logs_send_one_time", true, false)) {
                ArrayList arrayList = new ArrayList();
                boolean zYwA25jds = p497q7.Lx1jI.ywA25jds(context);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(zYwA25jds);
                arrayList.add(sb2.toString());
                arrayList.add(p497q7.Lx1jI.mdZSo(context));
                arrayList.add(aAnYcstEszJ2B0a.bsO5Vo("appEventTriggerdState1", "", false));
                arrayList.add(aAnYcstEszJ2B0a.bsO5Vo("appEventTriggerdState2", "", false));
                arrayList.add(aAnYcstEszJ2B0a.bsO5Vo("appsflyerEventResponse", "", false));
                arrayList.add(OAuthPreferenceHelper.eszJ2B0a.mTWLV());
                net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, "CentralAppsFlyer", "appsflyer_tracking_action", arrayList, "", "Paytm landing", "growth");
                aAnYcstEszJ2B0a.eImdmIyv("af_logs_send_one_time", false, false);
            }
        }
    }

    public final void q1ORKN(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                if (p497q7.FtRxP0tp.dUI84() && Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    throw new IllegalAccessError("customerId is null in case of sendSignUpEvent");
                }
                Ac.HicDZW.zDWsfFRp(new IllegalAccessError("CustomerId is null in case of sendSignUpEvent"));
            }
            HashMap map = new HashMap();
            if (str == null) {
                str = "";
            }
            map.put(AFInAppEventParameterName.CUSTOMER_USER_ID, str);
            map.put(AFInAppEventParameterName.REGISTRATION_METHOD, "Mobile Device");
            map.put("afVerifier", "central");
            uYRSwDm(context, AFInAppEventType.COMPLETE_REGISTRATION, map);
            if (context != null) {
                Ac.Bv3FS.eszJ2B0a.dUI84(context, "sign_up", map, "release");
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void rjljd6i(Context context, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8) {
        qLLw0g(this, context, str, str2, str3, str4, str5, arrayList, str6, str7, str8, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    public final void uTIfLNK0(Context context, String str, Map map) {
        String str2;
        if (map == null || !map.containsKey("afVerifier")) {
            str2 = "";
        } else {
            Object obj = map != null ? map.get("afVerifier") : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) obj;
        }
        if (!aXYSYCVY(context, str2)) {
            if (context != null) {
                if (str == null) {
                    str = "";
                }
                net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, "CentralAppsFlyer", "afEventNotTriggered", CollectionsKt.arrayListOf(str, str2), "", "home", "growth");
                return;
            }
            return;
        }
        if (str == null) {
            return;
        }
        try {
            if (!p480pl.MY3jR.oZ7qYn()) {
                AppsFlyerLib.getInstance().logEvent(context, str, map);
                return;
            }
            if (context != null) {
                eszJ2B0a.dUI84(context, str, map == null ? new HashMap() : map, SDKConstants.EventType.LocalError);
                if (map != null) {
                    map.toString();
                }
            }
            if (Hc.MY3jR.aXYSYCVY().zDWsfFRp().booleanValue()) {
                AppsFlyerLib.getInstance().logEvent(context, str, map);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void uYRSwDm(Context context, String str, Map map) {
        String str2;
        if (context != null) {
            CWlPQz9u cWlPQz9u = eszJ2B0a;
            String str3 = str;
            if (str3 == null) {
                str3 = " Event triggered";
            }
            cWlPQz9u.zDWsfFRp(context, str3);
        }
        if (map == null || !map.containsKey("afVerifier")) {
            str2 = "";
        } else {
            Object obj = map != null ? map.get("afVerifier") : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) obj;
        }
        if (aXYSYCVY(context, str2) && str != null) {
            try {
                if (!p480pl.MY3jR.oZ7qYn()) {
                    if (context != null) {
                        AppsFlyerLib.getInstance().logEvent(context, str, map, new AAnYcst(context));
                        return;
                    }
                    return;
                }
                if (context != null) {
                    eszJ2B0a.dUI84(context, str, map == null ? new HashMap() : map, SDKConstants.EventType.LocalError);
                    if (map != null) {
                        map.toString();
                    }
                }
                if (!Hc.MY3jR.aXYSYCVY().zDWsfFRp().booleanValue() || context == null) {
                    return;
                }
                AppsFlyerLib.getInstance().logEvent(context, str, map, new MY3jR(context));
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void zDWsfFRp(Context context, String str) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("appEventTriggerdState2", str, false);
    }

    public final void zPJpxWz(Context context, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8, String str9) {
        try {
            HashMap map = new HashMap();
            if (str2 == null) {
                str2 = "";
            }
            map.put(AFInAppEventParameterName.REVENUE, str2);
            if (str4 == null) {
                str4 = "";
            }
            map.put(AFInAppEventParameterName.CONTENT_ID, str4);
            if (str6 == null) {
                str6 = "";
            }
            map.put(AFInAppEventParameterName.QUANTITY, str6);
            map.put(AFInAppEventParameterName.CURRENCY, "INR");
            if (str5 == null) {
                str5 = "";
            }
            map.put("af_order_id", str5);
            if (str3 == null) {
                str3 = "";
            }
            map.put(AFInAppEventParameterName.PRICE, str3);
            if (str7 == null) {
                str7 = "";
            }
            map.put(AFInAppEventParameterName.PARAM_5, str7);
            if (str8 == null) {
                str8 = "";
            }
            map.put(AFInAppEventParameterName.PARAM_4, str8);
            map.put(AFInAppEventParameterName.CONTENT_TYPE, "product");
            if (str9 != null && str9.length() != 0) {
                if (str9 == null) {
                    str9 = "";
                }
                map.put("afVerifier", str9);
            }
            if (arrayList != null && arrayList.size() >= 3) {
                Object obj = arrayList.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Object obj2 = arrayList.get(1);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                Object obj3 = arrayList.get(2);
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                map.put(AFInAppEventParameterName.PARAM_1, (String) obj);
                map.put(AFInAppEventParameterName.PARAM_2, (String) obj2);
                map.put(AFInAppEventParameterName.PARAM_3, (String) obj3);
            }
            uTIfLNK0(context, str, map);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final boolean aXYSYCVY(Context context, String str) {
        String lowerCase;
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("afVerifier");
        String str2 = pJAFbdR.VjUashb;
        Intrinsics.checkNotNullExpressionValue(strMO2eijT, str2);
        if (strMO2eijT.length() == 0) {
            return true;
        }
        try {
            String str3 = eLbhX59K;
            if (str3 == null || str3.length() == 0 || str == null || str.length() == 0) {
                JSONObject jSONObject = new JSONObject(strMO2eijT);
                eLbhX59K = jSONObject.getString("minV");
                JSONArray jSONArray = jSONObject.getJSONArray("vAlwd");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (ExtensionsKt.isNotNullNotBlank(jSONArray.getString(i10))) {
                        ArrayList arrayList = aXYSYCVY;
                        String string = jSONArray.getString(i10);
                        Intrinsics.checkNotNullExpressionValue(string, str2);
                        String lowerCase2 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        arrayList.add(lowerCase2);
                    }
                }
            }
            if (!Intrinsics.areEqual(eLbhX59K, "") && net.one97.paytm.referral.utility.GU39Hcg.eszJ2B0a(context, eLbhX59K)) {
                ArrayList arrayList2 = aXYSYCVY;
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                return CollectionsKt.contains(arrayList2, lowerCase);
            }
        } catch (Exception unused) {
        }
        return true;
    }
}
