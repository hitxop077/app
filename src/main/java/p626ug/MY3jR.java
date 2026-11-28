package p626ug;

import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aXYSYCVY(Object obj) {
        JSONObject jSONObjectELbhX59K = eLbhX59K(obj);
        if (jSONObjectELbhX59K == null) {
            return false;
        }
        return jSONObjectELbhX59K.has("link");
    }

    public final JSONObject eLbhX59K(Object obj) {
        JSONObject jSONObjectZDWsfFRp;
        if (obj == null || (jSONObjectZDWsfFRp = zDWsfFRp(obj)) == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectZDWsfFRp.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        String strOptString = jSONObjectZDWsfFRp.optString("data", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString).toString();
        if (string.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                return new JSONObject(string);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m435isFailureimpl(Result.m429constructorimpl(ResultKt.createFailure(th2)));
            }
        }
        if (jSONObjectZDWsfFRp.has("link")) {
            return jSONObjectZDWsfFRp;
        }
        return null;
    }

    public final String eszJ2B0a(Object obj) {
        JSONObject jSONObjectELbhX59K = eLbhX59K(obj);
        if (jSONObjectELbhX59K == null) {
            return null;
        }
        String strOptString = jSONObjectELbhX59K.optString("link");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString).toString();
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    public final JSONObject zDWsfFRp(Object obj) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(new JSONObject(StringsKt.trim((CharSequence) obj).toString()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(new JSONObject(new Gson().toJson(obj)));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        return (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }
}
