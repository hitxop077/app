package j8gbpy;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements Iterable {
    public RFQ3AA8 njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public WeakHashMap gmzPK = new WeakHashMap();
    public int zYD7SXW6 = 0;

    /* JADX INFO: renamed from: j8gbpy.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1471AAnYcst extends N1vNRFSd {
        public C1471AAnYcst(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            super(rfq3aa8, rfq3aa9);
        }

        @Override // j8gbpy.AAnYcst.N1vNRFSd
        public RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.gmzPK;
        }

        @Override // j8gbpy.AAnYcst.N1vNRFSd
        public RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.zYD7SXW6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Iterator, XbU7b {
        public RFQ3AA8 njNibPNp;
        public boolean vo5p9AUA = true;

        public LNd998w() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.vo5p9AUA) {
                this.vo5p9AUA = false;
                this.njNibPNp = AAnYcst.this.njNibPNp;
            } else {
                RFQ3AA8 rfq3aa8 = this.njNibPNp;
                this.njNibPNp = rfq3aa8 != null ? rfq3aa8.gmzPK : null;
            }
            return this.njNibPNp;
        }

        @Override // j8gbpy.AAnYcst.XbU7b
        public void eszJ2B0a(RFQ3AA8 rfq3aa8) {
            RFQ3AA8 rfq3aa9 = this.njNibPNp;
            if (rfq3aa8 == rfq3aa9) {
                RFQ3AA8 rfq3aa10 = rfq3aa9.zYD7SXW6;
                this.njNibPNp = rfq3aa10;
                this.vo5p9AUA = rfq3aa10 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.vo5p9AUA) {
                return AAnYcst.this.njNibPNp != null;
            }
            RFQ3AA8 rfq3aa8 = this.njNibPNp;
            return (rfq3aa8 == null || rfq3aa8.gmzPK == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends N1vNRFSd {
        public MY3jR(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            super(rfq3aa8, rfq3aa9);
        }

        @Override // j8gbpy.AAnYcst.N1vNRFSd
        public RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.zYD7SXW6;
        }

        @Override // j8gbpy.AAnYcst.N1vNRFSd
        public RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd implements Iterator, XbU7b {
        public RFQ3AA8 njNibPNp;
        public RFQ3AA8 vo5p9AUA;

        public N1vNRFSd(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            this.njNibPNp = rfq3aa9;
            this.vo5p9AUA = rfq3aa8;
        }

        public abstract RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8);

        public abstract RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8);

        @Override // j8gbpy.AAnYcst.XbU7b
        public void eszJ2B0a(RFQ3AA8 rfq3aa8) {
            if (this.njNibPNp == rfq3aa8 && rfq3aa8 == this.vo5p9AUA) {
                this.vo5p9AUA = null;
                this.njNibPNp = null;
            }
            RFQ3AA8 rfq3aa9 = this.njNibPNp;
            if (rfq3aa9 == rfq3aa8) {
                this.njNibPNp = aXYSYCVY(rfq3aa9);
            }
            if (this.vo5p9AUA == rfq3aa8) {
                this.vo5p9AUA = ivfTYNl();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        public final RFQ3AA8 ivfTYNl() {
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            RFQ3AA8 rfq3aa9 = this.njNibPNp;
            if (rfq3aa8 == rfq3aa9 || rfq3aa9 == null) {
                return null;
            }
            return eLbhX59K(rfq3aa8);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            this.vo5p9AUA = ivfTYNl();
            return rfq3aa8;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Map.Entry {
        public RFQ3AA8 gmzPK;
        public final Object njNibPNp;
        public final Object vo5p9AUA;
        public RFQ3AA8 zYD7SXW6;

        public RFQ3AA8(Object obj, Object obj2) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.njNibPNp.equals(rfq3aa8.njNibPNp) && this.vo5p9AUA.equals(rfq3aa8.vo5p9AUA);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.njNibPNp;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.vo5p9AUA;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.njNibPNp.hashCode() ^ this.vo5p9AUA.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.njNibPNp + SFMiYa.EQUAL_TO + this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void eszJ2B0a(RFQ3AA8 rfq3aa8);
    }

    public Map.Entry aXYSYCVY() {
        return this.njNibPNp;
    }

    public RFQ3AA8 dUI84(Object obj, Object obj2) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(obj, obj2);
        this.zYD7SXW6++;
        RFQ3AA8 rfq3aa9 = this.vo5p9AUA;
        if (rfq3aa9 == null) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = rfq3aa8;
            return rfq3aa8;
        }
        rfq3aa9.gmzPK = rfq3aa8;
        rfq3aa8.zYD7SXW6 = rfq3aa9;
        this.vo5p9AUA = rfq3aa8;
        return rfq3aa8;
    }

    public Iterator descendingIterator() {
        C1471AAnYcst c1471AAnYcst = new C1471AAnYcst(this.vo5p9AUA, this.njNibPNp);
        this.gmzPK.put(c1471AAnYcst, Boolean.FALSE);
        return c1471AAnYcst;
    }

    public RFQ3AA8 eLbhX59K(Object obj) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        while (rfq3aa8 != null && !rfq3aa8.njNibPNp.equals(obj)) {
            rfq3aa8 = rfq3aa8.gmzPK;
        }
        return rfq3aa8;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        if (size() != aAnYcst.size()) {
            return false;
        }
        Iterator it2 = iterator();
        Iterator it3 = aAnYcst.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object next = it3.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it2.hasNext() || it3.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator it2 = iterator();
        int iHashCode = 0;
        while (it2.hasNext()) {
            iHashCode += ((Map.Entry) it2.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        MY3jR mY3jR = new MY3jR(this.njNibPNp, this.vo5p9AUA);
        this.gmzPK.put(mY3jR, Boolean.FALSE);
        return mY3jR;
    }

    public Map.Entry ivfTYNl() {
        return this.vo5p9AUA;
    }

    public Object q1ORKN(Object obj) {
        RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(obj);
        if (rfq3aa8ELbhX59K == null) {
            return null;
        }
        this.zYD7SXW6--;
        if (!this.gmzPK.isEmpty()) {
            Iterator it2 = this.gmzPK.keySet().iterator();
            while (it2.hasNext()) {
                ((XbU7b) it2.next()).eszJ2B0a(rfq3aa8ELbhX59K);
            }
        }
        RFQ3AA8 rfq3aa8 = rfq3aa8ELbhX59K.zYD7SXW6;
        if (rfq3aa8 != null) {
            rfq3aa8.gmzPK = rfq3aa8ELbhX59K.gmzPK;
        } else {
            this.njNibPNp = rfq3aa8ELbhX59K.gmzPK;
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8ELbhX59K.gmzPK;
        if (rfq3aa9 != null) {
            rfq3aa9.zYD7SXW6 = rfq3aa8;
        } else {
            this.vo5p9AUA = rfq3aa8;
        }
        rfq3aa8ELbhX59K.gmzPK = null;
        rfq3aa8ELbhX59K.zYD7SXW6 = null;
        return rfq3aa8ELbhX59K.vo5p9AUA;
    }

    public Object qLLw0g(Object obj, Object obj2) {
        RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(obj);
        if (rfq3aa8ELbhX59K != null) {
            return rfq3aa8ELbhX59K.vo5p9AUA;
        }
        dUI84(obj, obj2);
        return null;
    }

    public int size() {
        return this.zYD7SXW6;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            sb2.append(((Map.Entry) it2.next()).toString());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public LNd998w zDWsfFRp() {
        LNd998w lNd998w = new LNd998w();
        this.gmzPK.put(lNd998w, Boolean.FALSE);
        return lNd998w;
    }
}
