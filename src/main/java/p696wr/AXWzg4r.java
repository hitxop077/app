package p696wr;

import p211gr.AfGFIA;
import p211gr.ItX6BnZf;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r extends O5Z56VT6 implements N1vNRFSd {
    public XbU7b njNibPNp;
    public int vo5p9AUA;

    public AXWzg4r(int i10, XbU7b xbU7b) {
        this.vo5p9AUA = i10;
        this.njNibPNp = xbU7b;
    }

    public static AXWzg4r dUI84(Object obj) {
        if (obj == null || (obj instanceof AXWzg4r)) {
            return (AXWzg4r) obj;
        }
        if (obj instanceof AfGFIA) {
            return new AXWzg4r((AfGFIA) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static AXWzg4r ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return dUI84(AfGFIA.sVizei(afGFIA, true));
    }

    private void zDWsfFRp(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(SFMiYa.COLON);
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public XbU7b qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new MCUSO(false, this.vo5p9AUA, this.njNibPNp);
    }

    public String toString() {
        String string;
        String str;
        String strZDWsfFRp = wt.AXWzg4r.zDWsfFRp();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(strZDWsfFRp);
        if (this.vo5p9AUA == 0) {
            string = this.njNibPNp.toString();
            str = "fullName";
        } else {
            string = this.njNibPNp.toString();
            str = "nameRelativeToCRLIssuer";
        }
        zDWsfFRp(stringBuffer, strZDWsfFRp, str, string);
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public AXWzg4r(AfGFIA afGFIA) {
        int iKOOHmYh = afGFIA.kOOHmYh();
        this.vo5p9AUA = iKOOHmYh;
        this.njNibPNp = iKOOHmYh == 0 ? LksRT6.ivfTYNl(afGFIA, false) : ItX6BnZf.wtGiK9b(afGFIA, false);
    }
}
