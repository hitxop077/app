package yu;

import Z9.Ncz6mJ;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LNd998w(this.yDLVZ, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.zhrt;
        return new LNd998w(this.yDLVZ, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = MY3jR.eszJ2B0a;
                Context applicationContext = this.zhrt.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.ihueSqAL = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new XbU7b(applicationContext, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (gU39Hcg != null) {
                Ncz6mJ.xAepMXB(this.yDLVZ, gU39Hcg.eszJ2B0a + "|" + gU39Hcg.aXYSYCVY + "|" + gU39Hcg.eLbhX59K + "|" + Ncz6mJ.wZvYQ());
            } else {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str2 = MY3jR.eszJ2B0a;
            LogUtil.error$default(logUtil, "KMDClass", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
