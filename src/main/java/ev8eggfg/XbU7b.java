package ev8eggfg;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.core.impl.OhhnIqrf;
import dyzrs.Db8eU7XV;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import wodoxfe.JQAVH;
import zp09c.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements JQAVH {
    public final DfHk7 aXYSYCVY;
    public final Range dUI84;
    public final Db8eU7XV eLbhX59K;
    public final String eszJ2B0a;
    public final OhhnIqrf.RFQ3AA8 ivfTYNl;
    public final AfGFIA osx7Pl0E;
    public final Size zDWsfFRp;

    public XbU7b(String str, DfHk7 dfHk7, Db8eU7XV db8eU7XV, Size size, OhhnIqrf.RFQ3AA8 rfq3aa8, AfGFIA afGFIA, Range range) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = dfHk7;
        this.eLbhX59K = db8eU7XV;
        this.zDWsfFRp = size;
        this.ivfTYNl = rfq3aa8;
        this.osx7Pl0E = afGFIA;
        this.dUI84 = range;
    }

    @Override // wodoxfe.JQAVH
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public D4KLUvX get() {
        AAnYcst aAnYcstELbhX59K = LNd998w.eLbhX59K(this.eLbhX59K, this.dUI84);
        BcXKTU.eszJ2B0a("VidEncVdPrflRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + aAnYcstELbhX59K.eszJ2B0a() + "fps. Encode frame rate = " + aAnYcstELbhX59K.aXYSYCVY() + "fps.");
        Range rangeELbhX59K = this.eLbhX59K.eLbhX59K();
        BcXKTU.eszJ2B0a("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iOsx7Pl0E = LNd998w.osx7Pl0E(this.ivfTYNl.eLbhX59K(), this.osx7Pl0E.eszJ2B0a(), this.ivfTYNl.aXYSYCVY(), aAnYcstELbhX59K.aXYSYCVY(), this.ivfTYNl.osx7Pl0E(), this.zDWsfFRp.getWidth(), this.ivfTYNl.q1ORKN(), this.zDWsfFRp.getHeight(), this.ivfTYNl.oZ7qYn(), rangeELbhX59K);
        int iZPJpxWz = this.ivfTYNl.zPJpxWz();
        return D4KLUvX.zDWsfFRp().rjljd6i(this.eszJ2B0a).oZ7qYn(this.aXYSYCVY).qLLw0g(this.zDWsfFRp).aXYSYCVY(iOsx7Pl0E).eLbhX59K(aAnYcstELbhX59K.eszJ2B0a()).osx7Pl0E(aAnYcstELbhX59K.aXYSYCVY()).zPJpxWz(iZPJpxWz).ivfTYNl(LNd998w.aXYSYCVY(this.eszJ2B0a, iZPJpxWz)).eszJ2B0a();
    }
}
