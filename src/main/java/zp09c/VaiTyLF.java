package zp09c;

import android.media.MediaCodecInfo;
import android.util.Range;
import java.util.Objects;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VaiTyLF extends VX4rr implements FtRxP0tp {
    public static final FtRxP0tp.MY3jR zDWsfFRp = new FtRxP0tp.MY3jR() { // from class: zp09c.PNhZ1c
        @Override // zp09c.FtRxP0tp.MY3jR
        public final FtRxP0tp eszJ2B0a(String str) {
            return VaiTyLF.qLLw0g(str);
        }
    };
    public final MediaCodecInfo.VideoCapabilities eLbhX59K;

    public VaiTyLF(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.aXYSYCVY.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.eLbhX59K = videoCapabilities;
    }

    public static IllegalArgumentException q1ORKN(Throwable th2) {
        return th2 instanceof IllegalArgumentException ? (IllegalArgumentException) th2 : new IllegalArgumentException(th2);
    }

    public static /* synthetic */ FtRxP0tp qLLw0g(String str) {
        try {
            return nkz1yj2i.XbU7b.q1ORKN(new VaiTyLF(xaz9o.MY3jR.eLbhX59K(str), str), null);
        } catch (Db8eU7XV e10) {
            BcXKTU.uTIfLNK0("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e10);
            return null;
        }
    }

    @Override // zp09c.FtRxP0tp
    public boolean dUI84() {
        return true;
    }

    @Override // zp09c.FtRxP0tp
    public Range eLbhX59K() {
        return this.eLbhX59K.getBitrateRange();
    }

    @Override // zp09c.FtRxP0tp
    public Range eszJ2B0a(int i10) {
        try {
            return this.eLbhX59K.getSupportedWidthsFor(i10);
        } catch (Throwable th2) {
            throw q1ORKN(th2);
        }
    }

    @Override // zp09c.FtRxP0tp
    public Range ivfTYNl() {
        return this.eLbhX59K.getSupportedWidths();
    }

    @Override // zp09c.FtRxP0tp
    public int oZ7qYn() {
        return this.eLbhX59K.getHeightAlignment();
    }

    @Override // zp09c.FtRxP0tp
    public Range osx7Pl0E() {
        return this.eLbhX59K.getSupportedHeights();
    }

    @Override // zp09c.FtRxP0tp
    public boolean rjljd6i(int i10, int i11) {
        return this.eLbhX59K.isSizeSupported(i10, i11);
    }

    @Override // zp09c.FtRxP0tp
    public Range zDWsfFRp(int i10) {
        try {
            return this.eLbhX59K.getSupportedHeightsFor(i10);
        } catch (Throwable th2) {
            throw q1ORKN(th2);
        }
    }

    @Override // zp09c.FtRxP0tp
    public int zPJpxWz() {
        return this.eLbhX59K.getWidthAlignment();
    }
}
