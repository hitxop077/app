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
public final class NUIvmoc extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NUIvmoc(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NUIvmoc(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.datastore.core.HicDZW hicDZW = XbU7b.aXYSYCVY;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.ENTITY_TYPE_STORE);
                    hicDZW = null;
                }
                Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.zhrt, null);
                this.ihueSqAL = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, jg4Z0Io9, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "remove(" + this.zhrt + ") failed: " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
