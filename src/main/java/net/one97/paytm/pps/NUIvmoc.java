package net.one97.paytm.pps;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.paytm.utils.PI2oT3rO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.HarmfulAppInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NUIvmoc {
    public static volatile boolean aXYSYCVY;
    public static volatile int eLbhX59K;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();
    public static volatile String zDWsfFRp = "";
    public static final Set ivfTYNl = new LinkedHashSet();
    public static final int osx7Pl0E = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AppProtecttInteractorContract.SdkCallBacks {
        @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.SdkCallBacks
        public void safe(HashMap response) {
            Intrinsics.checkNotNullParameter(response, "response");
            NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
            Map mapEImdmIyv = nUIvmoc.eImdmIyv(response);
            nUIvmoc.jdF33N(mapEImdmIyv);
            nUIvmoc.rJCQt16("safe callback", mapEImdmIyv);
            nUIvmoc.bsO5Vo("safe", mapEImdmIyv);
            boolean unused = NUIvmoc.aXYSYCVY;
            int unused2 = NUIvmoc.eLbhX59K;
        }

        @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.SdkCallBacks
        public void vulnerable(HashMap response) throws JSONException {
            Intrinsics.checkNotNullParameter(response, "response");
            NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
            Map mapEImdmIyv = nUIvmoc.eImdmIyv(response);
            nUIvmoc.jdF33N(mapEImdmIyv);
            if (NUIvmoc.aXYSYCVY) {
                nUIvmoc.oyaOvpOs();
            }
            nUIvmoc.rJCQt16("vulnerable callback", mapEImdmIyv);
            nUIvmoc.bsO5Vo("vulnerable", mapEImdmIyv);
            boolean unused = NUIvmoc.aXYSYCVY;
            int unused2 = NUIvmoc.eLbhX59K;
        }
    }

    public final void bsO5Vo(String str, Map map) {
        if (map.isEmpty()) {
            sMxPLer(str, eLbhX59K, p497q7.SFMiYa.SMS_CONSENT_LIST_V2, aXYSYCVY, zDWsfFRp);
            rjljd6i();
            return;
        }
        boolean z10 = false;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Response response = (Response) entry.getValue();
            NUIvmoc nUIvmoc = eszJ2B0a;
            if (ivfTYNl.add(nUIvmoc.mK94T(iIntValue, response.getVulnerabilityCode()))) {
                String strJAM6dcNA = nUIvmoc.jAM6dcNA(response.getVulnerabilityActionRequired());
                String string = new JSONArray().put(nUIvmoc.nyeBEo(iIntValue, response)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                nUIvmoc.sMxPLer(str, iIntValue, string, nUIvmoc.yxejkub(response), strJAM6dcNA);
                z10 = true;
            }
        }
        if (z10) {
            rjljd6i();
        }
    }

    public final void c1pvtY(String str, Response response) throws JSONException {
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        int iIntValue = vulnerabilityCode != null ? vulnerabilityCode.intValue() : 0;
        String strJAM6dcNA = jAM6dcNA(response.getVulnerabilityActionRequired());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ua", str);
        jSONObject.put("vc", response.getVulnerabilityCode());
        jSONObject.put("va", response.getVulnerabilityActionRequired());
        String blockListApp = response.getBlockListApp();
        if (blockListApp == null) {
            blockListApp = "";
        }
        jSONObject.put("bl", blockListApp);
        jSONObject.put("ha", eszJ2B0a.eTQUrp(response.getListOfAppPkgName()));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("ProtecttThreat", "userActionForEvent", string, strJAM6dcNA, iIntValue, 0L);
        rjljd6i();
    }

    public final Map eImdmIyv(HashMap map) {
        for (int i10 = 0; i10 < 3; i10++) {
            try {
                return new HashMap(map);
            } catch (RuntimeException unused) {
            }
        }
        return MapsKt.emptyMap();
    }

    public final JSONArray eTQUrp(ArrayList arrayList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                HarmfulAppInfo harmfulAppInfo = (HarmfulAppInfo) it2.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(p497q7.SFMiYa.ENABLE_OPERATOR_WITH_VOWEL_AN, harmfulAppInfo.getAppName());
                jSONObject.put("pn", harmfulAppInfo.getPackageName());
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public final String jAM6dcNA(String str) {
        if (StringsKt.equals(str, ThreatDetectionStatus.VULN_ACTION_BLOCK, true)) {
            return ThreatDetectionStatus.VULN_ACTION_BLOCK;
        }
        if (StringsKt.equals(str, "Close", true)) {
            return "Close";
        }
        if (StringsKt.equals(str, ThreatDetectionStatus.VULN_ACTION_WARNING, true)) {
            return ThreatDetectionStatus.VULN_ACTION_WARNING;
        }
        if (StringsKt.equals(str, ThreatDetectionStatus.VULN_ACTION_LOG, true)) {
            return ThreatDetectionStatus.VULN_ACTION_LOG;
        }
        return str == null ? "" : str;
    }

    public final void jdF33N(Map map) {
        Map.Entry entryOZ7qYn = oZ7qYn(map);
        aXYSYCVY = entryOZ7qYn != null;
        eLbhX59K = entryOZ7qYn != null ? ((Number) entryOZ7qYn.getKey()).intValue() : 0;
        zDWsfFRp = n84TFkA9(map, entryOZ7qYn);
    }

    public final String mK94T(int i10, Integer num) {
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        return i10 + p497q7.SFMiYa.COLON + obj;
    }

    public final boolean mTWLV() {
        return aXYSYCVY;
    }

    public final String n84TFkA9(Map map, Map.Entry entry) {
        Object next;
        if (map.isEmpty()) {
            return "";
        }
        if (entry == null) {
            Iterator it2 = map.entrySet().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.equals(((Response) ((Map.Entry) next).getValue()).getVulnerabilityActionRequired(), ThreatDetectionStatus.VULN_ACTION_LOG, true));
            entry = (Map.Entry) next;
            if (entry == null) {
                entry = (Map.Entry) CollectionsKt.first(map.entrySet());
            }
        }
        return jAM6dcNA(((Response) entry.getValue()).getVulnerabilityActionRequired());
    }

    public final JSONObject nyeBEo(int i10, Response response) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("vc", response.getVulnerabilityCode());
        jSONObject.put("va", response.getVulnerabilityActionRequired());
        String blockListApp = response.getBlockListApp();
        if (blockListApp == null) {
            blockListApp = "";
        }
        jSONObject.put("bl", blockListApp);
        jSONObject.put("ha", eszJ2B0a.eTQUrp(response.getListOfAppPkgName()));
        return jSONObject;
    }

    public final Map.Entry oZ7qYn(Map map) {
        Object obj;
        Object next;
        Object next2;
        Iterator it2 = map.entrySet().iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((Response) ((Map.Entry) next).getValue()).getVulnerabilityActionRequired(), ThreatDetectionStatus.VULN_ACTION_BLOCK, true));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            Iterator it3 = map.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!StringsKt.equals(((Response) ((Map.Entry) next2).getValue()).getVulnerabilityActionRequired(), "Close", true));
            entry = (Map.Entry) next2;
            if (entry == null) {
                for (Object obj2 : map.entrySet()) {
                    if (StringsKt.equals(((Response) ((Map.Entry) obj2).getValue()).getVulnerabilityActionRequired(), ThreatDetectionStatus.VULN_ACTION_WARNING, true)) {
                        obj = obj2;
                        break;
                    }
                }
                return (Map.Entry) obj;
            }
        }
        return entry;
    }

    public final void oyaOvpOs() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", "threat_detected:true");
        JSONObject jSONObject2 = new JSONObject();
        EventType eventType = EventType.EVENT_PHOENIX;
        jSONObject2.put("brKey", eventType.getValue());
        jSONObject2.put("brData", jSONObject.toString());
        Mi.AAnYcst aAnYcst = Mi.AAnYcst.njNibPNp;
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aAnYcst.eszJ2B0a(eventType, string);
        jSONObject2.toString();
    }

    public final String q1ORKN() {
        return ThreatDetectionStatus.TYPE_PROTECTT;
    }

    public final int qLLw0g() {
        return eLbhX59K;
    }

    public final void rJCQt16(String str, Map map) {
        zPJpxWz(map);
        if (map != null) {
            map.isEmpty();
        }
    }

    public final void rjljd6i() {
        boolean zQ1ORKN = p480pl.MY3jR.q1ORKN();
        boolean isAppInBackgroundState = CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsAppInBackgroundState();
        if (zQ1ORKN || isAppInBackgroundState) {
            return;
        }
        PI2oT3rO.eLbhX59K();
        p066c2.MY3jR.zDWsfFRp();
    }

    public final void rtsRj(String action, Response response) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(response, "response");
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        Objects.toString(wtGiK9b(vulnerabilityCode != null ? vulnerabilityCode.intValue() : 0, response));
        if (StringsKt.equals(action, "SKIPPED", true)) {
            aXYSYCVY = false;
            eLbhX59K = 0;
        }
        c1pvtY(action, response);
    }

    public final void sMxPLer(String str, int i10, String str2, boolean z10, String str3) {
        net.one97.paytm.integrity.MY3jR mY3jR = net.one97.paytm.integrity.MY3jR.eszJ2B0a;
        mY3jR.aXYSYCVY("ProtecttThreat", str, str2, str3, i10, 0L);
        mY3jR.eszJ2B0a("ProtecttThreat", MapsKt.hashMapOf(TuplesKt.to("event_category", "ProtecttThreat"), TuplesKt.to("event_action", str), TuplesKt.to("event_label", String.valueOf(z10)), TuplesKt.to("event_label2", String.valueOf(i10)), TuplesKt.to("event_label3", str3), TuplesKt.to("event_label4", str2), TuplesKt.to("vertical_name", CJRCommonNetworkCall.VerticalId.JARVIS.toString())));
    }

    public final String uTIfLNK0() {
        return zDWsfFRp;
    }

    public final void uYRSwDm() {
        aXYSYCVY = false;
        eLbhX59K = 0;
        zDWsfFRp = "";
        ivfTYNl.clear();
        AppProtecttInteractor.INSTANCE.receiveSdkCallBack(new MY3jR());
    }

    public final JSONObject wtGiK9b(int i10, Response response) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ruleId", i10);
        jSONObject.put("vulnerabilityActionRequired", response.getVulnerabilityActionRequired());
        jSONObject.put("vulnerabilityCode", response.getVulnerabilityCode());
        jSONObject.put("vulnerabilityTitle", response.getVulnerabilityTitle());
        jSONObject.put("status", response.getStatus());
        jSONObject.put("vulnerabilityMessage", response.getVulnerabilityMessage());
        jSONObject.put(Ac.RFQ3AA8.GTM_AMOUNT_ENTRY_TYPE_RECOMMENDATION, response.getRecommendation());
        jSONObject.put("blockListApp", response.getBlockListApp());
        jSONObject.put("clearDataFlag", response.getClearDataFlag());
        jSONObject.put("statusDesc", response.getStatusDesc());
        jSONObject.put("redirecturl", response.getRedirecturl());
        jSONObject.put("listOfAppPkgName", eszJ2B0a.eTQUrp(response.getListOfAppPkgName()).toString());
        return jSONObject;
    }

    public final boolean yxejkub(Response response) {
        return StringsKt.equals(response.getVulnerabilityActionRequired(), ThreatDetectionStatus.VULN_ACTION_BLOCK, true) || StringsKt.equals(response.getVulnerabilityActionRequired(), "Close", true) || StringsKt.equals(response.getVulnerabilityActionRequired(), ThreatDetectionStatus.VULN_ACTION_WARNING, true);
    }

    public final String zPJpxWz(Map map) {
        if (map == null || map.isEmpty()) {
            return p497q7.SFMiYa.SMS_CONSENT_LIST_V2;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            jSONArray.put(eszJ2B0a.wtGiK9b(((Number) entry.getKey()).intValue(), (Response) entry.getValue()));
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
