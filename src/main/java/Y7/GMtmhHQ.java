package Y7;

import com.paytmbank.commontools.ppblh5.plugin.BankResponseFromOrToCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GMtmhHQ extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Fi.RFQ3AA8 f514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H5Event f515j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GMtmhHQ(BankResponseFromOrToCache bankResponseFromOrToCache, String str, String str2, String str3, String str4, Integer num, boolean z10, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation continuation) {
        super(2, continuation);
        this.f507b = bankResponseFromOrToCache;
        this.f508c = str;
        this.f509d = str2;
        this.f510e = str3;
        this.f511f = str4;
        this.f512g = num;
        this.f513h = z10;
        this.f514i = rfq3aa8;
        this.f515j = h5Event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GMtmhHQ(this.f507b, this.f508c, this.f509d, this.f510e, this.f511f, this.f512g, this.f513h, this.f514i, this.f515j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GMtmhHQ) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f506a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            BankResponseFromOrToCache bankResponseFromOrToCache = this.f507b;
            String str = this.f508c;
            String str2 = this.f509d;
            String str3 = this.f510e;
            String str4 = this.f511f;
            Integer num = this.f512g;
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.f513h);
            Fi.RFQ3AA8 rfq3aa8 = this.f514i;
            H5Event h5Event = this.f515j;
            this.f506a = 1;
            if (bankResponseFromOrToCache.addOrUpdateAResponse(str, str2, str3, str4, num, boolBoxBoolean, rfq3aa8, h5Event, this) == coroutine_suspended) {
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
