package p269io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends Qa.N1vNRFSd {
    public final Qa.MY3jR gmzPK;
    public final Qa.W7Cnq5 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg extends AAnYcst {
        private static final long serialVersionUID = 4127754106204442833L;

        public GU39Hcg(ju.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public final void onNext(Object obj) {
            if (isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onNext called with a null value."));
            } else if (get() == 0) {
                onOverflow();
            } else {
                this.downstream.onNext(obj);
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this, 1L);
            }
        }

        public abstract void onOverflow();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Qa.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Qa.MY3jR.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends GU39Hcg {
        private static final long serialVersionUID = 338953216916120960L;

        public N1vNRFSd(ju.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.GU39Hcg
        public void onOverflow() {
            onError(new Sa.RFQ3AA8("create: Could not emit value due to lack of requests"));
        }
    }

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1447RFQ3AA8 extends AAnYcst {
        private static final long serialVersionUID = 2427151001689639875L;
        volatile boolean done;
        Throwable error;
        final p269io.reactivex.rxjava3.operators.W7Cnq5 queue;
        final AtomicInteger wip;

        public C1447RFQ3AA8(ju.AAnYcst aAnYcst, int i10) {
            super(aAnYcst);
            this.queue = new p269io.reactivex.rxjava3.operators.W7Cnq5(i10);
            this.wip = new AtomicInteger();
        }

        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            ju.AAnYcst aAnYcst = this.downstream;
            p269io.reactivex.rxjava3.operators.W7Cnq5 w7Cnq5 = this.queue;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (j11 != j10) {
                    if (isCancelled()) {
                        w7Cnq5.clear();
                        return;
                    }
                    boolean z10 = this.done;
                    Object objPoll = w7Cnq5.poll();
                    boolean z11 = objPoll == null;
                    if (z10 && z11) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            errorDownstream(th2);
                            return;
                        } else {
                            completeDownstream();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    aAnYcst.onNext(objPoll);
                    j11++;
                }
                if (j11 == j10) {
                    if (isCancelled()) {
                        w7Cnq5.clear();
                        return;
                    }
                    boolean z12 = this.done;
                    boolean zIsEmpty = w7Cnq5.isEmpty();
                    if (z12 && zIsEmpty) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            errorDownstream(th3);
                            return;
                        } else {
                            completeDownstream();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this, j11);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public void onNext(Object obj) {
            if (this.done || isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onNext called with a null value."));
            } else {
                this.queue.offer(obj);
                drain();
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public void onRequested() {
            drain();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public boolean signalError(Throwable th2) {
            if (this.done || isCancelled()) {
                return false;
            }
            this.error = th2;
            this.done = true;
            drain();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AAnYcst {
        private static final long serialVersionUID = 3776720187248809713L;

        public W7Cnq5(ju.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public void onNext(Object obj) {
            long j10;
            if (isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onNext called with a null value."));
                return;
            }
            this.downstream.onNext(obj);
            do {
                j10 = get();
                if (j10 == 0) {
                    return;
                }
            } while (!compareAndSet(j10, j10 - 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AAnYcst {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Object> queue;
        final AtomicInteger wip;

        public XbU7b(ju.AAnYcst aAnYcst) {
            super(aAnYcst);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }

        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            ju.AAnYcst aAnYcst = this.downstream;
            AtomicReference<Object> atomicReference = this.queue;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        break;
                    }
                    if (isCancelled()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z10 = this.done;
                    Object andSet = atomicReference.getAndSet(null);
                    boolean z11 = andSet == null;
                    if (z10 && z11) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            errorDownstream(th2);
                            return;
                        } else {
                            completeDownstream();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    aAnYcst.onNext(andSet);
                    j11++;
                }
                if (j11 == j10) {
                    if (isCancelled()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z12 = this.done;
                    boolean z13 = atomicReference.get() == null;
                    if (z12 && z13) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            errorDownstream(th3);
                            return;
                        } else {
                            completeDownstream();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eLbhX59K(this, j11);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst, Qa.LNd998w
        public void onNext(Object obj) {
            if (this.done || isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onNext called with a null value."));
            } else {
                this.queue.set(obj);
                drain();
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public void onRequested() {
            drain();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.AAnYcst
        public boolean signalError(Throwable th2) {
            if (this.done || isCancelled()) {
                return false;
            }
            this.error = th2;
            this.done = true;
            drain();
            return true;
        }
    }

    public RFQ3AA8(Qa.W7Cnq5 w7Cnq5, Qa.MY3jR mY3jR) {
        this.vo5p9AUA = w7Cnq5;
        this.gmzPK = mY3jR;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Qa.N1vNRFSd
    public void yxejkub(ju.AAnYcst aAnYcst) {
        AAnYcst w7Cnq5;
        int i10 = MY3jR.eszJ2B0a[this.gmzPK.ordinal()];
        if (i10 == 1) {
            w7Cnq5 = new W7Cnq5(aAnYcst);
        } else if (i10 == 2) {
            w7Cnq5 = new N1vNRFSd(aAnYcst);
        } else if (i10 != 3) {
            w7Cnq5 = i10 != 4 ? new C1447RFQ3AA8(aAnYcst, Qa.N1vNRFSd.aXYSYCVY()) : new XbU7b(aAnYcst);
        } else {
            w7Cnq5 = new LNd998w(aAnYcst);
        }
        aAnYcst.onSubscribe(w7Cnq5);
        try {
            this.vo5p9AUA.eszJ2B0a(w7Cnq5);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            w7Cnq5.onError(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends AtomicLong implements Qa.XbU7b, ju.RFQ3AA8 {
        private static final long serialVersionUID = 7326289992464377023L;
        final ju.AAnYcst downstream;
        final Ua.N1vNRFSd serial = new Ua.N1vNRFSd();

        public AAnYcst(ju.AAnYcst aAnYcst) {
            this.downstream = aAnYcst;
        }

        @Override // ju.RFQ3AA8
        public final void cancel() {
            this.serial.dispose();
            onUnsubscribed();
        }

        public void completeDownstream() {
            if (isCancelled()) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                this.serial.dispose();
            }
        }

        public boolean errorDownstream(Throwable th2) {
            if (isCancelled()) {
                return false;
            }
            try {
                this.downstream.onError(th2);
                return true;
            } finally {
                this.serial.dispose();
            }
        }

        @Override // Qa.XbU7b
        public final boolean isCancelled() {
            return this.serial.isDisposed();
        }

        @Override // Qa.LNd998w
        public void onComplete() {
            completeDownstream();
        }

        @Override // Qa.LNd998w
        public final void onError(Throwable th2) {
            if (th2 == null) {
                th2 = p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
            }
            if (signalError(th2)) {
                return;
            }
            Za.MY3jR.mTWLV(th2);
        }

        @Override // Qa.LNd998w
        public abstract /* synthetic */ void onNext(Object obj);

        @Override // ju.RFQ3AA8
        public final void request(long j10) {
            if (Ya.AAnYcst.validate(j10)) {
                p269io.reactivex.rxjava3.internal.util.RFQ3AA8.eszJ2B0a(this, j10);
                onRequested();
            }
        }

        public final long requested() {
            return get();
        }

        public final Qa.XbU7b serialize() {
            return new HicDZW(this);
        }

        public final void setCancellable(Ta.RFQ3AA8 rfq3aa8) {
            setDisposable(new Ua.MY3jR(rfq3aa8));
        }

        @Override // Qa.XbU7b
        public final void setDisposable(Ra.RFQ3AA8 rfq3aa8) {
            this.serial.update(rfq3aa8);
        }

        public boolean signalError(Throwable th2) {
            return errorDownstream(th2);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        public final boolean tryOnError(Throwable th2) {
            if (th2 == null) {
                th2 = p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("tryOnError called with a null Throwable.");
            }
            return signalError(th2);
        }

        public void onRequested() {
        }

        public void onUnsubscribed() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends AtomicInteger implements Qa.XbU7b {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final AAnYcst emitter;
        final p269io.reactivex.rxjava3.internal.util.AAnYcst errors = new p269io.reactivex.rxjava3.internal.util.AAnYcst();
        final p269io.reactivex.rxjava3.operators.LNd998w queue = new p269io.reactivex.rxjava3.operators.W7Cnq5(16);

        public HicDZW(AAnYcst aAnYcst) {
            this.emitter = aAnYcst;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            AAnYcst aAnYcst = this.emitter;
            p269io.reactivex.rxjava3.operators.LNd998w lNd998w = this.queue;
            p269io.reactivex.rxjava3.internal.util.AAnYcst aAnYcst2 = this.errors;
            int iAddAndGet = 1;
            while (!aAnYcst.isCancelled()) {
                if (aAnYcst2.get() != null) {
                    lNd998w.clear();
                    aAnYcst2.tryTerminateConsumer(aAnYcst);
                    return;
                }
                boolean z10 = this.done;
                Object objPoll = lNd998w.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    aAnYcst.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    aAnYcst.onNext(objPoll);
                }
            }
            lNd998w.clear();
        }

        @Override // Qa.XbU7b
        public boolean isCancelled() {
            return this.emitter.isCancelled();
        }

        @Override // Qa.LNd998w
        public void onComplete() {
            if (this.emitter.isCancelled() || this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // Qa.LNd998w
        public void onError(Throwable th2) {
            if (tryOnError(th2)) {
                return;
            }
            Za.MY3jR.mTWLV(th2);
        }

        @Override // Qa.LNd998w
        public void onNext(Object obj) {
            if (this.emitter.isCancelled() || this.done) {
                return;
            }
            if (obj == null) {
                onError(p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onNext called with a null value."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.emitter.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                p269io.reactivex.rxjava3.operators.LNd998w lNd998w = this.queue;
                synchronized (lNd998w) {
                    lNd998w.offer(obj);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public long requested() {
            return this.emitter.requested();
        }

        public void setCancellable(Ta.RFQ3AA8 rfq3aa8) {
            this.emitter.setCancellable(rfq3aa8);
        }

        @Override // Qa.XbU7b
        public void setDisposable(Ra.RFQ3AA8 rfq3aa8) {
            this.emitter.setDisposable(rfq3aa8);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public boolean tryOnError(Throwable th2) {
            if (!this.emitter.isCancelled() && !this.done) {
                if (th2 == null) {
                    th2 = p269io.reactivex.rxjava3.internal.util.N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
                }
                if (this.errors.tryAddThrowable(th2)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        public Qa.XbU7b serialize() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends GU39Hcg {
        private static final long serialVersionUID = 8360058422307496563L;

        public LNd998w(ju.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8.GU39Hcg
        public void onOverflow() {
        }
    }
}
