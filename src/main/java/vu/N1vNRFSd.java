package vu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
        this.yDLVZ = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new N1vNRFSd(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new N1vNRFSd(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LksRT6 lksRT6 = LksRT6.eszJ2B0a;
                String strOsx7Pl0E = LksRT6.osx7Pl0E(this.zhrt);
                String strAXYSYCVY = LksRT6.aXYSYCVY(this.zhrt, this.yDLVZ);
                androidx.datastore.core.HicDZW hicDZW = XbU7b.aXYSYCVY;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.ENTITY_TYPE_STORE);
                    hicDZW = null;
                }
                AAnYcst aAnYcst = new AAnYcst(strOsx7Pl0E, strAXYSYCVY, null);
                this.ihueSqAL = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, aAnYcst, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "put(" + this.zhrt + ") failed: " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
