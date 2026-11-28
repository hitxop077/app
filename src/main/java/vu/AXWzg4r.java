package vu;

import java.util.ArrayList;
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
public final class AXWzg4r extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ ArrayList yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(String str, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.zhrt = str;
        this.yDLVZ = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AXWzg4r(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AXWzg4r(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
                H8UuVVi h8UuVVi = new H8UuVVi(this.yDLVZ, null);
                this.ihueSqAL = 1;
                if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZW, h8UuVVi, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SecureDataStore", "clear(" + this.zhrt + ") failed: " + e10, null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
