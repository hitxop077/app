package vu;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends ContinuationImpl {
    public List ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ XbU7b yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(XbU7b xbU7b, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = xbU7b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.eszJ2B0a(null, this);
    }
}
