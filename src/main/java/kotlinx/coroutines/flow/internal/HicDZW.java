package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends GU39Hcg {
    public /* synthetic */ HicDZW(kotlinx.coroutines.flow.HicDZW hicDZW, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, (i11 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.GU39Hcg
    public Object rJCQt16(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
        Object objCollect = this.zYD7SXW6.collect(jqavh, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new HicDZW(this.zYD7SXW6, coroutineContext, i10, mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.flow.HicDZW zPJpxWz() {
        return this.zYD7SXW6;
    }

    public HicDZW(kotlinx.coroutines.flow.HicDZW hicDZW, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(hicDZW, coroutineContext, i10, mY3jR);
    }
}
