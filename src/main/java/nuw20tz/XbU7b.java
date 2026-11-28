package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends Jg4Z0Io9.MY3jR {
    public final Throwable aXYSYCVY;
    public final int eszJ2B0a;

    public XbU7b(int i10, Throwable th2) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = th2;
    }

    @Override // nuw20tz.Jg4Z0Io9.MY3jR
    public Throwable eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Jg4Z0Io9.MY3jR) {
            Jg4Z0Io9.MY3jR mY3jR = (Jg4Z0Io9.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.zDWsfFRp() && ((th2 = this.aXYSYCVY) != null ? th2.equals(mY3jR.eLbhX59K()) : mY3jR.eLbhX59K() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.eszJ2B0a ^ 1000003) * 1000003;
        Throwable th2 = this.aXYSYCVY;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.eszJ2B0a + ", cause=" + this.aXYSYCVY + "}";
    }

    @Override // nuw20tz.Jg4Z0Io9.MY3jR
    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
