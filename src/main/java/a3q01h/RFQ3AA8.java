package a3q01h;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends GU39Hcg {
    public final ksex6.MY3jR aXYSYCVY;
    public final ksex6.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final String zDWsfFRp;

    public RFQ3AA8(Context context, ksex6.MY3jR mY3jR, ksex6.MY3jR mY3jR2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.eszJ2B0a = context;
        if (mY3jR == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.aXYSYCVY = mY3jR;
        if (mY3jR2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.eLbhX59K = mY3jR2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.zDWsfFRp = str;
    }

    @Override // a3q01h.GU39Hcg
    public Context aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // a3q01h.GU39Hcg
    public String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (this.eszJ2B0a.equals(gU39Hcg.aXYSYCVY()) && this.aXYSYCVY.equals(gU39Hcg.ivfTYNl()) && this.eLbhX59K.equals(gU39Hcg.zDWsfFRp()) && this.zDWsfFRp.equals(gU39Hcg.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode();
    }

    @Override // a3q01h.GU39Hcg
    public ksex6.MY3jR ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.eszJ2B0a + ", wallClock=" + this.aXYSYCVY + ", monotonicClock=" + this.eLbhX59K + ", backendName=" + this.zDWsfFRp + "}";
    }

    @Override // a3q01h.GU39Hcg
    public ksex6.MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }
}
