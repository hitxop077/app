package Y7;

import com.paytmbank.commontools.bankcachemanager.BankCacheManager;
import com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ROakya extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BankCacheDetailsEntity f555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankCacheManager f558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f559e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ROakya(BankCacheManager bankCacheManager, Continuation continuation) {
        super(continuation);
        this.f558d = bankCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f557c = obj;
        this.f559e |= Integer.MIN_VALUE;
        return this.f558d.getResponseFromCache(null, null, null, this);
    }
}
