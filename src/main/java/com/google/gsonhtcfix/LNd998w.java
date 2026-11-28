package com.google.gsonhtcfix;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final Map aXYSYCVY;
    public final boolean dUI84;
    public final List eLbhX59K;
    public final ThreadLocal eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final com.google.gsonhtcfix.XbU7b rjljd6i;
    public final com.google.gsonhtcfix.internal.RFQ3AA8 zDWsfFRp;
    public final VVpVRy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements VVpVRy {
        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: com.google.gsonhtcfix.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0898LNd998w extends U080F {
        public C0898LNd998w() {
        }

        @Override // com.google.gsonhtcfix.U080F
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Number number) throws IOException {
            if (number == null) {
                mY3jR.rJCQt16();
                return;
            }
            LNd998w.this.aXYSYCVY(number.floatValue());
            mY3jR.egsKh(number);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.google.gsonhtcfix.XbU7b {
        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends U080F {
        public N1vNRFSd() {
        }

        @Override // com.google.gsonhtcfix.U080F
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Number number) throws IOException {
            if (number == null) {
                mY3jR.rJCQt16();
            } else {
                mY3jR.f4bPf(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends U080F {
        public RFQ3AA8() {
        }

        @Override // com.google.gsonhtcfix.U080F
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Number number) throws IOException {
            if (number == null) {
                mY3jR.rJCQt16();
                return;
            }
            LNd998w.this.aXYSYCVY(number.doubleValue());
            mY3jR.egsKh(number);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends U080F {
        public U080F eszJ2B0a;

        @Override // com.google.gsonhtcfix.U080F
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Object obj) {
            U080F u080f = this.eszJ2B0a;
            if (u080f == null) {
                throw new IllegalStateException();
            }
            u080f.aXYSYCVY(mY3jR, obj);
        }

        public void eLbhX59K(U080F u080f) {
            if (this.eszJ2B0a != null) {
                throw new AssertionError();
            }
            this.eszJ2B0a = u080f;
        }
    }

    public LNd998w() {
        this(com.google.gsonhtcfix.internal.LNd998w.vskcqLTQ, com.google.gsonhtcfix.AAnYcst.IDENTITY, Collections.EMPTY_MAP, false, false, false, true, false, false, SFMiYa.DEFAULT, Collections.EMPTY_LIST);
    }

    public final void aXYSYCVY(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public U080F dUI84(VI3TfJlk vI3TfJlk, p641v0.MY3jR mY3jR) {
        boolean z10 = false;
        for (VI3TfJlk vI3TfJlk2 : this.eLbhX59K) {
            if (z10) {
                U080F u080fEszJ2B0a = vI3TfJlk2.eszJ2B0a(this, mY3jR);
                if (u080fEszJ2B0a != null) {
                    return u080fEszJ2B0a;
                }
            } else if (vI3TfJlk2 == vI3TfJlk) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + mY3jR);
    }

    public final U080F eLbhX59K(boolean z10) {
        return z10 ? p611u0.Lx1jI.mTWLV : new RFQ3AA8();
    }

    public U080F ivfTYNl(Class cls) {
        return osx7Pl0E(p641v0.MY3jR.eszJ2B0a(cls));
    }

    public void mTWLV(Object obj, Type type, p670w0.MY3jR mY3jR) {
        U080F u080fOsx7Pl0E = osx7Pl0E(p641v0.MY3jR.aXYSYCVY(type));
        boolean zUTIfLNK0 = mY3jR.uTIfLNK0();
        mY3jR.eTQUrp(true);
        boolean zQ1ORKN = mY3jR.q1ORKN();
        mY3jR.bsO5Vo(this.osx7Pl0E);
        boolean zQLLw0g = mY3jR.qLLw0g();
        mY3jR.jdF33N(this.ivfTYNl);
        try {
            try {
                u080fOsx7Pl0E.aXYSYCVY(mY3jR, obj);
                mY3jR.eTQUrp(zUTIfLNK0);
                mY3jR.bsO5Vo(zQ1ORKN);
                mY3jR.jdF33N(zQLLw0g);
            } catch (IOException e10) {
                throw new GU39Hcg(e10);
            }
        } catch (Throwable th2) {
            mY3jR.eTQUrp(zUTIfLNK0);
            mY3jR.bsO5Vo(zQ1ORKN);
            mY3jR.jdF33N(zQLLw0g);
            throw th2;
        }
    }

    public final U080F oZ7qYn(SFMiYa sFMiYa) {
        return sFMiYa == SFMiYa.DEFAULT ? p611u0.Lx1jI.uYRSwDm : new N1vNRFSd();
    }

    public U080F osx7Pl0E(p641v0.MY3jR mY3jR) {
        boolean z10;
        U080F u080f = (U080F) this.aXYSYCVY.get(mY3jR);
        if (u080f != null) {
            return u080f;
        }
        Map map = (Map) this.eszJ2B0a.get();
        if (map == null) {
            map = new HashMap();
            this.eszJ2B0a.set(map);
            z10 = true;
        } else {
            z10 = false;
        }
        XbU7b xbU7b = (XbU7b) map.get(mY3jR);
        if (xbU7b != null) {
            return xbU7b;
        }
        try {
            XbU7b xbU7b2 = new XbU7b();
            map.put(mY3jR, xbU7b2);
            Iterator it2 = this.eLbhX59K.iterator();
            while (it2.hasNext()) {
                U080F u080fEszJ2B0a = ((VI3TfJlk) it2.next()).eszJ2B0a(this, mY3jR);
                if (u080fEszJ2B0a != null) {
                    xbU7b2.eLbhX59K(u080fEszJ2B0a);
                    this.aXYSYCVY.put(mY3jR, u080fEszJ2B0a);
                    map.remove(mY3jR);
                    if (z10) {
                        this.eszJ2B0a.remove();
                    }
                    return u080fEszJ2B0a;
                }
            }
            throw new IllegalArgumentException("GSON cannot handle " + mY3jR);
        } catch (Throwable th2) {
            map.remove(mY3jR);
            if (z10) {
                this.eszJ2B0a.remove();
            }
            throw th2;
        }
    }

    public String q1ORKN(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        yxejkub(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String qLLw0g(Object obj) {
        return obj == null ? zPJpxWz(HicDZW.njNibPNp) : q1ORKN(obj, obj.getClass());
    }

    public final p670w0.MY3jR rjljd6i(Writer writer) throws IOException {
        if (this.dUI84) {
            writer.write(")]}'\n");
        }
        p670w0.MY3jR mY3jR = new p670w0.MY3jR(writer);
        if (this.oZ7qYn) {
            mY3jR.mK94T("  ");
        }
        mY3jR.jdF33N(this.ivfTYNl);
        return mY3jR;
    }

    public String toString() {
        return "{serializeNulls:" + this.ivfTYNl + "factories:" + this.eLbhX59K + ",instanceCreators:" + this.zDWsfFRp + "}";
    }

    public void uTIfLNK0(W7Cnq5 w7Cnq5, Appendable appendable) {
        try {
            uYRSwDm(w7Cnq5, rjljd6i(com.google.gsonhtcfix.internal.HicDZW.aXYSYCVY(appendable)));
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void uYRSwDm(W7Cnq5 w7Cnq5, p670w0.MY3jR mY3jR) {
        boolean zUTIfLNK0 = mY3jR.uTIfLNK0();
        mY3jR.eTQUrp(true);
        boolean zQ1ORKN = mY3jR.q1ORKN();
        mY3jR.bsO5Vo(this.osx7Pl0E);
        boolean zQLLw0g = mY3jR.qLLw0g();
        mY3jR.jdF33N(this.ivfTYNl);
        try {
            try {
                com.google.gsonhtcfix.internal.HicDZW.eszJ2B0a(w7Cnq5, mY3jR);
                mY3jR.eTQUrp(zUTIfLNK0);
                mY3jR.bsO5Vo(zQ1ORKN);
                mY3jR.jdF33N(zQLLw0g);
            } catch (IOException e10) {
                throw new GU39Hcg(e10);
            }
        } catch (Throwable th2) {
            mY3jR.eTQUrp(zUTIfLNK0);
            mY3jR.bsO5Vo(zQ1ORKN);
            mY3jR.jdF33N(zQLLw0g);
            throw th2;
        }
    }

    public void yxejkub(Object obj, Type type, Appendable appendable) {
        try {
            mTWLV(obj, type, rjljd6i(com.google.gsonhtcfix.internal.HicDZW.aXYSYCVY(appendable)));
        } catch (IOException e10) {
            throw new GU39Hcg(e10);
        }
    }

    public final U080F zDWsfFRp(boolean z10) {
        return z10 ? p611u0.Lx1jI.yxejkub : new C0898LNd998w();
    }

    public String zPJpxWz(W7Cnq5 w7Cnq5) {
        StringWriter stringWriter = new StringWriter();
        uTIfLNK0(w7Cnq5, stringWriter);
        return stringWriter.toString();
    }

    public LNd998w(com.google.gsonhtcfix.internal.LNd998w lNd998w, com.google.gsonhtcfix.RFQ3AA8 rfq3aa8, Map map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, SFMiYa sFMiYa, List list) {
        this.eszJ2B0a = new ThreadLocal();
        this.aXYSYCVY = Collections.synchronizedMap(new HashMap());
        this.rjljd6i = new MY3jR();
        this.zPJpxWz = new AAnYcst();
        com.google.gsonhtcfix.internal.RFQ3AA8 rfq3aa9 = new com.google.gsonhtcfix.internal.RFQ3AA8(map);
        this.zDWsfFRp = rfq3aa9;
        this.ivfTYNl = z10;
        this.dUI84 = z12;
        this.osx7Pl0E = z13;
        this.oZ7qYn = z14;
        ArrayList arrayList = new ArrayList();
        arrayList.add(p611u0.Lx1jI.sVizei);
        arrayList.add(p611u0.XbU7b.aXYSYCVY);
        arrayList.add(lNd998w);
        arrayList.addAll(list);
        arrayList.add(p611u0.Lx1jI.c1pvtY);
        arrayList.add(p611u0.Lx1jI.uTIfLNK0);
        arrayList.add(p611u0.Lx1jI.dUI84);
        arrayList.add(p611u0.Lx1jI.rjljd6i);
        arrayList.add(p611u0.Lx1jI.qLLw0g);
        arrayList.add(p611u0.Lx1jI.eLbhX59K(Long.TYPE, Long.class, oZ7qYn(sFMiYa)));
        arrayList.add(p611u0.Lx1jI.eLbhX59K(Double.TYPE, Double.class, eLbhX59K(z15)));
        arrayList.add(p611u0.Lx1jI.eLbhX59K(Float.TYPE, Float.class, zDWsfFRp(z15)));
        arrayList.add(p611u0.Lx1jI.jAM6dcNA);
        arrayList.add(p611u0.Lx1jI.oyaOvpOs);
        arrayList.add(p611u0.Lx1jI.mK94T);
        arrayList.add(p611u0.Lx1jI.nyeBEo);
        arrayList.add(p611u0.Lx1jI.aXYSYCVY(BigDecimal.class, p611u0.Lx1jI.bsO5Vo));
        arrayList.add(p611u0.Lx1jI.aXYSYCVY(BigInteger.class, p611u0.Lx1jI.sMxPLer));
        arrayList.add(p611u0.Lx1jI.jdF33N);
        arrayList.add(p611u0.Lx1jI.fk0tr);
        arrayList.add(p611u0.Lx1jI.d3penA);
        arrayList.add(p611u0.Lx1jI.aNB31q);
        arrayList.add(p611u0.Lx1jI.egsKh);
        arrayList.add(p611u0.Lx1jI.zDWsfFRp);
        arrayList.add(p611u0.RFQ3AA8.zDWsfFRp);
        arrayList.add(p611u0.Lx1jI.sgXstV);
        arrayList.add(p611u0.HicDZW.aXYSYCVY);
        arrayList.add(p611u0.GU39Hcg.aXYSYCVY);
        arrayList.add(p611u0.Lx1jI.f4bPf);
        arrayList.add(p611u0.MY3jR.eLbhX59K);
        arrayList.add(p611u0.Lx1jI.m7KrVcu);
        arrayList.add(p611u0.Lx1jI.aXYSYCVY);
        arrayList.add(new p611u0.AAnYcst(rfq3aa9));
        arrayList.add(new p611u0.N1vNRFSd(rfq3aa9, z11));
        arrayList.add(new p611u0.W7Cnq5(rfq3aa9, rfq3aa8, lNd998w));
        this.eLbhX59K = Collections.unmodifiableList(arrayList);
    }
}
