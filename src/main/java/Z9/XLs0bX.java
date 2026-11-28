package Z9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XLs0bX extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XLs0bX(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XLs0bX(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new XLs0bX(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            PackageManager packageManager = this.ihueSqAL.getPackageManager();
            String installingPackageName = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(this.ihueSqAL.getPackageName()).getInstallingPackageName() : packageManager.getInstallerPackageName(this.ihueSqAL.getPackageName());
            if (installingPackageName == null || installingPackageName.length() == 0) {
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                SUkpKn2 sUkpKn2AsrpyB = ANa7XE.asrpyB(this.ihueSqAL);
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.zhrt, String.valueOf("side loaded installer is " + installingPackageName + "|" + sUkpKn2AsrpyB.aXYSYCVY));
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> getTheInstallationSourceOfInstalledApps: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
