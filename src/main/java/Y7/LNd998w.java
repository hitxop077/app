package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f533c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(W7Cnq5 w7Cnq5, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f532b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f531a = obj;
        this.f533c |= Integer.MIN_VALUE;
        return this.f532b.aXYSYCVY(null, null, this);
    }
}
