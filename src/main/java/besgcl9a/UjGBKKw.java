package besgcl9a;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Patterns;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class UjGBKKw {
    public static SharedPreferences eLbhX59K;
    public static final UjGBKKw eszJ2B0a = new UjGBKKw();
    public static final String aXYSYCVY = UjGBKKw.class.getSimpleName();
    public static final AtomicBoolean zDWsfFRp = new AtomicBoolean(false);
    public static final ConcurrentHashMap ivfTYNl = new ConcurrentHashMap();
    public static final ConcurrentHashMap osx7Pl0E = new ConcurrentHashMap();

    public static final String aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return null;
        }
        try {
            if (!zDWsfFRp.get()) {
                eszJ2B0a.zDWsfFRp();
            }
            HashMap map = new HashMap();
            map.putAll(ivfTYNl);
            map.putAll(eszJ2B0a.eLbhX59K());
            return dwu4u.RkdvoZ.htsFy(map);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return null;
        }
    }

    public static final void dUI84(Map ud2) {
        List<String> listSplit;
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(ud2, "ud");
            if (!zDWsfFRp.get()) {
                eszJ2B0a.zDWsfFRp();
            }
            for (Map.Entry entry : ud2.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                UjGBKKw ujGBKKw = eszJ2B0a;
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) str2.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String strRCZ0V = dwu4u.RkdvoZ.rCZ0V(ujGBKKw.osx7Pl0E(str, str2.subSequence(i10, length + 1).toString()));
                ConcurrentHashMap concurrentHashMap = osx7Pl0E;
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    String[] strArr = null;
                    if (str3 != null && (listSplit = new Regex(",").split(str3, 0)) != null) {
                        Object[] array = listSplit.toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        strArr = (String[]) array;
                    }
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    Set setMutableSetOf = SetsKt.mutableSetOf(Arrays.copyOf(strArr, strArr.length));
                    if (setMutableSetOf.contains(strRCZ0V)) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (strArr.length == 0) {
                        sb2.append(strRCZ0V);
                    } else if (strArr.length < 5) {
                        sb2.append(str3);
                        sb2.append(",");
                        sb2.append(strRCZ0V);
                    } else {
                        int i11 = 1;
                        while (true) {
                            int i12 = i11 + 1;
                            sb2.append(strArr[i11]);
                            sb2.append(",");
                            if (i12 >= 5) {
                                break;
                            } else {
                                i11 = i12;
                            }
                        }
                        sb2.append(strRCZ0V);
                        setMutableSetOf.remove(strArr[0]);
                    }
                    osx7Pl0E.put(str, sb2.toString());
                } else {
                    concurrentHashMap.put(str, strRCZ0V);
                }
            }
            UjGBKKw ujGBKKw2 = eszJ2B0a;
            dwu4u.RkdvoZ rkdvoZ2 = dwu4u.RkdvoZ.eszJ2B0a;
            ujGBKKw2.oZ7qYn("com.facebook.appevents.UserDataStore.internalUserData", dwu4u.RkdvoZ.htsFy(osx7Pl0E));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
        }
    }

    public static final void ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return;
        }
        try {
            if (zDWsfFRp.get()) {
                return;
            }
            eszJ2B0a.zDWsfFRp();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
        }
    }

    public static final void rjljd6i(String key, String value) {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(key, "$key");
            Intrinsics.checkNotNullParameter(value, "$value");
            if (!zDWsfFRp.get()) {
                eszJ2B0a.zDWsfFRp();
            }
            SharedPreferences sharedPreferences = eLbhX59K;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(key, value).apply();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                throw null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
        }
    }

    public final Map eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set setAXYSYCVY = ds0pr2c.LNd998w.zDWsfFRp.aXYSYCVY();
            for (String str : osx7Pl0E.keySet()) {
                if (setAXYSYCVY.contains(str)) {
                    map.put(str, osx7Pl0E.get(str));
                }
            }
            return map;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void oZ7qYn(final String str, final String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            ui8rywy.O5Z56VT6.rtsRj().execute(new Runnable() { // from class: besgcl9a.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    UjGBKKw.rjljd6i(str, str2);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final String osx7Pl0E(String str, String str2) {
        String strSubstring;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String string = str2.subSequence(i10, length + 1).toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual("em", str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    return "";
                }
            } else {
                if (Intrinsics.areEqual("ph", str)) {
                    return new Regex("[^0-9]").replace(lowerCase, "");
                }
                if (Intrinsics.areEqual("ge", str)) {
                    if (lowerCase.length() <= 0) {
                        strSubstring = "";
                    } else {
                        if (lowerCase == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        strSubstring = lowerCase.substring(0, 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    return (Intrinsics.areEqual("f", strSubstring) || Intrinsics.areEqual(p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, strSubstring)) ? strSubstring : "";
                }
            }
            return lowerCase;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final synchronized void zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = zDWsfFRp;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(ui8rywy.O5Z56VT6.q1ORKN());
            Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(FacebookSdk.getApplicationContext())");
            eLbhX59K = defaultSharedPreferences;
            if (defaultSharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                throw null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences = eLbhX59K;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            ivfTYNl.putAll(dwu4u.RkdvoZ.kOOHmYh(string));
            osx7Pl0E.putAll(dwu4u.RkdvoZ.kOOHmYh(string2));
            atomicBoolean.set(true);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
