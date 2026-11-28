package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class WK4bFH extends AbstractMap {
    public Map fdmP9GD;
    public Map gmzPK;
    public Object[] njNibPNp;
    public int vo5p9AUA;
    public volatile C0PPI xINpNt2d;
    public boolean zYD7SXW6;

    public /* synthetic */ WK4bFH(QKCGraM qKCGraM) {
        Map map = Collections.EMPTY_MAP;
        this.gmzPK = map;
        this.fdmP9GD = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        oyaOvpOs();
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
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return rJCQt16(comparable) >= 0 || this.gmzPK.containsKey(comparable);
    }

    public final int dUI84() {
        return this.vo5p9AUA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new C0PPI(this, null);
        }
        return this.xINpNt2d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WK4bFH)) {
            return super.equals(obj);
        }
        WK4bFH wK4bFH = (WK4bFH) obj;
        int size = size();
        if (size != wK4bFH.size()) {
            return false;
        }
        int i10 = this.vo5p9AUA;
        if (i10 != wK4bFH.vo5p9AUA) {
            return entrySet().equals(wK4bFH.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!qLLw0g(i11).equals(wK4bFH.qLLw0g(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.gmzPK.equals(wK4bFH.gmzPK);
        }
        return true;
    }

    public void eszJ2B0a() {
        if (this.zYD7SXW6) {
            return;
        }
        this.gmzPK = this.gmzPK.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.gmzPK);
        this.fdmP9GD = this.fdmP9GD.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.fdmP9GD);
        this.zYD7SXW6 = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iRJCQt16 = rJCQt16(comparable);
        return iRJCQt16 >= 0 ? ((Mxizm49z) this.njNibPNp[iRJCQt16]).getValue() : this.gmzPK.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.vo5p9AUA;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.njNibPNp[i11].hashCode();
        }
        return this.gmzPK.size() > 0 ? iHashCode + this.gmzPK.hashCode() : iHashCode;
    }

    public final Object jAM6dcNA(int i10) {
        oyaOvpOs();
        Object value = ((Mxizm49z) this.njNibPNp[i10]).getValue();
        Object[] objArr = this.njNibPNp;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.vo5p9AUA - i10) - 1);
        this.vo5p9AUA--;
        if (!this.gmzPK.isEmpty()) {
            Iterator it2 = rtsRj().entrySet().iterator();
            Object[] objArr2 = this.njNibPNp;
            int i11 = this.vo5p9AUA;
            Map.Entry entry = (Map.Entry) it2.next();
            objArr2[i11] = new Mxizm49z(this, (Comparable) entry.getKey(), entry.getValue());
            this.vo5p9AUA++;
            it2.remove();
        }
        return value;
    }

    public final Iterable oZ7qYn() {
        return this.gmzPK.isEmpty() ? Collections.EMPTY_SET : this.gmzPK.entrySet();
    }

    public final void oyaOvpOs() {
        if (this.zYD7SXW6) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry qLLw0g(int i10) {
        if (i10 < this.vo5p9AUA) {
            return (Mxizm49z) this.njNibPNp[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    public final int rJCQt16(Comparable comparable) {
        int i10 = this.vo5p9AUA;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((Mxizm49z) this.njNibPNp[i11]).eszJ2B0a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((Mxizm49z) this.njNibPNp[i13]).eszJ2B0a());
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        oyaOvpOs();
        Comparable comparable = (Comparable) obj;
        int iRJCQt16 = rJCQt16(comparable);
        if (iRJCQt16 >= 0) {
            return jAM6dcNA(iRJCQt16);
        }
        if (this.gmzPK.isEmpty()) {
            return null;
        }
        return this.gmzPK.remove(comparable);
    }

    public final SortedMap rtsRj() {
        oyaOvpOs();
        if (this.gmzPK.isEmpty() && !(this.gmzPK instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.gmzPK = treeMap;
            this.fdmP9GD = treeMap.descendingMap();
        }
        return (SortedMap) this.gmzPK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.vo5p9AUA + this.gmzPK.size();
    }

    public final boolean uYRSwDm() {
        return this.zYD7SXW6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        oyaOvpOs();
        int iRJCQt16 = rJCQt16(comparable);
        if (iRJCQt16 >= 0) {
            return ((Mxizm49z) this.njNibPNp[iRJCQt16]).setValue(obj);
        }
        oyaOvpOs();
        if (this.njNibPNp == null) {
            this.njNibPNp = new Object[16];
        }
        int i10 = -(iRJCQt16 + 1);
        if (i10 >= 16) {
            return rtsRj().put(comparable, obj);
        }
        if (this.vo5p9AUA == 16) {
            Mxizm49z mxizm49z = (Mxizm49z) this.njNibPNp[15];
            this.vo5p9AUA = 15;
            rtsRj().put(mxizm49z.eszJ2B0a(), mxizm49z.getValue());
        }
        Object[] objArr = this.njNibPNp;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.njNibPNp[i10] = new Mxizm49z(this, comparable, obj);
        this.vo5p9AUA++;
        return null;
    }
}
