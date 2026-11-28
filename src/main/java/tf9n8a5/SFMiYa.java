package tf9n8a5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.google.gson.Gson;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.R;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public static Object aXYSYCVY;
    public static Class eLbhX59K;
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final kotlinx.coroutines.H8UuVVi ivfTYNl = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
    public static List osx7Pl0E = CollectionsKt.emptyList();
    public static File zDWsfFRp;

    public static boolean dUI84() {
        try {
            Class cls = eLbhX59K;
            Method method = cls != null ? cls.getMethod(NativeInteractor.INSTANCE.getmnName(), Activity.class) : null;
            Boolean bool = (Boolean) (method != null ? method.invoke(aXYSYCVY, AppProtecttInteractor.INSTANCE.getCurrentActivity()) : null);
            LogUtil.INSTANCE.getClass();
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static void eLbhX59K() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(67108864);
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        Activity currentActivity = companion.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.startActivity(intent);
        }
        Iterator<Activity> it2 = companion.getAddRunningActivity().iterator();
        while (it2.hasNext()) {
            it2.next().finish();
        }
        Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity2 != null) {
            currentActivity2.finish();
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static void ivfTYNl(Context context, Rule ruleItem) {
        Intrinsics.checkNotNullParameter(ruleItem, "ruleItem");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new UhFXwfhx(ruleItem, context, null), 2, null);
    }

    public static final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Toast.makeText(context, NativeInteractor.INSTANCE.str15(), 0).show();
    }

    public static void zPJpxWz() {
        try {
            if (H8UuVVi.osx7Pl0E) {
                File file = zDWsfFRp;
                Intrinsics.checkNotNull(file);
                if (file.exists()) {
                    File file2 = zDWsfFRp;
                    Intrinsics.checkNotNull(file2);
                    if (file2.delete()) {
                        LogUtil.INSTANCE.getClass();
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", e10.toString(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(ContinuationImpl continuationImpl) {
        LksRT6 lksRT6;
        if (continuationImpl instanceof LksRT6) {
            lksRT6 = (LksRT6) continuationImpl;
            int i10 = lksRT6.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lksRT6.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                lksRT6 = new LksRT6(this, continuationImpl);
            }
        } else {
            lksRT6 = new LksRT6(this, continuationImpl);
        }
        Object objIvfTYNl = lksRT6.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lksRT6.yDLVZ;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            MY3jR mY3jR = new MY3jR(null);
            lksRT6.yDLVZ = 1;
            objIvfTYNl = kotlinx.coroutines.PxxW8Q1.ivfTYNl(15000L, mY3jR, lksRT6);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        Boolean bool = (Boolean) objIvfTYNl;
        if (bool == null) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", "dex init not ready after 15000ms", null, 4, null);
        } else if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", "dex init failed", null, 4, null);
        } else {
            Intrinsics.areEqual(bool, Boxing.boxBoolean(true));
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(bool, Boxing.boxBoolean(true)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Rule rule, Context context, ContinuationImpl continuationImpl) {
        FtzTzIH2 ftzTzIH2;
        String str;
        if (continuationImpl instanceof FtzTzIH2) {
            ftzTzIH2 = (FtzTzIH2) continuationImpl;
            int i10 = ftzTzIH2.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ftzTzIH2.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                ftzTzIH2 = new FtzTzIH2(this, continuationImpl);
            }
        } else {
            ftzTzIH2 = new FtzTzIH2(this, continuationImpl);
        }
        Object obj = ftzTzIH2.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ftzTzIH2.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.H8UuVVi h8UuVVi = ivfTYNl;
                ftzTzIH2.ihueSqAL = rule;
                ftzTzIH2.zhrt = context;
                ftzTzIH2.xqdx76rP = 1;
                if (h8UuVVi.rjljd6i(ftzTzIH2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = ftzTzIH2.zhrt;
                rule = ftzTzIH2.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            if (rule == null) {
                Class cls = eLbhX59K;
                Method method = cls != null ? cls.getMethod(StringsKt.reversed((CharSequence) "ntuxclzmwq").toString(), Activity.class) : null;
                LogUtil.INSTANCE.getClass();
                return "";
            }
            if (Intrinsics.areEqual(rule.getMethodname(), "disableScreenShotAndRecoding")) {
                Class cls2 = eLbhX59K;
                Method method2 = cls2 != null ? cls2.getMethod(String.valueOf(rule.getMethodname()), Activity.class) : null;
                str = (String) (method2 != null ? method2.invoke(aXYSYCVY, AppProtecttInteractor.INSTANCE.getCurrentActivity()) : null);
            } else {
                Class cls3 = eLbhX59K;
                Method method3 = cls3 != null ? cls3.getMethod(String.valueOf(rule.getMethodname()), Context.class) : null;
                str = (String) (method3 != null ? method3.invoke(aXYSYCVY, context) : null);
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            rule.getMethodname();
            logUtil.getClass();
            return str != null ? str : "FAILURE";
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("DexLoader", e10.toString(), e10);
            return "FAILURE";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object oZ7qYn(Rule rule, Context context, ContinuationImpl continuationImpl) {
        UvR31Td uvR31Td;
        Rule rule2;
        Object objAXYSYCVY;
        Context context2;
        String str;
        if (continuationImpl instanceof UvR31Td) {
            uvR31Td = (UvR31Td) continuationImpl;
            int i10 = uvR31Td.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uvR31Td.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                uvR31Td = new UvR31Td(this, continuationImpl);
            }
        } else {
            uvR31Td = new UvR31Td(this, continuationImpl);
        }
        Object obj = uvR31Td.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = uvR31Td.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                rule2 = rule;
                uvR31Td.ihueSqAL = rule2;
                uvR31Td.zhrt = context;
                uvR31Td.xqdx76rP = 1;
                objAXYSYCVY = aXYSYCVY(uvR31Td);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context2 = uvR31Td.zhrt;
                Rule rule3 = uvR31Td.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                objAXYSYCVY = obj;
                rule2 = rule3;
            }
            if (!((Boolean) objAXYSYCVY).booleanValue()) {
                return null;
            }
            Class cls = eLbhX59K;
            Method method = cls != null ? cls.getMethod(String.valueOf(rule2.getMethodname()), Context.class) : null;
            Object objInvoke = method != null ? method.invoke(aXYSYCVY, context2) : null;
            if (objInvoke != null) {
                Response response = new Response(Boxing.boxInt(Integer.parseInt((String) StringsKt.split$default((CharSequence) objInvoke.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(0))), (String) StringsKt.split$default((CharSequence) objInvoke.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(1), (String) StringsKt.split$default((CharSequence) objInvoke.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(2), (String) StringsKt.split$default((CharSequence) objInvoke.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(3));
                LogUtil logUtil = LogUtil.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(new Gson().toJson(response), "toJson(...)");
                logUtil.getClass();
                String vulnerabilityResponse = response.getVulnerabilityResponse();
                Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
                if (!StringsKt.equals$default(vulnerabilityResponse, Z9.Ncz6mJ.bJd1xA(context2, NativeInteractor.INSTANCE.str9()), false, 2, null)) {
                    Z9.Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    Intrinsics.checkNotNullParameter("SAFE", "<set-?>");
                    N5ObrQe.gZeCnsKO = "SAFE";
                    return Boxing.boxBoolean(true);
                }
                String packageName = (String) StringsKt.split$default((CharSequence) objInvoke.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(4);
                String str2 = "";
                if (!Intrinsics.areEqual(packageName, context2.getPackageName())) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    String strZDWsfFRp = O4Wup9pT.zDWsfFRp(context2, packageName, null, null);
                    if (strZDWsfFRp != null) {
                        str2 = strZDWsfFRp;
                    }
                    str = str2 + "(" + packageName + ")";
                } else {
                    if (!Z9.ANa7XE.eLbhX59K()) {
                        Z9.Ncz6mJ.oyaOvpOs(rule2.getRuleid(), rule2);
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        Intrinsics.checkNotNullParameter("SAFE", "<set-?>");
                        N5ObrQe.gZeCnsKO = "SAFE";
                        return Boxing.boxBoolean(true);
                    }
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    String strZDWsfFRp2 = O4Wup9pT.zDWsfFRp(context2, packageName, null, null);
                    if (strZDWsfFRp2 != null) {
                        str2 = strZDWsfFRp2;
                    }
                    str = str2 + "(" + packageName + ")HideMyAppList Enabled";
                }
                NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                N5ObrQe.gZeCnsKO = str;
                String resultInfo = "A:-" + str + "|-|" + Z9.Ncz6mJ.wZvYQ();
                Intrinsics.checkNotNullParameter(rule2, "rule");
                Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule2, resultInfo, null), 2, null);
                return Boxing.boxBoolean(false);
            }
            return null;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("DexLoader", e10.toString(), e10);
        }
    }

    public final synchronized void qLLw0g(final Context context) {
        Constructor<?> declaredConstructor;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                Context applicationContext = context.getApplicationContext();
                File file = new File(applicationContext != null ? applicationContext.getDir("dex", 0) : null, "temp.apk");
                zDWsfFRp = file;
                Intrinsics.checkNotNull(file);
                if (file.exists()) {
                    File file2 = zDWsfFRp;
                    Intrinsics.checkNotNull(file2);
                    if (file2.delete()) {
                        LogUtil.INSTANCE.getClass();
                    }
                }
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.temp);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(MHwrO.eLbhX59K(MHwrO.aXYSYCVY(inputStreamOpenRawResource))));
                bufferedInputStream.available();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(zDWsfFRp));
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                }
                bufferedOutputStream.close();
                bufferedInputStream.close();
                File dir = context.getDir("outdex", 0);
                Intrinsics.checkNotNull(dir);
                File file3 = zDWsfFRp;
                Intrinsics.checkNotNull(file3);
                file3.setReadOnly();
                File file4 = zDWsfFRp;
                DexClassLoader dexClassLoader = new DexClassLoader(file4 != null ? file4.getAbsolutePath() : null, dir.getAbsolutePath(), context.getApplicationInfo().nativeLibraryDir, SFMiYa.class.getClassLoader());
                LogUtil logUtil = LogUtil.INSTANCE;
                File file5 = zDWsfFRp;
                if (file5 != null) {
                    file5.getAbsolutePath();
                }
                dir.getAbsolutePath();
                logUtil.getClass();
                H8UuVVi.eLbhX59K(dexClassLoader);
                Class<?> clsLoadClass = dexClassLoader.loadClass("ai.protectt.apk.Utils");
                eLbhX59K = clsLoadClass;
                Object objNewInstance = (clsLoadClass == null || (declaredConstructor = clsLoadClass.getDeclaredConstructor(null)) == null) ? null : declaredConstructor.newInstance(null);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Any");
                aXYSYCVY = objNewInstance;
                kotlinx.coroutines.H8UuVVi h8UuVVi = ivfTYNl;
                h8UuVVi.uYRSwDm(Boolean.TRUE);
                zPJpxWz();
                h8UuVVi.uYRSwDm(Boolean.FALSE);
            } catch (Throwable th2) {
                ivfTYNl.uYRSwDm(Boolean.FALSE);
                throw th2;
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("DexLoader", "Dexloader ==>>> startInitializeDexLoaderClass: " + e10, e10);
            Context applicationContext2 = context.getApplicationContext();
            File file6 = new File(applicationContext2 != null ? applicationContext2.getDir("dex", 0) : null, "temp.apk");
            if (file6.exists()) {
                file6.delete();
                if (!file6.canRead()) {
                    eLbhX59K();
                    throw null;
                }
            }
            if (!StringsKt.contains((CharSequence) e10.toString(), (CharSequence) "NotFoundException: File res/raw/temp", true)) {
                T9.AAnYcst aAnYcst = new T9.AAnYcst();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                aAnYcst.eLbhX59K(NVYHbAY.yDLVZ(), Z9.KeEzd6Yp.zPJpxWz);
                ivfTYNl.uYRSwDm(Boolean.FALSE);
                return;
            }
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.runOnUiThread(new Runnable() { // from class: tf9n8a5.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFMiYa.osx7Pl0E(context);
                    }
                });
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FsJiNjAN(null), 2, null);
            eLbhX59K();
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object rjljd6i(ContinuationImpl continuationImpl) {
        AXWzg4r aXWzg4r;
        if (continuationImpl instanceof AXWzg4r) {
            aXWzg4r = (AXWzg4r) continuationImpl;
            int i10 = aXWzg4r.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aXWzg4r.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                aXWzg4r = new AXWzg4r(this, continuationImpl);
            }
        } else {
            aXWzg4r = new AXWzg4r(this, continuationImpl);
        }
        Object obj = aXWzg4r.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aXWzg4r.yDLVZ;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.H8UuVVi h8UuVVi = ivfTYNl;
                aXWzg4r.yDLVZ = 1;
                if (h8UuVVi.rjljd6i(aXWzg4r) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!osx7Pl0E.isEmpty()) {
                return osx7Pl0E;
            }
            Class cls = eLbhX59K;
            Method method = cls != null ? cls.getMethod("fsolt", null) : null;
            Intrinsics.checkNotNull(method);
            String str = (String) method.invoke(aXYSYCVY, null);
            Intrinsics.checkNotNull(str);
            osx7Pl0E = StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
            return StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", e10.toString(), null, 4, null);
            return null;
        }
    }

    public final synchronized void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (zDWsfFRp == null) {
            qLLw0g(context);
        }
    }
}
