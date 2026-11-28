package ufqbs2;

import android.os.Build;
import android.os.Bundle;
import dwu4u.Bv3FS;
import dwu4u.GU39Hcg;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static boolean aXYSYCVY;
    public static JSONArray eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static String[] zDWsfFRp = {GAUtil.EVENT, "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void aXYSYCVY(Bundle params, String event) {
        String language;
        String country;
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(event, "event");
            params.putString(GAUtil.EVENT, event);
            StringBuilder sb2 = new StringBuilder();
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            Locale localeZ3luKc = rkdvoZ.z3luKc();
            String str = "";
            if (localeZ3luKc == null || (language = localeZ3luKc.getLanguage()) == null) {
                language = "";
            }
            sb2.append(language);
            sb2.append('_');
            Locale localeZ3luKc2 = rkdvoZ.z3luKc();
            if (localeZ3luKc2 == null || (country = localeZ3luKc2.getCountry()) == null) {
                country = "";
            }
            sb2.append(country);
            params.putString("_locale", sb2.toString());
            String strYdGaB1bU = rkdvoZ.ydGaB1bU();
            if (strYdGaB1bU == null) {
                strYdGaB1bU = "";
            }
            params.putString("_appVersion", strYdGaB1bU);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            params.putString("_deviceModel", str2);
            params.putString("_nativeAppID", O5Z56VT6.uTIfLNK0());
            String strYdGaB1bU2 = rkdvoZ.ydGaB1bU();
            if (strYdGaB1bU2 != null) {
                str = strYdGaB1bU2;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", rkdvoZ.nyeBEo());
            params.putString("_carrier", rkdvoZ.sMxPLer());
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", rkdvoZ.bsO5Vo());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final String eLbhX59K(JSONObject logic) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(logic, "logic");
            Iterator<String> itKeys = logic.keys();
            if (itKeys.hasNext()) {
                return itKeys.next();
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            eszJ2B0a.dUI84();
            if (eLbhX59K != null) {
                aXYSYCVY = true;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final ArrayList ivfTYNl(JSONArray jSONArray) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class) || jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    arrayList.add(jSONArray.get(i10).toString());
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public static final void oZ7qYn(Bundle bundle, String event) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!aXYSYCVY || bundle == null) {
                return;
            }
            try {
                aXYSYCVY(bundle, event);
                bundle.putString("_audiencePropertyIds", zDWsfFRp(bundle));
                bundle.putString("cs_maca", "1");
                rjljd6i(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final boolean osx7Pl0E(String str, Bundle bundle) {
        int length;
        if (!btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strELbhX59K = eLbhX59K(jSONObject);
                if (strELbhX59K == null) {
                    return false;
                }
                Object obj = jSONObject.get(strELbhX59K);
                int iHashCode = strELbhX59K.hashCode();
                if (iHashCode != 3555) {
                    if (iHashCode != 96727) {
                        if (iHashCode == 109267 && strELbhX59K.equals("not")) {
                            return !osx7Pl0E(obj.toString(), bundle);
                        }
                    } else if (strELbhX59K.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length2 = jSONArray.length();
                        if (length2 > 0) {
                            int i10 = 0;
                            while (true) {
                                int i11 = i10 + 1;
                                if (!osx7Pl0E(jSONArray.get(i10).toString(), bundle)) {
                                    return false;
                                }
                                if (i11 < length2) {
                                    i10 = i11;
                                }
                            }
                        }
                        return true;
                    }
                } else if (strELbhX59K.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 != null && (length = jSONArray2.length()) > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            if (osx7Pl0E(jSONArray2.get(i12).toString(), bundle)) {
                                return true;
                            }
                            if (i13 < length) {
                                i12 = i13;
                            }
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return zPJpxWz(strELbhX59K, jSONObject2, bundle);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            }
        }
        return false;
    }

    public static final void rjljd6i(Bundle params) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            String[] strArr = zDWsfFRp;
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str = strArr[i10];
                i10++;
                params.remove(str);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final String zDWsfFRp(Bundle bundle) {
        String strOptString;
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = eLbhX59K;
            if (jSONArray == null) {
                return SFMiYa.SMS_CONSENT_LIST_V2;
            }
            Integer numValueOf = jSONArray == null ? null : Integer.valueOf(jSONArray.length());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return SFMiYa.SMS_CONSENT_LIST_V2;
            }
            JSONArray jSONArray2 = eLbhX59K;
            if (jSONArray2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    String strOptString2 = jSONArray2.optString(i10);
                    if (strOptString2 != null) {
                        JSONObject jSONObject = new JSONObject(strOptString2);
                        long jOptLong = jSONObject.optLong("id");
                        if (jOptLong != 0 && (strOptString = jSONObject.optString("rule")) != null && osx7Pl0E(strOptString, bundle)) {
                            arrayList.add(Long.valueOf(jOptLong));
                        }
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(res).toString()");
            return string;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x01bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x0216 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x0217 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:154:0x0245 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x0246 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x0253 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x0254 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:163:0x025a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x025b A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0265 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:169:0x026d A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:171:0x027c A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:190:0x02b5 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:192:0x02bd A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:194:0x02cc A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:239:0x036d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:240:0x036e A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0382 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x0383 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:5:0x000a, B:8:0x001b, B:13:0x003f, B:12:0x0037, B:24:0x0068, B:27:0x0070, B:31:0x007d, B:34:0x0087, B:36:0x008d, B:38:0x0098, B:40:0x00a4, B:41:0x00a9, B:42:0x00aa, B:43:0x00af, B:44:0x00b0, B:47:0x00ba, B:51:0x00c6, B:161:0x0254, B:164:0x025b, B:165:0x025f, B:167:0x0265, B:169:0x026d, B:171:0x027c, B:174:0x028a, B:175:0x028f, B:176:0x0290, B:177:0x0295, B:54:0x00d0, B:57:0x00da, B:59:0x00e0, B:61:0x00eb, B:63:0x00f7, B:64:0x00fc, B:65:0x00fd, B:66:0x0102, B:67:0x0103, B:184:0x02a4, B:187:0x02ab, B:188:0x02af, B:190:0x02b5, B:192:0x02bd, B:194:0x02cc, B:197:0x02da, B:198:0x02df, B:199:0x02e0, B:200:0x02e5, B:70:0x010d, B:73:0x0117, B:75:0x011d, B:77:0x0128, B:79:0x0134, B:80:0x0139, B:81:0x013a, B:82:0x013f, B:83:0x0140, B:133:0x01f0, B:86:0x014a, B:126:0x01d4, B:89:0x0154, B:116:0x01ae, B:92:0x015e, B:95:0x0168, B:152:0x0235, B:98:0x0172, B:101:0x017c, B:247:0x0383, B:104:0x0186, B:140:0x0206, B:107:0x0190, B:110:0x019a, B:147:0x0222, B:113:0x01a4, B:120:0x01c0, B:123:0x01ca, B:130:0x01e6, B:137:0x01fc, B:144:0x0218, B:149:0x022b, B:156:0x0247, B:179:0x0297, B:202:0x02e7, B:205:0x02f1, B:207:0x02f7, B:209:0x0302, B:213:0x0311, B:214:0x0316, B:215:0x0317, B:216:0x031c, B:217:0x031d, B:220:0x0327, B:222:0x0330, B:240:0x036e, B:225:0x0339, B:228:0x0342, B:230:0x0350, B:233:0x0359, B:235:0x0362, B:242:0x0377, B:249:0x038c, B:252:0x0395, B:254:0x039b, B:256:0x03a6, B:260:0x03b5, B:261:0x03ba, B:262:0x03bb, B:263:0x03c0, B:20:0x0055), top: B:266:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:? A[LOOP:0: B:165:0x025f->B:271:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x02e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:? A[LOOP:1: B:188:0x02af->B:276:?, LOOP_END, SYNTHETIC] */
    public static final boolean zPJpxWz(String variable, JSONObject values, Bundle bundle) {
        Object obj;
        Locale locale;
        String lowerCase;
        String string;
        String lowerCase2;
        Locale locale2;
        String lowerCase3;
        String string2;
        String lowerCase4;
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(variable, "variable");
            Intrinsics.checkNotNullParameter(values, "values");
            String strELbhX59K = eLbhX59K(values);
            if (strELbhX59K == null) {
                return false;
            }
            String string3 = values.get(strELbhX59K).toString();
            ArrayList<String> arrayListIvfTYNl = ivfTYNl(values.optJSONArray(strELbhX59K));
            Boolean boolValueOf = null;
            if (Intrinsics.areEqual(strELbhX59K, "exists")) {
                if (bundle != null) {
                    boolValueOf = Boolean.valueOf(bundle.containsKey(variable));
                }
                return Intrinsics.areEqual(boolValueOf, Boolean.valueOf(Boolean.parseBoolean(string3)));
            }
            if (bundle == null) {
                obj = null;
            } else {
                String lowerCase5 = variable.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                obj = bundle.get(lowerCase5);
            }
            if (obj == null) {
                obj = bundle == null ? null : bundle.get(variable);
                if (obj == null) {
                    return false;
                }
            }
            switch (strELbhX59K.hashCode()) {
                case -1729128927:
                    if (strELbhX59K.equals("i_not_contains")) {
                        String string4 = obj.toString();
                        if (string4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        Locale locale3 = Locale.ROOT;
                        String lowerCase6 = string4.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        if (string3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String lowerCase7 = string3.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        return !StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) lowerCase7, false, 2, (Object) null);
                    }
                    return false;
                case -1179774633:
                    if (!strELbhX59K.equals("is_any")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    return arrayListIvfTYNl.contains(obj.toString());
                case -1039699439:
                    if (!strELbhX59K.equals("not_in")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    return arrayListIvfTYNl.contains(obj.toString());
                case -969266188:
                    if (strELbhX59K.equals("starts_with")) {
                        return StringsKt.startsWith$default(obj.toString(), string3, false, 2, (Object) null);
                    }
                    return false;
                case -966353971:
                    if (strELbhX59K.equals("regex_match")) {
                        return new Regex(string3).matches(obj.toString());
                    }
                    return false;
                case -665609109:
                    if (!strELbhX59K.equals("is_not_any")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    return arrayListIvfTYNl.contains(obj.toString());
                case -567445985:
                    if (strELbhX59K.equals("contains")) {
                        return StringsKt.contains$default((CharSequence) obj.toString(), (CharSequence) string3, false, 2, (Object) null);
                    }
                    return false;
                case -327990090:
                    if (!strELbhX59K.equals("i_str_neq")) {
                        return false;
                    }
                    String string5 = obj.toString();
                    if (string5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    Locale locale4 = Locale.ROOT;
                    String lowerCase8 = string5.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    if (string3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase9 = string3.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase9, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    return !Intrinsics.areEqual(lowerCase8, lowerCase9);
                case -159812115:
                    if (!strELbhX59K.equals("i_is_any")) {
                        return false;
                    }
                    if (arrayListIvfTYNl != null || arrayListIvfTYNl.isEmpty()) {
                        return false;
                    }
                    for (String str : arrayListIvfTYNl) {
                        if (str != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        locale = Locale.ROOT;
                        lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        string = obj.toString();
                        if (string != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        lowerCase2 = string.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                            return true;
                        }
                    }
                    return false;
                case -92753547:
                    if (!strELbhX59K.equals("i_str_not_in")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    if (arrayListIvfTYNl.isEmpty()) {
                        return true;
                    }
                    for (String str2 : arrayListIvfTYNl) {
                        if (str2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        locale2 = Locale.ROOT;
                        lowerCase3 = str2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        string2 = obj.toString();
                        if (string2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        lowerCase4 = string2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        if (Intrinsics.areEqual(lowerCase3, lowerCase4)) {
                            return false;
                        }
                    }
                    return true;
                case 60:
                    if (!strELbhX59K.equals("<")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 61:
                    if (!strELbhX59K.equals(SFMiYa.EQUAL_TO)) {
                        return false;
                    }
                    return Intrinsics.areEqual(obj.toString(), string3);
                case 62:
                    if (!strELbhX59K.equals(">")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 1084:
                    if (!strELbhX59K.equals("!=")) {
                        return false;
                    }
                    if (Intrinsics.areEqual(obj.toString(), string3)) {
                        return false;
                    }
                    return true;
                case 1921:
                    if (!strELbhX59K.equals("<=")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 1952:
                    if (!strELbhX59K.equals("==")) {
                        return false;
                    }
                    return Intrinsics.areEqual(obj.toString(), string3);
                case 1983:
                    if (!strELbhX59K.equals(">=")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 3244:
                    if (!strELbhX59K.equals("eq")) {
                        return false;
                    }
                    return Intrinsics.areEqual(obj.toString(), string3);
                case 3294:
                    if (!strELbhX59K.equals("ge")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 3309:
                    if (!strELbhX59K.equals("gt")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 3365:
                    if (!strELbhX59K.equals("in")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    return arrayListIvfTYNl.contains(obj.toString());
                case 3449:
                    if (!strELbhX59K.equals("le")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 3464:
                    if (!strELbhX59K.equals("lt")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 3511:
                    if (!strELbhX59K.equals("ne")) {
                        return false;
                    }
                    if (Intrinsics.areEqual(obj.toString(), string3)) {
                        return true;
                    }
                    return false;
                case 102680:
                    if (!strELbhX59K.equals("gte")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 107485:
                    if (!strELbhX59K.equals("lte")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string3)) {
                        return true;
                    }
                    return false;
                case 108954:
                    if (!strELbhX59K.equals("neq")) {
                        return false;
                    }
                    if (Intrinsics.areEqual(obj.toString(), string3)) {
                        return true;
                    }
                    return false;
                case 127966736:
                    if (!strELbhX59K.equals("i_str_eq")) {
                        return false;
                    }
                    String string6 = obj.toString();
                    if (string6 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    Locale locale5 = Locale.ROOT;
                    String lowerCase10 = string6.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase10, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    if (string3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase11 = string3.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase11, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    return Intrinsics.areEqual(lowerCase10, lowerCase11);
                case 127966857:
                    if (!strELbhX59K.equals("i_str_in")) {
                        return false;
                    }
                    if (arrayListIvfTYNl != null) {
                        return false;
                    }
                    while (r9.hasNext()) {
                        if (str != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        locale = Locale.ROOT;
                        lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        string = obj.toString();
                        if (string != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        lowerCase2 = string.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                            return true;
                        }
                    }
                    return false;
                case 363990325:
                    if (!strELbhX59K.equals("i_contains")) {
                        return false;
                    }
                    String string7 = obj.toString();
                    if (string7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    Locale locale6 = Locale.ROOT;
                    String lowerCase12 = string7.toLowerCase(locale6);
                    Intrinsics.checkNotNullExpressionValue(lowerCase12, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    if (string3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase13 = string3.toLowerCase(locale6);
                    Intrinsics.checkNotNullExpressionValue(lowerCase13, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    return StringsKt.contains$default((CharSequence) lowerCase12, (CharSequence) lowerCase13, false, 2, (Object) null);
                case 1091487233:
                    if (!strELbhX59K.equals("i_is_not_any")) {
                        return false;
                    }
                    if (arrayListIvfTYNl == null) {
                        return false;
                    }
                    if (arrayListIvfTYNl.isEmpty()) {
                        return true;
                    }
                    while (r9.hasNext()) {
                        if (str2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        locale2 = Locale.ROOT;
                        lowerCase3 = str2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        string2 = obj.toString();
                        if (string2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        lowerCase4 = string2.toLowerCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                        if (Intrinsics.areEqual(lowerCase3, lowerCase4)) {
                            return false;
                        }
                    }
                    return true;
                case 1918401035:
                    return strELbhX59K.equals("not_contains") && !StringsKt.contains$default((CharSequence) obj.toString(), (CharSequence) string3, false, 2, (Object) null);
                case 1961112862:
                    if (!strELbhX59K.equals("i_starts_with")) {
                        return false;
                    }
                    String string8 = obj.toString();
                    if (string8 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    Locale locale7 = Locale.ROOT;
                    String lowerCase14 = string8.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase14, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    if (string3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase15 = string3.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase15, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
                    return StringsKt.startsWith$default(lowerCase14, lowerCase15, false, 2, (Object) null);
                default:
                    return false;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return false;
        }
    }

    public final void dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 == null) {
                return;
            }
            eLbhX59K = gU39HcgRJCQt16.dUI84();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
