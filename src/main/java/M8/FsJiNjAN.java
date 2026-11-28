package M8;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FsJiNjAN extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ KpPYc30 f299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FsJiNjAN(KpPYc30 kpPYc30, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f299c = kpPYc30;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f298b = obj;
        this.f300d |= Integer.MIN_VALUE;
        return this.f299c.aXYSYCVY(this);
    }
}
