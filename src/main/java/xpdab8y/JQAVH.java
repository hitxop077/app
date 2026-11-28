package xpdab8y;

import android.util.SparseArray;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements AfGFIA.RFQ3AA8 {
    public final List aXYSYCVY;
    public final int eszJ2B0a;

    public JQAVH(int i10) {
        this(i10, UhFXwfhx.of());
    }

    @Override // xpdab8y.AfGFIA.RFQ3AA8
    public SparseArray aXYSYCVY() {
        return new SparseArray();
    }

    public final ItX6BnZf eLbhX59K(AfGFIA.AAnYcst aAnYcst) {
        return new ItX6BnZf(ivfTYNl(aAnYcst));
    }

    @Override // xpdab8y.AfGFIA.RFQ3AA8
    public AfGFIA eszJ2B0a(int i10, AfGFIA.AAnYcst aAnYcst) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new XR9Xco(new AXWzg4r(aAnYcst.aXYSYCVY));
            }
            if (i10 == 21) {
                return new XR9Xco(new NUIvmoc());
            }
            if (i10 == 27) {
                if (osx7Pl0E(4)) {
                    return null;
                }
                return new XR9Xco(new VI3TfJlk(eLbhX59K(aAnYcst), osx7Pl0E(1), osx7Pl0E(8)));
            }
            if (i10 == 36) {
                return new XR9Xco(new Gyx10a(eLbhX59K(aAnYcst)));
            }
            if (i10 == 89) {
                return new XR9Xco(new Bv3FS(aAnYcst.eLbhX59K));
            }
            if (i10 != 138) {
                if (i10 == 172) {
                    return new XR9Xco(new XbU7b(aAnYcst.aXYSYCVY));
                }
                if (i10 == 257) {
                    return new AliKj1I(new Jg4Z0Io9("application/vnd.dvb.ait"));
                }
                if (i10 == 134) {
                    if (osx7Pl0E(16)) {
                        return null;
                    }
                    return new AliKj1I(new Jg4Z0Io9("application/x-scte35"));
                }
                if (i10 != 135) {
                    switch (i10) {
                        case 15:
                            if (osx7Pl0E(2)) {
                                return null;
                            }
                            return new XR9Xco(new HicDZW(false, aAnYcst.aXYSYCVY));
                        case 16:
                            return new XR9Xco(new U080F(zDWsfFRp(aAnYcst)));
                        case 17:
                            if (osx7Pl0E(2)) {
                                return null;
                            }
                            return new XR9Xco(new O5Z56VT6(aAnYcst.aXYSYCVY));
                        default:
                            switch (i10) {
                                case 128:
                                    break;
                                case 129:
                                    break;
                                case 130:
                                    if (!osx7Pl0E(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new XR9Xco(new RFQ3AA8(aAnYcst.aXYSYCVY));
            }
            return new XR9Xco(new Lx1jI(aAnYcst.aXYSYCVY));
        }
        return new XR9Xco(new SFMiYa(zDWsfFRp(aAnYcst)));
    }

    public final List ivfTYNl(AfGFIA.AAnYcst aAnYcst) {
        String str;
        int i10;
        if (osx7Pl0E(32)) {
            return this.aXYSYCVY;
        }
        t3jmd7k.ZKBAd zKBAd = new t3jmd7k.ZKBAd(aAnYcst.zDWsfFRp);
        List arrayList = this.aXYSYCVY;
        while (zKBAd.eszJ2B0a() > 0) {
            int iJdF33N = zKBAd.jdF33N();
            int iIvfTYNl = zKBAd.ivfTYNl() + zKBAd.jdF33N();
            if (iJdF33N == 134) {
                arrayList = new ArrayList();
                int iJdF33N2 = zKBAd.jdF33N() & 31;
                for (int i11 = 0; i11 < iJdF33N2; i11++) {
                    String strETQUrp = zKBAd.eTQUrp(3);
                    int iJdF33N3 = zKBAd.jdF33N();
                    boolean z10 = (iJdF33N3 & 128) != 0;
                    if (z10) {
                        i10 = iJdF33N3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bJdF33N = (byte) zKBAd.jdF33N();
                    zKBAd.sVizei(1);
                    arrayList.add(new LzHtV.AAnYcst().pXVfQS(str).gOqrBax(strETQUrp).fk0tr(i10).hOK23P5(z10 ? t3jmd7k.N1vNRFSd.aXYSYCVY((bJdF33N & 64) != 0) : null).gA0EO());
                }
            }
            zKBAd.fIz14cTt(iIvfTYNl);
        }
        return arrayList;
    }

    public final boolean osx7Pl0E(int i10) {
        return (i10 & this.eszJ2B0a) != 0;
    }

    public final I1KGSb0S zDWsfFRp(AfGFIA.AAnYcst aAnYcst) {
        return new I1KGSb0S(ivfTYNl(aAnYcst));
    }

    public JQAVH(int i10, List list) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = list;
    }
}
