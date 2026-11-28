package p585t5;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class H8UuVVi extends SuspendLambda implements Function2 {
    public Ref.ObjectRef zzzipaaa;
    public int zzzipaab;
    public final /* synthetic */ Ref.ObjectRef zzzipaac;
    public final /* synthetic */ Context zzzipaad;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(Ref.ObjectRef objectRef, Context context, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        super(2, continuation);
        this.zzzipaac = objectRef;
        this.zzzipaad = context;
        this.zzzipaae = verticalId;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new H8UuVVi(this.zzzipaac, this.zzzipaad, this.zzzipaae, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((H8UuVVi) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Ref.ObjectRef objectRef;
        T t10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaab;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = this.zzzipaac;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            Context context = this.zzzipaad;
            CJRCommonNetworkCall.VerticalId verticalId = this.zzzipaae;
            this.zzzipaaa = objectRef2;
            this.zzzipaab = 1;
            Object objC1pvtY = rfq3aa8.c1pvtY(context, verticalId, this);
            if (objC1pvtY == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            t10 = objC1pvtY;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = this.zzzipaaa;
            ResultKt.throwOnFailure(obj);
            t10 = obj;
        }
        objectRef.element = t10;
        return Unit.INSTANCE;
    }
}
