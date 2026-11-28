package C5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.paytm.integrity.model.IntegrityInfo;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.PxxW8Q1;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"tee", "strongbox"});
    public static String eLbhX59K = "";
    public static String zDWsfFRp = "NA";
    public static String ivfTYNl = "NA";
    public static String osx7Pl0E = "NA";
    public static final AtomicBoolean dUI84 = new AtomicBoolean(false);

    public static String dUI84(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1;
            int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
            return (intExtra == -1 || intExtra2 == -1) ? "NA" : String.valueOf((int) ((intExtra / intExtra2) * 100));
        } catch (Exception e10) {
            e10.getMessage();
            return "NA";
        }
    }

    public static Object ivfTYNl(Context context, p585t5.W7Cnq5 w7Cnq5, p585t5.Jg4Z0Io9 jg4Z0Io9) {
        List arrayList;
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(jg4Z0Io9), 1);
        vI3TfJlk.z3luKc();
        System.currentTimeMillis();
        String strOZ7qYn = w7Cnq5.oZ7qYn();
        if (strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)) {
            w7Cnq5.q1ORKN("[ \"/data/local/\",  \"/data/local/bin/\",  \"/data/local/xbin/\",  \"/sbin/\",  \"/su/bin/\",  \"/system/bin/\",  \"/system/bin/.ext/\",  \"/system/bin/failsafe/\",  \"/system/sd/xbin/\",  \"/system/usr/we-need-root/\",  \"/system/xbin/\",  \"/cache/\",  \"/data/\",  \"/dev/\"  ]");
        }
        p497q7.LNd998w.sgCXktTD(w7Cnq5.oZ7qYn(), w7Cnq5.dUI84());
        List listRjljd6i = w7Cnq5.rjljd6i();
        if (listRjljd6i == null || listRjljd6i.isEmpty()) {
            try {
                String string = p136ed.XbU7b.zDWsfFRp().getString("app_temper_key");
                try {
                    if (TextUtils.isEmpty(string) || Intrinsics.areEqual(string, "")) {
                        arrayList = new ArrayList(0);
                    } else {
                        String[] strArr = (String[]) new Gson().fromJson(string, String[].class);
                        arrayList = Arrays.asList(Arrays.copyOf(strArr, strArr.length));
                    }
                } catch (Exception unused) {
                    arrayList = new ArrayList(0);
                }
            } catch (Exception unused2) {
                arrayList = new ArrayList();
            }
            w7Cnq5.uTIfLNK0(arrayList);
        }
        IntegrityPayload integrityPayload = new IntegrityPayload(null, null, null, 7, null);
        boolean zAXYSYCVY = p130e7.AAnYcst.aXYSYCVY(context);
        boolean zCn2fu = p497q7.LNd998w.cn2fu(context);
        System.out.getClass();
        IntegrityResultPayload integrityResultPayload = new IntegrityResultPayload(null, null, null, null, null, 0L, false, false, 255, null);
        integrityResultPayload.setIntegrityInfoOffline(new IntegrityInfo(null, null, 3, null));
        IntegrityInfo integrityInfoOffline = integrityResultPayload.getIntegrityInfoOffline();
        if (integrityInfoOffline != null) {
            integrityInfoOffline.setIntegrityCode("008");
        }
        IntegrityInfo integrityInfoOffline2 = integrityResultPayload.getIntegrityInfoOffline();
        if (integrityInfoOffline2 != null) {
            integrityInfoOffline2.setMessage("Data: Emulator:" + zAXYSYCVY + ": Root : " + zCn2fu);
        }
        integrityResultPayload.setIntegrityPayloadOffline(integrityPayload);
        NUIvmoc.zDWsfFRp("isEmulator:" + zAXYSYCVY + ",isRooted:" + zCn2fu);
        if (zAXYSYCVY || zCn2fu) {
            IntegrityPayload integrityPayloadOffline = integrityResultPayload.getIntegrityPayloadOffline();
            if (integrityPayloadOffline != null) {
                integrityPayloadOffline.setDeviceRecognitionVerdict(new ArrayList());
            }
        } else {
            IntegrityPayload integrityPayloadOffline2 = integrityResultPayload.getIntegrityPayloadOffline();
            if (integrityPayloadOffline2 != null) {
                integrityPayloadOffline2.setDeviceRecognitionVerdict(CollectionsKt.arrayListOf("MEETS_DEVICE_INTEGRITY"));
            }
        }
        List listRjljd6i2 = w7Cnq5.rjljd6i();
        if (listRjljd6i2 != null) {
            if (listRjljd6i2.isEmpty()) {
                IntegrityPayload integrityPayloadOffline3 = integrityResultPayload.getIntegrityPayloadOffline();
                if (integrityPayloadOffline3 != null) {
                    integrityPayloadOffline3.setAppRecognitionVerdict("UNEVALUATED");
                }
                System.currentTimeMillis();
                vI3TfJlk.resumeWith(Result.m429constructorimpl(integrityResultPayload));
            } else {
                p130e7.MY3jR.C1342MY3jR c1342MY3jR = new p130e7.MY3jR.C1342MY3jR(null, null, null, 7, null);
                c1342MY3jR.aXYSYCVY(new AXWzg4r(integrityResultPayload, vI3TfJlk));
                c1342MY3jR.zDWsfFRp(context).eLbhX59K(listRjljd6i2).eszJ2B0a().aXYSYCVY();
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(jg4Z0Io9);
        }
        return objSMxPLer;
    }

    public static List mTWLV() {
        try {
            String string = p136ed.XbU7b.zDWsfFRp().getString("appCloneIntegrityErrorCode");
            try {
                if (!TextUtils.isEmpty(string) && !Intrinsics.areEqual(string, "")) {
                    Integer[] numArr = (Integer[]) new Gson().fromJson(string, Integer[].class);
                    return Arrays.asList(Arrays.copyOf(numArr, numArr.length));
                }
                return new ArrayList(0);
            } catch (Exception unused) {
                return new ArrayList(0);
            }
        } catch (Exception unused2) {
            return new ArrayList();
        }
    }

    public static String qLLw0g(Context context) {
        try {
            Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager == null) {
                return "NA";
            }
            int simState = telephonyManager.getSimState();
            if (simState == 0) {
                return "UNKNOWN";
            }
            if (simState == 1) {
                return "ABSENT";
            }
            if (simState == 2) {
                return "PIN_REQUIRED";
            }
            if (simState == 3) {
                return "PUK_REQUIRED";
            }
            if (simState != 4) {
                return simState != 5 ? "UNKNOWN" : "READY";
            }
            return "NETWORK_LOCKED";
        } catch (Exception e10) {
            e10.getMessage();
            return "NA";
        }
    }

    public static Signature[] rjljd6i(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 64);
            Intrinsics.checkNotNullExpressionValue(packageInfo2, "getPackageInfo(...)");
            Signature[] signatureArr = packageInfo2.signatures;
            return signatureArr == null ? new Signature[0] : signatureArr;
        }
        if (i10 >= 33) {
            packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(134217728L));
            Intrinsics.checkNotNull(packageInfo);
        } else {
            packageInfo = packageManager.getPackageInfo(str, 134217728);
            Intrinsics.checkNotNull(packageInfo);
        }
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            return new Signature[0];
        }
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            return apkContentsSigners == null ? new Signature[0] : apkContentsSigners;
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        return signingCertificateHistory == null ? new Signature[0] : signingCertificateHistory;
    }

    public static String uYRSwDm(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("temperature", -1) : -1;
            if (intExtra == -1) {
                return "NA";
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(intExtra / 10.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e10) {
            e10.getMessage();
            return "NA";
        }
    }

    public final String aXYSYCVY(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            Signature[] signatureArrRjljd6i = rjljd6i(packageManager, packageName);
            if (signatureArrRjljd6i.length != 0 && signatureArrRjljd6i.length > 0) {
                Signature signature = signatureArrRjljd6i[0];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(signature.toByteArray());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder();
                int length = bArrDigest.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (i10 != 0) {
                        sb2.append(p497q7.SFMiYa.COLON);
                    }
                    String hexString = Integer.toHexString(bArrDigest[i10] & UByte.MAX_VALUE);
                    if (hexString.length() == 1) {
                        sb2.append("0");
                    }
                    sb2.append(hexString);
                }
                return sb2.toString();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.toString();
        } catch (Exception e12) {
            e12.toString();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Context context, int i10, String str, ContinuationImpl continuationImpl) {
        LksRT6 lksRT6;
        if (continuationImpl instanceof LksRT6) {
            lksRT6 = (LksRT6) continuationImpl;
            int i11 = lksRT6.zzzipaad;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lksRT6.zzzipaad = i11 - Integer.MIN_VALUE;
            } else {
                lksRT6 = new LksRT6(this, continuationImpl);
            }
        } else {
            lksRT6 = new LksRT6(this, continuationImpl);
        }
        Object objELbhX59K = lksRT6.zzzipaab;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = lksRT6.zzzipaad;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objELbhX59K);
                AliKj1I aliKj1I = new AliKj1I(context, i10, str, null);
                lksRT6.zzzipaaa = str;
                lksRT6.zzzipaad = 1;
                objELbhX59K = PxxW8Q1.eLbhX59K(4000L, aliKj1I, lksRT6);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objELbhX59K);
            }
            return (String) objELbhX59K;
        } catch (LV4CzgpJ unused) {
            return "NA";
        } catch (Exception e10) {
            e10.getMessage();
            return "NA";
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:194:0x02a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x035a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0375  */
    /* JADX WARN: Code duplicated, block: B:300:0x027b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x02ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pair eszJ2B0a(Context context, String pbid) throws Throwable {
        String strAXYSYCVY;
        EGLSurface eGLSurface;
        EGLContext eGLContextEglCreateContext;
        EGLDisplay eGLDisplayEglGetDisplay;
        int i10;
        char c10;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface2;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLConfig eGLConfig;
        int i11;
        boolean z10;
        boolean zContains;
        EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLSurface eGLSurface3 = EGL10.EGL_NO_SURFACE;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pbid, "pbid");
        int iAXYSYCVY = -1;
        if (p497q7.LNd998w.htsFy(context)) {
            try {
                iAXYSYCVY = uchv3v.N1vNRFSd.jAM6dcNA().aXYSYCVY(context);
            } catch (Exception unused) {
            }
        }
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        String str = "NA";
        if (strGOqrBax == null) {
            strGOqrBax = "NA";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.FINGERPRINT);
        sb2.append("|");
        sb2.append(p497q7.Lx1jI.fDw2PHn(context));
        sb2.append("|");
        sb2.append(p497q7.Lx1jI.aNB31q(context));
        sb2.append("|");
        sb2.append(p497q7.Lx1jI.fIz14cTt(context));
        sb2.append("|");
        sb2.append(p497q7.LNd998w.yxejkub(context));
        sb2.append("|");
        sb2.append(strGOqrBax);
        sb2.append("|");
        sb2.append(context.getFilesDir());
        sb2.append("|");
        sb2.append(iAXYSYCVY);
        sb2.append("|");
        MY3jR mY3jR = eszJ2B0a;
        if (eLbhX59K.length() > 0) {
            strAXYSYCVY = eLbhX59K;
        } else {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            strAXYSYCVY = mY3jR.aXYSYCVY(context, packageName);
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "NA";
            }
            eLbhX59K = strAXYSYCVY;
        }
        sb2.append(strAXYSYCVY);
        sb2.append("|");
        int i12 = 2;
        if (Build.VERSION.SDK_INT == 27) {
            i12 = 2;
            c10 = 0;
            i10 = 1;
        } else {
            EGL10 egl10 = null;
            try {
                try {
                    EGL egl = EGLContext.getEGL();
                    EGL10 egl11 = egl instanceof EGL10 ? (EGL10) egl : null;
                    try {
                        try {
                            if (egl11 == null) {
                                i12 = 2;
                                c10 = 0;
                                i10 = 1;
                            } else {
                                try {
                                    eGLDisplayEglGetDisplay = egl11.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                                    if (eGLDisplayEglGetDisplay == eGLDisplay2) {
                                        if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                            try {
                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                            } catch (Exception unused2) {
                                            }
                                            try {
                                                egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                            } catch (Exception unused3) {
                                                Unit unit = Unit.INSTANCE;
                                            }
                                        }
                                        i12 = 2;
                                        c10 = 0;
                                        i10 = 1;
                                    } else {
                                        try {
                                            try {
                                                if (egl11.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                                                    try {
                                                        EGLConfig[] eGLConfigArr = {null};
                                                        c10 = 0;
                                                        try {
                                                            int[] iArr = new int[1];
                                                            i10 = 1;
                                                            try {
                                                                int[] iArr2 = new int[11];
                                                                iArr2[c10] = 12352;
                                                                iArr2[i10] = 4;
                                                                iArr2[2] = 12324;
                                                                i12 = 2;
                                                                try {
                                                                    iArr2[3] = 8;
                                                                    iArr2[4] = 12323;
                                                                    iArr2[5] = 8;
                                                                    iArr2[6] = 12322;
                                                                    iArr2[7] = 8;
                                                                    iArr2[8] = 12321;
                                                                    iArr2[9] = 8;
                                                                    iArr2[10] = 12344;
                                                                    try {
                                                                        if (egl11.eglChooseConfig(eGLDisplayEglGetDisplay, iArr2, eGLConfigArr, 1, iArr) && (eGLConfig = eGLConfigArr[c10]) != null) {
                                                                            try {
                                                                                eGLSurfaceEglCreatePbufferSurface = egl11.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, i10, 12374, i10, 12344});
                                                                                if (eGLSurfaceEglCreatePbufferSurface != null && eGLSurfaceEglCreatePbufferSurface != eGLSurface3) {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[c10], eGLContext, new int[]{12440, i12, 12344});
                                                                                                if (eGLContextEglCreateContext != null && eGLContextEglCreateContext != eGLContext) {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                                                                                                                try {
                                                                                                                    GL gl2 = eGLContextEglCreateContext.getGL();
                                                                                                                    GL10 gl10 = gl2 instanceof GL10 ? (GL10) gl2 : null;
                                                                                                                    if (gl10 != null) {
                                                                                                                        String strGlGetString = gl10.glGetString(7937);
                                                                                                                        if (strGlGetString != null) {
                                                                                                                            String str2 = !StringsKt.isBlank(strGlGetString) ? strGlGetString : null;
                                                                                                                            if (str2 != null) {
                                                                                                                                str = str2;
                                                                                                                            }
                                                                                                                            if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                                egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                                                egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                                egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                            }
                                                                                                                        } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                                            try {
                                                                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                            } catch (Exception unused4) {
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                                            } catch (Exception unused5) {
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                            } catch (Exception unused6) {
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                            } catch (Exception unused7) {
                                                                                                                                Unit unit2 = Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                                        try {
                                                                                                                            egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                        } catch (Exception unused8) {
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                                        } catch (Exception unused9) {
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                        } catch (Exception unused10) {
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                        } catch (Exception unused11) {
                                                                                                                            Unit unit3 = Unit.INSTANCE;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (Exception unused12) {
                                                                                                                    if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                                        try {
                                                                                                                            egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                        } catch (Exception unused13) {
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                                        } catch (Exception unused14) {
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                        } catch (Exception unused15) {
                                                                                                                        }
                                                                                                                        egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                                try {
                                                                                                                    egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                } catch (Exception unused16) {
                                                                                                                }
                                                                                                                try {
                                                                                                                    egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                                } catch (Exception unused17) {
                                                                                                                }
                                                                                                                try {
                                                                                                                    egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                } catch (Exception unused18) {
                                                                                                                }
                                                                                                                try {
                                                                                                                    egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                } catch (Exception unused19) {
                                                                                                                    Unit unit4 = Unit.INSTANCE;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th2) {
                                                                                                            th = th2;
                                                                                                            eGLSurface2 = eGLSurfaceEglCreatePbufferSurface;
                                                                                                            eGLDisplay = eGLDisplayEglGetDisplay;
                                                                                                            eGLDisplayEglGetDisplay = eGLDisplay;
                                                                                                            egl10 = egl11;
                                                                                                            eGLSurface = eGLSurface2;
                                                                                                            if (egl10 != null) {
                                                                                                                try {
                                                                                                                    egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                                } catch (Exception unused20) {
                                                                                                                }
                                                                                                                if (eGLSurface != null) {
                                                                                                                    try {
                                                                                                                        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurface);
                                                                                                                    } catch (Exception unused21) {
                                                                                                                    }
                                                                                                                }
                                                                                                                if (eGLContextEglCreateContext != null) {
                                                                                                                    try {
                                                                                                                        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                                    } catch (Exception unused22) {
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        egl10.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                                    } catch (Exception unused23) {
                                                                                                                        Unit unit5 = Unit.INSTANCE;
                                                                                                                    }
                                                                                                                } catch (Exception unused24) {
                                                                                                                }
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (Exception unused25) {
                                                                                                        if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                            try {
                                                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                            } catch (Exception unused26) {
                                                                                                            }
                                                                                                            try {
                                                                                                                egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                            } catch (Exception unused27) {
                                                                                                            }
                                                                                                            try {
                                                                                                                egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                            } catch (Exception unused28) {
                                                                                                            }
                                                                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                        }
                                                                                                    }
                                                                                                } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                                    try {
                                                                                                        egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                    } catch (Exception unused29) {
                                                                                                    }
                                                                                                    try {
                                                                                                        egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                                    } catch (Exception unused30) {
                                                                                                    }
                                                                                                    if (eGLContextEglCreateContext != null) {
                                                                                                        try {
                                                                                                            egl11.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                        } catch (Exception unused31) {
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                    } catch (Exception unused32) {
                                                                                                        Unit unit6 = Unit.INSTANCE;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th3) {
                                                                                                th = th3;
                                                                                                eGLSurface = eGLSurfaceEglCreatePbufferSurface;
                                                                                                egl10 = egl11;
                                                                                                eGLContextEglCreateContext = null;
                                                                                                if (egl10 != null) {
                                                                                                    egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                                    if (eGLSurface != null) {
                                                                                                        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurface);
                                                                                                    }
                                                                                                    if (eGLContextEglCreateContext != null) {
                                                                                                        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                                                                    }
                                                                                                    egl10.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            eGLSurface2 = eGLSurfaceEglCreatePbufferSurface;
                                                                                            eGLDisplay = eGLDisplayEglGetDisplay;
                                                                                            eGLContextEglCreateContext = null;
                                                                                        }
                                                                                    } catch (Exception unused33) {
                                                                                        if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                            try {
                                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                            } catch (Exception unused34) {
                                                                                            }
                                                                                            try {
                                                                                                egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                            } catch (Exception unused35) {
                                                                                            }
                                                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                        }
                                                                                    }
                                                                                } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                    try {
                                                                                        egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                    } catch (Exception unused36) {
                                                                                    }
                                                                                    if (eGLSurfaceEglCreatePbufferSurface != null) {
                                                                                        try {
                                                                                            egl11.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                                                                        } catch (Exception unused37) {
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                    } catch (Exception unused38) {
                                                                                        Unit unit7 = Unit.INSTANCE;
                                                                                    }
                                                                                }
                                                                            } catch (Exception unused39) {
                                                                                if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                                    try {
                                                                                        egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                                    } catch (Exception unused40) {
                                                                                    }
                                                                                    egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                                }
                                                                            }
                                                                        } else if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                            try {
                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                            } catch (Exception unused41) {
                                                                            }
                                                                            try {
                                                                                egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                            } catch (Exception unused42) {
                                                                                Unit unit8 = Unit.INSTANCE;
                                                                            }
                                                                        }
                                                                    } catch (Exception unused43) {
                                                                        if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                            try {
                                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                            } catch (Exception unused44) {
                                                                            }
                                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                        }
                                                                    }
                                                                } catch (Exception unused45) {
                                                                    if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                        try {
                                                                            egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                        } catch (Exception unused46) {
                                                                        }
                                                                        try {
                                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                                        } catch (Exception unused47) {
                                                                            Unit unit9 = Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Exception unused48) {
                                                                i12 = 2;
                                                            }
                                                        } catch (Exception unused49) {
                                                            i10 = 1;
                                                            if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                                egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                                egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                            }
                                                            sb2.append(str);
                                                            sb2.append("|");
                                                            sb2.append(N5.VVpVRy.ivfTYNl(context));
                                                            sb2.append("|");
                                                            sb2.append(p646v5.LNd998w.eszJ2B0a);
                                                            sb2.append("|");
                                                            sb2.append(zDWsfFRp);
                                                            sb2.append("|");
                                                            sb2.append(ivfTYNl);
                                                            sb2.append("|");
                                                            sb2.append(osx7Pl0E);
                                                            sb2.append("|");
                                                            sb2.append(dUI84(context));
                                                            sb2.append("|");
                                                            sb2.append(uYRSwDm(context));
                                                            sb2.append("|");
                                                            sb2.append(qLLw0g(context));
                                                            sb2.append("|");
                                                            Intrinsics.checkNotNullParameter(context, "context");
                                                            sb2.append(N5.VVpVRy.eLbhX59K(context));
                                                            sb2.append("|");
                                                            sb2.append(ZQB7k.eszJ2B0a.ivfTYNl());
                                                            sb2.append("|");
                                                            sb2.append(System.currentTimeMillis());
                                                            sb2.append("|");
                                                            i11 = Build.VERSION.SDK_INT;
                                                            sb2.append(i11);
                                                            sb2.append("|");
                                                            sb2.append(N5.RFQ3AA8.eszJ2B0a(context).eszJ2B0a);
                                                            sb2.append("|");
                                                            sb2.append(pbid);
                                                            sb2.append("|");
                                                            if (i11 >= 28) {
                                                                z10 = c10;
                                                            } else {
                                                                z10 = c10;
                                                            }
                                                            sb2.append(z10);
                                                            sb2.append("|");
                                                            if (i11 >= 31) {
                                                                zContains = CollectionsKt.contains(aXYSYCVY, D5.RFQ3AA8.eszJ2B0a());
                                                            } else {
                                                                zContains = CollectionsKt.contains(aXYSYCVY, D5.RFQ3AA8.eszJ2B0a());
                                                            }
                                                            sb2.append(zContains);
                                                            String string = sb2.toString();
                                                            Charset charsetForName = Charset.forName("UTF-8");
                                                            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                                            byte[] bytes = string.getBytes(charsetForName);
                                                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                                            String strEncodeToString = Base64.encodeToString(bytes, i12);
                                                            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                                                            return new Pair(string, strEncodeToString);
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        eGLSurfaceEglCreatePbufferSurface = null;
                                                    }
                                                } else {
                                                    if (eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                        try {
                                                            egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                        } catch (Exception unused50) {
                                                        }
                                                        try {
                                                            egl11.eglTerminate(eGLDisplayEglGetDisplay);
                                                        } catch (Exception unused51) {
                                                            Unit unit10 = Unit.INSTANCE;
                                                        }
                                                    }
                                                    i12 = 2;
                                                    c10 = 0;
                                                    i10 = 1;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                eGLDisplay = eGLDisplayEglGetDisplay;
                                                eGLContextEglCreateContext = null;
                                                eGLSurface2 = null;
                                                eGLDisplayEglGetDisplay = eGLDisplay;
                                                egl10 = egl11;
                                                eGLSurface = eGLSurface2;
                                                if (egl10 != null && eGLDisplayEglGetDisplay != eGLDisplay2) {
                                                    egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface3, eGLSurface3, eGLContext);
                                                    if (eGLSurface != null) {
                                                        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurface);
                                                    }
                                                    if (eGLContextEglCreateContext != null) {
                                                        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                    }
                                                    egl10.eglTerminate(eGLDisplayEglGetDisplay);
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused52) {
                                            c10 = 0;
                                        }
                                    }
                                } catch (Exception unused53) {
                                    i12 = 2;
                                    c10 = 0;
                                    i10 = 1;
                                    if (eGLDisplay2 != null) {
                                        try {
                                            egl11.eglMakeCurrent(null, eGLSurface3, eGLSurface3, eGLContext);
                                        } catch (Exception unused54) {
                                        }
                                        egl11.eglTerminate(null);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    eGLDisplay = null;
                                }
                            }
                        } catch (Exception unused55) {
                        }
                    } catch (Exception unused56) {
                        Unit unit11 = Unit.INSTANCE;
                    }
                } catch (Exception unused57) {
                }
            } catch (Throwable th8) {
                th = th8;
                eGLSurface = null;
                eGLContextEglCreateContext = null;
                eGLDisplayEglGetDisplay = null;
            }
        }
        sb2.append(str);
        sb2.append("|");
        sb2.append(N5.VVpVRy.ivfTYNl(context));
        sb2.append("|");
        sb2.append(p646v5.LNd998w.eszJ2B0a);
        sb2.append("|");
        sb2.append(zDWsfFRp);
        sb2.append("|");
        sb2.append(ivfTYNl);
        sb2.append("|");
        sb2.append(osx7Pl0E);
        sb2.append("|");
        sb2.append(dUI84(context));
        sb2.append("|");
        sb2.append(uYRSwDm(context));
        sb2.append("|");
        sb2.append(qLLw0g(context));
        sb2.append("|");
        Intrinsics.checkNotNullParameter(context, "context");
        sb2.append(N5.VVpVRy.eLbhX59K(context));
        sb2.append("|");
        sb2.append(ZQB7k.eszJ2B0a.ivfTYNl());
        sb2.append("|");
        sb2.append(System.currentTimeMillis());
        sb2.append("|");
        i11 = Build.VERSION.SDK_INT;
        sb2.append(i11);
        sb2.append("|");
        sb2.append(N5.RFQ3AA8.eszJ2B0a(context).eszJ2B0a);
        sb2.append("|");
        sb2.append(pbid);
        sb2.append("|");
        if (i11 >= 28 || !context.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
            z10 = c10;
        } else {
            z10 = i10;
        }
        sb2.append(z10);
        sb2.append("|");
        if (i11 >= 31 || !context.getPackageManager().hasSystemFeature("android.hardware.hardware_keystore")) {
            zContains = CollectionsKt.contains(aXYSYCVY, D5.RFQ3AA8.eszJ2B0a());
        } else {
            zContains = i10;
        }
        sb2.append(zContains);
        String string2 = sb2.toString();
        Charset charsetForName2 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        byte[] bytes2 = string2.getBytes(charsetForName2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.encodeToString(bytes2, i12);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
        return new Pair(string2, strEncodeToString2);
    }
}
