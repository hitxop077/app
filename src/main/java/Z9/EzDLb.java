package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EzDLb extends SuspendLambda implements Function2 {
    public long ihueSqAL;
    public final /* synthetic */ Kuh1mAB7 jy5Wq;
    public /* synthetic */ Object yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzDLb(Kuh1mAB7 kuh1mAB7, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = kuh1mAB7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EzDLb ezDLb = new EzDLb(this.jy5Wq, continuation);
        ezDLb.yDLVZ = obj;
        return ezDLb;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EzDLb ezDLb = new EzDLb(this.jy5Wq, (Continuation) obj2);
        ezDLb.yDLVZ = (kotlinx.coroutines.QLaNltKD) obj;
        return ezDLb.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.QLaNltKD qLaNltKD;
        long j10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.yDLVZ;
            j10 = 1500;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = this.ihueSqAL;
            kotlinx.coroutines.QLaNltKD qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.yDLVZ;
            ResultKt.throwOnFailure(obj);
            j10 = j11;
            qLaNltKD = qLaNltKD2;
        }
        while (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD) && this.jy5Wq.osx7Pl0E.get()) {
            boolean z10 = this.jy5Wq.zDWsfFRp.getMode() == 3;
            if (z10 != this.jy5Wq.oZ7qYn) {
                this.jy5Wq.oZ7qYn = z10;
                if (z10) {
                    this.jy5Wq.eLbhX59K.invoke("INTERNET_CALL_MONITOR", "Internet call connected");
                    Rule rule = this.jy5Wq.dUI84;
                    if (rule != null) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new X6H9XP(this.jy5Wq, rule, null), 2, null);
                    }
                    j10 = 600;
                } else {
                    this.jy5Wq.eLbhX59K.invoke("INTERNET_CALL_MONITOR", "Internet call disconnected");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BgOcqi(this.jy5Wq, null), 2, null);
                    j10 = 1500;
                }
            }
            this.yDLVZ = qLaNltKD;
            this.ihueSqAL = j10;
            this.zhrt = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
