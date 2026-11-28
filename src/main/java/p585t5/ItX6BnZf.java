package p585t5;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ItX6BnZf extends ContinuationImpl {
    public Object zzzipaaa;
    public Context zzzipaab;
    public CJRCommonNetworkCall.VerticalId zzzipaac;
    public String zzzipaad;
    public /* synthetic */ Object zzzipaae;
    public final /* synthetic */ RFQ3AA8 zzzipaaf;
    public int zzzipaag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItX6BnZf(RFQ3AA8 rfq3aa8, Continuation continuation) {
        super(continuation);
        this.zzzipaaf = rfq3aa8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzzipaae = obj;
        this.zzzipaag |= Integer.MIN_VALUE;
        return this.zzzipaaf.c1pvtY(null, null, this);
    }
}
