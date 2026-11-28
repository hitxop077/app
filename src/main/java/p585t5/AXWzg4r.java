package p585t5;

import I5.VI3TfJlk;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p704x5.Bv3FS;
import p762z5.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r extends SuspendLambda implements Function2 {
    public final /* synthetic */ String zzzipaaa;
    public final /* synthetic */ Function0 zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(String str, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = str;
        this.zzzipaab = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AXWzg4r(this.zzzipaaa, this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AXWzg4r(this.zzzipaaa, this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        WeakReference weakReference = AAnYcst.aXYSYCVY;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            weakReference = null;
        }
        Context context = (Context) weakReference.get();
        if (context != null) {
            String str = this.zzzipaaa;
            Function0 function0 = this.zzzipaab;
            AAnYcst.MY3jR mY3jR = AAnYcst.eLbhX59K;
            if (mY3jR != null) {
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                AAnYcst.zDWsfFRp = aAnYcst.n84TFkA9(str, context, LNd998w.eszJ2B0a);
                AAnYcst.dUI84 = new VI3TfJlk(new WeakReference(context), AAnYcst.zDWsfFRp, mY3jR, aAnYcst.oyaOvpOs());
                AAnYcst.oZ7qYn = new Bv3FS(new WeakReference(context), AAnYcst.zDWsfFRp, mY3jR, aAnYcst.oyaOvpOs());
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
