package Y7;

import com.paytmbank.commontools.ppblh5.plugin.BankResponseFromOrToCache;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PGzD6265 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fi.RFQ3AA8 f541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H5Event f542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankResponseFromOrToCache f544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f545e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PGzD6265(BankResponseFromOrToCache bankResponseFromOrToCache, Continuation continuation) {
        super(continuation);
        this.f544d = bankResponseFromOrToCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f543c = obj;
        this.f545e |= Integer.MIN_VALUE;
        return this.f544d.deleteVerticalCache(null, null, null, this);
    }
}
