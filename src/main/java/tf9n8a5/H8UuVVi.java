package tf9n8a5;

import android.app.Activity;
import android.app.PendingIntent;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public static Object aXYSYCVY;
    public static Object eLbhX59K;
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();
    public static Class ivfTYNl;
    public static boolean osx7Pl0E;
    public static Class zDWsfFRp;

    public static String aXYSYCVY(String stringName) {
        Intrinsics.checkNotNullParameter(stringName, "stringName");
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (!stringName.equals(nativeInteractor.str23()) && !stringName.equals(nativeInteractor.str24())) {
                Class cls = zDWsfFRp;
                Field declaredField = cls != null ? cls.getDeclaredField(stringName) : null;
                return String.valueOf(declaredField != null ? declaredField.get("") : null);
            }
            Class cls2 = ivfTYNl;
            Field declaredField2 = cls2 != null ? cls2.getDeclaredField(stringName) : null;
            return String.valueOf(declaredField2 != null ? declaredField2.get("") : null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ImageLogger", e10.toString(), e10);
            return "";
        }
    }

    public static void eLbhX59K(DexClassLoader dexLoadedClassRef) {
        Constructor declaredConstructor;
        Constructor declaredConstructor2;
        Intrinsics.checkNotNullParameter(dexLoadedClassRef, "dexLoadedClassRef");
        try {
            zDWsfFRp = dexLoadedClassRef.loadClass("utils.log.Constants");
            ivfTYNl = dexLoadedClassRef.loadClass("print.utils.Logs");
            Class cls = zDWsfFRp;
            Object objNewInstance = null;
            Object objNewInstance2 = (cls == null || (declaredConstructor2 = cls.getDeclaredConstructor(null)) == null) ? null : declaredConstructor2.newInstance(null);
            Intrinsics.checkNotNull(objNewInstance2, "null cannot be cast to non-null type kotlin.Any");
            aXYSYCVY = objNewInstance2;
            Class cls2 = ivfTYNl;
            if (cls2 != null && (declaredConstructor = cls2.getDeclaredConstructor(null)) != null) {
                objNewInstance = declaredConstructor.newInstance(null);
            }
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Any");
            eLbhX59K = objNewInstance;
            osx7Pl0E = true;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ImageLogger", e10.toString(), e10);
        }
    }

    public static void ivfTYNl(String methodName, Object[] requiredDetails, Activity currentActivity) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(requiredDetails, "requiredDetails");
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        try {
            int length = requiredDetails.length;
            Class[] clsArr = new Class[length];
            int length2 = requiredDetails.length;
            for (int i10 = 0; i10 < length2; i10++) {
                Object obj = requiredDetails[i10];
                if (obj instanceof Integer) {
                    clsArr[i10] = Integer.TYPE;
                } else if (obj instanceof String) {
                    clsArr[i10] = String.class;
                } else if (obj instanceof PendingIntent) {
                    clsArr[i10] = PendingIntent.class;
                } else if (obj instanceof Activity) {
                    clsArr[i10] = Activity.class;
                } else if (obj instanceof Boolean) {
                    clsArr[i10] = Boolean.TYPE;
                }
            }
            Class cls = ivfTYNl;
            Method declaredMethod = cls != null ? cls.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(clsArr, length)) : null;
            if (declaredMethod != null) {
                declaredMethod.invoke(eLbhX59K, requiredDetails[0], requiredDetails[1]);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ImageLogger", e10.toString(), e10);
        }
    }

    public static void zDWsfFRp(String methodName, Object[] requiredDetails) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(requiredDetails, "requiredDetails");
        try {
            int length = requiredDetails.length;
            Class[] clsArr = new Class[length];
            int length2 = requiredDetails.length;
            for (int i10 = 0; i10 < length2; i10++) {
                Object obj = requiredDetails[i10];
                if (obj instanceof Integer) {
                    clsArr[i10] = Integer.TYPE;
                } else if (obj instanceof String) {
                    clsArr[i10] = String.class;
                } else if (obj instanceof PendingIntent) {
                    clsArr[i10] = PendingIntent.class;
                } else if (obj instanceof Activity) {
                    clsArr[i10] = Activity.class;
                } else if (obj instanceof Boolean) {
                    clsArr[i10] = Boolean.TYPE;
                }
            }
            Class cls = zDWsfFRp;
            Method declaredMethod = cls != null ? cls.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(clsArr, length)) : null;
            if (declaredMethod != null) {
                declaredMethod.invoke(aXYSYCVY, requiredDetails[0], requiredDetails[1]);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("ImageLogger", e10.toString(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0094 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009f A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00be A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0117 A[Catch: Exception -> 0x0034, TryCatch #2 {Exception -> 0x0034, blocks: (B:13:0x0030, B:42:0x008c, B:44:0x0094, B:46:0x009a, B:62:0x00cb, B:47:0x009f, B:49:0x00a3, B:50:0x00a8, B:52:0x00ac, B:53:0x00b1, B:55:0x00b5, B:56:0x00ba, B:58:0x00be, B:59:0x00c3, B:61:0x00c7, B:63:0x00ce, B:65:0x0117, B:20:0x0045), top: B:78:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:87:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(2000, r1) == r2) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(java.lang.String r14, java.lang.Object[] r15, java.lang.String r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf9n8a5.H8UuVVi.eszJ2B0a(java.lang.String, java.lang.Object[], java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
