package jcwfs78;

import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IGWlX extends OTtpwH {
    public final SparseArray fdmP9GD;

    public IGWlX(JQAVH jqavh) {
        super(jqavh, uchv3v.N1vNRFSd.jAM6dcNA());
        this.fdmP9GD = new SparseArray();
        this.njNibPNp.tsE7SX("AutoManageHelper", this);
    }

    public static IGWlX oyaOvpOs(GU39Hcg gU39Hcg) {
        JQAVH jqavhZDWsfFRp = HicDZW.zDWsfFRp(gU39Hcg);
        IGWlX iGWlX = (IGWlX) jqavhZDWsfFRp.oZuW0("AutoManageHelper", IGWlX.class);
        return iGWlX != null ? iGWlX : new IGWlX(jqavhZDWsfFRp);
    }

    public final void bsO5Vo(int i10) {
        B7jyquGm b7jyquGm = (B7jyquGm) this.fdmP9GD.get(i10);
        this.fdmP9GD.remove(i10);
        if (b7jyquGm != null) {
            b7jyquGm.vo5p9AUA.rtsRj(b7jyquGm);
            b7jyquGm.vo5p9AUA.ivfTYNl();
        }
    }

    @Override // jcwfs78.HicDZW
    public final void eszJ2B0a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            B7jyquGm b7jyquGmSMxPLer = sMxPLer(i10);
            if (b7jyquGmSMxPLer != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(b7jyquGmSMxPLer.njNibPNp);
                printWriter.println(p497q7.SFMiYa.COLON);
                b7jyquGmSMxPLer.vo5p9AUA.osx7Pl0E(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // jcwfs78.OTtpwH, jcwfs78.HicDZW
    public final void qLLw0g() {
        super.qLLw0g();
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            B7jyquGm b7jyquGmSMxPLer = sMxPLer(i10);
            if (b7jyquGmSMxPLer != null) {
                b7jyquGmSMxPLer.vo5p9AUA.ivfTYNl();
            }
        }
    }

    public final B7jyquGm sMxPLer(int i10) {
        if (this.fdmP9GD.size() <= i10) {
            return null;
        }
        SparseArray sparseArray = this.fdmP9GD;
        return (B7jyquGm) sparseArray.get(sparseArray.keyAt(i10));
    }

    @Override // jcwfs78.OTtpwH
    public final void uTIfLNK0(ConnectionResult connectionResult, int i10) {
        if (i10 < 0) {
            new Exception();
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) this.fdmP9GD.get(i10);
        if (b7jyquGm != null) {
            bsO5Vo(i10);
            com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8 = b7jyquGm.gmzPK;
            if (rfq3aa8 != null) {
                rfq3aa8.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // jcwfs78.OTtpwH
    public final void uYRSwDm() {
        for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
            B7jyquGm b7jyquGmSMxPLer = sMxPLer(i10);
            if (b7jyquGmSMxPLer != null) {
                b7jyquGmSMxPLer.vo5p9AUA.zDWsfFRp();
            }
        }
    }

    @Override // jcwfs78.OTtpwH, jcwfs78.HicDZW
    public final void zPJpxWz() {
        super.zPJpxWz();
        String.valueOf(this.fdmP9GD);
        if (this.gmzPK.get() == null) {
            for (int i10 = 0; i10 < this.fdmP9GD.size(); i10++) {
                B7jyquGm b7jyquGmSMxPLer = sMxPLer(i10);
                if (b7jyquGmSMxPLer != null) {
                    b7jyquGmSMxPLer.vo5p9AUA.zDWsfFRp();
                }
            }
        }
    }

    public final void n84TFkA9(int i10, com.google.android.gms.common.api.N1vNRFSd n1vNRFSd, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        f5zilcb.VVpVRy.uYRSwDm(n1vNRFSd, aOrlEQzSQza.Sbs);
        f5zilcb.VVpVRy.jAM6dcNA(this.fdmP9GD.indexOfKey(i10) < 0, "Already managing a GoogleApiClient with id " + i10);
        Wl27nX2 wl27nX2 = (Wl27nX2) this.gmzPK.get();
        String.valueOf(wl27nX2);
        B7jyquGm b7jyquGm = new B7jyquGm(this, i10, n1vNRFSd, rfq3aa8);
        n1vNRFSd.rJCQt16(b7jyquGm);
        this.fdmP9GD.put(i10, b7jyquGm);
        if (this.vo5p9AUA && wl27nX2 == null) {
            "connecting ".concat(n1vNRFSd.toString());
            n1vNRFSd.zDWsfFRp();
        }
    }
}
