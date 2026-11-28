package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya extends ContinuationImpl {
    public Rule ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ HicDZW yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ROakya(HicDZW hicDZW, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = hicDZW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.eszJ2B0a(null, null, null, this);
    }
}
