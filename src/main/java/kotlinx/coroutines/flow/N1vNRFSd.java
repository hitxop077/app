package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends kotlinx.coroutines.flow.internal.N1vNRFSd {
    public static final /* synthetic */ AtomicIntegerFieldUpdater fdmP9GD = AtomicIntegerFieldUpdater.newUpdater(N1vNRFSd.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final boolean xINpNt2d;
    public final kotlinx.coroutines.channels.XR9Xco zYD7SXW6;

    public /* synthetic */ N1vNRFSd(kotlinx.coroutines.channels.XR9Xco xR9Xco, boolean z10, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(xR9Xco, z10, (i11 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? kotlinx.coroutines.channels.MY3jR.SUSPEND : mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd, kotlinx.coroutines.flow.HicDZW
    public Object collect(JQAVH jqavh, Continuation continuation) {
        if (this.vo5p9AUA != -3) {
            Object objCollect = super.collect(jqavh, continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
        yxejkub();
        Object objZDWsfFRp = VVpVRy.zDWsfFRp(jqavh, this.zYD7SXW6, this.xINpNt2d, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public Object oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation continuation) {
        Object objZDWsfFRp = VVpVRy.zDWsfFRp(new kotlinx.coroutines.flow.internal.IMpOqqn(jmXmcSi), this.zYD7SXW6, this.xINpNt2d, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public String osx7Pl0E() {
        return "channel=" + this.zYD7SXW6;
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.flow.internal.N1vNRFSd rjljd6i(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return new N1vNRFSd(this.zYD7SXW6, this.xINpNt2d, coroutineContext, i10, mY3jR);
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public kotlinx.coroutines.channels.XR9Xco uTIfLNK0(kotlinx.coroutines.QLaNltKD qLaNltKD) {
        yxejkub();
        return this.vo5p9AUA == -3 ? this.zYD7SXW6 : super.uTIfLNK0(qLaNltKD);
    }

    public final void yxejkub() {
        if (this.xINpNt2d && fdmP9GD.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // kotlinx.coroutines.flow.internal.N1vNRFSd
    public HicDZW zPJpxWz() {
        return new N1vNRFSd(this.zYD7SXW6, this.xINpNt2d, null, 0, null, 28, null);
    }

    public N1vNRFSd(kotlinx.coroutines.channels.XR9Xco xR9Xco, boolean z10, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        super(coroutineContext, i10, mY3jR);
        this.zYD7SXW6 = xR9Xco;
        this.xINpNt2d = z10;
    }
}
