package p104db;

import android.content.pm.PackageManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 extends Lambda implements Function1 {
    public final /* synthetic */ JmXmcSi ihueSqAL;
    public final /* synthetic */ PackageManager zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(JmXmcSi jmXmcSi, PackageManager packageManager) {
        super(1);
        this.ihueSqAL = jmXmcSi;
        this.zhrt = packageManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objM429constructorimpl;
        String pkg = (String) obj;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        boolean z10 = false;
        if (this.ihueSqAL.aXYSYCVY.getScanRules().getSkipSystemApps()) {
            JmXmcSi jmXmcSi = this.ihueSqAL;
            PackageManager pm2 = this.zhrt;
            Intrinsics.checkNotNullExpressionValue(pm2, "$pm");
            jmXmcSi.getClass();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf((pm2.getApplicationInfo(pkg, 0).flags & 1) != 0));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            if (((Boolean) objM429constructorimpl).booleanValue()) {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
