package y4gxcc7c;

import android.os.Build;
import dwu4u.RkdvoZ;
import java.io.File;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final AAnYcst oZ7qYn = new AAnYcst(null);
    public EnumC2354RFQ3AA8 aXYSYCVY;
    public Long dUI84;
    public JSONArray eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public String osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC2354RFQ3AA8 aXYSYCVY(String str) {
            if (StringsKt.startsWith$default(str, "crash_log_", false, 2, (Object) null)) {
                return EnumC2354RFQ3AA8.CrashReport;
            }
            if (StringsKt.startsWith$default(str, "shield_log_", false, 2, (Object) null)) {
                return EnumC2354RFQ3AA8.CrashShield;
            }
            if (StringsKt.startsWith$default(str, "thread_check_log_", false, 2, (Object) null)) {
                return EnumC2354RFQ3AA8.ThreadCheck;
            }
            if (StringsKt.startsWith$default(str, "analysis_log_", false, 2, (Object) null)) {
                return EnumC2354RFQ3AA8.Analysis;
            }
            return StringsKt.startsWith$default(str, "anr_log_", false, 2, (Object) null) ? EnumC2354RFQ3AA8.AnrReport : EnumC2354RFQ3AA8.Unknown;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EnumC2354RFQ3AA8.valuesCustom().length];
            iArr[EnumC2354RFQ3AA8.Analysis.ordinal()] = 1;
            iArr[EnumC2354RFQ3AA8.AnrReport.ordinal()] = 2;
            iArr[EnumC2354RFQ3AA8.CrashReport.ordinal()] = 3;
            iArr[EnumC2354RFQ3AA8.CrashShield.ordinal()] = 4;
            iArr[EnumC2354RFQ3AA8.ThreadCheck.ordinal()] = 5;
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public static final RFQ3AA8 aXYSYCVY(Throwable th2, EnumC2354RFQ3AA8 t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            return new RFQ3AA8(th2, t10, (DefaultConstructorMarker) null);
        }

        public static final RFQ3AA8 eLbhX59K(JSONArray features) {
            Intrinsics.checkNotNullParameter(features, "features");
            return new RFQ3AA8(features, (DefaultConstructorMarker) null);
        }

        public static final RFQ3AA8 eszJ2B0a(String str, String str2) {
            return new RFQ3AA8(str, str2, (DefaultConstructorMarker) null);
        }

        public static final RFQ3AA8 zDWsfFRp(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new RFQ3AA8(file, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: renamed from: y4gxcc7c.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC2354RFQ3AA8 {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        /* JADX INFO: renamed from: y4gxcc7c.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[EnumC2354RFQ3AA8.valuesCustom().length];
                iArr[EnumC2354RFQ3AA8.Analysis.ordinal()] = 1;
                iArr[EnumC2354RFQ3AA8.AnrReport.ordinal()] = 2;
                iArr[EnumC2354RFQ3AA8.CrashReport.ordinal()] = 3;
                iArr[EnumC2354RFQ3AA8.CrashShield.ordinal()] = 4;
                iArr[EnumC2354RFQ3AA8.ThreadCheck.ordinal()] = 5;
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC2354RFQ3AA8[] valuesCustom() {
            EnumC2354RFQ3AA8[] enumC2354RFQ3AA8ArrValuesCustom = values();
            return (EnumC2354RFQ3AA8[]) Arrays.copyOf(enumC2354RFQ3AA8ArrValuesCustom, enumC2354RFQ3AA8ArrValuesCustom.length);
        }

        public final String getLogPrefix() {
            int i10 = MY3jR.eszJ2B0a[ordinal()];
            if (i10 == 1) {
                return "analysis_log_";
            }
            if (i10 == 2) {
                return "anr_log_";
            }
            if (i10 == 3) {
                return "crash_log_";
            }
            if (i10 != 4) {
                return i10 != 5 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i10 = MY3jR.eszJ2B0a[ordinal()];
            if (i10 == 1) {
                return "Analysis";
            }
            if (i10 == 2) {
                return "AnrReport";
            }
            if (i10 == 3) {
                return "CrashReport";
            }
            if (i10 != 4) {
                return i10 != 5 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    public /* synthetic */ RFQ3AA8(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    public final int aXYSYCVY(RFQ3AA8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l10 = this.dUI84;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.dUI84;
        if (l11 == null) {
            return 1;
        }
        return Intrinsics.compare(l11.longValue(), jLongValue);
    }

    public final void dUI84() {
        if (osx7Pl0E()) {
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Lx1jI.oyaOvpOs(this.eszJ2B0a, toString());
        }
    }

    public final JSONObject eLbhX59K() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.eLbhX59K;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l10 = this.dUI84;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void eszJ2B0a() {
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        Lx1jI.zDWsfFRp(this.eszJ2B0a);
    }

    public final JSONObject ivfTYNl() {
        EnumC2354RFQ3AA8 enumC2354RFQ3AA8 = this.aXYSYCVY;
        int i10 = enumC2354RFQ3AA8 == null ? -1 : LNd998w.eszJ2B0a[enumC2354RFQ3AA8.ordinal()];
        if (i10 == 1) {
            return eLbhX59K();
        }
        if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            return zDWsfFRp();
        }
        return null;
    }

    public final boolean osx7Pl0E() {
        EnumC2354RFQ3AA8 enumC2354RFQ3AA8 = this.aXYSYCVY;
        int i10 = enumC2354RFQ3AA8 == null ? -1 : LNd998w.eszJ2B0a[enumC2354RFQ3AA8.ordinal()];
        if (i10 == 1) {
            return (this.eLbhX59K == null || this.dUI84 == null) ? false : true;
        }
        if (i10 != 2) {
            return ((i10 != 3 && i10 != 4 && i10 != 5) || this.osx7Pl0E == null || this.dUI84 == null) ? false : true;
        }
        return (this.osx7Pl0E == null || this.ivfTYNl == null || this.dUI84 == null) ? false : true;
    }

    public String toString() {
        JSONObject jSONObjectIvfTYNl = ivfTYNl();
        if (jSONObjectIvfTYNl == null) {
            String string = new JSONObject().toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObjectIvfTYNl.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "params.toString()");
        return string2;
    }

    public final JSONObject zDWsfFRp() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.zDWsfFRp;
            if (str != null) {
                jSONObject.put(SFMiYa.COUNTLY_KEY_APP_VERSION, str);
            }
            Long l10 = this.dUI84;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            String str2 = this.ivfTYNl;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.osx7Pl0E;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            EnumC2354RFQ3AA8 enumC2354RFQ3AA8 = this.aXYSYCVY;
            if (enumC2354RFQ3AA8 != null) {
                jSONObject.put("type", enumC2354RFQ3AA8);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public /* synthetic */ RFQ3AA8(Throwable th2, EnumC2354RFQ3AA8 enumC2354RFQ3AA8, DefaultConstructorMarker defaultConstructorMarker) {
        this(th2, enumC2354RFQ3AA8);
    }

    public /* synthetic */ RFQ3AA8(JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONArray);
    }

    public RFQ3AA8(JSONArray jSONArray) {
        this.aXYSYCVY = EnumC2354RFQ3AA8.Analysis;
        this.dUI84 = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.eLbhX59K = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.dUI84));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ANALYSIS_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.eszJ2B0a = string;
    }

    public RFQ3AA8(Throwable th2, EnumC2354RFQ3AA8 enumC2354RFQ3AA8) {
        this.aXYSYCVY = enumC2354RFQ3AA8;
        this.zDWsfFRp = RkdvoZ.n84TFkA9();
        this.ivfTYNl = Lx1jI.ivfTYNl(th2);
        this.osx7Pl0E = Lx1jI.oZ7qYn(th2);
        this.dUI84 = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(enumC2354RFQ3AA8.getLogPrefix());
        stringBuffer.append(String.valueOf(this.dUI84));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
        this.eszJ2B0a = string;
    }

    public RFQ3AA8(String str, String str2) {
        this.aXYSYCVY = EnumC2354RFQ3AA8.AnrReport;
        this.zDWsfFRp = RkdvoZ.n84TFkA9();
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.dUI84));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.eszJ2B0a = string;
    }

    public RFQ3AA8(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        this.eszJ2B0a = name;
        this.aXYSYCVY = oZ7qYn.aXYSYCVY(name);
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        JSONObject jSONObjectJAM6dcNA = Lx1jI.jAM6dcNA(this.eszJ2B0a, true);
        if (jSONObjectJAM6dcNA != null) {
            this.dUI84 = Long.valueOf(jSONObjectJAM6dcNA.optLong("timestamp", 0L));
            this.zDWsfFRp = jSONObjectJAM6dcNA.optString(SFMiYa.COUNTLY_KEY_APP_VERSION, null);
            this.ivfTYNl = jSONObjectJAM6dcNA.optString("reason", null);
            this.osx7Pl0E = jSONObjectJAM6dcNA.optString("callstack", null);
            this.eLbhX59K = jSONObjectJAM6dcNA.optJSONArray("feature_names");
        }
    }
}
