package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IGmZk {
    final boolean supportsFastOffset;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IGmZk implements Serializable {
        private static final long serialVersionUID = 0;
        private static final AAnYcst INSTANCE = new AAnYcst();
        private static final BigInteger MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
        private static final BigInteger MAX_LONG = BigInteger.valueOf(LongCompanionObject.MAX_VALUE);

        public AAnYcst() {
            super(true);
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }

        @Override // com.google.common.collect.IGmZk
        public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
            return bigInteger2.subtract(bigInteger).max(MIN_LONG).min(MAX_LONG).longValue();
        }

        @Override // com.google.common.collect.IGmZk
        public BigInteger next(BigInteger bigInteger) {
            return bigInteger.add(BigInteger.ONE);
        }

        @Override // com.google.common.collect.IGmZk
        public BigInteger offset(BigInteger bigInteger, long j10) {
            Wg91SLQ.eLbhX59K(j10, "distance");
            return bigInteger.add(BigInteger.valueOf(j10));
        }

        @Override // com.google.common.collect.IGmZk
        public BigInteger previous(BigInteger bigInteger) {
            return bigInteger.subtract(BigInteger.ONE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends IGmZk implements Serializable {
        private static final LNd998w INSTANCE = new LNd998w();
        private static final long serialVersionUID = 0;

        public LNd998w() {
            super(true);
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }

        @Override // com.google.common.collect.IGmZk
        public long distance(Long l10, Long l11) {
            long jLongValue = l11.longValue() - l10.longValue();
            if (l11.longValue() > l10.longValue() && jLongValue < 0) {
                return LongCompanionObject.MAX_VALUE;
            }
            if (l11.longValue() >= l10.longValue() || jLongValue <= 0) {
                return jLongValue;
            }
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.IGmZk
        public Long maxValue() {
            return Long.valueOf(LongCompanionObject.MAX_VALUE);
        }

        @Override // com.google.common.collect.IGmZk
        public Long minValue() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.IGmZk
        public Long next(Long l10) {
            long jLongValue = l10.longValue();
            if (jLongValue == LongCompanionObject.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        @Override // com.google.common.collect.IGmZk
        public Long offset(Long l10, long j10) {
            Wg91SLQ.eLbhX59K(j10, "distance");
            long jLongValue = l10.longValue() + j10;
            if (jLongValue < 0) {
                com.google.common.base.O5Z56VT6.ivfTYNl(l10.longValue() < 0, "overflow");
            }
            return Long.valueOf(jLongValue);
        }

        @Override // com.google.common.collect.IGmZk
        public Long previous(Long l10) {
            long jLongValue = l10.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends IGmZk implements Serializable {
        private static final RFQ3AA8 INSTANCE = new RFQ3AA8();
        private static final long serialVersionUID = 0;

        public RFQ3AA8() {
            super(true);
        }

        private Object readResolve() {
            return INSTANCE;
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }

        @Override // com.google.common.collect.IGmZk
        public long distance(Integer num, Integer num2) {
            return ((long) num2.intValue()) - ((long) num.intValue());
        }

        @Override // com.google.common.collect.IGmZk
        public Integer maxValue() {
            return Integer.valueOf(IntCompanionObject.MAX_VALUE);
        }

        @Override // com.google.common.collect.IGmZk
        public Integer minValue() {
            return Integer.MIN_VALUE;
        }

        @Override // com.google.common.collect.IGmZk
        public Integer next(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        @Override // com.google.common.collect.IGmZk
        public Integer offset(Integer num, long j10) {
            Wg91SLQ.eLbhX59K(j10, "distance");
            return Integer.valueOf(com.google.common.primitives.LNd998w.zDWsfFRp(num.longValue() + j10));
        }

        @Override // com.google.common.collect.IGmZk
        public Integer previous(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }
    }

    public static IGmZk bigIntegers() {
        return AAnYcst.INSTANCE;
    }

    public static IGmZk integers() {
        return RFQ3AA8.INSTANCE;
    }

    public static IGmZk longs() {
        return LNd998w.INSTANCE;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j10);

    public abstract Comparable previous(Comparable comparable);

    public IGmZk() {
        this(false);
    }

    public IGmZk(boolean z10) {
        this.supportsFastOffset = z10;
    }
}
