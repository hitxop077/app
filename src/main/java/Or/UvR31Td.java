package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class UvR31Td extends I1KGSb0S {
    public BigInteger gmzPK;

    public UvR31Td(BigInteger bigInteger, UjGBKKw ujGBKKw) {
        super(false, ujGBKKw);
        this.gmzPK = bigInteger;
    }

    public BigInteger eLbhX59K() {
        return this.gmzPK;
    }

    @Override // Or.I1KGSb0S
    public boolean equals(Object obj) {
        return (obj instanceof UvR31Td) && ((UvR31Td) obj).eLbhX59K().equals(this.gmzPK) && super.equals(obj);
    }

    @Override // Or.I1KGSb0S
    public int hashCode() {
        return this.gmzPK.hashCode() ^ super.hashCode();
    }
}
