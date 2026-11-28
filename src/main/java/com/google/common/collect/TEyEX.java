package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TEyEX extends AbstractMap implements ConcurrentMap, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final GMtmhHQ UNSET_WEAK_VALUE_REFERENCE = new MY3jR();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient JQAVH entryHelper;
    transient Set<Map.Entry<Object, Object>> entrySet;
    final com.google.common.base.XbU7b keyEquivalence;
    transient Set<Object> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient VVpVRy[] segments;
    transient Collection<Object> values;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AXWzg4r extends RFQ3AA8 implements ItX6BnZf {
        public volatile GMtmhHQ eLbhX59K;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AXWzg4r {
            public final AXWzg4r zDWsfFRp;

            public AAnYcst(Object obj, int i10, AXWzg4r aXWzg4r) {
                super(obj, i10, null);
                this.zDWsfFRp = aXWzg4r;
            }

            @Override // com.google.common.collect.TEyEX.RFQ3AA8, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
            public AXWzg4r eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public AXWzg4r zDWsfFRp(JmXmcSi jmXmcSi, AXWzg4r aXWzg4r, AXWzg4r aXWzg4r2) {
                if (VVpVRy.isCollected(aXWzg4r)) {
                    return null;
                }
                AXWzg4r aXWzg4rOsx7Pl0E = osx7Pl0E(jmXmcSi, aXWzg4r.eszJ2B0a, aXWzg4r.aXYSYCVY, aXWzg4r2);
                aXWzg4rOsx7Pl0E.eLbhX59K = aXWzg4r.eLbhX59K.aXYSYCVY(jmXmcSi.queueForValues, aXWzg4rOsx7Pl0E);
                return aXWzg4rOsx7Pl0E;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.WEAK;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(JmXmcSi jmXmcSi, AXWzg4r aXWzg4r, Object obj) {
                GMtmhHQ gMtmhHQ = aXWzg4r.eLbhX59K;
                aXWzg4r.eLbhX59K = new ZKBAd(jmXmcSi.queueForValues, obj, aXWzg4r);
                gMtmhHQ.clear();
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public AXWzg4r osx7Pl0E(JmXmcSi jmXmcSi, Object obj, int i10, AXWzg4r aXWzg4r) {
                return aXWzg4r == null ? new AXWzg4r(obj, i10, null) : new AAnYcst(obj, i10, aXWzg4r);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public JmXmcSi eszJ2B0a(TEyEX tEyEX, int i10) {
                return new JmXmcSi(tEyEX, i10);
            }
        }

        public /* synthetic */ AXWzg4r(Object obj, int i10, MY3jR mY3jR) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.TEyEX.ItX6BnZf
        public final GMtmhHQ aXYSYCVY() {
            return this.eLbhX59K;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getValue() {
            return this.eLbhX59K.get();
        }

        public AXWzg4r(Object obj, int i10) {
            super(obj, i10);
            this.eLbhX59K = TEyEX.unsetWeakValueReference();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I extends VVpVRy {
        private final ReferenceQueue<Object> queueForKeys;
        private final ReferenceQueue<Object> queueForValues;

        public AliKj1I(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public GMtmhHQ getWeakValueReferenceForTesting(HicDZW hicDZW) {
            return castForTesting(hicDZW).aXYSYCVY();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public GMtmhHQ newWeakValueReferenceForTesting(HicDZW hicDZW, Object obj) {
            return new ZKBAd(this.queueForValues, obj, castForTesting(hicDZW));
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void setWeakValueReferenceForTesting(HicDZW hicDZW, GMtmhHQ gMtmhHQ) {
            PGzD6265 pGzD6265CastForTesting = castForTesting(hicDZW);
            GMtmhHQ gMtmhHQ2 = pGzD6265CastForTesting.aXYSYCVY;
            pGzD6265CastForTesting.aXYSYCVY = gMtmhHQ;
            gMtmhHQ2.clear();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public PGzD6265 castForTesting(HicDZW hicDZW) {
            return (PGzD6265) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public AliKj1I self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Bv3FS extends AbstractSet {
        public Bv3FS() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            TEyEX.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return TEyEX.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return TEyEX.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return TEyEX.this.new Lx1jI();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return TEyEX.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return TEyEX.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class EY5bX extends com.google.common.collect.XbU7b {
        public final Object njNibPNp;
        public Object vo5p9AUA;

        public EY5bX(Object obj, Object obj2) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.njNibPNp.equals(entry.getKey()) && this.vo5p9AUA.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object getKey() {
            return this.njNibPNp;
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object getValue() {
            return this.vo5p9AUA;
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public int hashCode() {
            return this.njNibPNp.hashCode() ^ this.vo5p9AUA.hashCode();
        }

        @Override // com.google.common.collect.XbU7b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = TEyEX.this.put(this.njNibPNp, obj);
            this.vo5p9AUA = obj;
            return objPut;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GMtmhHQ {
        GMtmhHQ aXYSYCVY(ReferenceQueue referenceQueue, HicDZW hicDZW);

        void clear();

        HicDZW eszJ2B0a();

        Object get();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class GU39Hcg implements Iterator {
        public EY5bX fdmP9GD;
        public VVpVRy gmzPK;
        public int njNibPNp;
        public int vo5p9AUA = -1;
        public EY5bX vskcqLTQ;
        public HicDZW xINpNt2d;
        public AtomicReferenceArray zYD7SXW6;

        public GU39Hcg() {
            this.njNibPNp = TEyEX.this.segments.length - 1;
            eszJ2B0a();
        }

        public boolean aXYSYCVY(HicDZW hicDZW) {
            VVpVRy vVpVRy;
            try {
                Object key = hicDZW.getKey();
                Object liveValue = TEyEX.this.getLiveValue(hicDZW);
                if (liveValue == null) {
                    return false;
                }
                this.fdmP9GD = TEyEX.this.new EY5bX(key, liveValue);
                return true;
            } finally {
                this.gmzPK.postReadCleanup();
            }
        }

        public EY5bX eLbhX59K() {
            EY5bX eY5bX = this.fdmP9GD;
            if (eY5bX == null) {
                throw new NoSuchElementException();
            }
            this.vskcqLTQ = eY5bX;
            eszJ2B0a();
            return this.vskcqLTQ;
        }

        public final void eszJ2B0a() {
            this.fdmP9GD = null;
            if (zDWsfFRp() || ivfTYNl()) {
                return;
            }
            while (true) {
                int i10 = this.njNibPNp;
                if (i10 < 0) {
                    return;
                }
                VVpVRy[] vVpVRyArr = TEyEX.this.segments;
                this.njNibPNp = i10 - 1;
                VVpVRy vVpVRy = vVpVRyArr[i10];
                this.gmzPK = vVpVRy;
                if (vVpVRy.count != 0) {
                    AtomicReferenceArray<HicDZW> atomicReferenceArray = this.gmzPK.table;
                    this.zYD7SXW6 = atomicReferenceArray;
                    this.vo5p9AUA = atomicReferenceArray.length() - 1;
                    if (ivfTYNl()) {
                        return;
                    }
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.fdmP9GD != null;
        }

        public boolean ivfTYNl() {
            while (true) {
                int i10 = this.vo5p9AUA;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.zYD7SXW6;
                this.vo5p9AUA = i10 - 1;
                HicDZW hicDZW = (HicDZW) atomicReferenceArray.get(i10);
                this.xINpNt2d = hicDZW;
                if (hicDZW != null && (aXYSYCVY(hicDZW) || zDWsfFRp())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            Wg91SLQ.ivfTYNl(this.vskcqLTQ != null);
            TEyEX.this.remove(this.vskcqLTQ.getKey());
            this.vskcqLTQ = null;
        }

        public boolean zDWsfFRp() {
            HicDZW hicDZW = this.xINpNt2d;
            if (hicDZW == null) {
                return false;
            }
            while (true) {
                this.xINpNt2d = hicDZW.eszJ2B0a();
                HicDZW hicDZW2 = this.xINpNt2d;
                if (hicDZW2 == null) {
                    return false;
                }
                if (aXYSYCVY(hicDZW2)) {
                    return true;
                }
                hicDZW = this.xINpNt2d;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends VVpVRy {
        public Gyx10a(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public VI3TfJlk castForTesting(HicDZW hicDZW) {
            return (VI3TfJlk) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public Gyx10a self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class H8UuVVi extends LNd998w implements HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends H8UuVVi {
            public final H8UuVVi aXYSYCVY;

            public /* synthetic */ AAnYcst(ReferenceQueue referenceQueue, Object obj, int i10, H8UuVVi h8UuVVi, MY3jR mY3jR) {
                this(referenceQueue, obj, i10, h8UuVVi);
            }

            @Override // com.google.common.collect.TEyEX.H8UuVVi, com.google.common.collect.TEyEX.HicDZW
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            @Override // com.google.common.collect.TEyEX.LNd998w, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public H8UuVVi eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public AAnYcst(ReferenceQueue referenceQueue, Object obj, int i10, H8UuVVi h8UuVVi) {
                super(referenceQueue, obj, i10, null);
                this.aXYSYCVY = h8UuVVi;
            }
        }

        public /* synthetic */ H8UuVVi(ReferenceQueue referenceQueue, Object obj, int i10, MY3jR mY3jR) {
            this(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public final FgkUs1.MY3jR getValue() {
            return FgkUs1.MY3jR.VALUE;
        }

        public H8UuVVi(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public H8UuVVi zDWsfFRp(LksRT6 lksRT6, H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2) {
                Object key = h8UuVVi.getKey();
                if (key == null) {
                    return null;
                }
                return osx7Pl0E(lksRT6, key, h8UuVVi.eszJ2B0a, h8UuVVi2);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.WEAK;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public H8UuVVi osx7Pl0E(LksRT6 lksRT6, Object obj, int i10, H8UuVVi h8UuVVi) {
                return h8UuVVi == null ? new H8UuVVi(lksRT6.queueForKeys, obj, i10, null) : new AAnYcst(lksRT6.queueForKeys, obj, i10, h8UuVVi, null);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public LksRT6 eszJ2B0a(TEyEX tEyEX, int i10) {
                return new LksRT6(tEyEX, i10);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(LksRT6 lksRT6, H8UuVVi h8UuVVi, FgkUs1.MY3jR mY3jR) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
        int eLbhX59K();

        HicDZW eszJ2B0a();

        Object getKey();

        Object getValue();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends VVpVRy {
        private final ReferenceQueue<Object> queueForKeys;

        public IMpOqqn(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public RkdvoZ castForTesting(HicDZW hicDZW) {
            return (RkdvoZ) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public IMpOqqn self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ItX6BnZf extends HicDZW {
        GMtmhHQ aXYSYCVY();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        void aXYSYCVY(VVpVRy vVpVRy, HicDZW hicDZW, Object obj);

        U080F eLbhX59K();

        VVpVRy eszJ2B0a(TEyEX tEyEX, int i10);

        U080F ivfTYNl();

        HicDZW osx7Pl0E(VVpVRy vVpVRy, Object obj, int i10, HicDZW hicDZW);

        HicDZW zDWsfFRp(VVpVRy vVpVRy, HicDZW hicDZW, HicDZW hicDZW2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Jg4Z0Io9 extends GU39Hcg {
        public Jg4Z0Io9() {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return eLbhX59K().getValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends VVpVRy {
        private final ReferenceQueue<Object> queueForValues;

        public JmXmcSi(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public GMtmhHQ getWeakValueReferenceForTesting(HicDZW hicDZW) {
            return castForTesting(hicDZW).aXYSYCVY();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public GMtmhHQ newWeakValueReferenceForTesting(HicDZW hicDZW, Object obj) {
            return new ZKBAd(this.queueForValues, obj, castForTesting(hicDZW));
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void setWeakValueReferenceForTesting(HicDZW hicDZW, GMtmhHQ gMtmhHQ) {
            AXWzg4r aXWzg4rCastForTesting = castForTesting(hicDZW);
            GMtmhHQ gMtmhHQ2 = aXWzg4rCastForTesting.eLbhX59K;
            aXWzg4rCastForTesting.eLbhX59K = gMtmhHQ;
            gMtmhHQ2.clear();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public AXWzg4r castForTesting(HicDZW hicDZW) {
            return (AXWzg4r) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public JmXmcSi self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w extends WeakReference implements HicDZW {
        public final int eszJ2B0a;

        public LNd998w(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(obj, referenceQueue);
            this.eszJ2B0a = i10;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public HicDZW eszJ2B0a() {
            return null;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getKey() {
            return get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends VVpVRy {
        private final ReferenceQueue<Object> queueForKeys;

        public LksRT6(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public H8UuVVi castForTesting(HicDZW hicDZW) {
            return (H8UuVVi) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public LksRT6 self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Lx1jI extends GU39Hcg {
        public Lx1jI() {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return eLbhX59K().getKey();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NUIvmoc extends RFQ3AA8 implements HicDZW {
        public volatile Object eLbhX59K;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends NUIvmoc {
            public final NUIvmoc zDWsfFRp;

            public AAnYcst(Object obj, int i10, NUIvmoc nUIvmoc) {
                super(obj, i10, null);
                this.zDWsfFRp = nUIvmoc;
            }

            @Override // com.google.common.collect.TEyEX.RFQ3AA8, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
            public NUIvmoc eszJ2B0a() {
                return this.zDWsfFRp;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public NUIvmoc zDWsfFRp(O5Z56VT6 o5z56vt6, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2) {
                NUIvmoc nUIvmocOsx7Pl0E = osx7Pl0E(o5z56vt6, nUIvmoc.eszJ2B0a, nUIvmoc.aXYSYCVY, nUIvmoc2);
                nUIvmocOsx7Pl0E.eLbhX59K = nUIvmoc.eLbhX59K;
                return nUIvmocOsx7Pl0E;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(O5Z56VT6 o5z56vt6, NUIvmoc nUIvmoc, Object obj) {
                nUIvmoc.eLbhX59K = obj;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public NUIvmoc osx7Pl0E(O5Z56VT6 o5z56vt6, Object obj, int i10, NUIvmoc nUIvmoc) {
                return nUIvmoc == null ? new NUIvmoc(obj, i10, null) : new AAnYcst(obj, i10, nUIvmoc);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public O5Z56VT6 eszJ2B0a(TEyEX tEyEX, int i10) {
                return new O5Z56VT6(tEyEX, i10);
            }
        }

        public /* synthetic */ NUIvmoc(Object obj, int i10, MY3jR mY3jR) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getValue() {
            return this.eLbhX59K;
        }

        public NUIvmoc(Object obj, int i10) {
            super(obj, i10);
            this.eLbhX59K = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends VVpVRy {
        public O5Z56VT6(TEyEX tEyEX, int i10) {
            super(tEyEX, i10);
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public NUIvmoc castForTesting(HicDZW hicDZW) {
            return (NUIvmoc) hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.VVpVRy
        public O5Z56VT6 self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PGzD6265 extends LNd998w implements ItX6BnZf {
        public volatile GMtmhHQ aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends PGzD6265 {
            public final PGzD6265 eLbhX59K;

            public AAnYcst(ReferenceQueue referenceQueue, Object obj, int i10, PGzD6265 pGzD6265) {
                super(referenceQueue, obj, i10);
                this.eLbhX59K = pGzD6265;
            }

            @Override // com.google.common.collect.TEyEX.LNd998w, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
            public PGzD6265 eszJ2B0a() {
                return this.eLbhX59K;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public PGzD6265 zDWsfFRp(AliKj1I aliKj1I, PGzD6265 pGzD6265, PGzD6265 pGzD6266) {
                Object key = pGzD6265.getKey();
                if (key == null || VVpVRy.isCollected(pGzD6265)) {
                    return null;
                }
                PGzD6265 pGzD6265Osx7Pl0E = osx7Pl0E(aliKj1I, key, pGzD6265.eszJ2B0a, pGzD6266);
                pGzD6265Osx7Pl0E.aXYSYCVY = pGzD6265.aXYSYCVY.aXYSYCVY(aliKj1I.queueForValues, pGzD6265Osx7Pl0E);
                return pGzD6265Osx7Pl0E;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.WEAK;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.WEAK;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(AliKj1I aliKj1I, PGzD6265 pGzD6265, Object obj) {
                GMtmhHQ gMtmhHQ = pGzD6265.aXYSYCVY;
                pGzD6265.aXYSYCVY = new ZKBAd(aliKj1I.queueForValues, obj, pGzD6265);
                gMtmhHQ.clear();
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public PGzD6265 osx7Pl0E(AliKj1I aliKj1I, Object obj, int i10, PGzD6265 pGzD6265) {
                return pGzD6265 == null ? new PGzD6265(aliKj1I.queueForKeys, obj, i10) : new AAnYcst(aliKj1I.queueForKeys, obj, i10, pGzD6265);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public AliKj1I eszJ2B0a(TEyEX tEyEX, int i10) {
                return new AliKj1I(tEyEX, i10);
            }
        }

        public PGzD6265(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
            this.aXYSYCVY = TEyEX.unsetWeakValueReference();
        }

        @Override // com.google.common.collect.TEyEX.ItX6BnZf
        public final GMtmhHQ aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getValue() {
            return this.aXYSYCVY.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 implements HicDZW {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public RFQ3AA8(Object obj, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public HicDZW eszJ2B0a() {
            return null;
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getKey() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RkdvoZ extends LNd998w implements HicDZW {
        public volatile Object aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RkdvoZ {
            public final RkdvoZ eLbhX59K;

            public /* synthetic */ AAnYcst(ReferenceQueue referenceQueue, Object obj, int i10, RkdvoZ rkdvoZ, MY3jR mY3jR) {
                this(referenceQueue, obj, i10, rkdvoZ);
            }

            @Override // com.google.common.collect.TEyEX.LNd998w, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
            public RkdvoZ eszJ2B0a() {
                return this.eLbhX59K;
            }

            public AAnYcst(ReferenceQueue referenceQueue, Object obj, int i10, RkdvoZ rkdvoZ) {
                super(referenceQueue, obj, i10, null);
                this.eLbhX59K = rkdvoZ;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public RkdvoZ zDWsfFRp(IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, RkdvoZ rkdvoZ2) {
                Object key = rkdvoZ.getKey();
                if (key == null) {
                    return null;
                }
                RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E(iMpOqqn, key, rkdvoZ.eszJ2B0a, rkdvoZ2);
                rkdvoZOsx7Pl0E.aXYSYCVY = rkdvoZ.aXYSYCVY;
                return rkdvoZOsx7Pl0E;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.WEAK;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(IMpOqqn iMpOqqn, RkdvoZ rkdvoZ, Object obj) {
                rkdvoZ.aXYSYCVY = obj;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public RkdvoZ osx7Pl0E(IMpOqqn iMpOqqn, Object obj, int i10, RkdvoZ rkdvoZ) {
                return rkdvoZ == null ? new RkdvoZ(iMpOqqn.queueForKeys, obj, i10, null) : new AAnYcst(iMpOqqn.queueForKeys, obj, i10, rkdvoZ, null);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public IMpOqqn eszJ2B0a(TEyEX tEyEX, int i10) {
                return new IMpOqqn(tEyEX, i10);
            }
        }

        public /* synthetic */ RkdvoZ(ReferenceQueue referenceQueue, Object obj, int i10, MY3jR mY3jR) {
            this(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        public final Object getValue() {
            return this.aXYSYCVY;
        }

        public RkdvoZ(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
            this.aXYSYCVY = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends AAnYcst {
        private static final long serialVersionUID = 3;

        public SFMiYa(U080F u080f, U080F u080f2, com.google.common.base.XbU7b xbU7b, com.google.common.base.XbU7b xbU7b2, int i10, ConcurrentMap<Object, Object> concurrentMap) {
            super(u080f, u080f2, xbU7b, xbU7b2, i10, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).rjljd6i();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class U080F {
        public static final U080F STRONG = new MY3jR("STRONG", 0);
        public static final U080F WEAK = new AAnYcst("WEAK", 1);
        private static final /* synthetic */ U080F[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends U080F {
            public AAnYcst(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.TEyEX.U080F
            public com.google.common.base.XbU7b defaultEquivalence() {
                return com.google.common.base.XbU7b.identity();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends U080F {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.collect.TEyEX.U080F
            public com.google.common.base.XbU7b defaultEquivalence() {
                return com.google.common.base.XbU7b.equals();
            }
        }

        private static /* synthetic */ U080F[] $values() {
            return new U080F[]{STRONG, WEAK};
        }

        private U080F(String str, int i10) {
            super(str, i10);
        }

        public static U080F valueOf(String str) {
            return (U080F) Enum.valueOf(U080F.class, str);
        }

        public static U080F[] values() {
            return (U080F[]) $VALUES.clone();
        }

        public abstract com.google.common.base.XbU7b defaultEquivalence();

        public /* synthetic */ U080F(String str, int i10, MY3jR mY3jR) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk extends RFQ3AA8 implements HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends VI3TfJlk {
            public final VI3TfJlk eLbhX59K;

            public AAnYcst(Object obj, int i10, VI3TfJlk vI3TfJlk) {
                super(obj, i10, null);
                this.eLbhX59K = vI3TfJlk;
            }

            @Override // com.google.common.collect.TEyEX.VI3TfJlk, com.google.common.collect.TEyEX.HicDZW
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            @Override // com.google.common.collect.TEyEX.RFQ3AA8, com.google.common.collect.TEyEX.HicDZW
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public VI3TfJlk eszJ2B0a() {
                return this.eLbhX59K;
            }
        }

        public /* synthetic */ VI3TfJlk(Object obj, int i10, MY3jR mY3jR) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.TEyEX.HicDZW
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public final FgkUs1.MY3jR getValue() {
            return FgkUs1.MY3jR.VALUE;
        }

        public VI3TfJlk(Object obj, int i10) {
            super(obj, i10);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public static MY3jR oZ7qYn() {
                return eszJ2B0a;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
            public VI3TfJlk zDWsfFRp(Gyx10a gyx10a, VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
                return osx7Pl0E(gyx10a, vI3TfJlk.eszJ2B0a, vI3TfJlk.aXYSYCVY, vI3TfJlk2);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F eLbhX59K() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            public U080F ivfTYNl() {
                return U080F.STRONG;
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public VI3TfJlk osx7Pl0E(Gyx10a gyx10a, Object obj, int i10, VI3TfJlk vI3TfJlk) {
                return vI3TfJlk == null ? new VI3TfJlk(obj, i10, null) : new AAnYcst(obj, i10, vI3TfJlk);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public Gyx10a eszJ2B0a(TEyEX tEyEX, int i10) {
                return new Gyx10a(tEyEX, i10);
            }

            @Override // com.google.common.collect.TEyEX.JQAVH
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(Gyx10a gyx10a, VI3TfJlk vI3TfJlk, FgkUs1.MY3jR mY3jR) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends AbstractSet {
        public W7Cnq5() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            TEyEX.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = TEyEX.this.get(key)) != null && TEyEX.this.valueEquivalence().equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return TEyEX.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return TEyEX.this.new XbU7b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && TEyEX.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return TEyEX.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XR9Xco extends AbstractCollection {
        public XR9Xco() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            TEyEX.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return TEyEX.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return TEyEX.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return TEyEX.this.new Jg4Z0Io9();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return TEyEX.this.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends GU39Hcg {
        public XbU7b() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZKBAd extends WeakReference implements GMtmhHQ {
        public final HicDZW eszJ2B0a;

        public ZKBAd(ReferenceQueue referenceQueue, Object obj, HicDZW hicDZW) {
            super(obj, referenceQueue);
            this.eszJ2B0a = hicDZW;
        }

        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public GMtmhHQ aXYSYCVY(ReferenceQueue referenceQueue, HicDZW hicDZW) {
            return new ZKBAd(referenceQueue, get(), hicDZW);
        }

        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public HicDZW eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    private TEyEX(FgkUs1 fgkUs1, JQAVH jqavh) {
        this.concurrencyLevel = Math.min(fgkUs1.aXYSYCVY(), MAX_SEGMENTS);
        this.keyEquivalence = fgkUs1.zDWsfFRp();
        this.entryHelper = jqavh;
        int iMin = Math.min(fgkUs1.eLbhX59K(), MAXIMUM_CAPACITY);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.concurrencyLevel) {
            i12++;
            i13 <<= 1;
        }
        this.segmentShift = 32 - i12;
        this.segmentMask = i13 - 1;
        this.segments = newSegmentArray(i13);
        int i14 = iMin / i13;
        while (i11 < (i13 * i14 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            VVpVRy[] vVpVRyArr = this.segments;
            if (i10 >= vVpVRyArr.length) {
                return;
            }
            vVpVRyArr[i10] = createSegment(i11);
            i10++;
        }
    }

    public static <K, V> TEyEX create(FgkUs1 fgkUs1) {
        U080F u080fIvfTYNl = fgkUs1.ivfTYNl();
        U080F u080f = U080F.STRONG;
        if (u080fIvfTYNl == u080f && fgkUs1.osx7Pl0E() == u080f) {
            return new TEyEX(fgkUs1, NUIvmoc.MY3jR.oZ7qYn());
        }
        if (fgkUs1.ivfTYNl() == u080f && fgkUs1.osx7Pl0E() == U080F.WEAK) {
            return new TEyEX(fgkUs1, AXWzg4r.MY3jR.oZ7qYn());
        }
        U080F u080fIvfTYNl2 = fgkUs1.ivfTYNl();
        U080F u080f2 = U080F.WEAK;
        if (u080fIvfTYNl2 == u080f2 && fgkUs1.osx7Pl0E() == u080f) {
            return new TEyEX(fgkUs1, RkdvoZ.MY3jR.oZ7qYn());
        }
        if (fgkUs1.ivfTYNl() == u080f2 && fgkUs1.osx7Pl0E() == u080f2) {
            return new TEyEX(fgkUs1, PGzD6265.MY3jR.oZ7qYn());
        }
        throw new AssertionError();
    }

    public static <K> TEyEX createWithDummyValues(FgkUs1 fgkUs1) {
        U080F u080fIvfTYNl = fgkUs1.ivfTYNl();
        U080F u080f = U080F.STRONG;
        if (u080fIvfTYNl == u080f && fgkUs1.osx7Pl0E() == u080f) {
            return new TEyEX(fgkUs1, VI3TfJlk.MY3jR.oZ7qYn());
        }
        U080F u080fIvfTYNl2 = fgkUs1.ivfTYNl();
        U080F u080f2 = U080F.WEAK;
        if (u080fIvfTYNl2 == u080f2 && fgkUs1.osx7Pl0E() == u080f) {
            return new TEyEX(fgkUs1, H8UuVVi.MY3jR.oZ7qYn());
        }
        if (fgkUs1.osx7Pl0E() == u080f2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    public static <K, V, E extends HicDZW> GMtmhHQ unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (VVpVRy vVpVRy : this.segments) {
            vVpVRy.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        VVpVRy[] vVpVRyArr = this.segments;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = vVpVRyArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                VVpVRy vVpVRy = vVpVRyArr[r10];
                int i11 = vVpVRy.count;
                AtomicReferenceArray<HicDZW> atomicReferenceArray = vVpVRy.table;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    HicDZW hicDZWEszJ2B0a = atomicReferenceArray.get(r13);
                    while (hicDZWEszJ2B0a != null) {
                        Object liveValue = vVpVRy.getLiveValue(hicDZWEszJ2B0a);
                        boolean z11 = z10;
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                        hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a();
                        z10 = z11;
                    }
                }
                j11 += (long) vVpVRy.modCount;
                z10 = z10;
            }
            boolean z12 = z10;
            if (j11 == j10) {
                return z12;
            }
            i10++;
            j10 = j11;
            z10 = z12;
        }
        return z10;
    }

    public HicDZW copyEntry(HicDZW hicDZW, HicDZW hicDZW2) {
        return segmentFor(hicDZW.eLbhX59K()).copyEntry(hicDZW, hicDZW2);
    }

    public VVpVRy createSegment(int i10) {
        return this.entryHelper.eszJ2B0a(this, i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        this.entrySet = w7Cnq5;
        return w7Cnq5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public HicDZW getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).getEntry(obj, iHash);
    }

    public Object getLiveValue(HicDZW hicDZW) {
        if (hicDZW.getKey() == null) {
            return null;
        }
        return hicDZW.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        VVpVRy[] vVpVRyArr = this.segments;
        long j10 = 0;
        for (int i10 = 0; i10 < vVpVRyArr.length; i10++) {
            if (vVpVRyArr[i10].count != 0) {
                return false;
            }
            j10 += (long) vVpVRyArr[i10].modCount;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < vVpVRyArr.length; i11++) {
            if (vVpVRyArr[i11].count != 0) {
                return false;
            }
            j10 -= (long) vVpVRyArr[i11].modCount;
        }
        return j10 == 0;
    }

    public boolean isLiveForTesting(HicDZW hicDZW) {
        return segmentFor(hicDZW.eLbhX59K()).getLiveValueForTesting(hicDZW) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Bv3FS bv3FS = new Bv3FS();
        this.keySet = bv3FS;
        return bv3FS;
    }

    public U080F keyStrength() {
        return this.entryHelper.eLbhX59K();
    }

    public final VVpVRy[] newSegmentArray(int i10) {
        return new VVpVRy[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<Object, Object> map) {
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, true);
    }

    public void reclaimKey(HicDZW hicDZW) {
        int iELbhX59K = hicDZW.eLbhX59K();
        segmentFor(iELbhX59K).reclaimKey(hicDZW, iELbhX59K);
    }

    public void reclaimValue(GMtmhHQ gMtmhHQ) {
        HicDZW hicDZWEszJ2B0a = gMtmhHQ.eszJ2B0a();
        int iELbhX59K = hicDZWEszJ2B0a.eLbhX59K();
        segmentFor(iELbhX59K).reclaimValue(hicDZWEszJ2B0a.getKey(), iELbhX59K, gMtmhHQ);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj3);
        if (obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2, obj3);
    }

    public VVpVRy segmentFor(int i10) {
        return this.segments[(i10 >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (VVpVRy vVpVRy : this.segments) {
            j10 += (long) vVpVRy.count;
        }
        return com.google.common.primitives.LNd998w.rjljd6i(j10);
    }

    public com.google.common.base.XbU7b valueEquivalence() {
        return this.entryHelper.ivfTYNl().defaultEquivalence();
    }

    public U080F valueStrength() {
        return this.entryHelper.ivfTYNl();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        XR9Xco xR9Xco = new XR9Xco();
        this.values = xR9Xco;
        return xR9Xco;
    }

    public Object writeReplace() {
        return new SFMiYa(this.entryHelper.eLbhX59K(), this.entryHelper.ivfTYNl(), this.keyEquivalence, this.entryHelper.ivfTYNl().defaultEquivalence(), this.concurrencyLevel, this);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends C7hy1o implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<Object, Object> delegate;
        final com.google.common.base.XbU7b keyEquivalence;
        final U080F keyStrength;
        final com.google.common.base.XbU7b valueEquivalence;
        final U080F valueStrength;

        public AAnYcst(U080F u080f, U080F u080f2, com.google.common.base.XbU7b xbU7b, com.google.common.base.XbU7b xbU7b2, int i10, ConcurrentMap<Object, Object> concurrentMap) {
            this.keyStrength = u080f;
            this.valueStrength = u080f2;
            this.keyEquivalence = xbU7b;
            this.valueEquivalence = xbU7b2;
            this.concurrencyLevel = i10;
            this.delegate = concurrentMap;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put(object, objectInputStream.readObject());
            }
        }

        public FgkUs1 readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            return new FgkUs1().dUI84(objectInputStream.readInt()).zPJpxWz(this.keyStrength).qLLw0g(this.valueStrength).oZ7qYn(this.keyEquivalence).eszJ2B0a(this.concurrencyLevel);
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<Object, Object> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        @Override // com.google.common.collect.MNBnd, com.google.common.collect.XaeRKn
        public ConcurrentMap<Object, Object> delegate() {
            return this.delegate;
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(obj);
        com.google.common.base.O5Z56VT6.uYRSwDm(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements GMtmhHQ {
        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public /* bridge */ /* synthetic */ GMtmhHQ aXYSYCVY(ReferenceQueue referenceQueue, HicDZW hicDZW) {
            android.support.v4.media.MY3jR.eszJ2B0a(hicDZW);
            return eLbhX59K(referenceQueue, null);
        }

        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public /* bridge */ /* synthetic */ HicDZW eszJ2B0a() {
            zDWsfFRp();
            return null;
        }

        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public Object get() {
            return null;
        }

        public N1vNRFSd zDWsfFRp() {
            return null;
        }

        @Override // com.google.common.collect.TEyEX.GMtmhHQ
        public void clear() {
        }

        public GMtmhHQ eLbhX59K(ReferenceQueue referenceQueue, N1vNRFSd n1vNRFSd) {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class VVpVRy extends ReentrantLock {
        volatile int count;
        final TEyEX map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<HicDZW> table;
        int threshold;

        public VVpVRy(TEyEX tEyEX, int i10) {
            this.map = tEyEX;
            initTable(newEntryArray(i10));
        }

        public static <K, V, E extends HicDZW> boolean isCollected(E e10) {
            return e10.getValue() == null;
        }

        public abstract HicDZW castForTesting(HicDZW hicDZW);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public boolean clearValueForTesting(Object obj, int i10, GMtmhHQ gMtmhHQ) {
            lock();
            try {
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (((ItX6BnZf) hicDZWEszJ2B0a).aXYSYCVY() != gMtmhHQ) {
                            return false;
                        }
                        atomicReferenceArray.set(length, removeFromChain(hicDZW, hicDZWEszJ2B0a));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.count == 0) {
                    return false;
                }
                HicDZW liveEntry = getLiveEntry(obj, i10);
                if (liveEntry != null && liveEntry.getValue() != null) {
                    z10 = true;
                }
                return z10;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        for (HicDZW hicDZWEszJ2B0a = atomicReferenceArray.get(i10); hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                            Object liveValue = getLiveValue(hicDZWEszJ2B0a);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public HicDZW copyEntry(HicDZW hicDZW, HicDZW hicDZW2) {
            return this.map.entryHelper.zDWsfFRp(self(), hicDZW, hicDZW2);
        }

        public HicDZW copyForTesting(HicDZW hicDZW, HicDZW hicDZW2) {
            return this.map.entryHelper.zDWsfFRp(self(), castForTesting(hicDZW), castForTesting(hicDZW2));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<Object> referenceQueue) {
            int i10 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.map.reclaimKey((HicDZW) objPoll);
                i10++;
            } while (i10 != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<Object> referenceQueue) {
            int i10 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.map.reclaimValue((GMtmhHQ) objPoll);
                i10++;
            } while (i10 != 16);
        }

        public void expand() {
            AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= TEyEX.MAXIMUM_CAPACITY) {
                return;
            }
            int i10 = this.count;
            AtomicReferenceArray<HicDZW> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                HicDZW hicDZWEszJ2B0a = atomicReferenceArray.get(i11);
                if (hicDZWEszJ2B0a != null) {
                    HicDZW hicDZWEszJ2B0a2 = hicDZWEszJ2B0a.eszJ2B0a();
                    int iELbhX59K = hicDZWEszJ2B0a.eLbhX59K() & length2;
                    if (hicDZWEszJ2B0a2 == null) {
                        atomicReferenceArrayNewEntryArray.set(iELbhX59K, hicDZWEszJ2B0a);
                    } else {
                        HicDZW hicDZW = hicDZWEszJ2B0a;
                        while (hicDZWEszJ2B0a2 != null) {
                            int iELbhX59K2 = hicDZWEszJ2B0a2.eLbhX59K() & length2;
                            if (iELbhX59K2 != iELbhX59K) {
                                hicDZW = hicDZWEszJ2B0a2;
                                iELbhX59K = iELbhX59K2;
                            }
                            hicDZWEszJ2B0a2 = hicDZWEszJ2B0a2.eszJ2B0a();
                        }
                        atomicReferenceArrayNewEntryArray.set(iELbhX59K, hicDZW);
                        while (hicDZWEszJ2B0a != hicDZW) {
                            int iELbhX59K3 = hicDZWEszJ2B0a.eLbhX59K() & length2;
                            HicDZW hicDZWCopyEntry = copyEntry(hicDZWEszJ2B0a, atomicReferenceArrayNewEntryArray.get(iELbhX59K3));
                            if (hicDZWCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(iELbhX59K3, hicDZWCopyEntry);
                            } else {
                                i10--;
                            }
                            hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i10;
        }

        public Object get(Object obj, int i10) {
            try {
                HicDZW liveEntry = getLiveEntry(obj, i10);
                if (liveEntry == null) {
                    return null;
                }
                Object value = liveEntry.getValue();
                if (value == null) {
                    tryDrainReferenceQueues();
                }
                return value;
            } finally {
                postReadCleanup();
            }
        }

        public HicDZW getEntry(Object obj, int i10) {
            if (this.count == 0) {
                return null;
            }
            for (HicDZW first = getFirst(i10); first != null; first = first.eszJ2B0a()) {
                if (first.eLbhX59K() == i10) {
                    Object key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        public HicDZW getFirst(int i10) {
            AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i10 & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public HicDZW getLiveEntry(Object obj, int i10) {
            return getEntry(obj, i10);
        }

        public Object getLiveValue(HicDZW hicDZW) {
            if (hicDZW.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            Object value = hicDZW.getValue();
            if (value != null) {
                return value;
            }
            tryDrainReferenceQueues();
            return null;
        }

        public Object getLiveValueForTesting(HicDZW hicDZW) {
            return getLiveValue(castForTesting(hicDZW));
        }

        public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public GMtmhHQ getWeakValueReferenceForTesting(HicDZW hicDZW) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<HicDZW> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public AtomicReferenceArray<HicDZW> newEntryArray(int i10) {
            return new AtomicReferenceArray<>(i10);
        }

        public HicDZW newEntryForTesting(Object obj, int i10, HicDZW hicDZW) {
            return this.map.entryHelper.osx7Pl0E(self(), obj, i10, castForTesting(hicDZW));
        }

        public GMtmhHQ newWeakValueReferenceForTesting(HicDZW hicDZW, Object obj) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public Object put(Object obj, int i10, Object obj2, boolean z10) {
            lock();
            try {
                preWriteCleanup();
                int i11 = this.count + 1;
                if (i11 > this.threshold) {
                    expand();
                    i11 = this.count + 1;
                }
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = hicDZWEszJ2B0a.getValue();
                        if (value == null) {
                            this.modCount++;
                            setValue(hicDZWEszJ2B0a, obj2);
                            this.count = this.count;
                            return null;
                        }
                        if (z10) {
                            return value;
                        }
                        this.modCount++;
                        setValue(hicDZWEszJ2B0a, obj2);
                        return value;
                    }
                }
                this.modCount++;
                HicDZW hicDZWOsx7Pl0E = this.map.entryHelper.osx7Pl0E(self(), obj, i10, hicDZW);
                setValue(hicDZWOsx7Pl0E, obj2);
                atomicReferenceArray.set(length, hicDZWOsx7Pl0E);
                this.count = i11;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean reclaimKey(HicDZW hicDZW, int i10) {
            lock();
            try {
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = i10 & (atomicReferenceArray.length() - 1);
                HicDZW hicDZW2 = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW2; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    if (hicDZWEszJ2B0a == hicDZW) {
                        this.modCount++;
                        HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW2, hicDZWEszJ2B0a);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(Object obj, int i10, GMtmhHQ gMtmhHQ) {
            lock();
            try {
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (((ItX6BnZf) hicDZWEszJ2B0a).aXYSYCVY() != gMtmhHQ) {
                            return false;
                        }
                        this.modCount++;
                        HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW, hicDZWEszJ2B0a);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                        this.count = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public Object remove(Object obj, int i10) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = hicDZWEszJ2B0a.getValue();
                        if (value == null && !isCollected(hicDZWEszJ2B0a)) {
                            return null;
                        }
                        this.modCount++;
                        HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW, hicDZWEszJ2B0a);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                        this.count = i11;
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(HicDZW hicDZW) {
            int iELbhX59K = hicDZW.eLbhX59K();
            AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
            int length = iELbhX59K & (atomicReferenceArray.length() - 1);
            HicDZW hicDZW2 = atomicReferenceArray.get(length);
            for (HicDZW hicDZWEszJ2B0a = hicDZW2; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                if (hicDZWEszJ2B0a == hicDZW) {
                    this.modCount++;
                    HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW2, hicDZWEszJ2B0a);
                    int i10 = this.count - 1;
                    atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                    this.count = i10;
                    return true;
                }
            }
            return false;
        }

        public HicDZW removeFromChain(HicDZW hicDZW, HicDZW hicDZW2) {
            int i10 = this.count;
            HicDZW hicDZWEszJ2B0a = hicDZW2.eszJ2B0a();
            while (hicDZW != hicDZW2) {
                HicDZW hicDZWCopyEntry = copyEntry(hicDZW, hicDZWEszJ2B0a);
                if (hicDZWCopyEntry != null) {
                    hicDZWEszJ2B0a = hicDZWCopyEntry;
                } else {
                    i10--;
                }
                hicDZW = hicDZW.eszJ2B0a();
            }
            this.count = i10;
            return hicDZWEszJ2B0a;
        }

        public HicDZW removeFromChainForTesting(HicDZW hicDZW, HicDZW hicDZW2) {
            return removeFromChain(castForTesting(hicDZW), castForTesting(hicDZW2));
        }

        public boolean removeTableEntryForTesting(HicDZW hicDZW) {
            return removeEntryForTesting(castForTesting(hicDZW));
        }

        public boolean replace(Object obj, int i10, Object obj2, Object obj3) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = hicDZWEszJ2B0a.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(obj2, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(hicDZWEszJ2B0a, obj3);
                            return true;
                        }
                        if (isCollected(hicDZWEszJ2B0a)) {
                            this.modCount++;
                            HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW, hicDZWEszJ2B0a);
                            int i11 = this.count - 1;
                            atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                            this.count = i11;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract VVpVRy self();

        public void setTableEntryForTesting(int i10, HicDZW hicDZW) {
            this.table.set(i10, castForTesting(hicDZW));
        }

        public void setValue(HicDZW hicDZW, Object obj) {
            this.map.entryHelper.aXYSYCVY(self(), hicDZW, obj);
        }

        public void setValueForTesting(HicDZW hicDZW, Object obj) {
            this.map.entryHelper.aXYSYCVY(self(), castForTesting(hicDZW), obj);
        }

        public void setWeakValueReferenceForTesting(HicDZW hicDZW, GMtmhHQ gMtmhHQ) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public boolean remove(Object obj, int i10, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                HicDZW hicDZWEszJ2B0a = hicDZW;
                while (true) {
                    boolean z10 = false;
                    if (hicDZWEszJ2B0a == null) {
                        return false;
                    }
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (this.map.valueEquivalence().equivalent(obj2, hicDZWEszJ2B0a.getValue())) {
                            z10 = true;
                        } else if (!isCollected(hicDZWEszJ2B0a)) {
                            return false;
                        }
                        this.modCount++;
                        HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW, hicDZWEszJ2B0a);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                        this.count = i11;
                        return z10;
                    }
                    hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a();
                }
            } finally {
                unlock();
            }
        }

        public Object replace(Object obj, int i10, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<HicDZW> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                HicDZW hicDZW = atomicReferenceArray.get(length);
                for (HicDZW hicDZWEszJ2B0a = hicDZW; hicDZWEszJ2B0a != null; hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a()) {
                    Object key = hicDZWEszJ2B0a.getKey();
                    if (hicDZWEszJ2B0a.eLbhX59K() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = hicDZWEszJ2B0a.getValue();
                        if (value == null) {
                            if (isCollected(hicDZWEszJ2B0a)) {
                                this.modCount++;
                                HicDZW hicDZWRemoveFromChain = removeFromChain(hicDZW, hicDZWEszJ2B0a);
                                int i11 = this.count - 1;
                                atomicReferenceArray.set(length, hicDZWRemoveFromChain);
                                this.count = i11;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(hicDZWEszJ2B0a, obj2);
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }
}
