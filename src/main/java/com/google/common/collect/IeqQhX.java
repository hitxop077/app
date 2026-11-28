package com.google.common.collect;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IeqQhX {
    public static int aXYSYCVY(List list, com.google.common.base.GU39Hcg gU39Hcg, Object obj, Comparator comparator, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        return eLbhX59K(XVd5q.q1ORKN(list, gU39Hcg), obj, comparator, rfq3aa8, aAnYcst);
    }

    public static int eLbhX59K(List list, Object obj, Comparator comparator, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        com.google.common.base.O5Z56VT6.uYRSwDm(list);
        com.google.common.base.O5Z56VT6.uYRSwDm(rfq3aa8);
        com.google.common.base.O5Z56VT6.uYRSwDm(aAnYcst);
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iCompare = comparator.compare(obj, list.get(i11));
            if (iCompare < 0) {
                size = i11 - 1;
            } else {
                if (iCompare <= 0) {
                    return i10 + rfq3aa8.resultIndex(comparator, obj, list.subList(i10, size + 1), i11 - i10);
                }
                i10 = i11 + 1;
            }
        }
        return aAnYcst.resultIndex(i10);
    }

    public static int eszJ2B0a(List list, com.google.common.base.GU39Hcg gU39Hcg, Comparable comparable, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        return aXYSYCVY(list, gU39Hcg, comparable, TYys0Y.natural(), rfq3aa8, aAnYcst);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static final AAnYcst NEXT_LOWER = new MY3jR("NEXT_LOWER", 0);
        public static final AAnYcst NEXT_HIGHER = new C0867AAnYcst("NEXT_HIGHER", 1);
        public static final AAnYcst INVERTED_INSERTION_INDEX = new RFQ3AA8("INVERTED_INSERTION_INDEX", 2);
        private static final /* synthetic */ AAnYcst[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends AAnYcst {
            public MY3jR(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.AAnYcst
            public int resultIndex(int i10) {
                return i10 - 1;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum RFQ3AA8 extends AAnYcst {
            public RFQ3AA8(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.AAnYcst
            public int resultIndex(int i10) {
                return ~i10;
            }
        }

        private static /* synthetic */ AAnYcst[] $values() {
            return new AAnYcst[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
        }

        private AAnYcst(String str, int i10) {
            super(str, i10);
        }

        public static AAnYcst valueOf(String str) {
            return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
        }

        public static AAnYcst[] values() {
            return (AAnYcst[]) $VALUES.clone();
        }

        public abstract int resultIndex(int i10);

        /* JADX INFO: renamed from: com.google.common.collect.IeqQhX$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final enum C0867AAnYcst extends AAnYcst {
            public C0867AAnYcst(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.AAnYcst
            public int resultIndex(int i10) {
                return i10;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public static final RFQ3AA8 ANY_PRESENT = new MY3jR("ANY_PRESENT", 0);
        public static final RFQ3AA8 LAST_PRESENT = new AAnYcst("LAST_PRESENT", 1);
        public static final RFQ3AA8 FIRST_PRESENT = new C0868RFQ3AA8("FIRST_PRESENT", 2);
        public static final RFQ3AA8 FIRST_AFTER = new LNd998w("FIRST_AFTER", 3);
        public static final RFQ3AA8 LAST_BEFORE = new N1vNRFSd("LAST_BEFORE", 4);
        private static final /* synthetic */ RFQ3AA8[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends RFQ3AA8 {
            public AAnYcst(String str, int i10) {
                super(str, i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.IeqQhX.RFQ3AA8
            public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
                int size = list.size() - 1;
                while (i10 < size) {
                    int i11 = ((i10 + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i11), e10) > 0) {
                        size = i11 - 1;
                    } else {
                        i10 = i11;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum LNd998w extends RFQ3AA8 {
            public LNd998w(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.RFQ3AA8
            public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
                return RFQ3AA8.LAST_PRESENT.resultIndex(comparator, e10, list, i10) + 1;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum N1vNRFSd extends RFQ3AA8 {
            public N1vNRFSd(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.RFQ3AA8
            public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
                return RFQ3AA8.FIRST_PRESENT.resultIndex(comparator, e10, list, i10) - 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.IeqQhX$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final enum C0868RFQ3AA8 extends RFQ3AA8 {
            public C0868RFQ3AA8(String str, int i10) {
                super(str, i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.IeqQhX.RFQ3AA8
            public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = (i11 + i10) >>> 1;
                    if (comparator.compare(list.get(i12), e10) < 0) {
                        i11 = i12 + 1;
                    } else {
                        i10 = i12;
                    }
                }
                return i11;
            }
        }

        private static /* synthetic */ RFQ3AA8[] $values() {
            return new RFQ3AA8[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
        }

        private RFQ3AA8(String str, int i10) {
            super(str, i10);
        }

        public static RFQ3AA8 valueOf(String str) {
            return (RFQ3AA8) Enum.valueOf(RFQ3AA8.class, str);
        }

        public static RFQ3AA8[] values() {
            return (RFQ3AA8[]) $VALUES.clone();
        }

        public abstract <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10);

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends RFQ3AA8 {
            public MY3jR(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.collect.IeqQhX.RFQ3AA8
            public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
                return i10;
            }
        }
    }
}
