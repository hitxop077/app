package qszy7qz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends LNd998w {
    public final Object aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final Integer eszJ2B0a;
    public final W7Cnq5 zDWsfFRp;

    public MY3jR(Integer num, Object obj, XbU7b xbU7b, W7Cnq5 w7Cnq5, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.aXYSYCVY = obj;
        if (xbU7b == null) {
            throw new NullPointerException("Null priority");
        }
        this.eLbhX59K = xbU7b;
        this.zDWsfFRp = w7Cnq5;
    }

    @Override // qszy7qz.LNd998w
    public N1vNRFSd aXYSYCVY() {
        return null;
    }

    @Override // qszy7qz.LNd998w
    public Object eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        W7Cnq5 w7Cnq5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            Integer num = this.eszJ2B0a;
            if (num != null ? num.equals(lNd998w.eszJ2B0a()) : lNd998w.eszJ2B0a() == null) {
                if (this.aXYSYCVY.equals(lNd998w.eLbhX59K()) && this.eLbhX59K.equals(lNd998w.zDWsfFRp()) && ((w7Cnq5 = this.zDWsfFRp) != null ? w7Cnq5.equals(lNd998w.ivfTYNl()) : lNd998w.ivfTYNl() == null)) {
                    lNd998w.aXYSYCVY();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qszy7qz.LNd998w
    public Integer eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        W7Cnq5 w7Cnq5 = this.zDWsfFRp;
        return (iHashCode ^ (w7Cnq5 != null ? w7Cnq5.hashCode() : 0)) * 1000003;
    }

    @Override // qszy7qz.LNd998w
    public W7Cnq5 ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "Event{code=" + this.eszJ2B0a + ", payload=" + this.aXYSYCVY + ", priority=" + this.eLbhX59K + ", productData=" + this.zDWsfFRp + ", eventContext=" + ((Object) null) + "}";
    }

    @Override // qszy7qz.LNd998w
    public XbU7b zDWsfFRp() {
        return this.eLbhX59K;
    }
}
