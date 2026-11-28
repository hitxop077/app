package nkz1yj2i;

import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import java.util.HashSet;
import java.util.Set;
import nuw20tz.BcXKTU;
import wodoxfe.HicDZW;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements FtRxP0tp {
    public final Range aXYSYCVY;
    public final Range eLbhX59K;
    public final FtRxP0tp eszJ2B0a;
    public final Set zDWsfFRp;

    public XbU7b(FtRxP0tp ftRxP0tp) {
        HashSet hashSet = new HashSet();
        this.zDWsfFRp = hashSet;
        this.eszJ2B0a = ftRxP0tp;
        int iZPJpxWz = ftRxP0tp.zPJpxWz();
        this.aXYSYCVY = Range.create(Integer.valueOf(iZPJpxWz), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) iZPJpxWz))) * iZPJpxWz));
        int iOZ7qYn = ftRxP0tp.oZ7qYn();
        this.eLbhX59K = Range.create(Integer.valueOf(iOZ7qYn), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) iOZ7qYn))) * iOZ7qYn));
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.dUI84());
    }

    public static FtRxP0tp q1ORKN(FtRxP0tp ftRxP0tp, Size size) {
        if (!(ftRxP0tp instanceof XbU7b)) {
            if (pfa7axje.RFQ3AA8.aXYSYCVY(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                ftRxP0tp = new XbU7b(ftRxP0tp);
            } else if (size != null && !ftRxP0tp.aXYSYCVY(size.getWidth(), size.getHeight())) {
                BcXKTU.q1ORKN("VideoEncoderInfoWrapper", String.format("Detected that the device does not support a size %s that should be valid in widths/heights = %s/%s", size, ftRxP0tp.ivfTYNl(), ftRxP0tp.osx7Pl0E()));
                ftRxP0tp = new XbU7b(ftRxP0tp);
            }
        }
        if (size != null && (ftRxP0tp instanceof XbU7b)) {
            ((XbU7b) ftRxP0tp).qLLw0g(size);
        }
        return ftRxP0tp;
    }

    @Override // zp09c.FtRxP0tp
    public boolean dUI84() {
        return this.eszJ2B0a.dUI84();
    }

    @Override // zp09c.FtRxP0tp
    public Range eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // zp09c.FtRxP0tp
    public Range eszJ2B0a(int i10) {
        HicDZW.aXYSYCVY(this.eLbhX59K.contains(Integer.valueOf(i10)) && i10 % this.eszJ2B0a.oZ7qYn() == 0, "Not supported height: " + i10 + " which is not in " + this.eLbhX59K + " or can not be divided by alignment " + this.eszJ2B0a.oZ7qYn());
        return this.aXYSYCVY;
    }

    @Override // zp09c.FtRxP0tp
    public Range ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // zp09c.FtRxP0tp
    public int oZ7qYn() {
        return this.eszJ2B0a.oZ7qYn();
    }

    @Override // zp09c.FtRxP0tp
    public Range osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void qLLw0g(Size size) {
        this.zDWsfFRp.add(size);
    }

    @Override // zp09c.FtRxP0tp
    public boolean rjljd6i(int i10, int i11) {
        if (this.eszJ2B0a.rjljd6i(i10, i11)) {
            return true;
        }
        for (Size size : this.zDWsfFRp) {
            if (size.getWidth() == i10 && size.getHeight() == i11) {
                return true;
            }
        }
        return this.aXYSYCVY.contains(Integer.valueOf(i10)) && this.eLbhX59K.contains(Integer.valueOf(i11)) && i10 % this.eszJ2B0a.zPJpxWz() == 0 && i11 % this.eszJ2B0a.oZ7qYn() == 0;
    }

    @Override // zp09c.FtRxP0tp
    public Range zDWsfFRp(int i10) {
        HicDZW.aXYSYCVY(this.aXYSYCVY.contains(Integer.valueOf(i10)) && i10 % this.eszJ2B0a.zPJpxWz() == 0, "Not supported width: " + i10 + " which is not in " + this.aXYSYCVY + " or can not be divided by alignment " + this.eszJ2B0a.zPJpxWz());
        return this.eLbhX59K;
    }

    @Override // zp09c.FtRxP0tp
    public int zPJpxWz() {
        return this.eszJ2B0a.zPJpxWz();
    }
}
