package Y7;

import com.paytmbank.commontools.ppblh5.plugin.BankResponseFromOrToCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class EY5bX extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fi.RFQ3AA8 f493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5Event f494e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY5bX(BankResponseFromOrToCache bankResponseFromOrToCache, String str, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation continuation) {
        super(2, continuation);
        this.f491b = bankResponseFromOrToCache;
        this.f492c = str;
        this.f493d = rfq3aa8;
        this.f494e = h5Event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EY5bX(this.f491b, this.f492c, this.f493d, this.f494e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EY5bX) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f490a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankResponseFromOrToCache bankResponseFromOrToCache = this.f491b;
            String str = this.f492c;
            Fi.RFQ3AA8 rfq3aa8 = this.f493d;
            H5Event h5Event = this.f494e;
            this.f490a = 1;
            if (bankResponseFromOrToCache.deleteVerticalCache(str, rfq3aa8, h5Event, this) == coroutine_suspended) {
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
