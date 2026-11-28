package Ia;

import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco extends AtomicIntegerArray implements H8UuVVi {
    private static final long serialVersionUID = 8740338425124821455L;
    private volatile long consumerIndex;
    private final int emptyValue;
    private final int mask;
    private volatile long producerIndex;
    private volatile long producerLimit;
    private static final AtomicLongFieldUpdater<XR9Xco> PRODUCER_INDEX = AtomicLongFieldUpdater.newUpdater(XR9Xco.class, "producerIndex");
    private static final AtomicLongFieldUpdater<XR9Xco> PRODUCER_LIMIT = AtomicLongFieldUpdater.newUpdater(XR9Xco.class, "producerLimit");
    private static final AtomicLongFieldUpdater<XR9Xco> CONSUMER_INDEX = AtomicLongFieldUpdater.newUpdater(XR9Xco.class, "consumerIndex");

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int eszJ2B0a(int i10, int i11);
    }

    public XR9Xco(int i10, int i11) {
        super(p269io.netty.util.internal.Lx1jI.eLbhX59K(i10));
        if (i11 != 0) {
            this.emptyValue = i11;
            int length = length() - 1;
            for (int i12 = 0; i12 < length; i12++) {
                lazySet(i12, i11);
            }
            getAndSet(length, i11);
        } else {
            this.emptyValue = 0;
        }
        this.mask = length() - 1;
    }

    public int drain(int i10, p269io.netty.util.U080F u080f) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(u080f, "consumer");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "limit");
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.mask;
        long j10 = this.consumerIndex;
        for (int i12 = 0; i12 < i10; i12++) {
            long j11 = ((long) i12) + j10;
            int i13 = (int) (((long) i11) & j11);
            int i14 = get(i13);
            int i15 = this.emptyValue;
            if (i15 == i14) {
                return i12;
            }
            lazySet(i13, i15);
            CONSUMER_INDEX.lazySet(this, j11 + 1);
            try {
                u080f.eszJ2B0a(i14);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
        return i10;
    }

    public int fill(int i10, p269io.netty.util.VI3TfJlk vI3TfJlk) {
        long j10;
        int iMin;
        p269io.netty.util.internal.VVpVRy.eLbhX59K(vI3TfJlk, "supplier");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "limit");
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.mask;
        long j11 = i11 + 1;
        long j12 = this.producerLimit;
        do {
            j10 = this.producerIndex;
            long j13 = j12 - j10;
            if (j13 <= 0) {
                j12 = this.consumerIndex + j11;
                j13 = j12 - j10;
                if (j13 <= 0) {
                    return 0;
                }
                PRODUCER_LIMIT.lazySet(this, j12);
            }
            iMin = Math.min((int) j13, i10);
        } while (!PRODUCER_INDEX.compareAndSet(this, j10, ((long) iMin) + j10));
        for (int i12 = 0; i12 < iMin; i12++) {
            try {
                lazySet((int) ((((long) i12) + j10) & ((long) i11)), vI3TfJlk.get());
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
        return iMin;
    }

    @Override // Ia.H8UuVVi
    public boolean isEmpty() {
        return this.consumerIndex >= this.producerIndex;
    }

    @Override // Ia.H8UuVVi
    public boolean offer(int i10) {
        long j10;
        if (i10 == this.emptyValue) {
            throw new IllegalArgumentException("Cannot offer the \"empty\" value: " + this.emptyValue);
        }
        int i11 = this.mask;
        long j11 = this.producerLimit;
        do {
            j10 = this.producerIndex;
            if (j10 >= j11) {
                j11 = this.consumerIndex + ((long) i11) + 1;
                if (j10 >= j11) {
                    return false;
                }
                PRODUCER_LIMIT.lazySet(this, j11);
            }
        } while (!PRODUCER_INDEX.compareAndSet(this, j10, 1 + j10));
        lazySet((int) (((long) i11) & j10), i10);
        return true;
    }

    @Override // Ia.H8UuVVi
    public int poll() {
        long j10 = this.consumerIndex;
        int i10 = (int) (((long) this.mask) & j10);
        int i11 = get(i10);
        if (this.emptyValue == i11) {
            if (j10 == this.producerIndex) {
                return this.emptyValue;
            }
            do {
                i11 = get(i10);
            } while (this.emptyValue == i11);
        }
        lazySet(i10, this.emptyValue);
        CONSUMER_INDEX.lazySet(this, j10 + 1);
        return i11;
    }

    @Override // Ia.H8UuVVi
    public int size() {
        long j10;
        long j11;
        long j12 = this.consumerIndex;
        while (true) {
            j10 = this.producerIndex;
            j11 = this.consumerIndex;
            if (j12 == j11) {
                break;
            }
            j12 = j11;
        }
        long j13 = j10 - j11;
        if (j13 < 0) {
            return 0;
        }
        return j13 > 2147483647L ? IntCompanionObject.MAX_VALUE : (int) j13;
    }

    public int weakPeekReduce(int i10, int i11, MY3jR mY3jR) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(mY3jR, "op");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "limit");
        if (i10 == 0) {
            return 0;
        }
        int i12 = this.mask;
        long j10 = this.consumerIndex;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = get((int) ((((long) i13) + j10) & ((long) i12)));
            if (this.emptyValue == i14) {
                break;
            }
            i11 = mY3jR.eszJ2B0a(i11, i14);
        }
        return i11;
    }
}
