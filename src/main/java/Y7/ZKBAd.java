package Y7;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZKBAd extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Qq2TyU2J f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qq2TyU2J f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZKBAd(Qq2TyU2J qq2TyU2J, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f577c = qq2TyU2J;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f576b = obj;
        this.f578d |= Integer.MIN_VALUE;
        return this.f577c.eszJ2B0a(this);
    }
}
