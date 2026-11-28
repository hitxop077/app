package Ha;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p269io.netty.util.internal.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR implements Ha.AAnYcst {
    public static final Object i2VlO = new Object();
    public final Iterable dNE3s;
    public int fdmP9GD;
    public int[] gmzPK;
    public int njNibPNp;
    public final Set pz7TsV;
    public final float vo5p9AUA;
    public final Set vskcqLTQ;
    public int xINpNt2d;
    public Object[] zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AbstractCollection {

        /* JADX INFO: renamed from: Ha.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0069MY3jR implements Iterator {
            public final W7Cnq5 njNibPNp;

            public C0069MY3jR() {
                this.njNibPNp = new W7Cnq5(MY3jR.this, null);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.njNibPNp.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return this.njNibPNp.next().value();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.njNibPNp.remove();
            }
        }

        public AAnYcst() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0069MY3jR();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MY3jR.this.xINpNt2d;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends AbstractSet {

        /* JADX INFO: renamed from: Ha.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0070MY3jR implements Iterator {
            public final Iterator njNibPNp;

            public C0070MY3jR() {
                this.njNibPNp = MY3jR.this.pz7TsV.iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Integer next() {
                return (Integer) ((Map.Entry) this.njNibPNp.next()).getKey();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.njNibPNp.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.njNibPNp.remove();
            }
        }

        public LNd998w() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MY3jR.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MY3jR.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C0070MY3jR();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return MY3jR.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            Iterator it2 = MY3jR.this.uYRSwDm().iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                if (!collection.contains(Integer.valueOf(((Ha.AAnYcst.MY3jR) it2.next()).eszJ2B0a()))) {
                    it2.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MY3jR.this.size();
        }

        public /* synthetic */ LNd998w(MY3jR mY3jR, C0071MY3jR c0071MY3jR) {
            this();
        }
    }

    /* JADX INFO: renamed from: Ha.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0071MY3jR implements Iterable {
        public C0071MY3jR() {
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new W7Cnq5(MY3jR.this, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd implements Map.Entry {
        public final int njNibPNp;

        public N1vNRFSd(int i10) {
            this.njNibPNp = i10;
        }

        public final void aXYSYCVY() {
            if (MY3jR.this.zYD7SXW6[this.njNibPNp] == null) {
                throw new IllegalStateException("The map entry has been removed");
            }
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Integer getKey() {
            aXYSYCVY();
            return Integer.valueOf(MY3jR.this.gmzPK[this.njNibPNp]);
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            aXYSYCVY();
            return MY3jR.mK94T(MY3jR.this.zYD7SXW6[this.njNibPNp]);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            aXYSYCVY();
            Object objMK94T = MY3jR.mK94T(MY3jR.this.zYD7SXW6[this.njNibPNp]);
            MY3jR.this.zYD7SXW6[this.njNibPNp] = MY3jR.eTQUrp(obj);
            return objMK94T;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends AbstractSet {
        public RFQ3AA8() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new XbU7b(MY3jR.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MY3jR.this.size();
        }

        public /* synthetic */ RFQ3AA8(MY3jR mY3jR, C0071MY3jR c0071MY3jR) {
            this();
        }
    }

    public MY3jR() {
        this(8, 0.5f);
    }

    public static Object eTQUrp(Object obj) {
        return obj == null ? i2VlO : obj;
    }

    public static Object mK94T(Object obj) {
        if (obj == i2VlO) {
            return null;
        }
        return obj;
    }

    public final int bsO5Vo(int i10) {
        return (i10 + 1) & this.fdmP9GD;
    }

    public final void c1pvtY(int i10) {
        Object[] objArr;
        int[] iArr = this.gmzPK;
        Object[] objArr2 = this.zYD7SXW6;
        this.gmzPK = new int[i10];
        this.zYD7SXW6 = new Object[i10];
        this.njNibPNp = q1ORKN(i10);
        this.fdmP9GD = i10 - 1;
        for (int i11 = 0; i11 < objArr2.length; i11++) {
            Object obj = objArr2[i11];
            if (obj != null) {
                int i12 = iArr[i11];
                int iJAM6dcNA = jAM6dcNA(i12);
                while (true) {
                    objArr = this.zYD7SXW6;
                    if (objArr[iJAM6dcNA] == null) {
                        break;
                    } else {
                        iJAM6dcNA = bsO5Vo(iJAM6dcNA);
                    }
                }
                this.gmzPK[iJAM6dcNA] = i12;
                objArr[iJAM6dcNA] = obj;
            }
        }
    }

    @Override // java.util.Map
    public void clear() {
        Arrays.fill(this.gmzPK, 0);
        Arrays.fill(this.zYD7SXW6, (Object) null);
        this.xINpNt2d = 0;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return uTIfLNK0(n84TFkA9(obj));
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Object objETQUrp = eTQUrp(obj);
        for (Object obj2 : this.zYD7SXW6) {
            if (obj2 != null && obj2.equals(objETQUrp)) {
                return true;
            }
        }
        return false;
    }

    public final boolean eImdmIyv(int i10) {
        this.xINpNt2d--;
        this.gmzPK[i10] = 0;
        this.zYD7SXW6[i10] = null;
        int iBsO5Vo = bsO5Vo(i10);
        Object obj = this.zYD7SXW6[iBsO5Vo];
        int i11 = i10;
        while (obj != null) {
            int i12 = this.gmzPK[iBsO5Vo];
            int iJAM6dcNA = jAM6dcNA(i12);
            if ((iBsO5Vo < iJAM6dcNA && (iJAM6dcNA <= i11 || i11 <= iBsO5Vo)) || (iJAM6dcNA <= i11 && i11 <= iBsO5Vo)) {
                int[] iArr = this.gmzPK;
                iArr[i11] = i12;
                Object[] objArr = this.zYD7SXW6;
                objArr[i11] = obj;
                iArr[iBsO5Vo] = 0;
                objArr[iBsO5Vo] = null;
                i11 = iBsO5Vo;
            }
            Object[] objArr2 = this.zYD7SXW6;
            iBsO5Vo = bsO5Vo(iBsO5Vo);
            obj = objArr2[iBsO5Vo];
        }
        return i11 != i10;
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.pz7TsV;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ha.AAnYcst)) {
            return false;
        }
        Ha.AAnYcst aAnYcst = (Ha.AAnYcst) obj;
        if (this.xINpNt2d != aAnYcst.size()) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Object[] objArr = this.zYD7SXW6;
            if (i10 >= objArr.length) {
                return true;
            }
            Object obj2 = objArr[i10];
            if (obj2 != null) {
                Object obj3 = aAnYcst.get(this.gmzPK[i10]);
                if (obj2 == i2VlO) {
                    if (obj3 != null) {
                        return false;
                    }
                } else if (!obj2.equals(obj3)) {
                    return false;
                }
            }
            i10++;
        }
    }

    @Override // Ha.AAnYcst
    public Object get(int i10) {
        int iRtsRj = rtsRj(i10);
        if (iRtsRj == -1) {
            return null;
        }
        return mK94T(this.zYD7SXW6[iRtsRj]);
    }

    @Override // java.util.Map
    public int hashCode() {
        int iRJCQt16 = this.xINpNt2d;
        for (int i10 : this.gmzPK) {
            iRJCQt16 ^= rJCQt16(i10);
        }
        return iRJCQt16;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.xINpNt2d == 0;
    }

    public final int jAM6dcNA(int i10) {
        return rJCQt16(i10) & this.fdmP9GD;
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.vskcqLTQ;
    }

    @Override // Ha.AAnYcst
    public Object mTWLV(int i10, Object obj) {
        int iJAM6dcNA = jAM6dcNA(i10);
        int iBsO5Vo = iJAM6dcNA;
        do {
            Object[] objArr = this.zYD7SXW6;
            Object obj2 = objArr[iBsO5Vo];
            if (obj2 == null) {
                this.gmzPK[iBsO5Vo] = i10;
                objArr[iBsO5Vo] = eTQUrp(obj);
                yxejkub();
                return null;
            }
            if (this.gmzPK[iBsO5Vo] == i10) {
                objArr[iBsO5Vo] = eTQUrp(obj);
                return mK94T(obj2);
            }
            iBsO5Vo = bsO5Vo(iBsO5Vo);
        } while (iBsO5Vo != iJAM6dcNA);
        throw new IllegalStateException("Unable to insert");
    }

    public final int n84TFkA9(Object obj) {
        return ((Integer) obj).intValue();
    }

    public String oyaOvpOs(int i10) {
        return Integer.toString(i10);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        if (!(map instanceof MY3jR)) {
            for (Map.Entry entry : map.entrySet()) {
                put((Integer) entry.getKey(), entry.getValue());
            }
            return;
        }
        MY3jR mY3jR = (MY3jR) map;
        int i10 = 0;
        while (true) {
            Object[] objArr = mY3jR.zYD7SXW6;
            if (i10 >= objArr.length) {
                return;
            }
            Object obj = objArr[i10];
            if (obj != null) {
                mTWLV(mY3jR.gmzPK[i10], obj);
            }
            i10++;
        }
    }

    public final int q1ORKN(int i10) {
        return Math.min(i10 - 1, (int) (i10 * this.vo5p9AUA));
    }

    @Override // Ha.AAnYcst
    public Object remove(int i10) {
        int iRtsRj = rtsRj(i10);
        if (iRtsRj == -1) {
            return null;
        }
        Object obj = this.zYD7SXW6[iRtsRj];
        eImdmIyv(iRtsRj);
        return mK94T(obj);
    }

    public final int rtsRj(int i10) {
        int iJAM6dcNA = jAM6dcNA(i10);
        int iBsO5Vo = iJAM6dcNA;
        while (this.zYD7SXW6[iBsO5Vo] != null) {
            if (i10 == this.gmzPK[iBsO5Vo]) {
                return iBsO5Vo;
            }
            iBsO5Vo = bsO5Vo(iBsO5Vo);
            if (iBsO5Vo == iJAM6dcNA) {
                return -1;
            }
        }
        return -1;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public Object put(Integer num, Object obj) {
        return mTWLV(n84TFkA9(num), obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.xINpNt2d;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.xINpNt2d * 4);
        sb2.append('{');
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            Object[] objArr = this.zYD7SXW6;
            if (i10 >= objArr.length) {
                sb2.append('}');
                return sb2.toString();
            }
            Object obj = objArr[i10];
            if (obj != null) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(oyaOvpOs(this.gmzPK[i10]));
                sb2.append('=');
                sb2.append(obj == this ? "(this Map)" : mK94T(obj));
                z10 = false;
            }
            i10++;
        }
    }

    public boolean uTIfLNK0(int i10) {
        return rtsRj(i10) >= 0;
    }

    public Iterable uYRSwDm() {
        return this.dNE3s;
    }

    @Override // java.util.Map
    public Collection values() {
        return new AAnYcst();
    }

    public final void yxejkub() {
        int i10 = this.xINpNt2d + 1;
        this.xINpNt2d = i10;
        if (i10 > this.njNibPNp) {
            int[] iArr = this.gmzPK;
            if (iArr.length != Integer.MAX_VALUE) {
                c1pvtY(iArr.length << 1);
                return;
            }
            throw new IllegalStateException("Max capacity reached at size=" + this.xINpNt2d);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b implements Iterator {
        public final W7Cnq5 njNibPNp;

        public XbU7b() {
            this.njNibPNp = new W7Cnq5(MY3jR.this, null);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.njNibPNp.next();
            return MY3jR.this.new N1vNRFSd(this.njNibPNp.gmzPK);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.njNibPNp.remove();
        }

        public /* synthetic */ XbU7b(MY3jR mY3jR, C0071MY3jR c0071MY3jR) {
            this();
        }
    }

    public MY3jR(int i10, float f10) {
        C0071MY3jR c0071MY3jR = null;
        this.vskcqLTQ = new LNd998w(this, c0071MY3jR);
        this.pz7TsV = new RFQ3AA8(this, c0071MY3jR);
        this.dNE3s = new C0071MY3jR();
        if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and <= 1");
        }
        this.vo5p9AUA = f10;
        int iELbhX59K = Lx1jI.eLbhX59K(i10);
        this.fdmP9GD = iELbhX59K - 1;
        this.gmzPK = new int[iELbhX59K];
        this.zYD7SXW6 = new Object[iELbhX59K];
        this.njNibPNp = q1ORKN(iELbhX59K);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return get(n84TFkA9(obj));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 implements Iterator, Ha.AAnYcst.MY3jR {
        public int gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;

        public W7Cnq5() {
            this.njNibPNp = -1;
            this.vo5p9AUA = -1;
            this.gmzPK = -1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Ha.AAnYcst.MY3jR next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.njNibPNp = this.vo5p9AUA;
            zDWsfFRp();
            this.gmzPK = this.njNibPNp;
            return this;
        }

        @Override // Ha.AAnYcst.MY3jR
        public int eszJ2B0a() {
            return MY3jR.this.gmzPK[this.gmzPK];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.vo5p9AUA == -1) {
                zDWsfFRp();
            }
            return this.vo5p9AUA != MY3jR.this.zYD7SXW6.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i10 = this.njNibPNp;
            if (i10 == -1) {
                throw new IllegalStateException("next must be called before each remove.");
            }
            if (MY3jR.this.eImdmIyv(i10)) {
                this.vo5p9AUA = this.njNibPNp;
            }
            this.njNibPNp = -1;
        }

        @Override // Ha.AAnYcst.MY3jR
        public Object value() {
            return MY3jR.mK94T(MY3jR.this.zYD7SXW6[this.gmzPK]);
        }

        public final void zDWsfFRp() {
            do {
                int i10 = this.vo5p9AUA + 1;
                this.vo5p9AUA = i10;
                if (i10 == MY3jR.this.zYD7SXW6.length) {
                    return;
                }
            } while (MY3jR.this.zYD7SXW6[this.vo5p9AUA] == null);
        }

        public /* synthetic */ W7Cnq5(MY3jR mY3jR, C0071MY3jR c0071MY3jR) {
            this();
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return remove(n84TFkA9(obj));
    }

    public static int rJCQt16(int i10) {
        return i10;
    }
}
