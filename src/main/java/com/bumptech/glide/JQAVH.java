package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import d14g6x.AXWzg4r;
import d14g6x.Jg4Z0Io9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public final hzs2qn.MY3jR aXYSYCVY;
    public final hzs2qn.AAnYcst dUI84;
    public final hzs2qn.N1vNRFSd eLbhX59K;
    public final wjevkne.GU39Hcg eszJ2B0a;
    public final com.bumptech.glide.load.data.XbU7b ivfTYNl;
    public final pu9bv6dy.XbU7b osx7Pl0E;
    public final hzs2qn.XbU7b zDWsfFRp;
    public final wodoxfe.XbU7b zPJpxWz;
    public final hzs2qn.LNd998w oZ7qYn = new hzs2qn.LNd998w();
    public final hzs2qn.RFQ3AA8 rjljd6i = new hzs2qn.RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends MY3jR {
        public AAnYcst() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class LNd998w extends MY3jR {
        public LNd998w(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends RuntimeException {
        public MY3jR(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class N1vNRFSd extends MY3jR {
        public N1vNRFSd(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class RFQ3AA8 extends MY3jR {
        public RFQ3AA8(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> RFQ3AA8(M m10, List<com.bumptech.glide.load.model.AAnYcst> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public RFQ3AA8(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public JQAVH() {
        wodoxfe.XbU7b xbU7bIvfTYNl = ujcld.MY3jR.ivfTYNl();
        this.zPJpxWz = xbU7bIvfTYNl;
        this.eszJ2B0a = new wjevkne.GU39Hcg(xbU7bIvfTYNl);
        this.aXYSYCVY = new hzs2qn.MY3jR();
        this.eLbhX59K = new hzs2qn.N1vNRFSd();
        this.zDWsfFRp = new hzs2qn.XbU7b();
        this.ivfTYNl = new com.bumptech.glide.load.data.XbU7b();
        this.osx7Pl0E = new pu9bv6dy.XbU7b();
        this.dUI84 = new hzs2qn.AAnYcst();
        bsO5Vo(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    public JQAVH aXYSYCVY(Class cls, Class cls2, wtq3v5k.Lx1jI lx1jI) {
        ivfTYNl("legacy_append", cls, cls2, lx1jI);
        return this;
    }

    public final JQAVH bsO5Vo(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add((String) it2.next());
        }
        arrayList.add("legacy_append");
        this.eLbhX59K.osx7Pl0E(arrayList);
        return this;
    }

    public List dUI84() {
        List listAXYSYCVY = this.dUI84.aXYSYCVY();
        if (listAXYSYCVY.isEmpty()) {
            throw new AAnYcst();
        }
        return listAXYSYCVY;
    }

    public JQAVH eLbhX59K(Class cls, wtq3v5k.LNd998w lNd998w) {
        this.aXYSYCVY.eszJ2B0a(cls, lNd998w);
        return this;
    }

    public JQAVH eszJ2B0a(Class cls, Class cls2, wjevkne.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a.eszJ2B0a(cls, cls2, w7Cnq5);
        return this;
    }

    public JQAVH ivfTYNl(String str, Class cls, Class cls2, wtq3v5k.Lx1jI lx1jI) {
        this.eLbhX59K.eszJ2B0a(str, lx1jI, cls, cls2);
        return this;
    }

    public JQAVH jAM6dcNA(ImageHeaderParser imageHeaderParser) {
        this.dUI84.eszJ2B0a(imageHeaderParser);
        return this;
    }

    public JQAVH mTWLV(Class cls, wtq3v5k.Bv3FS bv3FS) {
        this.zDWsfFRp.eLbhX59K(cls, bv3FS);
        return this;
    }

    public JQAVH n84TFkA9(Class cls, Class cls2, wjevkne.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a.osx7Pl0E(cls, cls2, w7Cnq5);
        return this;
    }

    public AXWzg4r oZ7qYn(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        AXWzg4r aXWzg4rEszJ2B0a = this.rjljd6i.eszJ2B0a(cls, cls2, cls3);
        AXWzg4r aXWzg4r = null;
        if (this.rjljd6i.eLbhX59K(aXWzg4rEszJ2B0a)) {
            return null;
        }
        if (aXWzg4rEszJ2B0a != null) {
            return aXWzg4rEszJ2B0a;
        }
        List listOsx7Pl0E = osx7Pl0E(cls, cls2, cls3);
        if (listOsx7Pl0E.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            aXWzg4r = new AXWzg4r(cls4, cls5, cls6, listOsx7Pl0E, this.zPJpxWz);
        }
        this.rjljd6i.zDWsfFRp(cls4, cls5, cls6, aXWzg4r);
        return aXWzg4r;
    }

    public final List osx7Pl0E(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.eLbhX59K.zDWsfFRp(cls, cls2)) {
            for (Class cls5 : this.osx7Pl0E.aXYSYCVY(cls4, cls3)) {
                arrayList.add(new d14g6x.HicDZW(cls, cls4, cls5, this.eLbhX59K.aXYSYCVY(cls, cls4), this.osx7Pl0E.eszJ2B0a(cls4, cls5), this.zPJpxWz));
            }
        }
        return arrayList;
    }

    public JQAVH oyaOvpOs(Class cls, Class cls2, pu9bv6dy.N1vNRFSd n1vNRFSd) {
        this.osx7Pl0E.eLbhX59K(cls, cls2, n1vNRFSd);
        return this;
    }

    public com.bumptech.glide.load.data.N1vNRFSd q1ORKN(Object obj) {
        return this.ivfTYNl.eszJ2B0a(obj);
    }

    public wtq3v5k.Bv3FS qLLw0g(Jg4Z0Io9 jg4Z0Io9) {
        wtq3v5k.Bv3FS bv3FSAXYSYCVY = this.zDWsfFRp.aXYSYCVY(jg4Z0Io9.eLbhX59K());
        if (bv3FSAXYSYCVY != null) {
            return bv3FSAXYSYCVY;
        }
        throw new LNd998w(jg4Z0Io9.eLbhX59K());
    }

    public JQAVH rJCQt16(String str, Class cls, Class cls2, wtq3v5k.Lx1jI lx1jI) {
        this.eLbhX59K.ivfTYNl(str, lx1jI, cls, cls2);
        return this;
    }

    public List rjljd6i(Object obj) {
        return this.eszJ2B0a.zDWsfFRp(obj);
    }

    public JQAVH rtsRj(com.bumptech.glide.load.data.N1vNRFSd.MY3jR mY3jR) {
        this.ivfTYNl.aXYSYCVY(mY3jR);
        return this;
    }

    public wtq3v5k.LNd998w uTIfLNK0(Object obj) {
        wtq3v5k.LNd998w lNd998wAXYSYCVY = this.aXYSYCVY.aXYSYCVY(obj.getClass());
        if (lNd998wAXYSYCVY != null) {
            return lNd998wAXYSYCVY;
        }
        throw new N1vNRFSd(obj.getClass());
    }

    public boolean uYRSwDm(Jg4Z0Io9 jg4Z0Io9) {
        return this.zDWsfFRp.aXYSYCVY(jg4Z0Io9.eLbhX59K()) != null;
    }

    public JQAVH yxejkub(Class cls, Class cls2, wtq3v5k.Lx1jI lx1jI) {
        rJCQt16("legacy_prepend_all", cls, cls2, lx1jI);
        return this;
    }

    public JQAVH zDWsfFRp(Class cls, wtq3v5k.Bv3FS bv3FS) {
        this.zDWsfFRp.eszJ2B0a(cls, bv3FS);
        return this;
    }

    public List zPJpxWz(Class cls, Class cls2, Class cls3) {
        List listEszJ2B0a = this.oZ7qYn.eszJ2B0a(cls, cls2, cls3);
        if (listEszJ2B0a == null) {
            listEszJ2B0a = new ArrayList();
            Iterator it2 = this.eszJ2B0a.eLbhX59K(cls).iterator();
            while (it2.hasNext()) {
                for (Class cls4 : this.eLbhX59K.zDWsfFRp((Class) it2.next(), cls2)) {
                    if (!this.osx7Pl0E.aXYSYCVY(cls4, cls3).isEmpty() && !listEszJ2B0a.contains(cls4)) {
                        listEszJ2B0a.add(cls4);
                    }
                }
            }
            this.oZ7qYn.aXYSYCVY(cls, cls2, cls3, Collections.unmodifiableList(listEszJ2B0a));
        }
        return listEszJ2B0a;
    }
}
