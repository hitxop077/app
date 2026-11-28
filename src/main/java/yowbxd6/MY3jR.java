package yowbxd6;

import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final AAnYcst zPJpxWz = new AAnYcst(null);
    public final RFQ3AA8 aXYSYCVY;
    public final String dUI84;
    public final EnumC2364MY3jR eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl;
    public final String oZ7qYn;
    public final List osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List aXYSYCVY(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    if (length > 0) {
                        int i10 = 0;
                        while (true) {
                            int i11 = i10 + 1;
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            Intrinsics.checkNotNullExpressionValue(jSONObject, "array.getJSONObject(i)");
                            arrayList.add(eszJ2B0a(jSONObject));
                            if (i11 >= length) {
                                break;
                            }
                            i10 = i11;
                        }
                    }
                } catch (IllegalArgumentException | JSONException unused) {
                }
            }
            return arrayList;
        }

        public AAnYcst() {
        }

        public final MY3jR eszJ2B0a(JSONObject mapping) throws JSONException {
            int length;
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            String eventName = mapping.getString(qYkcJkCHDCbfS.DsU);
            String string = mapping.getString("method");
            Intrinsics.checkNotNullExpressionValue(string, "mapping.getString(\"method\")");
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase = string.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            RFQ3AA8 rfq3aa8ValueOf = RFQ3AA8.valueOf(upperCase);
            String string2 = mapping.getString(GAUtil.EVENT_TYPE);
            Intrinsics.checkNotNullExpressionValue(string2, "mapping.getString(\"event_type\")");
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase2 = string2.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
            EnumC2364MY3jR enumC2364MY3jRValueOf = EnumC2364MY3jR.valueOf(upperCase2);
            String appVersion = mapping.getString(SFMiYa.COUNTLY_KEY_APP_VERSION);
            JSONArray jSONArray = mapping.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length2 = jSONArray.length();
            if (length2 > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jsonPath = jSONArray.getJSONObject(i10);
                    Intrinsics.checkNotNullExpressionValue(jsonPath, "jsonPath");
                    arrayList.add(new yowbxd6.RFQ3AA8(jsonPath));
                    if (i11 >= length2) {
                        break;
                    }
                    i10 = i11;
                }
            }
            String pathType = mapping.optString("path_type", "absolute");
            JSONArray jSONArrayOptJSONArray = mapping.optJSONArray("parameters");
            int i12 = 0;
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                while (true) {
                    int i13 = i12 + 1;
                    JSONObject jsonParameter = jSONArrayOptJSONArray.getJSONObject(i12);
                    Intrinsics.checkNotNullExpressionValue(jsonParameter, "jsonParameter");
                    arrayList2.add(new yowbxd6.AAnYcst(jsonParameter));
                    if (i13 >= length) {
                        break;
                    }
                    i12 = i13;
                }
            }
            String componentId = mapping.optString(SprintAnalyticsParams.COMPONENT_ID);
            String activityName = mapping.optString(SFMiYa.EXTRA_INTENT_SELECT_CITY_ACTIVITY_NAME);
            Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
            Intrinsics.checkNotNullExpressionValue(appVersion, "appVersion");
            Intrinsics.checkNotNullExpressionValue(componentId, "componentId");
            Intrinsics.checkNotNullExpressionValue(pathType, "pathType");
            Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
            return new MY3jR(eventName, rfq3aa8ValueOf, enumC2364MY3jRValueOf, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
        }
    }

    /* JADX INFO: renamed from: yowbxd6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum EnumC2364MY3jR {
        CLICK,
        SELECTED,
        TEXT_CHANGED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC2364MY3jR[] valuesCustom() {
            EnumC2364MY3jR[] enumC2364MY3jRArrValuesCustom = values();
            return (EnumC2364MY3jR[]) Arrays.copyOf(enumC2364MY3jRArrValuesCustom, enumC2364MY3jRArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum RFQ3AA8 {
        MANUAL,
        INFERENCE;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static RFQ3AA8[] valuesCustom() {
            RFQ3AA8[] rfq3aa8ArrValuesCustom = values();
            return (RFQ3AA8[]) Arrays.copyOf(rfq3aa8ArrValuesCustom, rfq3aa8ArrValuesCustom.length);
        }
    }

    public MY3jR(String eventName, RFQ3AA8 method, EnumC2364MY3jR type, String appVersion, List path, List parameters, String componentId, String pathType, String activityName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(pathType, "pathType");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.eszJ2B0a = eventName;
        this.aXYSYCVY = method;
        this.eLbhX59K = type;
        this.zDWsfFRp = appVersion;
        this.ivfTYNl = path;
        this.osx7Pl0E = parameters;
        this.dUI84 = componentId;
        this.oZ7qYn = pathType;
        this.rjljd6i = activityName;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final List eLbhX59K() {
        List listUnmodifiableList = Collections.unmodifiableList(this.osx7Pl0E);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(parameters)");
        return listUnmodifiableList;
    }

    public final String eszJ2B0a() {
        return this.rjljd6i;
    }

    public final List zDWsfFRp() {
        List listUnmodifiableList = Collections.unmodifiableList(this.ivfTYNl);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(path)");
        return listUnmodifiableList;
    }
}
