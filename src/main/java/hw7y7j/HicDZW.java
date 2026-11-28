package hw7y7j;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements hw7y7j.AAnYcst {
    public final int ivfTYNl;
    public int osx7Pl0E;
    public final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public final AAnYcst aXYSYCVY = new AAnYcst();
    public final Map eLbhX59K = new HashMap();
    public final Map zDWsfFRp = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public MY3jR ivfTYNl(int i10, Class cls) {
            MY3jR mY3jR = (MY3jR) aXYSYCVY();
            mY3jR.aXYSYCVY(i10, cls);
            return mY3jR;
        }

        @Override // hw7y7j.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public MY3jR eszJ2B0a() {
            return new MY3jR(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Bv3FS {
        public int aXYSYCVY;
        public Class eLbhX59K;
        public final AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        public void aXYSYCVY(int i10, Class cls) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof MY3jR) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K) {
                    return true;
                }
            }
            return false;
        }

        @Override // hw7y7j.Bv3FS
        public void eszJ2B0a() {
            this.eszJ2B0a.eLbhX59K(this);
        }

        public int hashCode() {
            int i10 = this.aXYSYCVY * 31;
            Class cls = this.eLbhX59K;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.aXYSYCVY + "array=" + this.eLbhX59K + '}';
        }
    }

    public HicDZW(int i10) {
        this.ivfTYNl = i10;
    }

    @Override // hw7y7j.AAnYcst
    public synchronized void aXYSYCVY() {
        oZ7qYn(0);
    }

    public final void dUI84() {
        oZ7qYn(this.ivfTYNl);
    }

    @Override // hw7y7j.AAnYcst
    public synchronized Object eLbhX59K(int i10, Class cls) {
        Integer num;
        try {
            num = (Integer) uTIfLNK0(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th2) {
            throw th2;
        }
        return q1ORKN(mTWLV(i10, num) ? this.aXYSYCVY.ivfTYNl(num.intValue(), cls) : this.aXYSYCVY.ivfTYNl(i10, cls), cls);
    }

    @Override // hw7y7j.AAnYcst
    public synchronized void eszJ2B0a(int i10) {
        try {
            if (i10 >= 40) {
                aXYSYCVY();
            } else if (i10 >= 20 || i10 == 15) {
                oZ7qYn(this.ivfTYNl / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // hw7y7j.AAnYcst
    public void ivfTYNl(Object obj, Class cls) {
        put(obj);
    }

    public final boolean mTWLV(int i10, Integer num) {
        if (num != null) {
            return uYRSwDm() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    public final void oZ7qYn(int i10) {
        while (this.osx7Pl0E > i10) {
            Object objOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
            wjvz9nzo.Lx1jI.zDWsfFRp(objOsx7Pl0E);
            hw7y7j.MY3jR mY3jRRjljd6i = rjljd6i(objOsx7Pl0E);
            this.osx7Pl0E -= mY3jRRjljd6i.aXYSYCVY(objOsx7Pl0E) * mY3jRRjljd6i.eLbhX59K();
            osx7Pl0E(mY3jRRjljd6i.aXYSYCVY(objOsx7Pl0E), objOsx7Pl0E.getClass());
            if (Log.isLoggable(mY3jRRjljd6i.eszJ2B0a(), 2)) {
                mY3jRRjljd6i.eszJ2B0a();
                mY3jRRjljd6i.aXYSYCVY(objOsx7Pl0E);
            }
        }
    }

    public final void osx7Pl0E(int i10, Class cls) {
        NavigableMap navigableMapUTIfLNK0 = uTIfLNK0(cls);
        Integer num = (Integer) navigableMapUTIfLNK0.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapUTIfLNK0.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapUTIfLNK0.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    @Override // hw7y7j.AAnYcst
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        hw7y7j.MY3jR mY3jRZPJpxWz = zPJpxWz(cls);
        int iAXYSYCVY = mY3jRZPJpxWz.aXYSYCVY(obj);
        int iELbhX59K = mY3jRZPJpxWz.eLbhX59K() * iAXYSYCVY;
        if (yxejkub(iELbhX59K)) {
            MY3jR mY3jRIvfTYNl = this.aXYSYCVY.ivfTYNl(iAXYSYCVY, cls);
            this.eszJ2B0a.zDWsfFRp(mY3jRIvfTYNl, obj);
            NavigableMap navigableMapUTIfLNK0 = uTIfLNK0(cls);
            Integer num = (Integer) navigableMapUTIfLNK0.get(Integer.valueOf(mY3jRIvfTYNl.aXYSYCVY));
            Integer numValueOf = Integer.valueOf(mY3jRIvfTYNl.aXYSYCVY);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapUTIfLNK0.put(numValueOf, Integer.valueOf(iIntValue));
            this.osx7Pl0E += iELbhX59K;
            dUI84();
        }
    }

    public final Object q1ORKN(MY3jR mY3jR, Class cls) {
        hw7y7j.MY3jR mY3jRZPJpxWz = zPJpxWz(cls);
        Object objQLLw0g = qLLw0g(mY3jR);
        if (objQLLw0g != null) {
            this.osx7Pl0E -= mY3jRZPJpxWz.aXYSYCVY(objQLLw0g) * mY3jRZPJpxWz.eLbhX59K();
            osx7Pl0E(mY3jRZPJpxWz.aXYSYCVY(objQLLw0g), cls);
        }
        if (objQLLw0g != null) {
            return objQLLw0g;
        }
        if (Log.isLoggable(mY3jRZPJpxWz.eszJ2B0a(), 2)) {
            mY3jRZPJpxWz.eszJ2B0a();
            int i10 = mY3jR.aXYSYCVY;
        }
        return mY3jRZPJpxWz.newArray(mY3jR.aXYSYCVY);
    }

    public final Object qLLw0g(MY3jR mY3jR) {
        return this.eszJ2B0a.eszJ2B0a(mY3jR);
    }

    public final hw7y7j.MY3jR rjljd6i(Object obj) {
        return zPJpxWz(obj.getClass());
    }

    public final NavigableMap uTIfLNK0(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.eLbhX59K.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.eLbhX59K.put(cls, treeMap);
        return treeMap;
    }

    public final boolean uYRSwDm() {
        int i10 = this.osx7Pl0E;
        return i10 == 0 || this.ivfTYNl / i10 >= 2;
    }

    public final boolean yxejkub(int i10) {
        return i10 <= this.ivfTYNl / 2;
    }

    @Override // hw7y7j.AAnYcst
    public synchronized Object zDWsfFRp(int i10, Class cls) {
        return q1ORKN(this.aXYSYCVY.ivfTYNl(i10, cls), cls);
    }

    public final hw7y7j.MY3jR zPJpxWz(Class cls) {
        hw7y7j.MY3jR xbU7b;
        hw7y7j.MY3jR mY3jR = (hw7y7j.MY3jR) this.zDWsfFRp.get(cls);
        if (mY3jR != null) {
            return mY3jR;
        }
        if (cls.equals(int[].class)) {
            xbU7b = new GU39Hcg();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            xbU7b = new XbU7b();
        }
        this.zDWsfFRp.put(cls, xbU7b);
        return xbU7b;
    }
}
