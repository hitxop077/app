package Gb;

import Z9.Ncz6mJ;
import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Context context, List list, ContinuationImpl continuationImpl) {
        AXWzg4r aXWzg4r;
        if (continuationImpl instanceof AXWzg4r) {
            aXWzg4r = (AXWzg4r) continuationImpl;
            int i10 = aXWzg4r.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aXWzg4r.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                aXWzg4r = new AXWzg4r(this, continuationImpl);
            }
        } else {
            aXWzg4r = new AXWzg4r(this, continuationImpl);
        }
        Object objDUI84 = aXWzg4r.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aXWzg4r.yDLVZ;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(context, Ncz6mJ.oG3PNj(), list);
            aXWzg4r.yDLVZ = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(rfq3aa8.eLbhX59K, new JQAVH(rfq3aa8, null), aXWzg4r);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return (List) objDUI84;
    }
}
