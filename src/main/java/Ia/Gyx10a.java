package Ia;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Gyx10a {
    public final int eszJ2B0a = p269io.netty.util.internal.W7Cnq5.qLLw0g();

    public static void eszJ2B0a(p269io.netty.util.internal.W7Cnq5 w7Cnq5, Gyx10a gyx10a) {
        Set setNewSetFromMap;
        int i10 = p269io.netty.util.internal.W7Cnq5.zPJpxWz;
        Object objRjljd6i = w7Cnq5.rjljd6i(i10);
        if (objRjljd6i == p269io.netty.util.internal.W7Cnq5.uYRSwDm || objRjljd6i == null) {
            setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            w7Cnq5.mTWLV(i10, setNewSetFromMap);
        } else {
            setNewSetFromMap = (Set) objRjljd6i;
        }
        setNewSetFromMap.add(gyx10a);
    }

    public static void qLLw0g(p269io.netty.util.internal.W7Cnq5 w7Cnq5, Gyx10a gyx10a) {
        Object objRjljd6i = w7Cnq5.rjljd6i(p269io.netty.util.internal.W7Cnq5.zPJpxWz);
        if (objRjljd6i == p269io.netty.util.internal.W7Cnq5.uYRSwDm || objRjljd6i == null) {
            return;
        }
        ((Set) objRjljd6i).remove(gyx10a);
    }

    public static void rjljd6i() {
        p269io.netty.util.internal.W7Cnq5 w7Cnq5DUI84 = p269io.netty.util.internal.W7Cnq5.dUI84();
        if (w7Cnq5DUI84 == null) {
            return;
        }
        try {
            Object objRjljd6i = w7Cnq5DUI84.rjljd6i(p269io.netty.util.internal.W7Cnq5.zPJpxWz);
            if (objRjljd6i != null && objRjljd6i != p269io.netty.util.internal.W7Cnq5.uYRSwDm) {
                for (Gyx10a gyx10a : (Gyx10a[]) ((Set) objRjljd6i).toArray(new Gyx10a[0])) {
                    gyx10a.oZ7qYn(w7Cnq5DUI84);
                }
            }
        } finally {
            p269io.netty.util.internal.W7Cnq5.uTIfLNK0();
        }
    }

    public final Object aXYSYCVY() {
        p269io.netty.util.internal.W7Cnq5 w7Cnq5IvfTYNl = p269io.netty.util.internal.W7Cnq5.ivfTYNl();
        Object objRjljd6i = w7Cnq5IvfTYNl.rjljd6i(this.eszJ2B0a);
        return objRjljd6i != p269io.netty.util.internal.W7Cnq5.uYRSwDm ? objRjljd6i : osx7Pl0E(w7Cnq5IvfTYNl);
    }

    public Object eLbhX59K(Object obj) {
        return obj != p269io.netty.util.internal.W7Cnq5.uYRSwDm ? q1ORKN(p269io.netty.util.internal.W7Cnq5.ivfTYNl(), obj) : zPJpxWz(p269io.netty.util.internal.W7Cnq5.dUI84());
    }

    public Object ivfTYNl() {
        return null;
    }

    public final void oZ7qYn(p269io.netty.util.internal.W7Cnq5 w7Cnq5) throws Throwable {
        zPJpxWz(w7Cnq5);
    }

    public final Object osx7Pl0E(p269io.netty.util.internal.W7Cnq5 w7Cnq5) throws Throwable {
        Object objIvfTYNl;
        try {
            objIvfTYNl = ivfTYNl();
            try {
                if (objIvfTYNl == p269io.netty.util.internal.W7Cnq5.uYRSwDm) {
                    throw new IllegalArgumentException("InternalThreadLocalMap.UNSET can not be initial value.");
                }
            } catch (Exception e10) {
                e = e10;
                p269io.netty.util.internal.U080F.o2Yc6s8(e);
            }
        } catch (Exception e11) {
            e = e11;
            objIvfTYNl = null;
        }
        w7Cnq5.mTWLV(this.eszJ2B0a, objIvfTYNl);
        eszJ2B0a(w7Cnq5, this);
        return objIvfTYNl;
    }

    public final Object q1ORKN(p269io.netty.util.internal.W7Cnq5 w7Cnq5, Object obj) {
        Object objOsx7Pl0E = w7Cnq5.osx7Pl0E(this.eszJ2B0a, obj);
        if (objOsx7Pl0E != p269io.netty.util.internal.W7Cnq5.uYRSwDm) {
            return objOsx7Pl0E;
        }
        eszJ2B0a(w7Cnq5, this);
        return null;
    }

    public final Object zDWsfFRp() {
        Object objRjljd6i;
        p269io.netty.util.internal.W7Cnq5 w7Cnq5DUI84 = p269io.netty.util.internal.W7Cnq5.dUI84();
        if (w7Cnq5DUI84 == null || (objRjljd6i = w7Cnq5DUI84.rjljd6i(this.eszJ2B0a)) == p269io.netty.util.internal.W7Cnq5.uYRSwDm) {
            return null;
        }
        return objRjljd6i;
    }

    public final Object zPJpxWz(p269io.netty.util.internal.W7Cnq5 w7Cnq5) throws Throwable {
        Object objUYRSwDm;
        if (w7Cnq5 == null || (objUYRSwDm = w7Cnq5.uYRSwDm(this.eszJ2B0a)) == p269io.netty.util.internal.W7Cnq5.uYRSwDm) {
            return null;
        }
        qLLw0g(w7Cnq5, this);
        try {
            dUI84(objUYRSwDm);
            return objUYRSwDm;
        } catch (Exception e10) {
            p269io.netty.util.internal.U080F.o2Yc6s8(e10);
            return objUYRSwDm;
        }
    }

    public void dUI84(Object obj) {
    }
}
