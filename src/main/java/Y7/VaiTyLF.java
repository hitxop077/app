package Y7;

import com.paytmbank.commontools.bankcachemanager.BankCacheManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VaiTyLF extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankCacheManager f570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f571c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VaiTyLF(BankCacheManager bankCacheManager, Continuation continuation) {
        super(continuation);
        this.f570b = bankCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f569a = obj;
        this.f571c |= Integer.MIN_VALUE;
        return this.f570b.deleteVerticalCache(null, this);
    }
}
