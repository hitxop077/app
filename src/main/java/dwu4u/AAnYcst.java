package dwu4u;

import com.facebook.FacebookRequestError;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static AAnYcst oZ7qYn;
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public final Map eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: renamed from: dwu4u.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C1326AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[FacebookRequestError.MY3jR.valuesCustom().length];
            iArr[FacebookRequestError.MY3jR.OTHER.ordinal()] = 1;
            iArr[FacebookRequestError.MY3jR.LOGIN_RECOVERABLE.ordinal()] = 2;
            iArr[FacebookRequestError.MY3jR.TRANSIENT.ordinal()] = 3;
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized AAnYcst aXYSYCVY() {
            AAnYcst aAnYcst;
            try {
                if (AAnYcst.oZ7qYn == null) {
                    AAnYcst.oZ7qYn = eLbhX59K();
                }
                aAnYcst = AAnYcst.oZ7qYn;
                if (aAnYcst == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return aAnYcst;
        }

        public final AAnYcst eLbhX59K() {
            return new AAnYcst(null, MapsKt.hashMapOf(TuplesKt.to(2, null), TuplesKt.to(4, null), TuplesKt.to(9, null), TuplesKt.to(17, null), TuplesKt.to(341, null)), MapsKt.hashMapOf(TuplesKt.to(102, null), TuplesKt.to(190, null), TuplesKt.to(412, null)), null, null, null);
        }

        public final AAnYcst eszJ2B0a(JSONArray jSONArray) {
            Map map;
            Map map2;
            Map map3;
            String str;
            String str2;
            String str3;
            String strOptString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                Map mapZDWsfFRp = null;
                Map mapZDWsfFRp2 = null;
                Map mapZDWsfFRp3 = null;
                String strOptString2 = null;
                String strOptString3 = null;
                String strOptString4 = null;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                        if (StringsKt.equals(strOptString, StateTabSnapshotBuilder.GROUP_OTHER, true)) {
                            strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapZDWsfFRp = zDWsfFRp(jSONObjectOptJSONObject);
                        } else if (StringsKt.equals(strOptString, "transient", true)) {
                            strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapZDWsfFRp2 = zDWsfFRp(jSONObjectOptJSONObject);
                        } else if (StringsKt.equals(strOptString, "login_recoverable", true)) {
                            strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                            mapZDWsfFRp3 = zDWsfFRp(jSONObjectOptJSONObject);
                        }
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
                map = mapZDWsfFRp;
                map2 = mapZDWsfFRp2;
                map3 = mapZDWsfFRp3;
                str = strOptString2;
                str2 = strOptString3;
                str3 = strOptString4;
            } else {
                map = null;
                map2 = null;
                map3 = null;
                str = null;
                str2 = null;
                str3 = null;
            }
            return new AAnYcst(map, map2, map3, str, str2, str3);
        }

        public final Map zDWsfFRp(JSONObject jSONObject) {
            int iOptInt;
            HashSet hashSet;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                            hashSet = null;
                        } else {
                            hashSet = new HashSet();
                            int length2 = jSONArrayOptJSONArray2.length();
                            if (length2 > 0) {
                                int i12 = 0;
                                while (true) {
                                    int i13 = i12 + 1;
                                    int iOptInt2 = jSONArrayOptJSONArray2.optInt(i12);
                                    if (iOptInt2 != 0) {
                                        hashSet.add(Integer.valueOf(iOptInt2));
                                    }
                                    if (i13 >= length2) {
                                        break;
                                    }
                                    i12 = i13;
                                }
                            }
                        }
                        map.put(Integer.valueOf(iOptInt), hashSet);
                    }
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return map;
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Map map, Map map2, Map map3, String str, String str2, String str3) {
        this.eszJ2B0a = map;
        this.aXYSYCVY = map2;
        this.eLbhX59K = map3;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
    }

    public final FacebookRequestError.MY3jR eLbhX59K(int i10, int i11, boolean z10) {
        Set set;
        Set set2;
        Set set3;
        if (z10) {
            return FacebookRequestError.MY3jR.TRANSIENT;
        }
        Map map = this.eszJ2B0a;
        if (map != null && map.containsKey(Integer.valueOf(i10)) && ((set3 = (Set) this.eszJ2B0a.get(Integer.valueOf(i10))) == null || set3.contains(Integer.valueOf(i11)))) {
            return FacebookRequestError.MY3jR.OTHER;
        }
        Map map2 = this.eLbhX59K;
        if (map2 != null && map2.containsKey(Integer.valueOf(i10)) && ((set2 = (Set) this.eLbhX59K.get(Integer.valueOf(i10))) == null || set2.contains(Integer.valueOf(i11)))) {
            return FacebookRequestError.MY3jR.LOGIN_RECOVERABLE;
        }
        Map map3 = this.aXYSYCVY;
        return (map3 != null && map3.containsKey(Integer.valueOf(i10)) && ((set = (Set) this.aXYSYCVY.get(Integer.valueOf(i10))) == null || set.contains(Integer.valueOf(i11)))) ? FacebookRequestError.MY3jR.TRANSIENT : FacebookRequestError.MY3jR.OTHER;
    }

    public final String zDWsfFRp(FacebookRequestError.MY3jR mY3jR) {
        int i10 = mY3jR == null ? -1 : C1326AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return this.zDWsfFRp;
        }
        if (i10 == 2) {
            return this.osx7Pl0E;
        }
        if (i10 != 3) {
            return null;
        }
        return this.ivfTYNl;
    }
}
