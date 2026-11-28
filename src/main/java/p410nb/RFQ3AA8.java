package p410nb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AL02fFI;
import kotlinx.coroutines.ECK8f;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 extends MNBnd implements AL02fFI {
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public AAnYcst gmzPK = new AAnYcst(null, "Dispatchers.Main");
    public final Lazy vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        private volatile /* synthetic */ Object _value$volatile;
        public final String eszJ2B0a;
        private volatile /* synthetic */ Object exceptionWhenReading$volatile;
        private volatile /* synthetic */ Object reader$volatile;
        private volatile /* synthetic */ int readers$volatile;
        private volatile /* synthetic */ Object writer$volatile;
        public static final /* synthetic */ AtomicReferenceFieldUpdater aXYSYCVY = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, Object.class, "reader$volatile");
        public static final /* synthetic */ AtomicIntegerFieldUpdater eLbhX59K = AtomicIntegerFieldUpdater.newUpdater(AAnYcst.class, "readers$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater zDWsfFRp = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, Object.class, "writer$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater ivfTYNl = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, Object.class, "exceptionWhenReading$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater osx7Pl0E = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, Object.class, "_value$volatile");

        public AAnYcst(Object obj, String str) {
            this.eszJ2B0a = str;
            this._value$volatile = obj;
        }

        public final IllegalStateException eszJ2B0a(Throwable th2) {
            return new IllegalStateException(this.eszJ2B0a + " is used concurrently with setting it", th2);
        }

        public final Object ivfTYNl() {
            aXYSYCVY.set(this, new Throwable("reader location"));
            eLbhX59K.incrementAndGet(this);
            Throwable th2 = (Throwable) zDWsfFRp.get(this);
            if (th2 != null) {
                ivfTYNl.set(this, eszJ2B0a(th2));
            }
            Object obj = osx7Pl0E.get(this);
            eLbhX59K.decrementAndGet(this);
            return obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(Function0 function0) {
        this.vo5p9AUA = LazyKt.lazy(function0);
    }

    private final UjGBKKw iQPti() {
        UjGBKKw ujGBKKw = (UjGBKKw) this.gmzPK.ivfTYNl();
        return ujGBKKw == null ? k1RnCK1W() : ujGBKKw;
    }

    public final AL02fFI ajI4U() {
        ContinuationInterceptor continuationInterceptorIQPti = iQPti();
        AL02fFI aL02fFI = continuationInterceptorIQPti instanceof AL02fFI ? (AL02fFI) continuationInterceptorIQPti : null;
        return aL02fFI == null ? ECK8f.eszJ2B0a() : aL02fFI;
    }

    @Override // kotlinx.coroutines.MNBnd
    public MNBnd cn2fu() {
        MNBnd mNBndCn2fu;
        UjGBKKw ujGBKKwIQPti = iQPti();
        MNBnd mNBnd = ujGBKKwIQPti instanceof MNBnd ? (MNBnd) ujGBKKwIQPti : null;
        return (mNBnd == null || (mNBndCn2fu = mNBnd.cn2fu()) == null) ? this : mNBndCn2fu;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        iQPti().jAM6dcNA(coroutineContext, runnable);
    }

    public final UjGBKKw k1RnCK1W() {
        return (UjGBKKw) this.vo5p9AUA.getValue();
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return iQPti().n84TFkA9(coroutineContext);
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        ajI4U().osx7Pl0E(j10, sFMiYa);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        iQPti().oyaOvpOs(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return ajI4U().rJCQt16(j10, runnable, coroutineContext);
    }
}
