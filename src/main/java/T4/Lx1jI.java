package T4;

import android.content.Context;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ Pair zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Context context, Pair pair, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = pair;
    }

    public static final Unit zzzipaaa(Pair pair) {
        AAnYcst.aXYSYCVY(AAnYcst.eszJ2B0a, (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Lx1jI(this.zzzipaaa, this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Lx1jI(this.zzzipaaa, this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        GU39Hcg gU39Hcg = new GU39Hcg(aAnYcst.oZ7qYn());
        String strMTWLV = aAnYcst.oZ7qYn().mTWLV(this.zzzipaaa);
        String strOZ7qYn = aAnYcst.oZ7qYn().oZ7qYn(this.zzzipaaa);
        String strIvfTYNl = aAnYcst.oZ7qYn().ivfTYNl(this.zzzipaaa, true);
        final Pair pair = this.zzzipaab;
        return gU39Hcg.eszJ2B0a(strMTWLV, strOZ7qYn, strIvfTYNl, new Function0() { // from class: T4.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.zzzipaaa(pair);
            }
        });
    }
}
