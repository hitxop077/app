package Jf;

import Ff.BFFTxnModel;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    public final net.one97.paytm.pluginupi.common.model.AAnYcst aXYSYCVY(Gson gson, Context context, String json) {
        CWlPQz9u.MY3jR transactionStatus;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(json, "json");
        String string = StringsKt.trim((CharSequence) json).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            BFFTxnModel bFFTxnModel = (BFFTxnModel) gson.fromJson(string, BFFTxnModel.class);
            if (bFFTxnModel == null || (transactionStatus = bFFTxnModel.getTransactionStatus()) == null) {
                return null;
            }
            return Kf.LNd998w.eszJ2B0a(context, transactionStatus);
        } catch (JsonSyntaxException unused) {
            Fe.AAnYcst.eszJ2B0a.dUI84("PostPaymentSsePayloadParser", "sse_payload_parse_failed", TuplesKt.to("parseKind", "full"), TuplesKt.to("payloadBytes", Integer.valueOf(string.length())), TuplesKt.to("exceptionClass", JsonSyntaxException.class.getSimpleName()));
            return null;
        }
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst eLbhX59K(Gson gson, Context context, String json, String str) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(json, "json");
        String string = StringsKt.trim((CharSequence) json).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            CWlPQz9u.MY3jR mY3jRZDWsfFRp = zDWsfFRp(gson, string, str);
            return mY3jRZDWsfFRp != null ? Kf.LNd998w.eszJ2B0a(context, mY3jRZDWsfFRp) : eszJ2B0a(gson, context, string);
        } catch (JsonSyntaxException unused) {
            Fe.AAnYcst.eszJ2B0a.dUI84("PostPaymentSsePayloadParser", "sse_payload_parse_failed", TuplesKt.to("parseKind", "summary"), TuplesKt.to("payloadBytes", Integer.valueOf(string.length())), TuplesKt.to("exceptionClass", JsonSyntaxException.class.getSimpleName()));
            return null;
        }
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst eszJ2B0a(Gson gson, Context context, String json) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(json, "json");
        String string = StringsKt.trim((CharSequence) json).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            CWlPQz9u.MY3jR mY3jR = (CWlPQz9u.MY3jR) gson.fromJson(string, CWlPQz9u.MY3jR.class);
            if (mY3jR == null) {
                return null;
            }
            return Kf.LNd998w.eszJ2B0a(context, mY3jR);
        } catch (JsonSyntaxException unused) {
            Fe.AAnYcst.eszJ2B0a.dUI84("PostPaymentSsePayloadParser", "sse_payload_parse_failed", TuplesKt.to("parseKind", "flat"), TuplesKt.to("payloadBytes", Integer.valueOf(string.length())), TuplesKt.to("exceptionClass", JsonSyntaxException.class.getSimpleName()));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    public final CWlPQz9u.MY3jR zDWsfFRp(Gson gson, String str, String str2) {
        String string;
        String string2;
        String asString;
        String string3;
        String asString2;
        String asString3;
        String string4;
        String asString4;
        String string5;
        String asString5;
        JsonObject jsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
        if (jsonObject == null || !jsonObject.has("status") || !jsonObject.has("responseCode")) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("status");
        if (jsonElement == null) {
            string = null;
        } else {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement == null || (asString5 = jsonElement.getAsString()) == null) {
                string = null;
            } else {
                string = StringsKt.trim((CharSequence) asString5).toString();
            }
        }
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("txnStatus", string);
        JsonElement jsonElement2 = jsonObject.get("responseCode");
        if (jsonElement2 != null) {
            if (jsonElement2.isJsonNull()) {
                jsonElement2 = null;
            }
            if (jsonElement2 != null && (asString4 = jsonElement2.getAsString()) != null && (string5 = StringsKt.trim((CharSequence) asString4).toString()) != null) {
                if (string5.length() <= 0) {
                    string5 = null;
                }
                if (string5 != null) {
                    jsonObject2.addProperty("rc", string5);
                }
            }
        }
        JsonElement jsonElement3 = jsonObject.get("rrn");
        if (jsonElement3 != null) {
            if (jsonElement3.isJsonNull()) {
                jsonElement3 = null;
            }
            if (jsonElement3 != null && (asString3 = jsonElement3.getAsString()) != null && (string4 = StringsKt.trim((CharSequence) asString3).toString()) != null) {
                if (string4.length() <= 0) {
                    string4 = null;
                }
                if (string4 != null) {
                    jsonObject2.addProperty("rrn", string4);
                }
            }
        }
        Iterator it2 = CollectionsKt.listOf((Object[]) new String[]{"txnId", "requestId"}).iterator();
        do {
            if (!it2.hasNext()) {
                string2 = null;
                break;
            }
            JsonElement jsonElement4 = jsonObject.get((String) it2.next());
            if (jsonElement4 == null) {
                string2 = null;
            } else {
                if (jsonElement4.isJsonNull()) {
                    jsonElement4 = null;
                }
                if (jsonElement4 == null || (asString2 = jsonElement4.getAsString()) == null || (string2 = StringsKt.trim((CharSequence) asString2).toString()) == null || string2.length() <= 0) {
                    string2 = null;
                }
            }
        } while (string2 == null);
        if (string2 == null && (str2 == null || (string2 = StringsKt.trim((CharSequence) str2).toString()) == null || string2.length() <= 0)) {
            string2 = null;
        }
        if (string2 != null) {
            jsonObject2.addProperty("txnId", string2);
            jsonObject2.addProperty("requestId", string2);
        }
        JsonElement jsonElement5 = jsonObject.get("payeeName");
        if (jsonElement5 != null) {
            if (jsonElement5.isJsonNull()) {
                jsonElement5 = null;
            }
            if (jsonElement5 != null && (asString = jsonElement5.getAsString()) != null && (string3 = StringsKt.trim((CharSequence) asString).toString()) != null) {
                String str3 = string3.length() > 0 ? string3 : null;
                if (str3 != null) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("name", str3);
                    jsonObject2.add("payeeDetails", jsonObject3);
                }
            }
        }
        return (CWlPQz9u.MY3jR) gson.fromJson((JsonElement) jsonObject2, CWlPQz9u.MY3jR.class);
    }
}
