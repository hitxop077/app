package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f554c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(W7Cnq5 w7Cnq5, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f553b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f552a = obj;
        this.f554c |= Integer.MIN_VALUE;
        return this.f553b.osx7Pl0E(null, this);
    }
}
