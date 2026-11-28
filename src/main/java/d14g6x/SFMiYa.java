package d14g6x;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa implements wtq3v5k.XbU7b {
    public final Object aXYSYCVY;
    public final wtq3v5k.XbU7b dUI84;
    public final int eLbhX59K;
    public final Class ivfTYNl;
    public final Map oZ7qYn;
    public final Class osx7Pl0E;
    public final wtq3v5k.HicDZW rjljd6i;
    public final int zDWsfFRp;
    public int zPJpxWz;

    public SFMiYa(Object obj, wtq3v5k.XbU7b xbU7b, int i10, int i11, Map map, Class cls, Class cls2, wtq3v5k.HicDZW hicDZW) {
        this.aXYSYCVY = wjvz9nzo.Lx1jI.zDWsfFRp(obj);
        this.dUI84 = (wtq3v5k.XbU7b) wjvz9nzo.Lx1jI.ivfTYNl(xbU7b, "Signature must not be null");
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.oZ7qYn = (Map) wjvz9nzo.Lx1jI.zDWsfFRp(map);
        this.ivfTYNl = (Class) wjvz9nzo.Lx1jI.ivfTYNl(cls, "Resource class must not be null");
        this.osx7Pl0E = (Class) wjvz9nzo.Lx1jI.ivfTYNl(cls2, "Transcode class must not be null");
        this.rjljd6i = (wtq3v5k.HicDZW) wjvz9nzo.Lx1jI.zDWsfFRp(hicDZW);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof SFMiYa) {
            SFMiYa sFMiYa = (SFMiYa) obj;
            if (this.aXYSYCVY.equals(sFMiYa.aXYSYCVY) && this.dUI84.equals(sFMiYa.dUI84) && this.zDWsfFRp == sFMiYa.zDWsfFRp && this.eLbhX59K == sFMiYa.eLbhX59K && this.oZ7qYn.equals(sFMiYa.oZ7qYn) && this.ivfTYNl.equals(sFMiYa.ivfTYNl) && this.osx7Pl0E.equals(sFMiYa.osx7Pl0E) && this.rjljd6i.equals(sFMiYa.rjljd6i)) {
                return true;
            }
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        if (this.zPJpxWz == 0) {
            int iHashCode = this.aXYSYCVY.hashCode();
            this.zPJpxWz = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.dUI84.hashCode()) * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp;
            this.zPJpxWz = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.oZ7qYn.hashCode();
            this.zPJpxWz = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.ivfTYNl.hashCode();
            this.zPJpxWz = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.osx7Pl0E.hashCode();
            this.zPJpxWz = iHashCode5;
            this.zPJpxWz = (iHashCode5 * 31) + this.rjljd6i.hashCode();
        }
        return this.zPJpxWz;
    }

    public String toString() {
        return "EngineKey{model=" + this.aXYSYCVY + ", width=" + this.eLbhX59K + ", height=" + this.zDWsfFRp + ", resourceClass=" + this.ivfTYNl + ", transcodeClass=" + this.osx7Pl0E + ", signature=" + this.dUI84 + ", hashCode=" + this.zPJpxWz + ", transformations=" + this.oZ7qYn + ", options=" + this.rjljd6i + '}';
    }
}
