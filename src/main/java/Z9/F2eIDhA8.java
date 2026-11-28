package Z9;

import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class F2eIDhA8 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2eIDhA8(Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        F2eIDhA8 f2eIDhA8 = new F2eIDhA8(this.yDLVZ, continuation);
        f2eIDhA8.zhrt = obj;
        return f2eIDhA8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        F2eIDhA8 f2eIDhA8 = new F2eIDhA8(this.yDLVZ, (Continuation) obj2);
        f2eIDhA8.zhrt = (kotlinx.coroutines.QLaNltKD) obj;
        return f2eIDhA8.invokeSuspend(Unit.INSTANCE);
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
        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.zhrt;
        List listListOf = CollectionsKt.listOf((Object[]) new kotlinx.coroutines.ZTkvew3[]{kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new EcP69(null), 3, null), kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new H1bwTCnZ(this.yDLVZ, null), 3, null), kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new Jgaqro(this.yDLVZ, null), 3, null), kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new BfwhFBL(this.yDLVZ, null), 3, null)});
        this.ihueSqAL = 1;
        Object objEszJ2B0a = kotlinx.coroutines.XbU7b.eszJ2B0a(listListOf, this);
        return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
    }
}
