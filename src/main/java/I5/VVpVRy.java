package I5;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy extends SuspendLambda implements Function3 {
    public int zzzipaaa;
    public /* synthetic */ Context zzzipaab;
    public /* synthetic */ List zzzipaac;
    public final /* synthetic */ VI3TfJlk zzzipaad;
    public final /* synthetic */ String zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(VI3TfJlk vI3TfJlk, String str, Continuation continuation) {
        super(3, continuation);
        this.zzzipaad = vI3TfJlk;
        this.zzzipaae = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VVpVRy vVpVRy = new VVpVRy(this.zzzipaad, this.zzzipaae, (Continuation) obj3);
        vVpVRy.zzzipaab = (Context) obj;
        vVpVRy.zzzipaac = (List) obj2;
        return vVpVRy.invokeSuspend(Unit.INSTANCE);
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
            J5.MY3jR mY3jR = J5.AAnYcst.zDWsfFRp;
            Intrinsics.checkNotNullParameter(context, "context");
            J5.AAnYcst aAnYcst = J5.AAnYcst.ivfTYNl;
            if (aAnYcst == null) {
                synchronized (mY3jR) {
                    aAnYcst = J5.AAnYcst.ivfTYNl;
                    if (aAnYcst == null) {
                        aAnYcst = new J5.AAnYcst(context);
                        J5.AAnYcst.ivfTYNl = aAnYcst;
                    }
                }
            }
            Bv3FS bv3FS = new Bv3FS(list, this.zzzipaad, this.zzzipaae, aAnYcst, null);
            this.zzzipaab = null;
            this.zzzipaaa = 1;
            if (YcaGN.dUI84(bv3FS, this) == coroutine_suspended) {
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
