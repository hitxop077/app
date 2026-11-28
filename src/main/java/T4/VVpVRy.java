package T4;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p497q7.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(Activity activity, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VVpVRy(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VVpVRy(this.zzzipaaa, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        RFQ3AA8 rfq3aa8OZ7qYn = aAnYcst.oZ7qYn();
        GU39Hcg gU39Hcg = new GU39Hcg(rfq3aa8OZ7qYn);
        Activity context = this.zzzipaaa;
        Intrinsics.checkNotNullParameter(context, "context");
        String simpleName = GU39Hcg.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        rfq3aa8OZ7qYn.dUI84(context, "tempered_app_warning", "page_display", simpleName);
        AXWzg4r.yxejkub(context, rfq3aa8OZ7qYn.q1ORKN(context), rfq3aa8OZ7qYn.rjljd6i(context), new XbU7b(gU39Hcg, context));
        aAnYcst.oZ7qYn().zDWsfFRp(this.zzzipaaa);
        return Unit.INSTANCE;
    }
}
