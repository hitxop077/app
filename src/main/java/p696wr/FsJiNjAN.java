package p696wr;

import java.text.ParseException;
import java.util.Date;
import p211gr.Bv3FS;
import p211gr.I1KGSb0S;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class FsJiNjAN extends O5Z56VT6 implements N1vNRFSd {
    public RkdvoZ njNibPNp;

    public FsJiNjAN(RkdvoZ rkdvoZ) {
        if (!(rkdvoZ instanceof I1KGSb0S) && !(rkdvoZ instanceof Bv3FS)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.njNibPNp = rkdvoZ;
    }

    public static FsJiNjAN ivfTYNl(Object obj) {
        if (obj == null || (obj instanceof FsJiNjAN)) {
            return (FsJiNjAN) obj;
        }
        if (obj instanceof I1KGSb0S) {
            return new FsJiNjAN((I1KGSb0S) obj);
        }
        if (obj instanceof Bv3FS) {
            return new FsJiNjAN((Bv3FS) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public String dUI84() {
        RkdvoZ rkdvoZ = this.njNibPNp;
        return rkdvoZ instanceof I1KGSb0S ? ((I1KGSb0S) rkdvoZ).fk0tr() : ((Bv3FS) rkdvoZ).sgXstV();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public String toString() {
        return dUI84();
    }

    public Date zDWsfFRp() {
        try {
            RkdvoZ rkdvoZ = this.njNibPNp;
            return rkdvoZ instanceof I1KGSb0S ? ((I1KGSb0S) rkdvoZ).wtGiK9b() : ((Bv3FS) rkdvoZ).ceTXybVl();
        } catch (ParseException e10) {
            throw new IllegalStateException("invalid date string: " + e10.getMessage());
        }
    }
}
