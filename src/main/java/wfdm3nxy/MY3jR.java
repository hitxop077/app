package wfdm3nxy;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import y4gxcc7c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C2319MY3jR zDWsfFRp = new C2319MY3jR(null);
    public String aXYSYCVY;
    public Long eLbhX59K;
    public String eszJ2B0a;

    /* JADX INFO: renamed from: wfdm3nxy.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2319MY3jR {
        public /* synthetic */ C2319MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2319MY3jR() {
        }
    }

    public MY3jR(String str) {
        this.eLbhX59K = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.aXYSYCVY = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l10 = this.eLbhX59K;
        if (l10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        stringBuffer.append(l10.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ERROR_REPORT_PREFIX)\n            .append(timestamp as Long)\n            .append(\".json\")\n            .toString()");
        this.eszJ2B0a = string;
    }

    public final int aXYSYCVY(MY3jR data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l10 = this.eLbhX59K;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.eLbhX59K;
        if (l11 == null) {
            return 1;
        }
        return Intrinsics.compare(l11.longValue(), jLongValue);
    }

    public final JSONObject eLbhX59K() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l10 = this.eLbhX59K;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            jSONObject.put("error_message", this.aXYSYCVY);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void eszJ2B0a() {
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        Lx1jI.zDWsfFRp(this.eszJ2B0a);
    }

    public final void ivfTYNl() {
        if (zDWsfFRp()) {
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Lx1jI.oyaOvpOs(this.eszJ2B0a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectELbhX59K = eLbhX59K();
        if (jSONObjectELbhX59K == null) {
            return super.toString();
        }
        String string = jSONObjectELbhX59K.toString();
        Intrinsics.checkNotNullExpressionValue(string, "params.toString()");
        return string;
    }

    public final boolean zDWsfFRp() {
        return (this.aXYSYCVY == null || this.eLbhX59K == null) ? false : true;
    }

    public MY3jR(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        this.eszJ2B0a = name;
        JSONObject jSONObjectJAM6dcNA = Lx1jI.jAM6dcNA(name, true);
        if (jSONObjectJAM6dcNA != null) {
            this.eLbhX59K = Long.valueOf(jSONObjectJAM6dcNA.optLong("timestamp", 0L));
            this.aXYSYCVY = jSONObjectJAM6dcNA.optString("error_message", null);
        }
    }
}
