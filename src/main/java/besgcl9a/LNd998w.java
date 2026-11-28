package besgcl9a;

import android.os.Bundle;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements Serializable {
    private static final int MAX_IDENTIFIER_LENGTH = 40;
    private static final long serialVersionUID = 1;
    private final String checksum;
    private final boolean inBackground;
    private final boolean isImplicit;
    private final JSONObject jsonObject;
    private final String name;
    public static final MY3jR Companion = new MY3jR(null);
    private static final HashSet<String> validatedIdentifiers = new HashSet<>();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable {
        public static final MY3jR Companion = new MY3jR(null);
        private static final long serialVersionUID = 20160803001L;
        private final String checksum;
        private final boolean inBackground;
        private final boolean isImplicit;
        private final String jsonString;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(String jsonString, boolean z10, boolean z11, String str) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            this.jsonString = jsonString;
            this.isImplicit = z10;
            this.inBackground = z11;
            this.checksum = str;
        }

        private final Object readResolve() throws ObjectStreamException, JSONException {
            return new LNd998w(this.jsonString, this.isImplicit, this.inBackground, this.checksum, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eLbhX59K(String str) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(charsetName)");
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = str.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                messageDigest.update(bytes, 0, bytes.length);
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
                return hby71.W7Cnq5.eLbhX59K(bArrDigest);
            } catch (UnsupportedEncodingException e10) {
                dwu4u.RkdvoZ.wZvYQ("Failed to generate checksum: ", e10);
                return "1";
            } catch (NoSuchAlgorithmException e11) {
                dwu4u.RkdvoZ.wZvYQ("Failed to generate checksum: ", e11);
                return "0";
            }
        }

        public final void zDWsfFRp(String str) {
            boolean zContains;
            if (str == null || str.length() == 0 || str.length() > 40) {
                if (str == null) {
                    str = "<None Provided>";
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
                throw new ui8rywy.HicDZW(str2);
            }
            synchronized (LNd998w.validatedIdentifiers) {
                zContains = LNd998w.validatedIdentifiers.contains(str);
                Unit unit = Unit.INSTANCE;
            }
            if (zContains) {
                return;
            }
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").matches(str)) {
                synchronized (LNd998w.validatedIdentifiers) {
                    LNd998w.validatedIdentifiers.add(str);
                }
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
                throw new ui8rywy.HicDZW(str3);
            }
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LNd998w(String str, boolean z10, boolean z11, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, z11, str2);
    }

    private final String calculateChecksum() {
        MY3jR mY3jR = Companion;
        String string = this.jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return mY3jR.eLbhX59K(string);
    }

    private final JSONObject getJSONObjectForAppEvent(String str, String str2, Double d10, Bundle bundle, UUID uuid) throws JSONException {
        Companion.zDWsfFRp(str2);
        JSONObject jSONObject = new JSONObject();
        String strIvfTYNl = y6wqyh.MY3jR.ivfTYNl(str2);
        if (Intrinsics.areEqual(strIvfTYNl, str2)) {
            strIvfTYNl = ufqbs2.N1vNRFSd.zDWsfFRp(str2);
        }
        jSONObject.put("_eventName", strIvfTYNl);
        jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map<String, String> mapValidateParameters = validateParameters(bundle);
            for (String str3 : mapValidateParameters.keySet()) {
                jSONObject.put(str3, mapValidateParameters.get(str3));
            }
        }
        if (d10 != null) {
            jSONObject.put("_valueToSum", d10.doubleValue());
        }
        if (this.inBackground) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.isImplicit) {
            jSONObject.put("_implicitlyLogged", "1");
            return jSONObject;
        }
        dwu4u.Gyx10a.MY3jR mY3jR = dwu4u.Gyx10a.ivfTYNl;
        ui8rywy.ItX6BnZf itX6BnZf = ui8rywy.ItX6BnZf.APP_EVENTS;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "eventObject.toString()");
        mY3jR.eLbhX59K(itX6BnZf, "AppEvents", "Created app event '%s'", string);
        return jSONObject;
    }

    private final Map<String, String> validateParameters(Bundle bundle) {
        HashMap map = new HashMap();
        for (String key : bundle.keySet()) {
            MY3jR mY3jR = Companion;
            Intrinsics.checkNotNullExpressionValue(key, "key");
            mY3jR.zDWsfFRp(key);
            Object obj = bundle.get(key);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                throw new ui8rywy.HicDZW(str);
            }
            map.put(key, obj.toString());
        }
        if (!ufqbs2.LNd998w.eszJ2B0a.osx7Pl0E(bundle)) {
            ufqbs2.XbU7b xbU7b = ufqbs2.XbU7b.eszJ2B0a;
            ufqbs2.XbU7b.eLbhX59K(map, this.name);
        }
        ufqbs2.AAnYcst.eLbhX59K(map);
        y6wqyh.MY3jR mY3jR2 = y6wqyh.MY3jR.eszJ2B0a;
        y6wqyh.MY3jR.osx7Pl0E(map, this.name);
        jko0wcru.MY3jR mY3jR3 = jko0wcru.MY3jR.eszJ2B0a;
        jko0wcru.MY3jR.eLbhX59K(map, this.name);
        return map;
    }

    private final Object writeReplace() throws ObjectStreamException {
        String string = this.jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return new AAnYcst(string, this.isImplicit, this.inBackground, this.checksum);
    }

    public final boolean getIsImplicit() {
        return this.isImplicit;
    }

    public final JSONObject getJSONObject() {
        return this.jsonObject;
    }

    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isChecksumValid() {
        if (this.checksum == null) {
            return true;
        }
        return Intrinsics.areEqual(calculateChecksum(), this.checksum);
    }

    public final boolean isImplicit() {
        return this.isImplicit;
    }

    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public LNd998w(String contextName, String eventName, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid) throws JSONException, ui8rywy.HicDZW {
        Intrinsics.checkNotNullParameter(contextName, "contextName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.isImplicit = z10;
        this.inBackground = z11;
        this.name = eventName;
        this.jsonObject = getJSONObjectForAppEvent(contextName, eventName, d10, bundle, uuid);
        this.checksum = calculateChecksum();
    }

    private LNd998w(String str, boolean z10, boolean z11, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        this.jsonObject = jSONObject;
        this.isImplicit = z10;
        String strOptString = jSONObject.optString("_eventName");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(Constants.EVENT_NAME_EVENT_KEY)");
        this.name = strOptString;
        this.checksum = str2;
        this.inBackground = z11;
    }
}
