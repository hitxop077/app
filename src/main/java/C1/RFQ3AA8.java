package C1;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public final Lx1jI aXYSYCVY;
    public final boolean eLbhX59K;
    public final Lx1jI eszJ2B0a;
    public final HicDZW ivfTYNl;
    public final XbU7b zDWsfFRp;

    public RFQ3AA8(XbU7b xbU7b, HicDZW hicDZW, Lx1jI lx1jI, Lx1jI lx1jI2, boolean z10) {
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = hicDZW;
        this.eszJ2B0a = lx1jI;
        if (lx1jI2 == null) {
            this.aXYSYCVY = Lx1jI.NONE;
        } else {
            this.aXYSYCVY = lx1jI2;
        }
        this.eLbhX59K = z10;
    }

    public static RFQ3AA8 eszJ2B0a(XbU7b xbU7b, HicDZW hicDZW, Lx1jI lx1jI, Lx1jI lx1jI2, boolean z10) {
        H1.W7Cnq5.zDWsfFRp(xbU7b, "CreativeType is null");
        H1.W7Cnq5.zDWsfFRp(hicDZW, "ImpressionType is null");
        H1.W7Cnq5.zDWsfFRp(lx1jI, "Impression owner is null");
        H1.W7Cnq5.aXYSYCVY(lx1jI, xbU7b, hicDZW);
        return new RFQ3AA8(xbU7b, hicDZW, lx1jI, lx1jI2, z10);
    }

    public boolean aXYSYCVY() {
        return Lx1jI.NATIVE == this.eszJ2B0a;
    }

    public boolean eLbhX59K() {
        return Lx1jI.NATIVE == this.aXYSYCVY;
    }

    public JSONObject zDWsfFRp() {
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "impressionOwner", this.eszJ2B0a);
        H1.RFQ3AA8.rjljd6i(jSONObject, "mediaEventsOwner", this.aXYSYCVY);
        H1.RFQ3AA8.rjljd6i(jSONObject, "creativeType", this.zDWsfFRp);
        H1.RFQ3AA8.rjljd6i(jSONObject, "impressionType", this.ivfTYNl);
        H1.RFQ3AA8.rjljd6i(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.eLbhX59K));
        return jSONObject;
    }
}
