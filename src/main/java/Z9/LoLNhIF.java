package Z9;

import android.os.Build;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LoLNhIF extends SuspendLambda implements Function2 {
    public LoLNhIF(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoLNhIF(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new LoLNhIF((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (vu.U080F.aXYSYCVY("", "app_protectt_d_model").toString().length() == 0) {
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                String model = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(model, "MODEL");
                Intrinsics.checkNotNullParameter(model, "model");
                vu.U080F.uTIfLNK0(model, "app_protectt_d_model");
            }
            if (vu.U080F.aXYSYCVY("", "app_protectt_d_manufacture").toString().length() == 0) {
                String manufacture = ANa7XE.supclA();
                Intrinsics.checkNotNullParameter(manufacture, "manufacture");
                vu.U080F.uTIfLNK0(manufacture, "app_protectt_d_manufacture");
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", "storeBaselineProps: " + e10.getMessage(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
