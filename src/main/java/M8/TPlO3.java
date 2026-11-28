package M8;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TPlO3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KpPYc30 f389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f390c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPlO3(KpPYc30 kpPYc30, Continuation continuation) {
        super(continuation);
        this.f389b = kpPYc30;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f388a = obj;
        this.f390c |= Integer.MIN_VALUE;
        return this.f389b.eszJ2B0a(this);
    }
}
