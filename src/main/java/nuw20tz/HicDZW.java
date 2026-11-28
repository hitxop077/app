package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends HTDmd.AAnYcst {
    public final HTDmd aXYSYCVY;
    public final int eszJ2B0a;

    public HicDZW(int i10, HTDmd hTDmd) {
        this.eszJ2B0a = i10;
        if (hTDmd == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.aXYSYCVY = hTDmd;
    }

    @Override // nuw20tz.HTDmd.AAnYcst
    public HTDmd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HTDmd.AAnYcst) {
            HTDmd.AAnYcst aAnYcst = (HTDmd.AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.eszJ2B0a() && this.aXYSYCVY.equals(aAnYcst.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // nuw20tz.HTDmd.AAnYcst
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.eszJ2B0a + ", surfaceOutput=" + this.aXYSYCVY + "}";
    }
}
