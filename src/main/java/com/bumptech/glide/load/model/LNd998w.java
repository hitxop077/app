package com.bumptech.glide.load.model;

import com.bumptech.glide.JQAVH;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wjevkne.W7Cnq5;
import wjvz9nzo.Lx1jI;
import wodoxfe.XbU7b;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final RFQ3AA8 ivfTYNl = new RFQ3AA8();
    public static final com.bumptech.glide.load.model.AAnYcst osx7Pl0E = new MY3jR();
    public final RFQ3AA8 aXYSYCVY;
    public final Set eLbhX59K;
    public final List eszJ2B0a;
    public final XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final Class aXYSYCVY;
        public final W7Cnq5 eLbhX59K;
        public final Class eszJ2B0a;

        public AAnYcst(Class cls, Class cls2, W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = cls2;
            this.eLbhX59K = w7Cnq5;
        }

        public boolean aXYSYCVY(Class cls, Class cls2) {
            return eszJ2B0a(cls) && this.aXYSYCVY.isAssignableFrom(cls2);
        }

        public boolean eszJ2B0a(Class cls) {
            return this.eszJ2B0a.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements com.bumptech.glide.load.model.AAnYcst {
        @Override // com.bumptech.glide.load.model.AAnYcst
        public boolean aXYSYCVY(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.model.AAnYcst
        public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public com.bumptech.glide.load.model.RFQ3AA8 eszJ2B0a(List list, XbU7b xbU7b) {
            return new com.bumptech.glide.load.model.RFQ3AA8(list, xbU7b);
        }
    }

    public LNd998w(XbU7b xbU7b) {
        this(xbU7b, ivfTYNl);
    }

    public static com.bumptech.glide.load.model.AAnYcst osx7Pl0E() {
        return osx7Pl0E;
    }

    public synchronized void aXYSYCVY(Class cls, Class cls2, W7Cnq5 w7Cnq5) {
        eszJ2B0a(cls, cls2, w7Cnq5, true);
    }

    public synchronized List dUI84(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (AAnYcst aAnYcst : this.eszJ2B0a) {
            if (!arrayList.contains(aAnYcst.aXYSYCVY) && aAnYcst.eszJ2B0a(cls)) {
                arrayList.add(aAnYcst.aXYSYCVY);
            }
        }
        return arrayList;
    }

    public final com.bumptech.glide.load.model.AAnYcst eLbhX59K(AAnYcst aAnYcst) {
        return (com.bumptech.glide.load.model.AAnYcst) Lx1jI.zDWsfFRp(aAnYcst.eLbhX59K.build(this));
    }

    public final void eszJ2B0a(Class cls, Class cls2, W7Cnq5 w7Cnq5, boolean z10) {
        AAnYcst aAnYcst = new AAnYcst(cls, cls2, w7Cnq5);
        List list = this.eszJ2B0a;
        list.add(z10 ? list.size() : 0, aAnYcst);
    }

    public synchronized List ivfTYNl(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (AAnYcst aAnYcst : this.eszJ2B0a) {
                if (!this.eLbhX59K.contains(aAnYcst) && aAnYcst.eszJ2B0a(cls)) {
                    this.eLbhX59K.add(aAnYcst);
                    arrayList.add(eLbhX59K(aAnYcst));
                    this.eLbhX59K.remove(aAnYcst);
                }
            }
        } catch (Throwable th2) {
            this.eLbhX59K.clear();
            throw th2;
        }
        return arrayList;
    }

    public final W7Cnq5 oZ7qYn(AAnYcst aAnYcst) {
        return aAnYcst.eLbhX59K;
    }

    public synchronized List rjljd6i(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            if (aAnYcst.aXYSYCVY(cls, cls2)) {
                it2.remove();
                arrayList.add(oZ7qYn(aAnYcst));
            }
        }
        return arrayList;
    }

    public synchronized com.bumptech.glide.load.model.AAnYcst zDWsfFRp(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (AAnYcst aAnYcst : this.eszJ2B0a) {
                if (this.eLbhX59K.contains(aAnYcst)) {
                    z10 = true;
                } else if (aAnYcst.aXYSYCVY(cls, cls2)) {
                    this.eLbhX59K.add(aAnYcst);
                    arrayList.add(eLbhX59K(aAnYcst));
                    this.eLbhX59K.remove(aAnYcst);
                }
            }
            if (arrayList.size() > 1) {
                return this.aXYSYCVY.eszJ2B0a(arrayList, this.zDWsfFRp);
            }
            if (arrayList.size() == 1) {
                return (com.bumptech.glide.load.model.AAnYcst) arrayList.get(0);
            }
            if (!z10) {
                throw new JQAVH.RFQ3AA8((Class<?>) cls, (Class<?>) cls2);
            }
            return osx7Pl0E();
        } catch (Throwable th2) {
            this.eLbhX59K.clear();
            throw th2;
        }
    }

    public synchronized List zPJpxWz(Class cls, Class cls2, W7Cnq5 w7Cnq5) {
        List listRjljd6i;
        listRjljd6i = rjljd6i(cls, cls2);
        aXYSYCVY(cls, cls2, w7Cnq5);
        return listRjljd6i;
    }

    public LNd998w(XbU7b xbU7b, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = new ArrayList();
        this.eLbhX59K = new HashSet();
        this.zDWsfFRp = xbU7b;
        this.aXYSYCVY = rfq3aa8;
    }
}
