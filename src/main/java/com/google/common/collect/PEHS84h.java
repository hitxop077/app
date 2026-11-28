package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PEHS84h extends QeEV5ji {
    private static final byte ABSENT = -1;
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 128;
    static final QeEV5ji EMPTY = new PEHS84h(null, new Object[0], 0);
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 32768;
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;
    private final transient Object hashTable;
    private final transient int size;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GAJbYy {
        private final transient UhFXwfhx list;
        private final transient QeEV5ji map;

        public AAnYcst(QeEV5ji qeEV5ji, UhFXwfhx uhFXwfhx) {
            this.map = qeEV5ji;
            this.list = uhFXwfhx;
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public UhFXwfhx asList() {
            return this.list;
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return this.map.get(obj) != null;
        }

        @Override // com.google.common.collect.Wl27nX2
        public int copyIntoArray(Object[] objArr, int i10) {
            return asList().copyIntoArray(objArr, i10);
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return asList().iterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends GAJbYy {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int keyOffset;
        private final transient QeEV5ji map;
        private final transient int size;

        /* JADX INFO: renamed from: com.google.common.collect.PEHS84h$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0873MY3jR extends UhFXwfhx {
            public C0873MY3jR() {
            }

            @Override // com.google.common.collect.Wl27nX2
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return MY3jR.this.size;
            }

            @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // java.util.List
            public Map.Entry<Object, Object> get(int i10) {
                com.google.common.base.O5Z56VT6.q1ORKN(i10, MY3jR.this.size);
                int i11 = i10 * 2;
                Object obj = MY3jR.this.alternatingKeysAndValues[MY3jR.this.keyOffset + i11];
                Objects.requireNonNull(obj);
                Object obj2 = MY3jR.this.alternatingKeysAndValues[i11 + (MY3jR.this.keyOffset ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
        }

        public MY3jR(QeEV5ji qeEV5ji, Object[] objArr, int i10, int i11) {
            this.map = qeEV5ji;
            this.alternatingKeysAndValues = objArr;
            this.keyOffset = i10;
            this.size = i11;
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.map.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.Wl27nX2
        public int copyIntoArray(Object[] objArr, int i10) {
            return asList().copyIntoArray(objArr, i10);
        }

        @Override // com.google.common.collect.GAJbYy
        public UhFXwfhx createAsList() {
            return new C0873MY3jR();
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return asList().iterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends UhFXwfhx {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        public RFQ3AA8(Object[] objArr, int i10, int i11) {
            this.alternatingKeysAndValues = objArr;
            this.offset = i10;
            this.size = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, this.size);
            Object obj = this.alternatingKeysAndValues[(i10 * 2) + this.offset];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    private PEHS84h(Object obj, Object[] objArr, int i10) {
        this.hashTable = obj;
        this.alternatingKeysAndValues = objArr;
        this.size = i10;
    }

    public static <K, V> PEHS84h create(int i10, Object[] objArr) {
        return create(i10, objArr, null);
    }

    private static Object createHashTable(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        QeEV5ji.AAnYcst.MY3jR mY3jR = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            Wg91SLQ.eszJ2B0a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                Wg91SLQ.eszJ2B0a(obj3, obj4);
                int iAXYSYCVY = B7jyquGm.aXYSYCVY(obj3.hashCode());
                while (true) {
                    int i20 = iAXYSYCVY & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        mY3jR = new QeEV5ji.AAnYcst.MY3jR(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iAXYSYCVY = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), mY3jR};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                Wg91SLQ.eszJ2B0a(obj6, obj7);
                int iAXYSYCVY2 = B7jyquGm.aXYSYCVY(obj6.hashCode());
                while (true) {
                    int i27 = iAXYSYCVY2 & i15;
                    int i28 = sArr[i27] & SHORT_MASK;
                    if (i28 == SHORT_MASK) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        mY3jR = new QeEV5ji.AAnYcst.MY3jR(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iAXYSYCVY2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), mY3jR};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            Wg91SLQ.eszJ2B0a(obj9, obj10);
            int iAXYSYCVY3 = B7jyquGm.aXYSYCVY(obj9.hashCode());
            while (true) {
                int i34 = iAXYSYCVY3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    mY3jR = new QeEV5ji.AAnYcst.MY3jR(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iAXYSYCVY3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = mY3jR;
        return objArr2;
    }

    public static Object createHashTableOrThrow(Object[] objArr, int i10, int i11, int i12) {
        Object objCreateHashTable = createHashTable(objArr, i10, i11, i12);
        if (objCreateHashTable instanceof Object[]) {
            throw ((QeEV5ji.AAnYcst.MY3jR) ((Object[]) objCreateHashTable)[2]).eszJ2B0a();
        }
        return objCreateHashTable;
    }

    @Override // com.google.common.collect.QeEV5ji
    public GAJbYy createEntrySet() {
        return new MY3jR(this, this.alternatingKeysAndValues, 0, this.size);
    }

    @Override // com.google.common.collect.QeEV5ji
    public GAJbYy createKeySet() {
        return new AAnYcst(this, new RFQ3AA8(this.alternatingKeysAndValues, 0, this.size));
    }

    @Override // com.google.common.collect.QeEV5ji
    public Wl27nX2 createValues() {
        return new RFQ3AA8(this.alternatingKeysAndValues, 1, this.size);
    }

    @Override // com.google.common.collect.QeEV5ji, java.util.Map
    public Object get(Object obj) {
        Object obj2 = get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, obj);
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // com.google.common.collect.QeEV5ji
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.QeEV5ji
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static <K, V> PEHS84h create(int i10, Object[] objArr, QeEV5ji.AAnYcst aAnYcst) {
        if (i10 == 0) {
            return (PEHS84h) EMPTY;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            Wg91SLQ.eszJ2B0a(obj, obj2);
            return new PEHS84h(null, objArr, 1);
        }
        com.google.common.base.O5Z56VT6.mTWLV(i10, objArr.length >> 1);
        Object objCreateHashTable = createHashTable(objArr, i10, GAJbYy.chooseTableSize(i10), 0);
        if (objCreateHashTable instanceof Object[]) {
            Object[] objArr2 = (Object[]) objCreateHashTable;
            QeEV5ji.AAnYcst.MY3jR mY3jR = (QeEV5ji.AAnYcst.MY3jR) objArr2[2];
            if (aAnYcst == null) {
                throw mY3jR.eszJ2B0a();
            }
            aAnYcst.ivfTYNl = mY3jR;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objCreateHashTable = obj3;
            i10 = iIntValue;
        }
        return new PEHS84h(objCreateHashTable, objArr, i10);
    }

    public static Object get(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iAXYSYCVY = B7jyquGm.aXYSYCVY(obj2.hashCode());
            while (true) {
                int i12 = iAXYSYCVY & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iAXYSYCVY = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iAXYSYCVY2 = B7jyquGm.aXYSYCVY(obj2.hashCode());
            while (true) {
                int i14 = iAXYSYCVY2 & length2;
                int i15 = sArr[i14] & SHORT_MASK;
                if (i15 == SHORT_MASK) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iAXYSYCVY2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iAXYSYCVY3 = B7jyquGm.aXYSYCVY(obj2.hashCode());
            while (true) {
                int i16 = iAXYSYCVY3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iAXYSYCVY3 = i16 + 1;
            }
        }
    }
}
