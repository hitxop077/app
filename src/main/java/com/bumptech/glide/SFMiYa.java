package com.bumptech.glide;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa implements Cloneable {
    public tef9i2.W7Cnq5 njNibPNp = tef9i2.N1vNRFSd.eLbhX59K();

    public final tef9i2.W7Cnq5 aXYSYCVY() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SFMiYa) {
            return wjvz9nzo.Bv3FS.ivfTYNl(this.njNibPNp, ((SFMiYa) obj).njNibPNp);
        }
        return false;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final SFMiYa clone() {
        try {
            return (SFMiYa) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public int hashCode() {
        tef9i2.W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            return w7Cnq5.hashCode();
        }
        return 0;
    }

    public final SFMiYa ivfTYNl(tef9i2.W7Cnq5 w7Cnq5) {
        this.njNibPNp = (tef9i2.W7Cnq5) wjvz9nzo.Lx1jI.zDWsfFRp(w7Cnq5);
        return eLbhX59K();
    }

    public final SFMiYa zDWsfFRp(int i10) {
        return ivfTYNl(new tef9i2.GU39Hcg(i10));
    }

    public final SFMiYa eLbhX59K() {
        return this;
    }
}
