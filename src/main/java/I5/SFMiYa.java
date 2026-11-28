package I5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa extends ContinuationImpl {
    public VI3TfJlk zzzipaaa;
    public String zzzipaab;
    public A5.RFQ3AA8 zzzipaac;
    public Function1 zzzipaad;
    public /* synthetic */ Object zzzipaae;
    public final /* synthetic */ VI3TfJlk zzzipaaf;
    public int zzzipaag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(VI3TfJlk vI3TfJlk, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zzzipaaf = vI3TfJlk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzzipaae = obj;
        this.zzzipaag |= Integer.MIN_VALUE;
        return this.zzzipaaf.rjljd6i(null, null, null, null, null, null, this);
    }
}
