package m4vzy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import d14g6x.Gyx10a;
import d14g6x.Jg4Z0Io9;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import wjvz9nzo.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements LNd998w, as0iydu.HicDZW, HicDZW {
    public static final boolean gA0EO = Log.isLoggable("GlideRequest", 2);
    public final String aXYSYCVY;
    public volatile d14g6x.Lx1jI bsO5Vo;
    public Drawable c1pvtY;
    public final Context dUI84;
    public Drawable eImdmIyv;
    public final ujcld.RFQ3AA8 eLbhX59K;
    public int eTQUrp;
    public int eszJ2B0a;
    public final W7Cnq5 ivfTYNl;
    public final Executor jAM6dcNA;
    public RuntimeException jdF33N;
    public Drawable mK94T;
    public final List mTWLV;
    public long n84TFkA9;
    public int nyeBEo;
    public final com.bumptech.glide.N1vNRFSd oZ7qYn;
    public final N1vNRFSd osx7Pl0E;
    public d14g6x.Lx1jI.LNd998w oyaOvpOs;
    public final int q1ORKN;
    public final m4vzy.MY3jR qLLw0g;
    public final tef9i2.W7Cnq5 rJCQt16;
    public final Object rjljd6i;
    public Jg4Z0Io9 rtsRj;
    public MY3jR sMxPLer;
    public final int uTIfLNK0;
    public final com.bumptech.glide.GU39Hcg uYRSwDm;
    public boolean wtGiK9b;
    public final as0iydu.JQAVH yxejkub;
    public final Object zDWsfFRp;
    public final Class zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public JQAVH(Context context, com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, Object obj2, Class cls, m4vzy.MY3jR mY3jR, int i10, int i11, com.bumptech.glide.GU39Hcg gU39Hcg, as0iydu.JQAVH jqavh, W7Cnq5 w7Cnq5, List list, N1vNRFSd n1vNRFSd2, d14g6x.Lx1jI lx1jI, tef9i2.W7Cnq5 w7Cnq6, Executor executor) {
        this.aXYSYCVY = gA0EO ? String.valueOf(super.hashCode()) : null;
        this.eLbhX59K = ujcld.RFQ3AA8.eszJ2B0a();
        this.zDWsfFRp = obj;
        this.dUI84 = context;
        this.oZ7qYn = n1vNRFSd;
        this.rjljd6i = obj2;
        this.zPJpxWz = cls;
        this.qLLw0g = mY3jR;
        this.q1ORKN = i10;
        this.uTIfLNK0 = i11;
        this.uYRSwDm = gU39Hcg;
        this.yxejkub = jqavh;
        this.ivfTYNl = w7Cnq5;
        this.mTWLV = list;
        this.osx7Pl0E = n1vNRFSd2;
        this.bsO5Vo = lx1jI;
        this.rJCQt16 = w7Cnq6;
        this.jAM6dcNA = executor;
        this.sMxPLer = MY3jR.PENDING;
        if (this.jdF33N == null && n1vNRFSd.dUI84().eszJ2B0a(com.bumptech.glide.LNd998w.RFQ3AA8.class)) {
            this.jdF33N = new RuntimeException("Glide request origin trace");
        }
    }

    public static JQAVH mK94T(Context context, com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, Object obj2, Class cls, m4vzy.MY3jR mY3jR, int i10, int i11, com.bumptech.glide.GU39Hcg gU39Hcg, as0iydu.JQAVH jqavh, W7Cnq5 w7Cnq5, List list, N1vNRFSd n1vNRFSd2, d14g6x.Lx1jI lx1jI, tef9i2.W7Cnq5 w7Cnq6, Executor executor) {
        return new JQAVH(context, n1vNRFSd, obj, obj2, cls, mY3jR, i10, i11, gU39Hcg, jqavh, w7Cnq5, list, n1vNRFSd2, lx1jI, w7Cnq6, executor);
    }

    public static int sMxPLer(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    @Override // m4vzy.LNd998w
    public boolean aXYSYCVY() {
        boolean z10;
        synchronized (this.zDWsfFRp) {
            z10 = this.sMxPLer == MY3jR.COMPLETE;
        }
        return z10;
    }

    public final void c1pvtY() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        if (n1vNRFSd != null) {
            n1vNRFSd.osx7Pl0E(this);
        }
    }

    @Override // m4vzy.LNd998w
    public void clear() {
        synchronized (this.zDWsfFRp) {
            try {
                zPJpxWz();
                this.eLbhX59K.eLbhX59K();
                MY3jR mY3jR = this.sMxPLer;
                MY3jR mY3jR2 = MY3jR.CLEARED;
                if (mY3jR == mY3jR2) {
                    return;
                }
                yxejkub();
                Jg4Z0Io9 jg4Z0Io9 = this.rtsRj;
                if (jg4Z0Io9 != null) {
                    this.rtsRj = null;
                } else {
                    jg4Z0Io9 = null;
                }
                if (q1ORKN()) {
                    this.yxejkub.onLoadCleared(rtsRj());
                }
                ujcld.AAnYcst.osx7Pl0E("GlideRequest", this.eszJ2B0a);
                this.sMxPLer = mY3jR2;
                if (jg4Z0Io9 != null) {
                    this.bsO5Vo.qLLw0g(jg4Z0Io9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.LNd998w
    public boolean dUI84() {
        boolean z10;
        synchronized (this.zDWsfFRp) {
            z10 = this.sMxPLer == MY3jR.CLEARED;
        }
        return z10;
    }

    public final void eImdmIyv() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        if (n1vNRFSd != null) {
            n1vNRFSd.zPJpxWz(this);
        }
    }

    @Override // m4vzy.HicDZW
    public void eLbhX59K(Gyx10a gyx10a) {
        eTQUrp(gyx10a, 5);
    }

    public final void eTQUrp(Gyx10a gyx10a, int i10) {
        boolean zELbhX59K;
        this.eLbhX59K.eLbhX59K();
        synchronized (this.zDWsfFRp) {
            try {
                gyx10a.setOrigin(this.jdF33N);
                int iOZ7qYn = this.oZ7qYn.oZ7qYn();
                if (iOZ7qYn <= i10) {
                    Objects.toString(this.rjljd6i);
                    if (iOZ7qYn <= 4) {
                        gyx10a.logRootCauses("Glide");
                    }
                }
                this.oyaOvpOs = null;
                this.sMxPLer = MY3jR.FAILED;
                c1pvtY();
                boolean z10 = true;
                this.wtGiK9b = true;
                try {
                    List list = this.mTWLV;
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        zELbhX59K = false;
                        while (it2.hasNext()) {
                            zELbhX59K |= ((W7Cnq5) it2.next()).eLbhX59K(gyx10a, this.rjljd6i, this.yxejkub, oyaOvpOs());
                        }
                    } else {
                        zELbhX59K = false;
                    }
                    W7Cnq5 w7Cnq5 = this.ivfTYNl;
                    if (w7Cnq5 == null || !w7Cnq5.eLbhX59K(gyx10a, this.rjljd6i, this.yxejkub, oyaOvpOs())) {
                        z10 = false;
                    }
                    if (!(zELbhX59K | z10)) {
                        wtGiK9b();
                    }
                    this.wtGiK9b = false;
                    ujcld.AAnYcst.osx7Pl0E("GlideRequest", this.eszJ2B0a);
                } catch (Throwable th2) {
                    this.wtGiK9b = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // m4vzy.LNd998w
    public void eszJ2B0a() {
        synchronized (this.zDWsfFRp) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.LNd998w
    public boolean isRunning() {
        boolean z10;
        synchronized (this.zDWsfFRp) {
            try {
                MY3jR mY3jR = this.sMxPLer;
                z10 = mY3jR == MY3jR.RUNNING || mY3jR == MY3jR.WAITING_FOR_SIZE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // m4vzy.LNd998w
    public boolean ivfTYNl(LNd998w lNd998w) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        m4vzy.MY3jR mY3jR;
        com.bumptech.glide.GU39Hcg gU39Hcg;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        m4vzy.MY3jR mY3jR2;
        com.bumptech.glide.GU39Hcg gU39Hcg2;
        int size2;
        if (!(lNd998w instanceof JQAVH)) {
            return false;
        }
        synchronized (this.zDWsfFRp) {
            try {
                i10 = this.q1ORKN;
                i11 = this.uTIfLNK0;
                obj = this.rjljd6i;
                cls = this.zPJpxWz;
                mY3jR = this.qLLw0g;
                gU39Hcg = this.uYRSwDm;
                List list = this.mTWLV;
                size = list != null ? list.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        JQAVH jqavh = (JQAVH) lNd998w;
        synchronized (jqavh.zDWsfFRp) {
            try {
                i12 = jqavh.q1ORKN;
                i13 = jqavh.uTIfLNK0;
                obj2 = jqavh.rjljd6i;
                cls2 = jqavh.zPJpxWz;
                mY3jR2 = jqavh.qLLw0g;
                gU39Hcg2 = jqavh.uYRSwDm;
                List list2 = jqavh.mTWLV;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return i10 == i12 && i11 == i13 && Bv3FS.zDWsfFRp(obj, obj2) && cls.equals(cls2) && Bv3FS.eLbhX59K(mY3jR, mY3jR2) && gU39Hcg == gU39Hcg2 && size == size2;
    }

    public final Drawable jAM6dcNA() {
        if (this.mK94T == null) {
            Drawable drawableEImdmIyv = this.qLLw0g.eImdmIyv();
            this.mK94T = drawableEImdmIyv;
            if (drawableEImdmIyv == null && this.qLLw0g.mK94T() > 0) {
                this.mK94T = n84TFkA9(this.qLLw0g.mK94T());
            }
        }
        return this.mK94T;
    }

    public final void mTWLV(Object obj) {
        List<W7Cnq5> list = this.mTWLV;
        if (list == null) {
            return;
        }
        for (W7Cnq5 w7Cnq5 : list) {
        }
    }

    public final Drawable n84TFkA9(int i10) {
        return soch7u.HicDZW.eszJ2B0a(this.dUI84, i10, this.qLLw0g.myMyVU() != null ? this.qLLw0g.myMyVU() : this.dUI84.getTheme());
    }

    public final void nyeBEo(Jg4Z0Io9 jg4Z0Io9, Object obj, wtq3v5k.MY3jR mY3jR, boolean z10) {
        boolean zAXYSYCVY;
        boolean zOyaOvpOs = oyaOvpOs();
        this.sMxPLer = MY3jR.COMPLETE;
        this.rtsRj = jg4Z0Io9;
        if (this.oZ7qYn.oZ7qYn() <= 3) {
            obj.getClass();
            Objects.toString(mY3jR);
            Objects.toString(this.rjljd6i);
            wjvz9nzo.W7Cnq5.eszJ2B0a(this.n84TFkA9);
        }
        eImdmIyv();
        boolean z11 = true;
        this.wtGiK9b = true;
        try {
            List list = this.mTWLV;
            if (list != null) {
                Iterator it2 = list.iterator();
                zAXYSYCVY = false;
                while (it2.hasNext()) {
                    Object obj2 = obj;
                    wtq3v5k.MY3jR mY3jR2 = mY3jR;
                    zAXYSYCVY |= ((W7Cnq5) it2.next()).aXYSYCVY(obj2, this.rjljd6i, this.yxejkub, mY3jR2, zOyaOvpOs);
                    obj = obj2;
                    mY3jR = mY3jR2;
                }
            } else {
                zAXYSYCVY = false;
            }
            Object obj3 = obj;
            wtq3v5k.MY3jR mY3jR3 = mY3jR;
            W7Cnq5 w7Cnq5 = this.ivfTYNl;
            if (w7Cnq5 == null || !w7Cnq5.aXYSYCVY(obj3, this.rjljd6i, this.yxejkub, mY3jR3, zOyaOvpOs)) {
                z11 = false;
            }
            if (!(z11 | zAXYSYCVY)) {
                this.yxejkub.onResourceReady(obj3, this.rJCQt16.eszJ2B0a(mY3jR3, zOyaOvpOs));
            }
            this.wtGiK9b = false;
            ujcld.AAnYcst.osx7Pl0E("GlideRequest", this.eszJ2B0a);
        } catch (Throwable th2) {
            this.wtGiK9b = false;
            throw th2;
        }
    }

    @Override // m4vzy.LNd998w
    public boolean oZ7qYn() {
        boolean z10;
        synchronized (this.zDWsfFRp) {
            z10 = this.sMxPLer == MY3jR.COMPLETE;
        }
        return z10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // as0iydu.HicDZW
    public void osx7Pl0E(int i10, int i11) throws Throwable {
        Object obj;
        JQAVH jqavh = this;
        jqavh.eLbhX59K.eLbhX59K();
        Object obj2 = jqavh.zDWsfFRp;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = gA0EO;
                    if (z10) {
                        jqavh.bsO5Vo("Got onSizeReady in " + wjvz9nzo.W7Cnq5.eszJ2B0a(jqavh.n84TFkA9));
                    }
                    if (jqavh.sMxPLer == MY3jR.WAITING_FOR_SIZE) {
                        MY3jR mY3jR = MY3jR.RUNNING;
                        jqavh.sMxPLer = mY3jR;
                        float fF4bPf = jqavh.qLLw0g.f4bPf();
                        jqavh.eTQUrp = sMxPLer(i10, fF4bPf);
                        jqavh.nyeBEo = sMxPLer(i11, fF4bPf);
                        if (z10) {
                            jqavh.bsO5Vo("finished setup for calling load in " + wjvz9nzo.W7Cnq5.eszJ2B0a(jqavh.n84TFkA9));
                        }
                        try {
                            d14g6x.Lx1jI lx1jI = jqavh.bsO5Vo;
                            com.bumptech.glide.N1vNRFSd n1vNRFSd = jqavh.oZ7qYn;
                            try {
                                Object obj3 = jqavh.rjljd6i;
                                wtq3v5k.XbU7b xbU7bD3penA = jqavh.qLLw0g.d3penA();
                                try {
                                    int i12 = jqavh.eTQUrp;
                                    int i13 = jqavh.nyeBEo;
                                    Class clsCeTXybVl = jqavh.qLLw0g.ceTXybVl();
                                    Class cls = jqavh.zPJpxWz;
                                    try {
                                        com.bumptech.glide.GU39Hcg gU39Hcg = jqavh.uYRSwDm;
                                        d14g6x.JQAVH jqavhBsO5Vo = jqavh.qLLw0g.bsO5Vo();
                                        Map mapSgXstV = jqavh.qLLw0g.sgXstV();
                                        boolean zKOOHmYh = jqavh.qLLw0g.kOOHmYh();
                                        boolean zYiLiUsMh = jqavh.qLLw0g.yiLiUsMh();
                                        wtq3v5k.HicDZW hicDZWNyeBEo = jqavh.qLLw0g.nyeBEo();
                                        boolean zRrOpSI = jqavh.qLLw0g.rrOpSI();
                                        boolean zANB31q = jqavh.qLLw0g.aNB31q();
                                        boolean zYdGaB1bU = jqavh.qLLw0g.ydGaB1bU();
                                        boolean zETQUrp = jqavh.qLLw0g.eTQUrp();
                                        Executor executor = jqavh.jAM6dcNA;
                                        Object obj4 = obj2;
                                        try {
                                            jqavh.oyaOvpOs = lx1jI.osx7Pl0E(n1vNRFSd, obj3, xbU7bD3penA, i12, i13, clsCeTXybVl, cls, gU39Hcg, jqavhBsO5Vo, mapSgXstV, zKOOHmYh, zYiLiUsMh, hicDZWNyeBEo, zRrOpSI, zANB31q, zYdGaB1bU, zETQUrp, jqavh, executor);
                                            if (jqavh.sMxPLer != mY3jR) {
                                                jqavh.oyaOvpOs = null;
                                            }
                                            if (z10) {
                                                jqavh.bsO5Vo("finished onSizeReady in " + wjvz9nzo.W7Cnq5.eszJ2B0a(jqavh.n84TFkA9));
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj = obj2;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj = obj2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                obj = obj2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    obj = obj2;
                }
            } catch (Throwable th8) {
                th = th8;
                obj = jqavh;
            }
        }
    }

    public final boolean oyaOvpOs() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return n1vNRFSd == null || !n1vNRFSd.getRoot().aXYSYCVY();
    }

    public final boolean q1ORKN() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return n1vNRFSd == null || n1vNRFSd.zDWsfFRp(this);
    }

    @Override // m4vzy.LNd998w
    public void qLLw0g() {
        synchronized (this.zDWsfFRp) {
            try {
                zPJpxWz();
                this.eLbhX59K.eLbhX59K();
                this.n84TFkA9 = wjvz9nzo.W7Cnq5.aXYSYCVY();
                Object obj = this.rjljd6i;
                if (obj == null) {
                    if (Bv3FS.bsO5Vo(this.q1ORKN, this.uTIfLNK0)) {
                        this.eTQUrp = this.q1ORKN;
                        this.nyeBEo = this.uTIfLNK0;
                    }
                    eTQUrp(new Gyx10a("Received null model"), jAM6dcNA() == null ? 5 : 3);
                    return;
                }
                MY3jR mY3jR = this.sMxPLer;
                MY3jR mY3jR2 = MY3jR.RUNNING;
                if (mY3jR == mY3jR2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (mY3jR == MY3jR.COMPLETE) {
                    zDWsfFRp(this.rtsRj, wtq3v5k.MY3jR.MEMORY_CACHE, false);
                    return;
                }
                mTWLV(obj);
                this.eszJ2B0a = ujcld.AAnYcst.aXYSYCVY("GlideRequest");
                MY3jR mY3jR3 = MY3jR.WAITING_FOR_SIZE;
                this.sMxPLer = mY3jR3;
                if (Bv3FS.bsO5Vo(this.q1ORKN, this.uTIfLNK0)) {
                    osx7Pl0E(this.q1ORKN, this.uTIfLNK0);
                } else {
                    this.yxejkub.getSize(this);
                }
                MY3jR mY3jR4 = this.sMxPLer;
                if ((mY3jR4 == mY3jR2 || mY3jR4 == mY3jR3) && uTIfLNK0()) {
                    this.yxejkub.onLoadStarted(rtsRj());
                }
                if (gA0EO) {
                    bsO5Vo("finished run method in " + wjvz9nzo.W7Cnq5.eszJ2B0a(this.n84TFkA9));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Drawable rJCQt16() {
        if (this.c1pvtY == null) {
            Drawable drawableC1pvtY = this.qLLw0g.c1pvtY();
            this.c1pvtY = drawableC1pvtY;
            if (drawableC1pvtY == null && this.qLLw0g.sMxPLer() > 0) {
                this.c1pvtY = n84TFkA9(this.qLLw0g.sMxPLer());
            }
        }
        return this.c1pvtY;
    }

    @Override // m4vzy.HicDZW
    public Object rjljd6i() {
        this.eLbhX59K.eLbhX59K();
        return this.zDWsfFRp;
    }

    public final Drawable rtsRj() {
        if (this.eImdmIyv == null) {
            Drawable drawableGA0EO = this.qLLw0g.gA0EO();
            this.eImdmIyv = drawableGA0EO;
            if (drawableGA0EO == null && this.qLLw0g.fk0tr() > 0) {
                this.eImdmIyv = n84TFkA9(this.qLLw0g.fk0tr());
            }
        }
        return this.eImdmIyv;
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.zDWsfFRp) {
            obj = this.rjljd6i;
            cls = this.zPJpxWz;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    public final boolean uTIfLNK0() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return n1vNRFSd == null || n1vNRFSd.eLbhX59K(this);
    }

    public final boolean uYRSwDm() {
        N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        return n1vNRFSd == null || n1vNRFSd.rjljd6i(this);
    }

    public final void wtGiK9b() {
        if (uTIfLNK0()) {
            Drawable drawableJAM6dcNA = this.rjljd6i == null ? jAM6dcNA() : null;
            if (drawableJAM6dcNA == null) {
                drawableJAM6dcNA = rJCQt16();
            }
            if (drawableJAM6dcNA == null) {
                drawableJAM6dcNA = rtsRj();
            }
            this.yxejkub.onLoadFailed(drawableJAM6dcNA);
        }
    }

    public final void yxejkub() {
        zPJpxWz();
        this.eLbhX59K.eLbhX59K();
        this.yxejkub.removeCallback(this);
        d14g6x.Lx1jI.LNd998w lNd998w = this.oyaOvpOs;
        if (lNd998w != null) {
            lNd998w.eszJ2B0a();
            this.oyaOvpOs = null;
        }
    }

    @Override // m4vzy.HicDZW
    public void zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, wtq3v5k.MY3jR mY3jR, boolean z10) {
        this.eLbhX59K.eLbhX59K();
        Jg4Z0Io9 jg4Z0Io10 = null;
        try {
            synchronized (this.zDWsfFRp) {
                try {
                    this.oyaOvpOs = null;
                    if (jg4Z0Io9 == null) {
                        eLbhX59K(new Gyx10a("Expected to receive a Resource<R> with an object of " + this.zPJpxWz + " inside, but instead got null."));
                        return;
                    }
                    Object obj = jg4Z0Io9.get();
                    try {
                        if (obj == null || !this.zPJpxWz.isAssignableFrom(obj.getClass())) {
                            this.rtsRj = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.zPJpxWz);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(jg4Z0Io9);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            eLbhX59K(new Gyx10a(sb2.toString()));
                        } else if (uYRSwDm()) {
                            nyeBEo(jg4Z0Io9, obj, mY3jR, z10);
                            return;
                        } else {
                            this.rtsRj = null;
                            this.sMxPLer = MY3jR.COMPLETE;
                            ujcld.AAnYcst.osx7Pl0E("GlideRequest", this.eszJ2B0a);
                        }
                        this.bsO5Vo.qLLw0g(jg4Z0Io9);
                    } catch (Throwable th2) {
                        jg4Z0Io10 = jg4Z0Io9;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (jg4Z0Io10 != null) {
                this.bsO5Vo.qLLw0g(jg4Z0Io10);
            }
            throw th4;
        }
    }

    public final void zPJpxWz() {
        if (this.wtGiK9b) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    public final void bsO5Vo(String str) {
    }
}
