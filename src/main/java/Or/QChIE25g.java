package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class QChIE25g extends I1KGSb0S {
    public BigInteger gmzPK;

    public QChIE25g(BigInteger bigInteger, UjGBKKw ujGBKKw) {
        super(true, ujGBKKw);
        this.gmzPK = bigInteger;
    }

    public BigInteger eLbhX59K() {
        return this.gmzPK;
    }

    @Override // Or.I1KGSb0S
    public boolean equals(Object obj) {
        if ((obj instanceof QChIE25g) && ((QChIE25g) obj).eLbhX59K().equals(this.gmzPK)) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // Or.I1KGSb0S
    public int hashCode() {
        return eLbhX59K().hashCode();
    }
}
