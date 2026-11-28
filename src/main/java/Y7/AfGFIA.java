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
public final class AfGFIA extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fi.RFQ3AA8 f483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5Event f484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfGFIA(BankResponseFromOrToCache bankResponseFromOrToCache, String str, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation continuation) {
        super(2, continuation);
        this.f481b = bankResponseFromOrToCache;
        this.f482c = str;
        this.f483d = rfq3aa8;
        this.f484e = h5Event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AfGFIA(this.f481b, this.f482c, this.f483d, this.f484e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AfGFIA) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f480a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankResponseFromOrToCache bankResponseFromOrToCache = this.f481b;
            String str = this.f482c;
            Fi.RFQ3AA8 rfq3aa8 = this.f483d;
            H5Event h5Event = this.f484e;
            this.f480a = 1;
            if (bankResponseFromOrToCache.deleteACache(str, rfq3aa8, h5Event, this) == coroutine_suspended) {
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
