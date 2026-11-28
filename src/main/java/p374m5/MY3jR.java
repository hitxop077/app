package p374m5;

import p189g5.RFQ3AA8;
import p281j5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements Runnable {
    public p128e5.MY3jR gmzPK;
    public AAnYcst njNibPNp;
    public p128e5.AAnYcst vo5p9AUA;

    public MY3jR(AAnYcst aAnYcst, p128e5.AAnYcst aAnYcst2, p128e5.MY3jR mY3jR) {
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = aAnYcst2;
        this.gmzPK = mY3jR;
    }

    public final void aXYSYCVY(p343l5.MY3jR mY3jR) {
        if (this.vo5p9AUA.ivfTYNl(mY3jR)) {
            this.vo5p9AUA.zDWsfFRp();
        }
    }

    public Boolean eLbhX59K() {
        AAnYcst aAnYcst = this.njNibPNp;
        return (aAnYcst == null || aAnYcst.zDWsfFRp() == null) ? Boolean.FALSE : Boolean.TRUE;
    }

    public p343l5.MY3jR eszJ2B0a() {
        p343l5.MY3jR mY3jREszJ2B0a = RFQ3AA8.eszJ2B0a(this.njNibPNp, this.gmzPK.eszJ2B0a(), this.vo5p9AUA.eLbhX59K());
        this.vo5p9AUA.eszJ2B0a(mY3jREszJ2B0a);
        mY3jREszJ2B0a.zDWsfFRp();
        return mY3jREszJ2B0a;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (eLbhX59K().booleanValue()) {
                aXYSYCVY(eszJ2B0a());
            }
        } catch (Exception e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            e10.toString();
        }
    }
}
