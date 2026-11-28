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
public final class I1KGSb0S extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fi.RFQ3AA8 f522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H5Event f523f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1KGSb0S(BankResponseFromOrToCache bankResponseFromOrToCache, String str, String str2, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation continuation) {
        super(2, continuation);
        this.f519b = bankResponseFromOrToCache;
        this.f520c = str;
        this.f521d = str2;
        this.f522e = rfq3aa8;
        this.f523f = h5Event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new I1KGSb0S(this.f519b, this.f520c, this.f521d, this.f522e, this.f523f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((I1KGSb0S) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f518a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankResponseFromOrToCache bankResponseFromOrToCache = this.f519b;
            String str = this.f520c;
            String str2 = this.f521d;
            Fi.RFQ3AA8 rfq3aa8 = this.f522e;
            H5Event h5Event = this.f523f;
            this.f518a = 1;
            if (bankResponseFromOrToCache.getAResponseFromCache(str, str2, rfq3aa8, h5Event, this) == coroutine_suspended) {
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
