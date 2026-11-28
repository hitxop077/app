package wtq3v5k;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements XbU7b {
    public final androidx.collection.MY3jR aXYSYCVY = new wjvz9nzo.AAnYcst();

    public static void osx7Pl0E(GU39Hcg gU39Hcg, Object obj, MessageDigest messageDigest) {
        gU39Hcg.dUI84(obj, messageDigest);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            osx7Pl0E((GU39Hcg) this.aXYSYCVY.zPJpxWz(i10), this.aXYSYCVY.uYRSwDm(i10), messageDigest);
        }
    }

    public Object eLbhX59K(GU39Hcg gU39Hcg) {
        return this.aXYSYCVY.containsKey(gU39Hcg) ? this.aXYSYCVY.get(gU39Hcg) : gU39Hcg.eLbhX59K();
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof HicDZW) {
            return this.aXYSYCVY.equals(((HicDZW) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public HicDZW ivfTYNl(GU39Hcg gU39Hcg, Object obj) {
        this.aXYSYCVY.put(gU39Hcg, obj);
        return this;
    }

    public String toString() {
        return "Options{values=" + this.aXYSYCVY + '}';
    }

    public void zDWsfFRp(HicDZW hicDZW) {
        this.aXYSYCVY.qLLw0g(hicDZW.aXYSYCVY);
    }
}
