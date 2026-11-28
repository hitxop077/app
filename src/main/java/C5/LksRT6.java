package C5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 extends ContinuationImpl {
    public String zzzipaaa;
    public /* synthetic */ Object zzzipaab;
    public final /* synthetic */ MY3jR zzzipaac;
    public int zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(MY3jR mY3jR, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zzzipaac = mY3jR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzzipaab = obj;
        this.zzzipaad |= Integer.MIN_VALUE;
        MY3jR mY3jR = this.zzzipaac;
        MY3jR mY3jR2 = MY3jR.eszJ2B0a;
        return mY3jR.eLbhX59K(null, 0, null, this);
    }
}
