package p060br;

import java.io.EOFException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p090cr.GU39Hcg;
import p090cr.N1vNRFSd;
import p090cr.RNKsLmd;
import p090cr.W7Cnq5;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst {
    public static final RNKsLmd ivfTYNl;
    public static final GU39Hcg osx7Pl0E;
    public static final C0772AAnYcst zDWsfFRp = new C0772AAnYcst(null);
    public final MY3jR aXYSYCVY;
    public String eLbhX59K;
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: renamed from: br.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0772AAnYcst {
        public /* synthetic */ C0772AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd eLbhX59K() {
            return AAnYcst.ivfTYNl;
        }

        public final long ivfTYNl(W7Cnq5 w7Cnq5) {
            return Hq.GU39Hcg.wtGiK9b(w7Cnq5.lAA5v0F(), -1L);
        }

        public final void zDWsfFRp(W7Cnq5 w7Cnq5, N1vNRFSd n1vNRFSd) {
            n1vNRFSd.bJd1xA(10);
            w7Cnq5.h50zL1N(n1vNRFSd, w7Cnq5.mbqfW(AAnYcst.osx7Pl0E));
            w7Cnq5.mpAwBV(eLbhX59K());
        }

        public C0772AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(String str, String str2, String str3);

        void eszJ2B0a(long j10);
    }

    public AAnYcst(W7Cnq5 source, MY3jR callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a = source;
        this.aXYSYCVY = callback;
    }

    public final void eLbhX59K(String str, String str2, N1vNRFSd n1vNRFSd) throws EOFException {
        if (n1vNRFSd.size() != 0) {
            this.eLbhX59K = str;
            n1vNRFSd.skip(1L);
            this.aXYSYCVY.aXYSYCVY(str, str2, n1vNRFSd.jdF33N());
        }
    }

    public final boolean zDWsfFRp() throws EOFException {
        String strLAA5v0F = this.eLbhX59K;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        while (true) {
            String strLAA5v0F2 = null;
            while (true) {
                W7Cnq5 w7Cnq5 = this.eszJ2B0a;
                RNKsLmd rNKsLmd = ivfTYNl;
                int iMpAwBV = w7Cnq5.mpAwBV(rNKsLmd);
                if (iMpAwBV >= 0 && iMpAwBV < 3) {
                    eLbhX59K(strLAA5v0F, strLAA5v0F2, n1vNRFSd);
                    return true;
                }
                if (3 <= iMpAwBV && iMpAwBV < 5) {
                    zDWsfFRp.zDWsfFRp(this.eszJ2B0a, n1vNRFSd);
                } else if (5 <= iMpAwBV && iMpAwBV < 8) {
                    n1vNRFSd.bJd1xA(10);
                } else if (8 <= iMpAwBV && iMpAwBV < 10) {
                    strLAA5v0F = this.eszJ2B0a.lAA5v0F();
                    if (strLAA5v0F.length() <= 0) {
                        strLAA5v0F = null;
                    }
                } else if (10 <= iMpAwBV && iMpAwBV < 13) {
                    strLAA5v0F = null;
                } else if (13 <= iMpAwBV && iMpAwBV < 15) {
                    strLAA5v0F2 = this.eszJ2B0a.lAA5v0F();
                    if (strLAA5v0F2.length() <= 0) {
                        break;
                    }
                } else {
                    if (15 <= iMpAwBV && iMpAwBV < 18) {
                        break;
                    }
                    if (18 <= iMpAwBV && iMpAwBV < 20) {
                        long jIvfTYNl = zDWsfFRp.ivfTYNl(this.eszJ2B0a);
                        if (jIvfTYNl != -1) {
                            this.aXYSYCVY.eszJ2B0a(jIvfTYNl);
                        }
                    } else {
                        if (iMpAwBV != -1) {
                            throw new AssertionError();
                        }
                        long jMbqfW = this.eszJ2B0a.mbqfW(osx7Pl0E);
                        if (jMbqfW == -1) {
                            return false;
                        }
                        this.eszJ2B0a.skip(jMbqfW);
                        this.eszJ2B0a.mpAwBV(rNKsLmd);
                    }
                }
            }
        }
    }

    static {
        RNKsLmd.MY3jR mY3jR = RNKsLmd.gmzPK;
        GU39Hcg.MY3jR mY3jR2 = GU39Hcg.Companion;
        ivfTYNl = mY3jR.zDWsfFRp(mY3jR2.zDWsfFRp("\r\n"), mY3jR2.zDWsfFRp("\r"), mY3jR2.zDWsfFRp("\n"), mY3jR2.zDWsfFRp("data: "), mY3jR2.zDWsfFRp("data:"), mY3jR2.zDWsfFRp("data\r\n"), mY3jR2.zDWsfFRp("data\r"), mY3jR2.zDWsfFRp("data\n"), mY3jR2.zDWsfFRp("id: "), mY3jR2.zDWsfFRp("id:"), mY3jR2.zDWsfFRp("id\r\n"), mY3jR2.zDWsfFRp("id\r"), mY3jR2.zDWsfFRp("id\n"), mY3jR2.zDWsfFRp("event: "), mY3jR2.zDWsfFRp("event:"), mY3jR2.zDWsfFRp("event\r\n"), mY3jR2.zDWsfFRp("event\r"), mY3jR2.zDWsfFRp("event\n"), mY3jR2.zDWsfFRp("retry: "), mY3jR2.zDWsfFRp(AKXHYEfN.vOuwolPde));
        osx7Pl0E = mY3jR2.zDWsfFRp("\r\n");
    }
}
