package com.paytmbank.commontools.securesharedprefs;

import Y7.QChIE25g;
import Y7.RNKsLmd;
import android.content.Context;
import android.content.SharedPreferences;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0010J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0013J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0005J\r\u0010\u0019\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001aJ\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0001H\u0002J#\u0010\u001c\u001a\u0002H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u0002H\u001dH\u0002¢\u0006\u0002\u0010\u001eJ#\u0010\u001f\u001a\u0002H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u0002H\u001dH\u0002¢\u0006\u0002\u0010\u001eJ+\u0010 \u001a\u0002H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u0002H\u001dH\u0002¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/paytmbank/commontools/securesharedprefs/BankSharedPrefUtil;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getStringFromPref", "key", "defaultValue", "putStringInPref", "", "value", "getIntFromPref", "", "putIntInPref", "getLongFromPref", "", "putLongInPref", "getBooleanFromPref", "", "putBooleanInPref", "getFloatFromPref", "", "putFloatInPref", "deleteKeyInPref", "clearSharedPref", "clearSharedPref$commontools_release", "putValue", "getValue", "T", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getSavedValue", "parseToDefaultValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankSharedPrefUtil {
    public static final BankSharedPrefUtil INSTANCE = new BankSharedPrefUtil();
    private static final String TAG = "BankSharedPrefUtil";

    private BankSharedPrefUtil() {
    }

    public static /* synthetic */ boolean getBooleanFromPref$default(BankSharedPrefUtil bankSharedPrefUtil, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return bankSharedPrefUtil.getBooleanFromPref(str, z10);
    }

    public static /* synthetic */ float getFloatFromPref$default(BankSharedPrefUtil bankSharedPrefUtil, String str, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        return bankSharedPrefUtil.getFloatFromPref(str, f10);
    }

    public static /* synthetic */ int getIntFromPref$default(BankSharedPrefUtil bankSharedPrefUtil, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return bankSharedPrefUtil.getIntFromPref(str, i10);
    }

    public static /* synthetic */ long getLongFromPref$default(BankSharedPrefUtil bankSharedPrefUtil, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return bankSharedPrefUtil.getLongFromPref(str, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T getSavedValue(String key, T defaultValue) {
        SharedPreferences sharedPreferences;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        T t10 = null;
        try {
            try {
                RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
                sharedPreferences = (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (applicationContext = bankAppManagerDataProvider.getApplicationContext()) == null) ? null : applicationContext.getSharedPreferences("bank_secure_prefs", 0);
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                QChIE25g.eszJ2B0a("Exception Occur while accessing sharedPref", message, null, null, null, 60);
            }
            if (defaultValue instanceof Boolean) {
                if (sharedPreferences != null) {
                    t10 = (T) Boolean.valueOf(sharedPreferences.getBoolean(key, ((Boolean) defaultValue).booleanValue()));
                }
                putValue(key, String.valueOf(t10));
                return t10;
            }
            if (defaultValue instanceof String) {
                if (sharedPreferences != null) {
                    t10 = (T) sharedPreferences.getString(key, (String) defaultValue);
                }
                putValue(key, String.valueOf(t10));
                return t10;
            }
            if (defaultValue instanceof Float) {
                if (sharedPreferences != null) {
                    t10 = (T) Float.valueOf(sharedPreferences.getFloat(key, ((Number) defaultValue).floatValue()));
                }
                putValue(key, String.valueOf(t10));
                return t10;
            }
            if (defaultValue instanceof Long) {
                if (sharedPreferences != null) {
                    t10 = (T) Long.valueOf(sharedPreferences.getLong(key, ((Number) defaultValue).longValue()));
                }
                putValue(key, String.valueOf(t10));
                return t10;
            }
            if (defaultValue instanceof Integer) {
                if (sharedPreferences != null) {
                    t10 = (T) Integer.valueOf(sharedPreferences.getInt(key, ((Number) defaultValue).intValue()));
                }
                putValue(key, String.valueOf(t10));
                return t10;
            }
            return defaultValue;
        } catch (NumberFormatException | Exception unused) {
        }
    }

    public static /* synthetic */ String getStringFromPref$default(BankSharedPrefUtil bankSharedPrefUtil, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return bankSharedPrefUtil.getStringFromPref(str, str2);
    }

    private final <T> T getValue(String key, T defaultValue) {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        String str = "";
        SharedPreferences sharedPreferences = null;
        try {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null && (applicationContext = bankAppManagerDataProvider.getApplicationContext()) != null) {
                sharedPreferences = applicationContext.getSharedPreferences("bank_secure_prefs", 0);
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            QChIE25g.eszJ2B0a("Exception Occur while accessing sharedPref", message == null ? "" : message, null, null, null, 60);
        }
        if (sharedPreferences != null && !sharedPreferences.contains(key)) {
            return defaultValue;
        }
        if (sharedPreferences != null) {
            try {
                String string = sharedPreferences.getString(key, "");
                if (string != null) {
                    str = string;
                }
            } catch (Exception e11) {
                PBLogs pBLogs = PBLogs.INSTANCE;
                String str2 = TAG;
                pBLogs.d(str2, String.valueOf(e11.getMessage()));
                try {
                    String str3 = "key = " + key + " :: defaultValue = " + defaultValue;
                    String message2 = e11.getMessage();
                    QChIE25g.eszJ2B0a("SharedPref getValue exception return getSavedValue", str3, message2 == null ? "Exception" : message2, str2, str2, 8);
                    return (T) getSavedValue(key, defaultValue);
                } catch (Exception e12) {
                    String str4 = "key = " + key + " :: defaultValue = " + defaultValue;
                    String message3 = e12.getMessage();
                    String str5 = message3 == null ? "Exception" : message3;
                    String str6 = TAG;
                    QChIE25g.eszJ2B0a("SharedPref getSavedValue exception return defaultValue", str4, str5, str6, str6, 8);
                    return defaultValue;
                }
            }
        }
        return (T) parseToDefaultValue(key, str, defaultValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T parseToDefaultValue(String key, String value, T defaultValue) {
        if (defaultValue == null) {
            return value;
        }
        try {
            if (defaultValue instanceof Boolean) {
                return (T) Boolean.valueOf(Boolean.parseBoolean(value));
            }
            if (defaultValue instanceof String) {
                return value;
            }
            if (defaultValue instanceof Float) {
                return (T) Float.valueOf(Float.parseFloat(value));
            }
            if (defaultValue instanceof Long) {
                return (T) Long.valueOf(Long.parseLong(value));
            }
            if (defaultValue instanceof Integer) {
                return (T) Integer.valueOf(Integer.parseInt(value));
            }
            throw new RuntimeException(TAG + " Cannot convert " + value + " to default value type.");
        } catch (NumberFormatException e10) {
            putValue(key, defaultValue);
            PBLogs pBLogs = PBLogs.INSTANCE;
            String str = TAG;
            pBLogs.d(str, String.valueOf(e10.getMessage()));
            String str2 = "key = " + key + " :: value = " + value + " :: defaultValue = " + defaultValue;
            String message = e10.getMessage();
            QChIE25g.eszJ2B0a("SharedPref parseToDefaultValue Exception", str2, message == null ? "Exception" : message, str, str, 8);
            return defaultValue;
        } catch (Exception e11) {
            putValue(key, defaultValue);
            PBLogs pBLogs2 = PBLogs.INSTANCE;
            String str3 = TAG;
            pBLogs2.d(str3, String.valueOf(e11.getMessage()));
            String str4 = "key = " + key + " :: value = " + value + " :: defaultValue = " + defaultValue;
            String message2 = e11.getMessage();
            QChIE25g.eszJ2B0a("SharedPref parseToDefaultValue Exception", str4, message2 == null ? "Exception" : message2, str3, str3, 8);
            return defaultValue;
        }
    }

    private final void putValue(String key, Object value) {
        SharedPreferences sharedPreferences;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        try {
            try {
                RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
                sharedPreferences = (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (applicationContext = bankAppManagerDataProvider.getApplicationContext()) == null) ? null : applicationContext.getSharedPreferences("bank_secure_prefs", 0);
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                QChIE25g.eszJ2B0a("Exception Occur while accessing sharedPref", message, null, null, null, 60);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
            if (editorEdit != null) {
                editorEdit.putString(key, value.toString());
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        } catch (Exception e11) {
            String str = "key = " + key + " :: value = " + value;
            String message2 = e11.getMessage();
            if (message2 == null) {
                message2 = "Exception";
            }
            String str2 = TAG;
            QChIE25g.eszJ2B0a("SharedPref putValue exception return", str, message2, str2, str2, 8);
        }
    }

    public final void clearSharedPref$commontools_release() {
        SharedPreferences sharedPreferences;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        try {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            sharedPreferences = (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (applicationContext = bankAppManagerDataProvider.getApplicationContext()) == null) ? null : applicationContext.getSharedPreferences("bank_secure_prefs", 0);
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            QChIE25g.eszJ2B0a("Exception Occur while accessing sharedPref", message, null, null, null, 60);
        }
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.clear();
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }

    public final void deleteKeyInPref(String key) {
        SharedPreferences sharedPreferences;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
            sharedPreferences = (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (applicationContext = bankAppManagerDataProvider.getApplicationContext()) == null) ? null : applicationContext.getSharedPreferences("bank_secure_prefs", 0);
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            QChIE25g.eszJ2B0a("Exception Occur while accessing sharedPref", message, null, null, null, 60);
        }
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.remove(key);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }

    public final boolean getBooleanFromPref(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Boolean) getValue(key, Boolean.valueOf(defaultValue))).booleanValue();
    }

    public final float getFloatFromPref(String key, float defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) getValue(key, Float.valueOf(defaultValue))).floatValue();
    }

    public final int getIntFromPref(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) getValue(key, Integer.valueOf(defaultValue))).intValue();
    }

    public final long getLongFromPref(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Number) getValue(key, Long.valueOf(defaultValue))).longValue();
    }

    public final String getStringFromPref(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (String) getValue(key, defaultValue);
    }

    public final void putBooleanInPref(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        putValue(key, Boolean.valueOf(value));
    }

    public final void putFloatInPref(String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        putValue(key, Float.valueOf(value));
    }

    public final void putIntInPref(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        putValue(key, Integer.valueOf(value));
    }

    public final void putLongInPref(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        putValue(key, Long.valueOf(value));
    }

    public final void putStringInPref(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        putValue(key, value);
    }
}
