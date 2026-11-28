package net.one97.paytm.oauth.sprint.login.layout;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Bv3FS {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public Bv3FS(String versionKey, int i10) {
        Intrinsics.checkNotNullParameter(versionKey, "versionKey");
        this.eszJ2B0a = versionKey;
        this.aXYSYCVY = i10;
    }

    public final JsonObject aXYSYCVY(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(JsonParser.parseString(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        JsonElement jsonElement = (JsonElement) objM429constructorimpl;
        if (jsonElement == null) {
            return null;
        }
        if (!jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        if (jsonElement != null) {
            return jsonElement.getAsJsonObject();
        }
        return null;
    }

    public final Integer eLbhX59K(JsonObject jsonObject) {
        Number asNumber;
        JsonElement jsonElement = jsonObject.get(this.eszJ2B0a);
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.isNumber()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (asNumber = jsonPrimitive.getAsNumber()) != null) {
                Integer numValueOf = Integer.valueOf(asNumber.intValue());
                if (numValueOf.intValue() != asNumber.doubleValue()) {
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() > 0) {
                    return numValueOf;
                }
            }
        }
        return null;
    }

    public final Gyx10a eszJ2B0a(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JsonObject jsonObjectAXYSYCVY = aXYSYCVY(json);
        Integer numELbhX59K = jsonObjectAXYSYCVY != null ? eLbhX59K(jsonObjectAXYSYCVY) : null;
        if (jsonObjectAXYSYCVY == null) {
            return new Gyx10a.AAnYcst("not a JSON object");
        }
        if (numELbhX59K != null) {
            return numELbhX59K.intValue() > this.aXYSYCVY ? new Gyx10a.RFQ3AA8(numELbhX59K.intValue(), this.aXYSYCVY) : new Gyx10a.MY3jR(numELbhX59K.intValue());
        }
        return new Gyx10a.AAnYcst("missing or non-integer " + this.eszJ2B0a);
    }
}
