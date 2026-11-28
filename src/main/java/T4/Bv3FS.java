package T4;

import android.content.Context;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public Pair zzzipaaa;
    public boolean zzzipaab;
    public int zzzipaac;
    public final /* synthetic */ Context zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(Context context, Continuation continuation) {
        super(2, continuation);
        this.zzzipaad = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bv3FS(this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Bv3FS(this.zzzipaad, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pairUTIfLNK0;
        boolean zCn2fu;
        boolean z10;
        AAnYcst aAnYcst;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaac;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst2 = AAnYcst.eszJ2B0a;
            aAnYcst2.rjljd6i();
            pairUTIfLNK0 = p585t5.AAnYcst.eszJ2B0a.uTIfLNK0(this.zzzipaad, "net.one97.paytm");
            aAnYcst2.rjljd6i();
            Objects.toString(pairUTIfLNK0);
            N1vNRFSd.aXYSYCVY(this.zzzipaad, ((Boolean) pairUTIfLNK0.getFirst()).booleanValue());
            AAnYcst.eLbhX59K(((Boolean) pairUTIfLNK0.getFirst()).booleanValue());
            zCn2fu = p497q7.LNd998w.cn2fu(this.zzzipaad);
            if (((Boolean) pairUTIfLNK0.getFirst()).booleanValue() && aAnYcst2.oZ7qYn().qLLw0g()) {
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                Lx1jI lx1jI = new Lx1jI(this.zzzipaad, pairUTIfLNK0, null);
                this.zzzipaaa = pairUTIfLNK0;
                this.zzzipaab = zCn2fu;
                this.zzzipaac = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, lx1jI, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z10 = zCn2fu;
            }
            aAnYcst = AAnYcst.eszJ2B0a;
            aAnYcst.uTIfLNK0(true);
            if (!aAnYcst.oZ7qYn().eLbhX59K(this.zzzipaad)) {
                aAnYcst.oZ7qYn().yxejkub(String.valueOf(((Boolean) pairUTIfLNK0.getFirst()).booleanValue()), String.valueOf(zCn2fu), (String) pairUTIfLNK0.getSecond());
            }
            aAnYcst.oZ7qYn().eszJ2B0a(this.zzzipaad);
            aAnYcst.uYRSwDm(true);
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z10 = this.zzzipaab;
        pairUTIfLNK0 = this.zzzipaaa;
        ResultKt.throwOnFailure(obj);
        AAnYcst.eszJ2B0a.rjljd6i();
        zCn2fu = z10;
        aAnYcst = AAnYcst.eszJ2B0a;
        aAnYcst.uTIfLNK0(true);
        if (!aAnYcst.oZ7qYn().eLbhX59K(this.zzzipaad)) {
            aAnYcst.oZ7qYn().yxejkub(String.valueOf(((Boolean) pairUTIfLNK0.getFirst()).booleanValue()), String.valueOf(zCn2fu), (String) pairUTIfLNK0.getSecond());
        }
        aAnYcst.oZ7qYn().eszJ2B0a(this.zzzipaad);
        aAnYcst.uYRSwDm(true);
        return Unit.INSTANCE;
    }
}
