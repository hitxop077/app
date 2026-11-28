package p585t5;

import android.content.Context;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Context zzzipaab;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(Context context, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = context;
        this.zzzipaac = verticalId;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XR9Xco(this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XR9Xco(this.zzzipaab, this.zzzipaac, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            Context context = this.zzzipaab;
            CJRCommonNetworkCall.VerticalId verticalId = this.zzzipaac;
            W7Cnq5 w7Cnq5 = RFQ3AA8.ivfTYNl;
            if (w7Cnq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                w7Cnq5 = null;
            }
            this.zzzipaaa = 1;
            obj = rfq3aa8.rtsRj(context, verticalId, w7Cnq5, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RFQ3AA8.dUI84 = (IntegrityResultPayload) obj;
        return Unit.INSTANCE;
    }
}
