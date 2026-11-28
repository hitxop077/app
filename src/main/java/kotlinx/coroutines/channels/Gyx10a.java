package kotlinx.coroutines.channels;

import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import p257ib.Kuh1mAB7;
import p257ib.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Gyx10a extends N1vNRFSd {
    public final int bBHqyf;
    public final MY3jR xnFvJEz;

    public Gyx10a(int i10, MY3jR mY3jR, Function1 function1) {
        super(i10, function1);
        this.bBHqyf = i10;
        this.xnFvJEz = mY3jR;
        if (mY3jR == MY3jR.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(N1vNRFSd.class).getSimpleName() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    public static /* synthetic */ Object eS7gMnr(Gyx10a gyx10a, Object obj, Continuation continuation) throws Throwable {
        Kuh1mAB7 kuh1mAB7ELbhX59K;
        Object objTLvuDX9 = gyx10a.tLvuDX9(obj, true);
        if (!(objTLvuDX9 instanceof Lx1jI.MY3jR)) {
            return Unit.INSTANCE;
        }
        Lx1jI.ivfTYNl(objTLvuDX9);
        Function1 function1 = gyx10a.vo5p9AUA;
        if (function1 == null || (kuh1mAB7ELbhX59K = RkdvoZ.eLbhX59K(function1, obj, null, 2, null)) == null) {
            throw gyx10a.qCP0O();
        }
        ExceptionsKt.addSuppressed(kuh1mAB7ELbhX59K, gyx10a.qCP0O());
        throw kuh1mAB7ELbhX59K;
    }

    @Override // kotlinx.coroutines.channels.N1vNRFSd
    public boolean aB0u11() {
        return this.xnFvJEz == MY3jR.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.N1vNRFSd, kotlinx.coroutines.channels.H8UuVVi
    public Object eLbhX59K(Object obj) {
        return tLvuDX9(obj, false);
    }

    @Override // kotlinx.coroutines.channels.N1vNRFSd, kotlinx.coroutines.channels.H8UuVVi
    public Object nyeBEo(Object obj, Continuation continuation) {
        return eS7gMnr(this, obj, continuation);
    }

    public final Object pCNha(Object obj, boolean z10) {
        Function1 function1;
        Kuh1mAB7 kuh1mAB7ELbhX59K;
        Object objELbhX59K = super.eLbhX59K(obj);
        if (Lx1jI.rjljd6i(objELbhX59K) || Lx1jI.oZ7qYn(objELbhX59K)) {
            return objELbhX59K;
        }
        if (!z10 || (function1 = this.vo5p9AUA) == null || (kuh1mAB7ELbhX59K = RkdvoZ.eLbhX59K(function1, obj, null, 2, null)) == null) {
            return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
        }
        throw kuh1mAB7ELbhX59K;
    }

    public final Object tLvuDX9(Object obj, boolean z10) {
        return this.xnFvJEz == MY3jR.DROP_LATEST ? pCNha(obj, z10) : kuaYnerb(obj);
    }
}
