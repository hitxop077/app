package Vs;

import Er.ItX6BnZf;
import Er.PGzD6265;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements org.bouncycastle.crypto.JQAVH {
    public static final XbU7b bBHqyf;
    public static final XbU7b cOkM2;
    public static final XbU7b ca3iT;
    public static final XbU7b i2VlO;
    public static final XbU7b xnFvJEz;
    public static final XbU7b zigsCJW;
    public final String dNE3s;
    public final int fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final JQAVH pz7TsV;
    public final int vo5p9AUA;
    public final LksRT6 vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    static {
        JQAVH jqavh = JQAVH.CLASSIC;
        i2VlO = new XbU7b("rainbow-III-classic", 3, jqavh);
        JQAVH jqavh2 = JQAVH.CIRCUMZENITHAL;
        zigsCJW = new XbU7b("rainbow-III-circumzenithal", 3, jqavh2);
        JQAVH jqavh3 = JQAVH.COMPRESSED;
        ca3iT = new XbU7b("rainbow-III-compressed", 3, jqavh3);
        bBHqyf = new XbU7b("rainbow-V-classic", 5, jqavh);
        xnFvJEz = new XbU7b("rainbow-V-circumzenithal", 5, jqavh2);
        cOkM2 = new XbU7b("rainbow-V-compressed", 5, jqavh3);
    }

    public XbU7b(String str, int i10, JQAVH jqavh) {
        LksRT6 pGzD6265;
        this.dNE3s = str;
        if (i10 == 3) {
            this.njNibPNp = 68;
            this.gmzPK = 32;
            this.zYD7SXW6 = 48;
            pGzD6265 = new PGzD6265();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("No valid version. Please choose one of the following: 3, 5");
            }
            this.njNibPNp = 96;
            this.gmzPK = 36;
            this.zYD7SXW6 = 64;
            pGzD6265 = new ItX6BnZf();
        }
        this.vskcqLTQ = pGzD6265;
        int i11 = this.njNibPNp;
        int i12 = this.gmzPK;
        this.vo5p9AUA = i11 + i12;
        int i13 = this.zYD7SXW6;
        this.xINpNt2d = i11 + i12 + i13;
        this.fdmP9GD = i12 + i13;
        this.pz7TsV = jqavh;
    }

    public int aXYSYCVY() {
        return 32;
    }

    public int dUI84() {
        return this.zYD7SXW6;
    }

    public int eLbhX59K() {
        return 32;
    }

    public LksRT6 eszJ2B0a() {
        return this.vskcqLTQ;
    }

    public int ivfTYNl() {
        return this.xINpNt2d;
    }

    public int oZ7qYn() {
        return this.njNibPNp;
    }

    public int osx7Pl0E() {
        return this.gmzPK;
    }

    public JQAVH rjljd6i() {
        return this.pz7TsV;
    }

    public int zDWsfFRp() {
        return this.fdmP9GD;
    }
}
