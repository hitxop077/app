package b9h6jsx2;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Iterator;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import p122e.AfGFIA;
import p122e.AliKj1I;
import p122e.IMpOqqn;
import p122e.LksRT6;
import p122e.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH {
    public final AliKj1I.AAnYcst eszJ2B0a;

    public JQAVH(AliKj1I.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public static int dUI84() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i10 = 0;
        while (i10 == 0) {
            secureRandom.nextBytes(bArr);
            i10 = ((bArr[0] & ByteCompanionObject.MAX_VALUE) << 24) | ((bArr[1] & UByte.MAX_VALUE) << 16) | ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE);
        }
        return i10;
    }

    public static JQAVH rjljd6i() {
        return new JQAVH(AliKj1I.hOK23P5());
    }

    public static JQAVH zPJpxWz(HicDZW hicDZW) {
        return new JQAVH((AliKj1I.AAnYcst) hicDZW.osx7Pl0E().zDWsfFRp());
    }

    public synchronized int aXYSYCVY(IMpOqqn iMpOqqn, boolean z10) {
        AliKj1I.RFQ3AA8 rfq3aa8IvfTYNl;
        try {
            rfq3aa8IvfTYNl = ivfTYNl(iMpOqqn);
            this.eszJ2B0a.c1pvtY(rfq3aa8IvfTYNl);
            if (z10) {
                this.eszJ2B0a.nyeBEo(rfq3aa8IvfTYNl.sVizei());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return rfq3aa8IvfTYNl.sVizei();
    }

    public synchronized HicDZW eLbhX59K() {
        return HicDZW.ivfTYNl((AliKj1I) this.eszJ2B0a.uYRSwDm());
    }

    public synchronized JQAVH eszJ2B0a(W7Cnq5 w7Cnq5) {
        aXYSYCVY(w7Cnq5.aXYSYCVY(), false);
        return this;
    }

    public final synchronized AliKj1I.RFQ3AA8 ivfTYNl(IMpOqqn iMpOqqn) {
        LksRT6 lksRT6MTWLV;
        int iOsx7Pl0E;
        AfGFIA afGFIAFIz14cTt;
        try {
            lksRT6MTWLV = NUIvmoc.mTWLV(iMpOqqn);
            iOsx7Pl0E = osx7Pl0E();
            afGFIAFIz14cTt = iMpOqqn.fIz14cTt();
            if (afGFIAFIz14cTt == AfGFIA.UNKNOWN_PREFIX) {
                afGFIAFIz14cTt = AfGFIA.TINK;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (AliKj1I.RFQ3AA8) AliKj1I.RFQ3AA8.yiLiUsMh().c1pvtY(lksRT6MTWLV).eImdmIyv(iOsx7Pl0E).eTQUrp(RkdvoZ.ENABLED).mK94T(afGFIAFIz14cTt).uYRSwDm();
    }

    public synchronized JQAVH oZ7qYn(int i10) {
        for (int i11 = 0; i11 < this.eszJ2B0a.mK94T(); i11++) {
            AliKj1I.RFQ3AA8 rfq3aa8EImdmIyv = this.eszJ2B0a.eImdmIyv(i11);
            if (rfq3aa8EImdmIyv.sVizei() == i10) {
                if (!rfq3aa8EImdmIyv.rrOpSI().equals(RkdvoZ.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i10);
                }
                this.eszJ2B0a.nyeBEo(i10);
            }
        }
        throw new GeneralSecurityException("key not found: " + i10);
        return this;
    }

    public final synchronized int osx7Pl0E() {
        int iDUI84;
        iDUI84 = dUI84();
        while (zDWsfFRp(iDUI84)) {
            iDUI84 = dUI84();
        }
        return iDUI84;
    }

    public final synchronized boolean zDWsfFRp(int i10) {
        Iterator it2 = this.eszJ2B0a.eTQUrp().iterator();
        while (it2.hasNext()) {
            if (((AliKj1I.RFQ3AA8) it2.next()).sVizei() == i10) {
                return true;
            }
        }
        return false;
    }
}
