package p756z;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd {
    public final int aXYSYCVY;
    public final List eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR {
        public int aXYSYCVY;
        public List eLbhX59K;
        public String eszJ2B0a;
        public byte zDWsfFRp;

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR aXYSYCVY(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.eLbhX59K = list;
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR eLbhX59K(int i10) {
            this.aXYSYCVY = i10;
            this.zDWsfFRp = (byte) (this.zDWsfFRp | 1);
            return this;
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd eszJ2B0a() {
            String str;
            List list;
            if (this.zDWsfFRp == 1 && (str = this.eszJ2B0a) != null && (list = this.eLbhX59K) != null) {
                return new NUIvmoc(str, this.aXYSYCVY, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.eszJ2B0a == null) {
                sb2.append(" name");
            }
            if ((1 & this.zDWsfFRp) == 0) {
                sb2.append(" importance");
            }
            if (this.eLbhX59K == null) {
                sb2.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR
        public ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR zDWsfFRp(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.eszJ2B0a = str;
            return this;
        }
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd
    public List aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd) {
            ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd abstractC2380N1vNRFSd = (ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd) obj;
            if (this.eszJ2B0a.equals(abstractC2380N1vNRFSd.zDWsfFRp()) && this.aXYSYCVY == abstractC2380N1vNRFSd.eLbhX59K() && this.eLbhX59K.equals(abstractC2380N1vNRFSd.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.eszJ2B0a + ", importance=" + this.aXYSYCVY + ", frames=" + this.eLbhX59K + "}";
    }

    @Override // z.ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd
    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public NUIvmoc(String str, int i10, List list) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = list;
    }
}
