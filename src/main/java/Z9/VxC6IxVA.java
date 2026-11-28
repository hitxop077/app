package Z9;

import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VxC6IxVA extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VxC6IxVA(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VxC6IxVA(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VxC6IxVA(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            HashMap map = MwFCYRl.aXYSYCVY;
            WK4bFH.aXYSYCVY(this.ihueSqAL.getRuleid());
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = NVYHbAY.yDLVZ().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ArrayList arrayListEszJ2B0a = T9.AAnYcst.eszJ2B0a(packageManager, packageName);
            Intrinsics.checkNotNull(arrayListEszJ2B0a);
            String strValueOf = String.valueOf(arrayListEszJ2B0a.get(0));
            String strRE2D9ww = ANa7XE.rE2D9ww();
            if (strRE2D9ww.length() == 0) {
                LogUtil.INSTANCE.getClass();
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                return Unit.INSTANCE;
            }
            if (StringsKt.contains$default((CharSequence) strRE2D9ww, (CharSequence) strValueOf, false, 2, (Object) null)) {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
            } else {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, strValueOf);
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", ">>>>>>>>>>>> reverseEngineeringDetection: Error: " + e10, null, 4, null);
        }
    }
}
