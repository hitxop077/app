package Mn;

import C6.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PxxW8Q1;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.Wl27nX2;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public static MY3jR eszJ2B0a;

    public static MY3jR zDWsfFRp() {
        if (eszJ2B0a == null) {
            eszJ2B0a = new MY3jR();
        }
        return eszJ2B0a;
    }

    public String aXYSYCVY() {
        return "pdc_qrcode_id";
    }

    public boolean dUI84(Context context, String str) {
        if (context == null) {
            return true;
        }
        return AAnYcst.yxejkub(context, CJRCommonNetworkCall.VerticalId.FLIGHT).qLLw0g(str, false, false);
    }

    public Intent eLbhX59K(String str) {
        return PxxW8Q1.eszJ2B0a(str);
    }

    public void eszJ2B0a(Context context) {
        PGzD6265.ivfTYNl(context);
    }

    public Intent ivfTYNl(String str, Context context, CJRHomePageItem cJRHomePageItem) {
        if (str.equalsIgnoreCase(SFMiYa.URL_TRAVEL_HELP)) {
            return Wl27nX2.jAM6dcNA(context);
        }
        return null;
    }

    public void jAM6dcNA(Activity activity, String str, Bundle bundle, VolleyError volleyError) {
        UvR31Td.eTQUrp(activity, str, bundle, volleyError);
    }

    public void mTWLV(Context context, String str, String str2) {
        if (str2 == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("screenName", "/travel");
            map.put("event_category", SFConstants.TRAVEL_HOME);
            map.put("user_id", Lx1jI.mdZSo(context));
            map.put("event_label", str2);
            map.put("event_action", str);
            LNd998w.g6RGH0(map, "custom_event", false, true, false);
        } catch (Exception unused) {
        }
    }

    public final boolean oZ7qYn(Context context, String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(str + "H5TargetedVersion");
        String strANB31q = Lx1jI.aNB31q(context);
        if (TextUtils.isEmpty(strANB31q) || TextUtils.isEmpty(strMO2eijT)) {
            return false;
        }
        return Lx1jI.roOlr(strANB31q, strMO2eijT);
    }

    public String osx7Pl0E(String str) {
        try {
            JSONObject jSONObject = new JSONObject(GTMLoader.pGHyP().mO2eijT("travelrequiredurltype"));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    if (str.equalsIgnoreCase(jSONArray.getString(i10))) {
                        return next;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public void oyaOvpOs(Context context, Intent intent, int i10) {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("languageSelectorDeeplink", "");
        if (TextUtils.isEmpty(strKHUok5hr)) {
            strKHUok5hr = "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/bGFuZGluZz10cnVlIiwicGF0aCI6Ii9oNS1zZXR0aW5nc3Z1ZS92Mi9pbmRleC5odG1sIy9oNS1zZXR0aW5ncy9wcmVmZXJyZWQtbGFuZ3VhZ2UiLCJzcGFyYW1zIjp7InB1bGxSZWZyZXNoIjpmYWxzZSwiY2FuUHVsbERvd24iOmZhbHNlLCJzaG93VGl0bGVCYXIiOnRydWUsInNob3dDcm9zc0J1dHRvbiI6ZmFsc2UsImNsb3NlQnV0dG9uVmlzaWJsZSI6ZmFsc2UsInBheXRtQ2hhbmdlQmFja0J1dHRvbkNvbG9yIjoiIzAwMDAwMCIsImRlZmF1bHRUaXRsZSI6IiAifX0=";
        }
        p745yi.MY3jR.aXYSYCVY(context, strKHUok5hr);
    }

    public final boolean q1ORKN(String str, String str2) {
        List listLRish = GTMLoader.pGHyP().lRish(str2);
        if (listLRish != null && listLRish.size() != 0) {
            for (int i10 = 0; i10 < listLRish.size(); i10++) {
                if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase((String) listLRish.get(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean qLLw0g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.length() >= 2) {
                str = str.substring(str.length() - 2);
            }
            int i10 = Integer.parseInt(str);
            GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("H5RolloutPercent");
            return i10 < gTMLoaderPGHyP.k1RnCK1W(sb2.toString());
        } catch (Exception unused) {
            return false;
        }
    }

    public void rJCQt16(Context context, String str, boolean z10) {
        if (context == null) {
            return;
        }
        AAnYcst.yxejkub(context, CJRCommonNetworkCall.VerticalId.FLIGHT).eImdmIyv(str, z10, false);
    }

    public final boolean rjljd6i(String str) {
        try {
            JSONArray jSONArray = new JSONArray(GTMLoader.pGHyP().mO2eijT("travelForceH5VerticalsV2"));
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (jSONArray.get(i10) != null && str.equalsIgnoreCase(jSONArray.get(i10).toString())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void rtsRj(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, exc, z10, z11);
    }

    public final boolean uTIfLNK0(String str) {
        return GTMLoader.pGHyP().mK94T(str + "UserSegmentedFlowEnabled", false);
    }

    public void uYRSwDm(Context context, String str, String str2, String str3) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(str);
        n1vNRFSd.xAepMXB(str2);
        n1vNRFSd.pIeOLUO0(str3);
        n1vNRFSd.ksKCnVS(PI2oT3rO.XbU7b.SILENT.toString());
        PI2oT3rO.qLLw0g(n1vNRFSd, str2, context);
    }

    public boolean yxejkub(Context context, Exception exc, String str) {
        return UvR31Td.rtsRj(context, exc, str);
    }

    public boolean zPJpxWz(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            String strOsx7Pl0E = osx7Pl0E(str);
            if (!TextUtils.isEmpty(strOsx7Pl0E) && oZ7qYn(context, strOsx7Pl0E)) {
                if (rjljd6i(strOsx7Pl0E) || strOsx7Pl0E.equalsIgnoreCase(SFMiYa.URL_TYPE_FLIGHTTICKET) || strOsx7Pl0E.equalsIgnoreCase(SFMiYa.URL_TYPE_BUSTICKET)) {
                    return true;
                }
                if (!Lx1jI.ywA25jds(context)) {
                    return dUI84(context, "is" + strOsx7Pl0E + "H5");
                }
                String strMdZSo = Lx1jI.mdZSo(context);
                boolean z10 = q1ORKN(strMdZSo, strOsx7Pl0E) || qLLw0g(strMdZSo, strOsx7Pl0E) || uTIfLNK0(strOsx7Pl0E);
                rJCQt16(context, "is" + strOsx7Pl0E + "H5", z10);
                return z10;
            }
        }
        return false;
    }
}
