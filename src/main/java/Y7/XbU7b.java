package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f574c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(W7Cnq5 w7Cnq5, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f573b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f572a = obj;
        this.f574c |= Integer.MIN_VALUE;
        return this.f573b.ivfTYNl(null, null, null, 0L, null, null, this);
    }
}
