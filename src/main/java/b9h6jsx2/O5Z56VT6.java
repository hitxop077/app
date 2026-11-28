package b9h6jsx2;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import p122e.AfGFIA;
import p122e.AliKj1I;
import p122e.ItX6BnZf;
import p122e.LksRT6;
import p122e.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O5Z56VT6 {
    public static final Charset eszJ2B0a = Charset.forName("UTF-8");

    public static ItX6BnZf aXYSYCVY(AliKj1I aliKj1I) {
        ItX6BnZf.AAnYcst aAnYcstEImdmIyv = ItX6BnZf.sVizei().eImdmIyv(aliKj1I.rrOpSI());
        Iterator it2 = aliKj1I.m7KrVcu().iterator();
        while (it2.hasNext()) {
            aAnYcstEImdmIyv.c1pvtY(eszJ2B0a((AliKj1I.RFQ3AA8) it2.next()));
        }
        return (ItX6BnZf) aAnYcstEImdmIyv.uYRSwDm();
    }

    public static void eLbhX59K(AliKj1I.RFQ3AA8 rfq3aa8) throws GeneralSecurityException {
        if (!rfq3aa8.hOK23P5()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(rfq3aa8.sVizei())));
        }
        if (rfq3aa8.m7KrVcu() == AfGFIA.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(rfq3aa8.sVizei())));
        }
        if (rfq3aa8.rrOpSI() == RkdvoZ.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(rfq3aa8.sVizei())));
        }
    }

    public static ItX6BnZf.RFQ3AA8 eszJ2B0a(AliKj1I.RFQ3AA8 rfq3aa8) {
        return (ItX6BnZf.RFQ3AA8) ItX6BnZf.RFQ3AA8.sVizei().eTQUrp(rfq3aa8.fIz14cTt().sVizei()).mK94T(rfq3aa8.rrOpSI()).eImdmIyv(rfq3aa8.m7KrVcu()).c1pvtY(rfq3aa8.sVizei()).uYRSwDm();
    }

    public static void zDWsfFRp(AliKj1I aliKj1I) throws GeneralSecurityException {
        int iRrOpSI = aliKj1I.rrOpSI();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        for (AliKj1I.RFQ3AA8 rfq3aa8 : aliKj1I.m7KrVcu()) {
            if (rfq3aa8.rrOpSI() == RkdvoZ.ENABLED) {
                eLbhX59K(rfq3aa8);
                if (rfq3aa8.sVizei() == iRrOpSI) {
                    if (z10) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z10 = true;
                }
                if (rfq3aa8.fIz14cTt().fIz14cTt() != LksRT6.RFQ3AA8.ASYMMETRIC_PUBLIC) {
                    z11 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z10 && !z11) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
