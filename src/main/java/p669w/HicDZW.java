package p669w;

import Ac.RFQ3AA8;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import kotlin.UByte;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {
    public static final char[] eszJ2B0a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 w.HicDZW$MY3jR, still in use, count: 1, list:
  (r0v0 w.HicDZW$MY3jR) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 w.HicDZW$MY3jR) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;

        private static final Map<String, MY3jR> matcher;

        static {
            HashMap map = new HashMap(4);
            matcher = map;
            map.put("armeabi-v7a", new MY3jR());
            map.put("armeabi", new MY3jR());
            map.put("arm64-v8a", new MY3jR());
            map.put("x86", new MY3jR());
        }

        private MY3jR() {
            super(str, i);
        }

        public static MY3jR getValue() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                W7Cnq5.osx7Pl0E().rjljd6i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            MY3jR mY3jR = matcher.get(str.toLowerCase(Locale.US));
            return mY3jR == null ? UNKNOWN : mY3jR;
        }

        public static MY3jR valueOf(String str) {
            return (MY3jR) Enum.valueOf(MY3jR.class, str);
        }

        public static MY3jR[] values() {
            return (MY3jR[]) $VALUES.clone();
        }
    }

    public static synchronized long aXYSYCVY(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static boolean bsO5Vo() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    public static boolean c1pvtY() {
        boolean zSMxPLer = sMxPLer();
        String str = Build.TAGS;
        if ((zSMxPLer || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zSMxPLer && new File("/system/xbin/su").exists();
        }
        return true;
    }

    public static void dUI84(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean eImdmIyv(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    public static long eLbhX59K(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    public static String eTQUrp(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    public static long eszJ2B0a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static boolean ivfTYNl(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static String jAM6dcNA(String str, String str2) {
        return rtsRj(str.getBytes(), str2);
    }

    public static String mK94T(String str) {
        return jAM6dcNA(str, "SHA-1");
    }

    public static int mTWLV(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, yxejkub(context));
    }

    public static boolean n84TFkA9(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static String oZ7qYn(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace(RFQ3AA8.GTM_CONSTANTS_SEPERATER, "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                sb2.append((String) it2.next());
            }
            String string = sb2.toString();
            if (string.length() > 0) {
                return mK94T(string);
            }
        }
        return null;
    }

    public static void osx7Pl0E(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                W7Cnq5.osx7Pl0E().ivfTYNl(str, e10);
            }
        }
    }

    public static String oyaOvpOs(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = b10 & UByte.MAX_VALUE;
            int i12 = i10 * 2;
            char[] cArr2 = eszJ2B0a;
            cArr[i12] = cArr2[i11 >>> 4];
            cArr[i12 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int q1ORKN() {
        boolean zSMxPLer = sMxPLer();
        ?? r10 = zSMxPLer;
        if (c1pvtY()) {
            r10 = (zSMxPLer ? 1 : 0) | 2;
        }
        return bsO5Vo() ? r10 | 4 : r10;
    }

    public static int qLLw0g() {
        return MY3jR.getValue().ordinal();
    }

    public static SharedPreferences rJCQt16(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static boolean rjljd6i(Context context, String str, boolean z10) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iMTWLV = mTWLV(context, str, "bool");
            if (iMTWLV > 0) {
                return resources.getBoolean(iMTWLV);
            }
            int iMTWLV2 = mTWLV(context, str, "string");
            if (iMTWLV2 > 0) {
                return Boolean.parseBoolean(context.getString(iMTWLV2));
            }
        }
        return z10;
    }

    public static String rtsRj(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return oyaOvpOs(messageDigest.digest());
        } catch (NoSuchAlgorithmException e10) {
            W7Cnq5.osx7Pl0E().ivfTYNl("Could not create hashing algorithm: " + str + ", returning empty string.", e10);
            return "";
        }
    }

    public static boolean sMxPLer() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static String uTIfLNK0(Context context) {
        int iMTWLV = mTWLV(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iMTWLV == 0) {
            iMTWLV = mTWLV(context, "com.crashlytics.android.build_id", "string");
        }
        if (iMTWLV != 0) {
            return context.getResources().getString(iMTWLV);
        }
        return null;
    }

    public static boolean uYRSwDm(Context context) {
        return (sMxPLer() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    public static String yxejkub(Context context) {
        int i10 = context.getApplicationContext().getApplicationInfo().icon;
        if (i10 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i10);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static boolean zDWsfFRp(Context context) {
        if (!ivfTYNl(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static List zPJpxWz(Context context) {
        ArrayList arrayList = new ArrayList();
        int iMTWLV = mTWLV(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iMTWLV2 = mTWLV(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iMTWLV3 = mTWLV(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iMTWLV == 0 || iMTWLV2 == 0 || iMTWLV3 == 0) {
            W7Cnq5.osx7Pl0E().aXYSYCVY(String.format("Could not find resources: %d %d %d", Integer.valueOf(iMTWLV), Integer.valueOf(iMTWLV2), Integer.valueOf(iMTWLV3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iMTWLV);
        String[] stringArray2 = context.getResources().getStringArray(iMTWLV2);
        String[] stringArray3 = context.getResources().getStringArray(iMTWLV3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            W7Cnq5.osx7Pl0E().aXYSYCVY(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i10 = 0; i10 < stringArray3.length; i10++) {
            arrayList.add(new XbU7b(stringArray[i10], stringArray2[i10], stringArray3[i10]));
        }
        return arrayList;
    }
}
