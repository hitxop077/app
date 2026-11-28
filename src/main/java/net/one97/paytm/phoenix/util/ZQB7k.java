package net.one97.paytm.phoenix.util;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ZQB7k {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static String aXYSYCVY = "H5_FRIDAY";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(String key, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            try {
                z10 = zDWsfFRp("H5").getBoolean(key, z10);
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixSharedPrefUtil", "key: " + key + ", value: " + z10);
            return z10;
        }

        public final void dUI84(String key, boolean z10, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                zDWsfFRp(fileName).edit().putBoolean(key, z10).apply();
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
        }

        public final String eLbhX59K() {
            return ZQB7k.aXYSYCVY;
        }

        public final Object eszJ2B0a(String key, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            SharedPreferences sharedPreferencesZDWsfFRp = zDWsfFRp(fileName);
            try {
                return sharedPreferencesZDWsfFRp.getString(key, null);
            } catch (Exception unused) {
                try {
                    return Integer.valueOf(sharedPreferencesZDWsfFRp.getInt(key, -1));
                } catch (Exception unused2) {
                    try {
                        return Long.valueOf(sharedPreferencesZDWsfFRp.getLong(key, -1L));
                    } catch (Exception unused3) {
                        try {
                            return Float.valueOf(sharedPreferencesZDWsfFRp.getFloat(key, 0.0f));
                        } catch (Exception unused4) {
                            try {
                                return Boolean.valueOf(sharedPreferencesZDWsfFRp.getBoolean(key, false));
                            } catch (Exception e10) {
                                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
                                return null;
                            }
                        }
                    }
                }
            }
        }

        public final String ivfTYNl(String key, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                return zDWsfFRp(fileName).getString(key, "");
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
                return "";
            }
        }

        public final void oZ7qYn(String key, float f10, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                zDWsfFRp(fileName).edit().putFloat(key, f10).apply();
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
        }

        public final boolean osx7Pl0E(String key, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                if (!zDWsfFRp(fileName).contains(key)) {
                    return false;
                }
                zDWsfFRp(fileName).edit().remove(key).apply();
                return true;
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
                return false;
            }
        }

        public final void q1ORKN(String key, String value, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                zDWsfFRp(fileName).edit().putString(key, value).apply();
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
        }

        public final void qLLw0g(String key, long j10, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                zDWsfFRp(fileName).edit().putLong(key, j10).apply();
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
        }

        public final void rjljd6i(String key, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            dUI84(key, z10, "H5");
        }

        public final SharedPreferences zDWsfFRp(String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixManager", "context" + PhoenixManager.getContext());
            SharedPreferences sharedPreferences = PhoenixManager.getContext().getSharedPreferences(fileName, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        public final void zPJpxWz(String key, int i10, String fileName) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                zDWsfFRp(fileName).edit().putInt(key, i10).apply();
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixSharedPrefUtil", String.valueOf(e10.getMessage()));
            }
        }

        public MY3jR() {
        }
    }
}
