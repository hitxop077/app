package p381mc;

import Ac.RFQ3AA8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONObject;
import p480pl.MY3jR;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public static final String aXYSYCVY(JSONObject jSONObject, String str, String str2) {
        String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString(str)) != null) {
            if (StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                return strOptString;
            }
        }
        return str2;
    }

    public final String dUI84() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("sipUrl", "wss://agentic-voice-opensips-appcalling.paytm.com/");
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    public final String eLbhX59K() {
        return Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public final MY3jR eszJ2B0a() {
        Object objM429constructorimpl;
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("agenticBotConfig");
        JSONObject jSONObject = null;
        if (strMO2eijT != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(new JSONObject(strMO2eijT));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        return new MY3jR(aXYSYCVY(jSONObject, "tenant", RFQ3AA8.GTM_POSTPAID_OCL), aXYSYCVY(jSONObject, "org", "CST"), aXYSYCVY(jSONObject, "businessVertical", "AMA"), aXYSYCVY(jSONObject, "scenario", "support"), aXYSYCVY(jSONObject, "scenarioSubType", "all"), aXYSYCVY(jSONObject, "channel", "app-voice"), aXYSYCVY(jSONObject, "partner", "OCL-SAAS"), aXYSYCVY(jSONObject, "subOrg", SFMiYa.YOUR_ORDERS_ALL_LIST), osx7Pl0E(jSONObject));
    }

    public final String ivfTYNl() {
        return (MY3jR.uTIfLNK0() || MY3jR.mTWLV()) ? "DEBUG" : "ERROR";
    }

    public final String oZ7qYn() {
        String strD3penA = LNd998w.d3penA(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        if (strD3penA == null || StringsKt.isBlank(strD3penA)) {
            return null;
        }
        return strD3penA;
    }

    public final Map osx7Pl0E(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("scenarioData")) == null) {
            return MapsKt.emptyMap();
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceAsSequence) {
            linkedHashMap.put(obj, jSONObjectOptJSONObject.optString((String) obj));
        }
        return linkedHashMap;
    }

    public final String zDWsfFRp() {
        String strELbhX59K = eLbhX59K();
        if (strELbhX59K == null) {
            return "3308486@agentic-voice-opensips-appcalling.paytm.com";
        }
        if (StringsKt.isBlank(strELbhX59K)) {
            strELbhX59K = null;
        }
        if (strELbhX59K == null) {
            return "3308486@agentic-voice-opensips-appcalling.paytm.com";
        }
        String str = strELbhX59K + "@agentic-voice-opensips-appcalling.paytm.com";
        return str != null ? str : "3308486@agentic-voice-opensips-appcalling.paytm.com";
    }
}
