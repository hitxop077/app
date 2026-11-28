package Y7;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W7Cnq5 f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f479c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(W7Cnq5 w7Cnq5, Continuation continuation) {
        super(continuation);
        this.f478b = w7Cnq5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f477a = obj;
        this.f479c |= Integer.MIN_VALUE;
        return this.f478b.zDWsfFRp(this);
    }
}
