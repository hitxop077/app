package Aq;

import Tm.Ulw.WLAGPlVMjw;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 implements AAnYcst {
    @Override // Aq.AAnYcst
    public JSONObject aXYSYCVY(p782zq.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        try {
            if (data instanceof p753yq.MY3jR) {
                jSONObject.put(SDKConstants.EVENTTYPE, ((p753yq.MY3jR) data).zPJpxWz());
                jSONObject.put("mid", ((p753yq.MY3jR) data).q1ORKN());
                jSONObject.put("orderid", ((p753yq.MY3jR) data).uTIfLNK0());
                jSONObject.put("os", data.eszJ2B0a());
                jSONObject.put("osversion", data.aXYSYCVY());
                jSONObject.put("timestamp", data.eLbhX59K());
                jSONObject.put("env", ((p753yq.MY3jR) data).rjljd6i());
                jSONObject.put("eventid", data.dUI84());
                jSONObject.put(SFMiYa.EXTRAS, new JSONObject(((p753yq.MY3jR) data).qLLw0g()));
                return jSONObject;
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    @Override // Aq.AAnYcst
    public p782zq.AAnYcst eLbhX59K(String data) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject(data);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(SFMiYa.EXTRAS);
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String it2 = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                String strOptString = jSONObjectOptJSONObject.optString(it2);
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonTemp.optString(it)");
                linkedHashMap.put(it2, strOptString);
            }
        }
        p753yq.MY3jR mY3jR = new p753yq.MY3jR(jSONObject.optString("mid"), jSONObject.optString("orderid"), jSONObject.optString(SDKConstants.EVENTTYPE), jSONObject.optString("env"), linkedHashMap);
        String strOptString2 = jSONObject.optString("timestamp");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"timestamp\")");
        mY3jR.osx7Pl0E(strOptString2);
        mY3jR.oZ7qYn(jSONObject.optLong("eventid"));
        String strOptString3 = jSONObject.optString("os");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"os\")");
        mY3jR.zDWsfFRp(strOptString3);
        String strOptString4 = jSONObject.optString("osversion");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(\"osversion\")");
        mY3jR.ivfTYNl(strOptString4);
        return mY3jR;
    }

    public final String zDWsfFRp(int i10) {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Iterable) new CharRange('A', 'Z'), (Iterable) new CharRange('a', 'z')), (Iterable) new CharRange('0', '9'));
        IntRange intRange = new IntRange(1, i10);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it2 = intRange.iterator();
        while (it2.hasNext()) {
            ((IntIterator) it2).nextInt();
            Character ch2 = (Character) CollectionsKt.random(listPlus, Random.INSTANCE);
            ch2.charValue();
            arrayList.add(ch2);
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    @Override // Aq.AAnYcst
    public JSONObject eszJ2B0a(p782zq.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        try {
            if (data instanceof p753yq.MY3jR) {
                jSONObject.put(SDKConstants.EVENTTYPE, ((p753yq.MY3jR) data).zPJpxWz());
                jSONObject.put("mid", ((p753yq.MY3jR) data).q1ORKN());
                jSONObject.put("orderid", ((p753yq.MY3jR) data).uTIfLNK0());
                jSONObject.put("os", data.eszJ2B0a());
                jSONObject.put(WLAGPlVMjw.nIIH, data.aXYSYCVY());
                jSONObject.put("timestamp", String.valueOf(System.currentTimeMillis()));
                jSONObject.put("env", ((p753yq.MY3jR) data).rjljd6i());
                jSONObject.put("primaryKey", data.dUI84() + zDWsfFRp(6));
                jSONObject.put("eventid", data.dUI84());
                for (Map.Entry entry : ((p753yq.MY3jR) data).qLLw0g().entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }
}
