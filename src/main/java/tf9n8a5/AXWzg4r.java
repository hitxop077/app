package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r extends ContinuationImpl {
    public /* synthetic */ Object ihueSqAL;
    public int yDLVZ;
    public final /* synthetic */ SFMiYa zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(SFMiYa sFMiYa, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zhrt = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ihueSqAL = obj;
        this.yDLVZ |= Integer.MIN_VALUE;
        return this.zhrt.rjljd6i(this);
    }
}
