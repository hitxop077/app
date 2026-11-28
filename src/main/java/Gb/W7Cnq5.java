package Gb;

import android.content.pm.PackageInfo;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends ContinuationImpl {
    public PackageInfo ihueSqAL;
    public int jy5Wq;
    public final /* synthetic */ RFQ3AA8 yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(RFQ3AA8 rfq3aa8, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.yDLVZ = rfq3aa8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zhrt = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return this.yDLVZ.aXYSYCVY(null, this);
    }
}
