package p696wr;

import java.math.BigInteger;
import java.util.Hashtable;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p211gr.GU39Hcg;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends O5Z56VT6 {
    public GU39Hcg njNibPNp;
    public static final String[] vo5p9AUA = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", SDKConstants.UNKNOWN, "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    public static final Hashtable gmzPK = new Hashtable();

    public VVpVRy(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Invalid CRL reason : not in (0..MAX)");
        }
        this.njNibPNp = new GU39Hcg(i10);
    }

    public static VVpVRy dUI84(int i10) {
        Integer numIvfTYNl = HicDZW.ivfTYNl(i10);
        Hashtable hashtable = gmzPK;
        if (!hashtable.containsKey(numIvfTYNl)) {
            hashtable.put(numIvfTYNl, new VVpVRy(i10));
        }
        return (VVpVRy) hashtable.get(numIvfTYNl);
    }

    public static VVpVRy zDWsfFRp(Object obj) {
        if (obj instanceof VVpVRy) {
            return (VVpVRy) obj;
        }
        if (obj != null) {
            return dUI84(GU39Hcg.fk0tr(obj).ceTXybVl());
        }
        return null;
    }

    public BigInteger ivfTYNl() {
        return this.njNibPNp.egsKh();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public String toString() {
        int iIntValue = ivfTYNl().intValue();
        return "CRLReason: " + ((iIntValue < 0 || iIntValue > 10) ? "invalid" : vo5p9AUA[iIntValue]);
    }
}
