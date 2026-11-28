package twssb0;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.base.H8UuVVi;
import java.util.ArrayList;
import java.util.List;
import l1vhbl.Jg4Z0Io9;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public int eLbhX59K;
    public static final H8UuVVi zDWsfFRp = H8UuVVi.ivfTYNl(':');
    public static final H8UuVVi ivfTYNl = H8UuVVi.ivfTYNl('*');
    public final List eszJ2B0a = new ArrayList();
    public int aXYSYCVY = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, long j10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = i11;
        }
    }

    public static int aXYSYCVY(String str) throws IGWlX {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw IGWlX.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    public static SlowMotionData osx7Pl0E(ZKBAd zKBAd, int i10) throws IGWlX {
        ArrayList arrayList = new ArrayList();
        List listDUI84 = ivfTYNl.dUI84(zKBAd.eTQUrp(i10));
        for (int i11 = 0; i11 < listDUI84.size(); i11++) {
            List listDUI85 = zDWsfFRp.dUI84((CharSequence) listDUI84.get(i11));
            if (listDUI85.size() != 3) {
                throw IGWlX.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listDUI85.get(0)), Long.parseLong((String) listDUI85.get(1)), 1 << (Integer.parseInt((String) listDUI85.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw IGWlX.createForMalformedContainer(null, e10);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public void dUI84() {
        this.eszJ2B0a.clear();
        this.aXYSYCVY = 0;
    }

    public int eLbhX59K(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9, List list) throws IGWlX {
        int i10 = this.aXYSYCVY;
        long j10 = 0;
        if (i10 == 0) {
            long length = hicDZW.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            jg4Z0Io9.eszJ2B0a = j10;
            this.aXYSYCVY = 1;
        } else if (i10 == 1) {
            eszJ2B0a(hicDZW, jg4Z0Io9);
        } else if (i10 == 2) {
            zDWsfFRp(hicDZW, jg4Z0Io9);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            ivfTYNl(hicDZW, list);
            jg4Z0Io9.eszJ2B0a = 0L;
        }
        return 1;
    }

    public final void eszJ2B0a(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        ZKBAd zKBAd = new ZKBAd(8);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, 8);
        this.eLbhX59K = zKBAd.rJCQt16() + 8;
        if (zKBAd.uYRSwDm() != 1397048916) {
            jg4Z0Io9.eszJ2B0a = 0L;
        } else {
            jg4Z0Io9.eszJ2B0a = hicDZW.getPosition() - ((long) (this.eLbhX59K - 12));
            this.aXYSYCVY = 2;
        }
    }

    public final void ivfTYNl(l1vhbl.HicDZW hicDZW, List list) throws IGWlX {
        long position = hicDZW.getPosition();
        int length = (int) ((hicDZW.getLength() - hicDZW.getPosition()) - ((long) this.eLbhX59K));
        ZKBAd zKBAd = new ZKBAd(length);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, length);
        for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(i10);
            zKBAd.fIz14cTt((int) (mY3jR.aXYSYCVY - position));
            zKBAd.sVizei(4);
            int iRJCQt16 = zKBAd.rJCQt16();
            int iAXYSYCVY = aXYSYCVY(zKBAd.eTQUrp(iRJCQt16));
            int i11 = mY3jR.eLbhX59K - (iRJCQt16 + 8);
            if (iAXYSYCVY == 2192) {
                list.add(osx7Pl0E(zKBAd, i11));
            } else if (iAXYSYCVY != 2816 && iAXYSYCVY != 2817 && iAXYSYCVY != 2819 && iAXYSYCVY != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    public final void zDWsfFRp(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        long length = hicDZW.getLength();
        int i10 = this.eLbhX59K - 20;
        ZKBAd zKBAd = new ZKBAd(i10);
        hicDZW.readFully(zKBAd.zDWsfFRp(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            zKBAd.sVizei(2);
            short sRtsRj = zKBAd.rtsRj();
            if (sRtsRj == 2192 || sRtsRj == 2816 || sRtsRj == 2817 || sRtsRj == 2819 || sRtsRj == 2820) {
                this.eszJ2B0a.add(new MY3jR(sRtsRj, (length - ((long) this.eLbhX59K)) - ((long) zKBAd.rJCQt16()), zKBAd.rJCQt16()));
            } else {
                zKBAd.sVizei(8);
            }
        }
        if (this.eszJ2B0a.isEmpty()) {
            jg4Z0Io9.eszJ2B0a = 0L;
        } else {
            this.aXYSYCVY = 3;
            jg4Z0Io9.eszJ2B0a = ((MY3jR) this.eszJ2B0a.get(0)).aXYSYCVY;
        }
    }
}
