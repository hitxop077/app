package p704x5;

import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.YcaGN;
import p733y5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI extends SuspendLambda implements Function3 {
    public int zzzipaaa;
    public /* synthetic */ Context zzzipaab;
    public /* synthetic */ List zzzipaac;
    public final /* synthetic */ Bv3FS zzzipaad;
    public final /* synthetic */ String zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Bv3FS bv3FS, String str, Continuation continuation) {
        super(3, continuation);
        this.zzzipaad = bv3FS;
        this.zzzipaae = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Lx1jI lx1jI = new Lx1jI(this.zzzipaad, this.zzzipaae, (Continuation) obj3);
        lx1jI.zzzipaab = (Context) obj;
        lx1jI.zzzipaac = (List) obj2;
        return lx1jI.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.zzzipaab;
            List list = this.zzzipaac;
            Intrinsics.checkNotNullParameter(context, "context");
            JQAVH jqavh = new JQAVH(list, this.zzzipaad, this.zzzipaae, new MY3jR(context), null);
            this.zzzipaab = null;
            this.zzzipaaa = 1;
            if (YcaGN.dUI84(jqavh, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
