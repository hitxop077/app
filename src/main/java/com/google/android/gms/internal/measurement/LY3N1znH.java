package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LY3N1znH extends AbstractMap {
    public Map fdmP9GD;
    public Map gmzPK;
    public Object[] njNibPNp;
    public int vo5p9AUA;
    public volatile RQTZZt00 xINpNt2d;
    public boolean zYD7SXW6;

    public final void bsO5Vo() {
        if (this.zYD7SXW6) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        bsO5Vo();
        if (this.vo5p9AUA != 0) {
            this.njNibPNp = null;
            this.vo5p9AUA = 0;
        }
        if (this.gmzPK.isEmpty()) {
            return;
        }
        this.gmzPK.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return dUI84(comparable) >= 0 || this.gmzPK.containsKey(comparable);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int dUI84(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int i13 = this.vo5p9AUA;
        int i14 = i13 - 1;
        if (i14 < 0) {
            i10 = 0;
            while (i10 <= i14) {
                i12 = (i10 + i14) / 2;
                iCompareTo = comparable.compareTo((Comparable) ((P79vkN) this.njNibPNp[i12]).getKey());
                if (iCompareTo < 0) {
                    i14 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo((Comparable) ((P79vkN) this.njNibPNp[i14]).getKey());
            if (iCompareTo2 > 0) {
                i11 = i13 + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i10 = 0;
                while (i10 <= i14) {
                    i12 = (i10 + i14) / 2;
                    iCompareTo = comparable.compareTo((Comparable) ((P79vkN) this.njNibPNp[i12]).getKey());
                    if (iCompareTo < 0) {
                        i14 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new RQTZZt00(this);
        }
        return this.xINpNt2d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LY3N1znH)) {
            return super.equals(obj);
        }
        LY3N1znH lY3N1znH = (LY3N1znH) obj;
        int size = size();
        if (size != lY3N1znH.size()) {
            return false;
        }
        int i10 = this.vo5p9AUA;
        if (i10 != lY3N1znH.vo5p9AUA) {
            return entrySet().equals(lY3N1znH.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!zPJpxWz(i11).equals(lY3N1znH.zPJpxWz(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.gmzPK.equals(lY3N1znH.gmzPK);
        }
        return true;
    }

    public final int eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iDUI84 = dUI84(comparable);
        return iDUI84 >= 0 ? ((P79vkN) this.njNibPNp[iDUI84]).getValue() : this.gmzPK.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int i10 = this.vo5p9AUA;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.njNibPNp[i11].hashCode();
        }
        return this.gmzPK.size() > 0 ? iHashCode + this.gmzPK.hashCode() : iHashCode;
    }

    public final SortedMap n84TFkA9() {
        bsO5Vo();
        if (this.gmzPK.isEmpty() && !(this.gmzPK instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.gmzPK = treeMap;
            this.fdmP9GD = treeMap.descendingMap();
        }
        return (SortedMap) this.gmzPK;
    }

    public final Object q1ORKN(int i10) {
        bsO5Vo();
        Object value = ((P79vkN) this.njNibPNp[i10]).getValue();
        Object[] objArr = this.njNibPNp;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.vo5p9AUA - i10) - 1);
        this.vo5p9AUA--;
        if (!this.gmzPK.isEmpty()) {
            Iterator it2 = n84TFkA9().entrySet().iterator();
            this.njNibPNp[this.vo5p9AUA] = new P79vkN(this, (Map.Entry) it2.next());
            this.vo5p9AUA++;
            it2.remove();
        }
        return value;
    }

    public final Iterable qLLw0g() {
        return this.gmzPK.isEmpty() ? Collections.EMPTY_SET : this.gmzPK.entrySet();
    }

    public void rJCQt16() {
        if (this.zYD7SXW6) {
            return;
        }
        this.gmzPK = this.gmzPK.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.gmzPK);
        this.fdmP9GD = this.fdmP9GD.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.fdmP9GD);
        this.zYD7SXW6 = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        bsO5Vo();
        Comparable comparable = (Comparable) obj;
        int iDUI84 = dUI84(comparable);
        if (iDUI84 >= 0) {
            return q1ORKN(iDUI84);
        }
        if (this.gmzPK.isEmpty()) {
            return null;
        }
        return this.gmzPK.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        bsO5Vo();
        int iDUI84 = dUI84(comparable);
        if (iDUI84 >= 0) {
            return ((P79vkN) this.njNibPNp[iDUI84]).setValue(obj);
        }
        bsO5Vo();
        if (this.njNibPNp == null) {
            this.njNibPNp = new Object[16];
        }
        int i10 = -(iDUI84 + 1);
        if (i10 >= 16) {
            return n84TFkA9().put(comparable, obj);
        }
        int i11 = this.vo5p9AUA;
        if (i11 == 16) {
            P79vkN p79vkN = (P79vkN) this.njNibPNp[15];
            this.vo5p9AUA = i11 - 1;
            n84TFkA9().put((Comparable) p79vkN.getKey(), p79vkN.getValue());
        }
        Object[] objArr = this.njNibPNp;
        System.arraycopy(objArr, i10, objArr, i10 + 1, (objArr.length - i10) - 1);
        this.njNibPNp[i10] = new P79vkN(this, comparable, obj);
        this.vo5p9AUA++;
        return null;
    }

    public final boolean rtsRj() {
        return this.zYD7SXW6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.vo5p9AUA + this.gmzPK.size();
    }

    public final Set yxejkub() {
        return new Fl8VXU(this);
    }

    public final Map.Entry zPJpxWz(int i10) {
        if (i10 < this.vo5p9AUA) {
            return (P79vkN) this.njNibPNp[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    public LY3N1znH() {
        Map map = Collections.EMPTY_MAP;
        this.gmzPK = map;
        this.fdmP9GD = map;
    }
}
