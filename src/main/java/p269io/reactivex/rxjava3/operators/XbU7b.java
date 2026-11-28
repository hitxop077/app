package p269io.reactivex.rxjava3.operators;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p269io.reactivex.rxjava3.internal.util.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends AtomicReferenceArray implements LNd998w {
    private static final Integer MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;

    public XbU7b(int i10) {
        super(HicDZW.eszJ2B0a(i10));
        this.mask = length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(i10 / 4, MAX_LOOK_AHEAD_STEP.intValue());
    }

    public int calcElementOffset(long j10, int i10) {
        return ((int) j10) & i10;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }

    public Object lvElement(int i10) {
        return get(i10);
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i10 = this.mask;
        long j10 = this.producerIndex.get();
        int iCalcElementOffset = calcElementOffset(j10, i10);
        if (j10 >= this.producerLookAhead) {
            long j11 = ((long) this.lookAheadStep) + j10;
            if (lvElement(calcElementOffset(j11, i10)) == null) {
                this.producerLookAhead = j11;
            } else if (lvElement(iCalcElementOffset) != null) {
                return false;
            }
        }
        soElement(iCalcElementOffset, obj);
        soProducerIndex(j10 + 1);
        return true;
    }

    @Override // p269io.reactivex.rxjava3.operators.LNd998w, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public Object poll() {
        long j10 = this.consumerIndex.get();
        int iCalcElementOffset = calcElementOffset(j10);
        Object objLvElement = lvElement(iCalcElementOffset);
        if (objLvElement == null) {
            return null;
        }
        soConsumerIndex(j10 + 1);
        soElement(iCalcElementOffset, null);
        return objLvElement;
    }

    public void soConsumerIndex(long j10) {
        this.consumerIndex.lazySet(j10);
    }

    public void soElement(int i10, Object obj) {
        lazySet(i10, obj);
    }

    public void soProducerIndex(long j10) {
        this.producerIndex.lazySet(j10);
    }

    public int calcElementOffset(long j10) {
        return ((int) j10) & this.mask;
    }

    public boolean offer(Object obj, Object obj2) {
        return offer(obj) && offer(obj2);
    }
}
