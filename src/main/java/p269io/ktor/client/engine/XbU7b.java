package p269io.ktor.client.engine;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.O0DWnU;
import kotlinx.coroutines.UjGBKKw;
import p269io.ktor.client.RFQ3AA8;
import p499qa.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b implements AAnYcst {
    public static final /* synthetic */ AtomicIntegerFieldUpdater zYD7SXW6 = AtomicIntegerFieldUpdater.newUpdater(XbU7b.class, "closed");
    private volatile /* synthetic */ int closed;
    public final Lazy gmzPK;
    public final String njNibPNp;
    public final Lazy vo5p9AUA;

    public XbU7b(String engineName) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        this.njNibPNp = engineName;
        this.closed = 0;
        this.vo5p9AUA = LazyKt.lazy(new Function0() { // from class: io.ktor.client.engine.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.dUI84(this.njNibPNp);
            }
        });
        this.gmzPK = LazyKt.lazy(new Function0() { // from class: io.ktor.client.engine.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.osx7Pl0E(this.njNibPNp);
            }
        });
    }

    public static final UjGBKKw dUI84(XbU7b xbU7b) {
        UjGBKKw ujGBKKwEszJ2B0a = xbU7b.getConfig().eszJ2B0a();
        return ujGBKKwEszJ2B0a == null ? W7Cnq5.eszJ2B0a() : ujGBKKwEszJ2B0a;
    }

    public static final CoroutineContext osx7Pl0E(XbU7b xbU7b) {
        return VI3TfJlk.aXYSYCVY(null, 1, null).plus(xbU7b.oZ7qYn()).plus(new O0DWnU(xbU7b.njNibPNp + "-context"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (zYD7SXW6.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element element = getCoroutineContext().get(IDClkQ0.eTQUrp);
            IMpOqqn iMpOqqn = element instanceof IMpOqqn ? (IMpOqqn) element : null;
            if (iMpOqqn == null) {
                return;
            }
            iMpOqqn.ivfTYNl();
        }
    }

    @Override // p269io.ktor.client.engine.AAnYcst
    public void eeLOeo0r(RFQ3AA8 rfq3aa8) {
        AAnYcst.MY3jR.oZ7qYn(this, rfq3aa8);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.gmzPK.getValue();
    }

    @Override // p269io.ktor.client.engine.AAnYcst
    public Set kwniG() {
        return AAnYcst.MY3jR.dUI84(this);
    }

    public UjGBKKw oZ7qYn() {
        return (UjGBKKw) this.vo5p9AUA.getValue();
    }
}
