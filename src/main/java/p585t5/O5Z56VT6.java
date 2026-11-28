package p585t5;

import F5.HicDZW;
import I5.VI3TfJlk;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import p704x5.Bv3FS;
import p762z5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String zzzipaaa;
    public final /* synthetic */ RFQ3AA8 zzzipaab;
    public final /* synthetic */ Context zzzipaac;
    public final /* synthetic */ AAnYcst.MY3jR zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(String str, RFQ3AA8 rfq3aa8, Context context, AAnYcst.MY3jR mY3jR, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = str;
        this.zzzipaab = rfq3aa8;
        this.zzzipaac = context;
        this.zzzipaad = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new O5Z56VT6(this.zzzipaaa, this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((O5Z56VT6) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            RFQ3AA8 rfq3aa8 = this.zzzipaab;
            Context context2 = this.zzzipaac;
            AAnYcst.MY3jR mY3jR = this.zzzipaad;
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            AAnYcst.zDWsfFRp = aAnYcst.n84TFkA9(str, context, rfq3aa8);
            AAnYcst.dUI84 = new VI3TfJlk(new WeakReference(context2), AAnYcst.zDWsfFRp, mY3jR, aAnYcst.oyaOvpOs());
            AAnYcst.oZ7qYn = new Bv3FS(new WeakReference(context2), AAnYcst.zDWsfFRp, mY3jR, aAnYcst.oyaOvpOs());
            AAnYcst.rjljd6i = new HicDZW(new WeakReference(context2), AAnYcst.zDWsfFRp, mY3jR, aAnYcst.oyaOvpOs());
        }
        return Unit.INSTANCE;
    }
}
