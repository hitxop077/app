package Gb;

import java.io.File;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import tf9n8a5.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ RFQ3AA8 zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(RFQ3AA8 rfq3aa8, String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rfq3aa8;
        this.yDLVZ = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bv3FS(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Bv3FS(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        RFQ3AA8 rfq3aa8 = this.zhrt;
        String str = this.yDLVZ;
        this.ihueSqAL = 1;
        GMtmhHQ gMtmhHQ = RFQ3AA8.dUI84;
        rfq3aa8.getClass();
        File file = new File(str);
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        Object obj2 = CWlPQz9u.aXYSYCVY(file, CollectionsKt.listOf(nativeInteractor.getHashThree())).get(nativeInteractor.getHashThree());
        return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
    }
}
