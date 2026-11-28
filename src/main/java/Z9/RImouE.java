package Z9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RImouE {
    public static String aXYSYCVY() {
        int i10;
        String string;
        String strZDWsfFRp = zDWsfFRp("ro.product.first_api_level");
        if (strZDWsfFRp == null) {
            strZDWsfFRp = zDWsfFRp("ro.board.first_api_level");
        }
        Integer intOrNull = (strZDWsfFRp == null || (string = StringsKt.trim((CharSequence) strZDWsfFRp).toString()) == null) ? null : StringsKt.toIntOrNull(string);
        if (intOrNull == null || intOrNull.intValue() <= 0 || intOrNull.intValue() <= (i10 = Build.VERSION.SDK_INT)) {
            return null;
        }
        return "first_api_level: first=" + intOrNull + " > SDK_INT=" + i10 + " (impossible on genuine hardware)";
    }

    public static String dUI84() {
        String strZDWsfFRp = zDWsfFRp("ro.dalvik.vm.isa.arm");
        String strZDWsfFRp2 = zDWsfFRp("ro.dalvik.vm.isa.arm64");
        String strZDWsfFRp3 = zDWsfFRp("ro.dalvik.vm.native.bridge");
        boolean z10 = false;
        boolean z11 = (strZDWsfFRp != null && StringsKt.contains((CharSequence) strZDWsfFRp, (CharSequence) "x86", true)) || (strZDWsfFRp2 != null && StringsKt.contains((CharSequence) strZDWsfFRp2, (CharSequence) "x86", true));
        if (strZDWsfFRp3 != null && strZDWsfFRp3.length() != 0 && !StringsKt.equals(strZDWsfFRp3, "0", true) && (StringsKt.contains((CharSequence) strZDWsfFRp3, (CharSequence) "houdini", true) || StringsKt.contains((CharSequence) strZDWsfFRp3, (CharSequence) "ndk_translation", true))) {
            z10 = true;
        }
        if (!z11 && !z10) {
            return null;
        }
        return "native_bridge: isa.arm='" + strZDWsfFRp + "' isa.arm64='" + strZDWsfFRp2 + "' bridge='" + strZDWsfFRp3 + "'";
    }

    public static final String eLbhX59K(Context context) {
        Object objM429constructorimpl;
        if (context != null && osx7Pl0E(context)) {
            LogUtil.INSTANCE.getClass();
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        String strDUI84 = dUI84();
        if (strDUI84 != null) {
            arrayList.add(strDUI84);
        }
        String strIvfTYNl = ivfTYNl();
        if (strIvfTYNl != null) {
            arrayList.add(strIvfTYNl);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(FilesKt.readText$default(new File("/proc/self/maps"), null, 1, null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str = (String) objM429constructorimpl;
        String str2 = (str != null && (StringsKt.contains((CharSequence) str, (CharSequence) "libhoudini", true) || StringsKt.contains((CharSequence) str, (CharSequence) "libndk_translation", true))) ? "native_bridge: translation library mapped in /proc/self/maps" : null;
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eszJ2B0a(Context context, ContinuationImpl continuationImpl) throws Throwable {
        EfnyevO efnyevO;
        Sensor defaultSensor;
        HandlerThread handlerThread;
        Throwable th2;
        HandlerThread handlerThread2;
        if (continuationImpl instanceof EfnyevO) {
            efnyevO = (EfnyevO) continuationImpl;
            int i10 = efnyevO.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                efnyevO.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                efnyevO = new EfnyevO(continuationImpl);
            }
        } else {
            efnyevO = new EfnyevO(continuationImpl);
        }
        Object objSMxPLer = efnyevO.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = efnyevO.jy5Wq;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSMxPLer);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            Object systemService = context.getSystemService("sensor");
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(1)) == null) {
                return null;
            }
            handlerThread = new HandlerThread("emu-accel-probe");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            try {
                efnyevO.ihueSqAL = defaultSensor;
                efnyevO.zhrt = handlerThread;
                efnyevO.jy5Wq = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(efnyevO), 1);
                vI3TfJlk.z3luKc();
                AZpXlk8 aZpXlk8 = new AZpXlk8(sensorManager, defaultSensor, handler, vI3TfJlk);
                vI3TfJlk.wtGiK9b(new MHwrO(sensorManager, aZpXlk8));
                aZpXlk8.eszJ2B0a();
                objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(efnyevO);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                handlerThread2 = handlerThread;
            } catch (Throwable th3) {
                th2 = th3;
                handlerThread.quitSafely();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            handlerThread2 = efnyevO.zhrt;
            try {
                ResultKt.throwOnFailure(objSMxPLer);
            } catch (Throwable th4) {
                th2 = th4;
                handlerThread = handlerThread2;
                try {
                    handlerThread.quitSafely();
                    throw th2;
                } catch (Throwable unused) {
                    throw th2;
                }
            }
        }
        String str = (String) objSMxPLer;
        try {
            handlerThread2.quitSafely();
        } catch (Throwable unused2) {
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static String ivfTYNl() {
        ?? EmptyList;
        boolean z10;
        String lowerCase;
        String[] strArr = Build.SUPPORTED_ABIS;
        boolean z11 = false;
        if (strArr != null) {
            EmptyList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    EmptyList.add(lowerCase);
                }
            }
        } else {
            EmptyList = CollectionsKt.emptyList();
        }
        boolean z12 = EmptyList instanceof Collection;
        if (!z12 || !EmptyList.isEmpty()) {
            Iterator it2 = EmptyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                if (StringsKt.startsWith$default((String) it2.next(), "arm", false, 2, (Object) null)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z12 || !EmptyList.isEmpty()) {
            Iterator it3 = EmptyList.iterator();
            while (it3.hasNext()) {
                if (StringsKt.startsWith$default((String) it3.next(), "x86", false, 2, (Object) null)) {
                    z11 = true;
                    break;
                }
            }
        }
        if (!z10 || !z11) {
            return null;
        }
        return "native_bridge: SUPPORTED_ABIS mixes ARM and x86 -> " + EmptyList;
    }

    public static String oZ7qYn(Context context) {
        if (context != null && osx7Pl0E(context)) {
            LogUtil.INSTANCE.getClass();
            return null;
        }
        try {
            if (NativeInteractor.INSTANCE.vulkanDeviceTypeSignal() == 1) {
                return "vulkan: all physical devices report deviceType=CPU (software rasteriser)";
            }
            return null;
        } catch (Throwable unused) {
            LogUtil.INSTANCE.getClass();
            return null;
        }
    }

    public static boolean osx7Pl0E(Context context) {
        String str;
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.hasSystemFeature("org.chromium.arc") || packageManager.hasSystemFeature("org.chromium.arc.device_management") || packageManager.hasSystemFeature("android.hardware.type.pc") || StringsKt.equals(Build.BRAND, "chromium", true) || StringsKt.equals(Build.MANUFACTURER, "chromium", true) || ((str = Build.DEVICE) != null && StringsKt.contains((CharSequence) str, (CharSequence) "cheets", true));
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
            return false;
        }
    }

    public static String zDWsfFRp(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(null, str);
            String str2 = objInvoke instanceof String ? (String) objInvoke : null;
            if (str2 == null || str2.length() <= 0) {
                return null;
            }
            return str2;
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getMessage();
            logUtil.getClass();
            return null;
        }
    }
}
