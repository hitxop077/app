package ev8eggfg;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.DfHk7;
import dyzrs.Db8eU7XV;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import wodoxfe.JQAVH;
import zp09c.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd implements JQAVH {
    public static final Size dUI84 = new Size(1280, 720);
    public final DfHk7 aXYSYCVY;
    public final Db8eU7XV eLbhX59K;
    public final String eszJ2B0a;
    public final AfGFIA ivfTYNl;
    public final Range osx7Pl0E;
    public final Size zDWsfFRp;

    public N1vNRFSd(String str, DfHk7 dfHk7, Db8eU7XV db8eU7XV, Size size, AfGFIA afGFIA, Range range) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = dfHk7;
        this.eLbhX59K = db8eU7XV;
        this.zDWsfFRp = size;
        this.ivfTYNl = afGFIA;
        this.osx7Pl0E = range;
    }

    @Override // wodoxfe.JQAVH
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public D4KLUvX get() {
        AAnYcst aAnYcstELbhX59K = LNd998w.eLbhX59K(this.eLbhX59K, this.osx7Pl0E);
        BcXKTU.eszJ2B0a("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + aAnYcstELbhX59K.eszJ2B0a() + "fps. Encode frame rate = " + aAnYcstELbhX59K.aXYSYCVY() + "fps.");
        Range rangeELbhX59K = this.eLbhX59K.eLbhX59K();
        BcXKTU.eszJ2B0a("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int iEszJ2B0a = this.ivfTYNl.eszJ2B0a();
        int iAXYSYCVY = aAnYcstELbhX59K.aXYSYCVY();
        int width = this.zDWsfFRp.getWidth();
        Size size = dUI84;
        int iOsx7Pl0E = LNd998w.osx7Pl0E(14000000, iEszJ2B0a, 8, iAXYSYCVY, 30, width, size.getWidth(), this.zDWsfFRp.getHeight(), size.getHeight(), rangeELbhX59K);
        int iEszJ2B0a2 = xaz9o.AAnYcst.eszJ2B0a(this.eszJ2B0a, this.ivfTYNl);
        return D4KLUvX.zDWsfFRp().rjljd6i(this.eszJ2B0a).oZ7qYn(this.aXYSYCVY).qLLw0g(this.zDWsfFRp).aXYSYCVY(iOsx7Pl0E).eLbhX59K(aAnYcstELbhX59K.eszJ2B0a()).osx7Pl0E(aAnYcstELbhX59K.aXYSYCVY()).zPJpxWz(iEszJ2B0a2).ivfTYNl(LNd998w.aXYSYCVY(this.eszJ2B0a, iEszJ2B0a2)).eszJ2B0a();
    }
}
