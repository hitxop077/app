package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f540c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(W7Cnq5 w7Cnq5, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f539b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f538a = obj;
        this.f540c |= Integer.MIN_VALUE;
        return this.f539b.eszJ2B0a(null, null, null, 0L, null, null, this);
    }
}
