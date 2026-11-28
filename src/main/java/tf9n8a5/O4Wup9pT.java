package tf9n8a5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O4Wup9pT {
    public static volatile List eLbhX59K;
    public static final O4Wup9pT eszJ2B0a = new O4Wup9pT();
    public static final p349lb.MY3jR aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final Object zDWsfFRp = new Object();

    public static String eLbhX59K(Context context, String pkg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return String.valueOf(Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(pkg).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(pkg));
    }

    public static String ivfTYNl(String packageName) {
        Signature[] apkContentsSigners;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            int i10 = Build.VERSION.SDK_INT;
            PackageInfo packageInfo = i10 >= 33 ? packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(134217728L)) : packageManager.getPackageInfo(packageName, 134217728);
            if (i10 >= 28) {
                SigningInfo signingInfo = packageInfo.signingInfo;
                apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                apkContentsSigners = packageInfo.signatures;
            }
            if (apkContentsSigners == null) {
                return "";
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(apkContentsSigners[0].toByteArray());
            Intrinsics.checkNotNull(bArrDigest);
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) JyjRhy.ihueSqAL, 30, (Object) null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String zDWsfFRp(Context context, String packageName, ApplicationInfo applicationInfo, Long l10) {
        Exception exc;
        Exception e10;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PackageManager packageManager = context.getPackageManager();
        if (applicationInfo == null || l10 == null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                if (applicationInfo == null) {
                    try {
                        applicationInfo = packageInfo.applicationInfo;
                        if (applicationInfo == null) {
                            return null;
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        LogUtil.INSTANCE.error("PackageManagerHelper", "Failed to resolve label for " + packageName, exc);
                        return null;
                    }
                }
                if (l10 == null) {
                    l10 = Long.valueOf(packageInfo.lastUpdateTime);
                }
            } catch (Exception e12) {
                e10 = e12;
                exc = e10;
                LogUtil.INSTANCE.error("PackageManagerHelper", "Failed to resolve label for " + packageName, exc);
                return null;
            }
        }
        Object obj = PxxW8Q1.eszJ2B0a;
        String strEszJ2B0a = PxxW8Q1.eszJ2B0a(context, "label", packageName, l10.longValue());
        if (strEszJ2B0a != null) {
            return strEszJ2B0a;
        }
        synchronized (zDWsfFRp) {
            try {
                String string = packageManager.getApplicationLabel(applicationInfo).toString();
                str = StringsKt.isBlank(string) ? null : string;
            } catch (Exception e13) {
                e10 = e13;
                exc = e10;
                LogUtil.INSTANCE.error("PackageManagerHelper", "Failed to resolve label for " + packageName, exc);
                return null;
            }
        }
        if (str == null) {
            return null;
        }
        PxxW8Q1.zDWsfFRp(context, "label", packageName, l10.longValue(), str);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, ContinuationImpl continuationImpl) throws Throwable {
        CkUmZ9 ckUmZ9;
        p349lb.MY3jR mY3jR;
        Throwable th2;
        p349lb.MY3jR mY3jR2;
        List<PackageInfo> installedPackages;
        Context context2;
        if (continuationImpl instanceof CkUmZ9) {
            ckUmZ9 = (CkUmZ9) continuationImpl;
            int i10 = ckUmZ9.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ckUmZ9.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                ckUmZ9 = new CkUmZ9(this, continuationImpl);
            }
        } else {
            ckUmZ9 = new CkUmZ9(this, continuationImpl);
        }
        Object obj = ckUmZ9.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ckUmZ9.xqdx76rP;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = aXYSYCVY;
                ckUmZ9.ihueSqAL = context;
                ckUmZ9.zhrt = mY3jR;
                ckUmZ9.xqdx76rP = 1;
                if (mY3jR.osx7Pl0E(null, ckUmZ9) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR2 = ckUmZ9.zhrt;
                context2 = ckUmZ9.ihueSqAL;
                try {
                    ResultKt.throwOnFailure(obj);
                    installedPackages = context2.getPackageManager().getInstalledPackages(0);
                    Intrinsics.checkNotNull(installedPackages);
                    eLbhX59K = installedPackages;
                    mY3jR = mY3jR2;
                    mY3jR.dUI84(null);
                    return installedPackages;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR2.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR3 = ckUmZ9.zhrt;
            Context context3 = ckUmZ9.ihueSqAL;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR3;
            context = context3;
            installedPackages = eLbhX59K;
            if (installedPackages == null) {
                try {
                    installedPackages = context.getPackageManager().getInstalledPackages(0);
                    mY3jR2 = mY3jR;
                } catch (Exception unused) {
                    ckUmZ9.ihueSqAL = context;
                    ckUmZ9.zhrt = mY3jR;
                    ckUmZ9.xqdx76rP = 2;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(100L, ckUmZ9) != coroutine_suspended) {
                        context2 = context;
                        mY3jR2 = mY3jR;
                        installedPackages = context2.getPackageManager().getInstalledPackages(0);
                        Intrinsics.checkNotNull(installedPackages);
                        eLbhX59K = installedPackages;
                        mY3jR = mY3jR2;
                        mY3jR.dUI84(null);
                        return installedPackages;
                    }
                    return coroutine_suspended;
                }
                Intrinsics.checkNotNull(installedPackages);
                eLbhX59K = installedPackages;
                mY3jR = mY3jR2;
            }
            mY3jR.dUI84(null);
            return installedPackages;
        } catch (Throwable th4) {
            p349lb.MY3jR mY3jR4 = mY3jR;
            th2 = th4;
            mY3jR2 = mY3jR4;
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Context context, int i10, ContinuationImpl continuationImpl) {
        Kb9URZ kb9URZ;
        p349lb.MY3jR mY3jR;
        Context context2;
        int i11;
        p349lb.MY3jR mY3jR2;
        List<PackageInfo> installedPackages;
        if (continuationImpl instanceof Kb9URZ) {
            kb9URZ = (Kb9URZ) continuationImpl;
            int i12 = kb9URZ.qrcgs;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                kb9URZ.qrcgs = i12 - Integer.MIN_VALUE;
            } else {
                kb9URZ = new Kb9URZ(this, continuationImpl);
            }
        } else {
            kb9URZ = new Kb9URZ(this, continuationImpl);
        }
        Object obj = kb9URZ.jy5Wq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = kb9URZ.qrcgs;
        try {
            try {
                if (i13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jR = aXYSYCVY;
                    kb9URZ.ihueSqAL = context;
                    kb9URZ.zhrt = mY3jR;
                    kb9URZ.yDLVZ = i10;
                    kb9URZ.qrcgs = 1;
                    if (mY3jR.osx7Pl0E(null, kb9URZ) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i13 == 1) {
                    i10 = kb9URZ.yDLVZ;
                    p349lb.MY3jR mY3jR3 = kb9URZ.zhrt;
                    Context context3 = kb9URZ.ihueSqAL;
                    ResultKt.throwOnFailure(obj);
                    mY3jR = mY3jR3;
                    context = context3;
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = kb9URZ.yDLVZ;
                    mY3jR2 = kb9URZ.zhrt;
                    context2 = kb9URZ.ihueSqAL;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        mY3jR2.dUI84(null);
                        throw th;
                    }
                }
                installedPackages = context2.getPackageManager().getInstalledPackages(i11);
                mY3jR = mY3jR2;
                mY3jR.dUI84(null);
                Intrinsics.checkNotNull(installedPackages);
                return installedPackages;
                installedPackages = context.getPackageManager().getInstalledPackages(i10);
            } catch (Exception unused) {
                kb9URZ.ihueSqAL = context;
                kb9URZ.zhrt = mY3jR;
                kb9URZ.yDLVZ = i10;
                kb9URZ.qrcgs = 2;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(100L, kb9URZ) != coroutine_suspended) {
                    context2 = context;
                    i11 = i10;
                    mY3jR2 = mY3jR;
                    installedPackages = context2.getPackageManager().getInstalledPackages(i11);
                    mY3jR = mY3jR2;
                    mY3jR.dUI84(null);
                    Intrinsics.checkNotNull(installedPackages);
                    return installedPackages;
                }
                return coroutine_suspended;
            }
            mY3jR.dUI84(null);
            Intrinsics.checkNotNull(installedPackages);
            return installedPackages;
        } catch (Throwable th3) {
            th = th3;
            mY3jR2 = mY3jR;
            mY3jR2.dUI84(null);
            throw th;
        }
    }

    public final synchronized List osx7Pl0E(Context context) {
        List<PackageInfo> installedPackages;
        Intrinsics.checkNotNullParameter(context, "context");
        List list = eLbhX59K;
        if (list != null) {
            return list;
        }
        try {
            installedPackages = context.getPackageManager().getInstalledPackages(0);
        } catch (Exception unused) {
            Thread.sleep(100L);
            installedPackages = context.getPackageManager().getInstalledPackages(0);
        }
        Intrinsics.checkNotNull(installedPackages);
        eLbhX59K = installedPackages;
        return installedPackages;
    }
}
