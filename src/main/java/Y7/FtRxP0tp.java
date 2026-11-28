package Y7;

import com.paytmbank.commontools.bankcachemanager.BankCacheManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FtRxP0tp extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BankCacheManager f504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f505k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(BankCacheManager bankCacheManager, Continuation continuation) {
        super(continuation);
        this.f504j = bankCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f503i = obj;
        this.f505k |= Integer.MIN_VALUE;
        return this.f504j.addOrUpdateAResponseToCache(null, null, null, null, null, null, null, this);
    }
}
