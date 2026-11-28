package dyjja;

import java.security.MessageDigest;
import wjvz9nzo.Lx1jI;
import wtq3v5k.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements XbU7b {
    public final Object aXYSYCVY;

    public AAnYcst(Object obj) {
        this.aXYSYCVY = Lx1jI.zDWsfFRp(obj);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update(this.aXYSYCVY.toString().getBytes(XbU7b.eszJ2B0a));
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof AAnYcst) {
            return this.aXYSYCVY.equals(((AAnYcst) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.aXYSYCVY + '}';
    }
}
