package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f537c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(W7Cnq5 w7Cnq5, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f536b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f535a = obj;
        this.f537c |= Integer.MIN_VALUE;
        return this.f536b.eLbhX59K(null, this);
    }
}
