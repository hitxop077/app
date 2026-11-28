package p154f0;

import Tm.Ulw.WLAGPlVMjw;
import android.content.Context;
import com.google.firebase.perf.util.Bv3FS;
import java.net.URI;
import p094d0.MY3jR;
import p307k0.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 extends N1vNRFSd {
    public static final MY3jR eLbhX59K = MY3jR.ivfTYNl();
    public final Context aXYSYCVY;
    public final GU39Hcg eszJ2B0a;

    public RFQ3AA8(GU39Hcg gU39Hcg, Context context) {
        this.aXYSYCVY = context;
        this.eszJ2B0a = gU39Hcg;
    }

    public final URI dUI84(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e10) {
            eLbhX59K.qLLw0g("getResultUrl throws exception %s", e10.getMessage());
            return null;
        }
    }

    public final boolean jAM6dcNA(String str) {
        return str == null;
    }

    public final boolean mTWLV(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    public final boolean oZ7qYn(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return Bv3FS.eszJ2B0a(uri, context);
    }

    public boolean q1ORKN(GU39Hcg.LNd998w lNd998w) {
        return (lNd998w == null || lNd998w == GU39Hcg.LNd998w.HTTP_METHOD_UNKNOWN) ? false : true;
    }

    public final boolean qLLw0g(String str) {
        return (str == null || rjljd6i(str) || str.length() > 255) ? false : true;
    }

    public final boolean rJCQt16(long j10) {
        return j10 >= 0;
    }

    public final boolean rjljd6i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    public final boolean uTIfLNK0(int i10) {
        return i10 > 0;
    }

    public final boolean uYRSwDm(long j10) {
        return j10 >= 0;
    }

    public final boolean yxejkub(int i10) {
        return i10 == -1 || i10 > 0;
    }

    public final boolean zPJpxWz(String str) {
        return rjljd6i(str);
    }

    @Override // p154f0.N1vNRFSd
    public boolean eLbhX59K() {
        if (zPJpxWz(this.eszJ2B0a.sgCXktTD())) {
            eLbhX59K.zPJpxWz("URL is missing:" + this.eszJ2B0a.sgCXktTD());
            return false;
        }
        URI uriDUI84 = dUI84(this.eszJ2B0a.sgCXktTD());
        if (uriDUI84 == null) {
            eLbhX59K.zPJpxWz("URL cannot be parsed");
            return false;
        }
        if (!oZ7qYn(uriDUI84, this.aXYSYCVY)) {
            eLbhX59K.zPJpxWz("URL fails allowlist rule: " + uriDUI84);
            return false;
        }
        if (!qLLw0g(uriDUI84.getHost())) {
            eLbhX59K.zPJpxWz("URL host is null or invalid");
            return false;
        }
        if (!mTWLV(uriDUI84.getScheme())) {
            eLbhX59K.zPJpxWz("URL scheme is null or invalid");
            return false;
        }
        if (!jAM6dcNA(uriDUI84.getUserInfo())) {
            eLbhX59K.zPJpxWz("URL user info is null");
            return false;
        }
        if (!yxejkub(uriDUI84.getPort())) {
            eLbhX59K.zPJpxWz("URL port is less than or equal to 0");
            return false;
        }
        if (!q1ORKN(this.eszJ2B0a.nZaGFW() ? this.eszJ2B0a.pGHyP() : null)) {
            eLbhX59K.zPJpxWz(WLAGPlVMjw.qzstwaCcRva + this.eszJ2B0a.pGHyP());
            return false;
        }
        if (this.eszJ2B0a.rE2D9ww() && !uTIfLNK0(this.eszJ2B0a.zgyCN88q())) {
            eLbhX59K.zPJpxWz("HTTP ResponseCode is a negative value:" + this.eszJ2B0a.zgyCN88q());
            return false;
        }
        if (this.eszJ2B0a.oG3PNj() && !uYRSwDm(this.eszJ2B0a.asrpyB())) {
            eLbhX59K.zPJpxWz("Request Payload is a negative value:" + this.eszJ2B0a.asrpyB());
            return false;
        }
        if (this.eszJ2B0a.gGesuy64() && !uYRSwDm(this.eszJ2B0a.pIeOLUO0())) {
            eLbhX59K.zPJpxWz("Response Payload is a negative value:" + this.eszJ2B0a.pIeOLUO0());
            return false;
        }
        if (!this.eszJ2B0a.pv6OM() || this.eszJ2B0a.iQPti() <= 0) {
            eLbhX59K.zPJpxWz("Start time of the request is null, or zero, or a negative value:" + this.eszJ2B0a.iQPti());
            return false;
        }
        if (this.eszJ2B0a.jwHWK() && !rJCQt16(this.eszJ2B0a.cNOKsX())) {
            eLbhX59K.zPJpxWz("Time to complete the request is a negative value:" + this.eszJ2B0a.cNOKsX());
            return false;
        }
        if (this.eszJ2B0a.pfHToxF() && !rJCQt16(this.eszJ2B0a.aB0u11())) {
            eLbhX59K.zPJpxWz("Time from the start of the request to the start of the response is null or a negative value:" + this.eszJ2B0a.aB0u11());
            return false;
        }
        if (this.eszJ2B0a.r5PETn() && this.eszJ2B0a.u4hrVG5i() > 0) {
            if (this.eszJ2B0a.rE2D9ww()) {
                return true;
            }
            eLbhX59K.zPJpxWz("Did not receive a HTTP Response Code");
            return false;
        }
        eLbhX59K.zPJpxWz("Time from the start of the request to the end of the response is null, negative or zero:" + this.eszJ2B0a.u4hrVG5i());
        return false;
    }
}
