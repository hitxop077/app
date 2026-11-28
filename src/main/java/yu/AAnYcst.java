package yu;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(ContinuationImpl continuationImpl) {
        super(continuationImpl);
        String str = MY3jR.eszJ2B0a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.zhrt |= Integer.MIN_VALUE;
        return MY3jR.eszJ2B0a(null, this);
    }
}
