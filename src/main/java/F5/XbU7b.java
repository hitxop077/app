package F5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends ContinuationImpl {
    public HicDZW zzzipaaa;
    public String zzzipaab;
    public A5.AAnYcst zzzipaac;
    public Function1 zzzipaad;
    public /* synthetic */ Object zzzipaae;
    public final /* synthetic */ HicDZW zzzipaaf;
    public int zzzipaag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(HicDZW hicDZW, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.zzzipaaf = hicDZW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzzipaae = obj;
        this.zzzipaag |= Integer.MIN_VALUE;
        return this.zzzipaaf.zPJpxWz(null, null, null, null, null, null, this);
    }
}
