package Y7;

import com.paytmbank.commontools.ppblh5.plugin.BankResponseFromOrToCache;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AliKj1I extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fi.RFQ3AA8 f485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H5Event f486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(BankResponseFromOrToCache bankResponseFromOrToCache, Continuation continuation) {
        super(continuation);
        this.f488d = bankResponseFromOrToCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f487c = obj;
        this.f489e |= Integer.MIN_VALUE;
        return this.f488d.getAResponseFromCache(null, null, null, null, this);
    }
}
