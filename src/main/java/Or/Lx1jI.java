package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends W7Cnq5 {
    public BigInteger gmzPK;

    public Lx1jI(BigInteger bigInteger, JQAVH jqavh) {
        super(true, jqavh);
        this.gmzPK = bigInteger;
    }

    public BigInteger eLbhX59K() {
        return this.gmzPK;
    }

    @Override // Or.W7Cnq5
    public boolean equals(Object obj) {
        return (obj instanceof Lx1jI) && ((Lx1jI) obj).eLbhX59K().equals(this.gmzPK) && super.equals(obj);
    }

    @Override // Or.W7Cnq5
    public int hashCode() {
        return this.gmzPK.hashCode() ^ super.hashCode();
    }
}
