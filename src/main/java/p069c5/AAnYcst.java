package p069c5;

import android.content.Context;
import p099d5.MY3jR;
import p220h5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public String aXYSYCVY = null;
    public String eLbhX59K;
    public final Context eszJ2B0a;
    public String zDWsfFRp;

    public AAnYcst(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("The constructor parameters cannot be null!!!");
        }
        this.eszJ2B0a = context.getApplicationContext();
    }

    public void aXYSYCVY(int i10, RFQ3AA8 rfq3aa8) {
        if (i10 == 1) {
            rfq3aa8.osx7Pl0E("Network Error");
            rfq3aa8.dUI84(false);
            return;
        }
        if (i10 == 200) {
            rfq3aa8.osx7Pl0E(null);
            rfq3aa8.dUI84(true);
            return;
        }
        if (i10 == 202) {
            rfq3aa8.osx7Pl0E(null);
            rfq3aa8.dUI84(true);
            return;
        }
        if (i10 == 403) {
            rfq3aa8.osx7Pl0E("Forbidden");
            rfq3aa8.ivfTYNl(true);
            rfq3aa8.dUI84(false);
            return;
        }
        if (i10 == 500) {
            rfq3aa8.osx7Pl0E("Server Error");
            rfq3aa8.dUI84(false);
            return;
        }
        if (i10 == 400) {
            rfq3aa8.osx7Pl0E("Invalid Request");
            rfq3aa8.ivfTYNl(true);
            rfq3aa8.dUI84(false);
            rfq3aa8.zDWsfFRp(true);
            return;
        }
        if (i10 != 401) {
            rfq3aa8.osx7Pl0E("UnKnown Error");
            rfq3aa8.dUI84(false);
        } else {
            rfq3aa8.osx7Pl0E("Unauthorized");
            rfq3aa8.ivfTYNl(true);
            rfq3aa8.dUI84(false);
        }
    }

    public RFQ3AA8 eLbhX59K(MY3jR.C0781MY3jR c0781MY3jR, MY3jR mY3jR, Class cls) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        aXYSYCVY(c0781MY3jR.eszJ2B0a, rfq3aa8);
        return rfq3aa8;
    }
}
