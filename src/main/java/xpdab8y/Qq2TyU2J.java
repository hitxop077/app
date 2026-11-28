package xpdab8y;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.IGWlX;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.one97.paytm.scannpay.BR;
import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements l1vhbl.GU39Hcg {
    public static final l1vhbl.VVpVRy oyaOvpOs = new l1vhbl.VVpVRy() { // from class: xpdab8y.EY5bX
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return Qq2TyU2J.eLbhX59K();
        }
    };
    public final int aXYSYCVY;
    public final SparseArray dUI84;
    public final List eLbhX59K;
    public final int eszJ2B0a;
    public final SparseIntArray ivfTYNl;
    public int jAM6dcNA;
    public boolean mTWLV;
    public final SparseBooleanArray oZ7qYn;
    public final AfGFIA.RFQ3AA8 osx7Pl0E;
    public l1vhbl.JQAVH q1ORKN;
    public GMtmhHQ qLLw0g;
    public AfGFIA rJCQt16;
    public final SparseBooleanArray rjljd6i;
    public int rtsRj;
    public int uTIfLNK0;
    public boolean uYRSwDm;
    public boolean yxejkub;
    public final t3jmd7k.ZKBAd zDWsfFRp;
    public final ZKBAd zPJpxWz;

    public Qq2TyU2J() {
        this(0);
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new Qq2TyU2J()};
    }

    public static /* synthetic */ int qLLw0g(Qq2TyU2J qq2TyU2J) {
        int i10 = qq2TyU2J.uTIfLNK0;
        qq2TyU2J.uTIfLNK0 = i10 + 1;
        return i10;
    }

    private void sMxPLer(long j10) {
        if (this.yxejkub) {
            return;
        }
        this.yxejkub = true;
        if (this.zPJpxWz.aXYSYCVY() == -9223372036854775807L) {
            this.q1ORKN.osx7Pl0E(new l1vhbl.XR9Xco.AAnYcst(this.zPJpxWz.aXYSYCVY()));
            return;
        }
        GMtmhHQ gMtmhHQ = new GMtmhHQ(this.zPJpxWz.eLbhX59K(), this.zPJpxWz.aXYSYCVY(), j10, this.rtsRj, this.aXYSYCVY);
        this.qLLw0g = gMtmhHQ;
        this.q1ORKN.osx7Pl0E(gMtmhHQ.aXYSYCVY());
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.q1ORKN = jqavh;
    }

    public final int bsO5Vo() throws IGWlX {
        int iIvfTYNl = this.zDWsfFRp.ivfTYNl();
        int iOsx7Pl0E = this.zDWsfFRp.osx7Pl0E();
        int iEszJ2B0a = RNKsLmd.eszJ2B0a(this.zDWsfFRp.zDWsfFRp(), iIvfTYNl, iOsx7Pl0E);
        this.zDWsfFRp.fIz14cTt(iEszJ2B0a);
        int i10 = iEszJ2B0a + 188;
        if (i10 <= iOsx7Pl0E) {
            this.jAM6dcNA = 0;
            return i10;
        }
        int i11 = this.jAM6dcNA + (iEszJ2B0a - iIvfTYNl);
        this.jAM6dcNA = i11;
        if (this.eszJ2B0a != 2 || i11 <= 376) {
            return i10;
        }
        throw IGWlX.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    public final void c1pvtY() {
        this.oZ7qYn.clear();
        this.dUI84.clear();
        SparseArray sparseArrayAXYSYCVY = this.osx7Pl0E.aXYSYCVY();
        int size = sparseArrayAXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.dUI84.put(sparseArrayAXYSYCVY.keyAt(i10), (AfGFIA) sparseArrayAXYSYCVY.valueAt(i10));
        }
        this.dUI84.put(0, new AliKj1I(new MY3jR()));
        this.rJCQt16 = null;
    }

    public final boolean eImdmIyv(int i10) {
        return this.eszJ2B0a == 2 || this.uYRSwDm || !this.rjljd6i.get(i10, false);
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        GMtmhHQ gMtmhHQ;
        t3jmd7k.MY3jR.osx7Pl0E(this.eszJ2B0a != 2);
        int size = this.eLbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            QChIE25g qChIE25g = (QChIE25g) this.eLbhX59K.get(i10);
            boolean z10 = qChIE25g.ivfTYNl() == -9223372036854775807L;
            if (!z10) {
                long jELbhX59K = qChIE25g.eLbhX59K();
                z10 = (jELbhX59K == -9223372036854775807L || jELbhX59K == 0 || jELbhX59K == j11) ? false : true;
            }
            if (z10) {
                qChIE25g.dUI84(j11);
            }
        }
        if (j11 != 0 && (gMtmhHQ = this.qLLw0g) != null) {
            gMtmhHQ.oZ7qYn(j11);
        }
        this.zDWsfFRp.myMyVU(0);
        this.ivfTYNl.clear();
        for (int i11 = 0; i11 < this.dUI84.size(); i11++) {
            ((AfGFIA) this.dUI84.valueAt(i11)).eLbhX59K();
        }
        this.jAM6dcNA = 0;
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        long j10;
        long length = hicDZW.getLength();
        if (this.uYRSwDm) {
            if (length != -1 && this.eszJ2B0a != 2 && !this.zPJpxWz.zDWsfFRp()) {
                return this.zPJpxWz.ivfTYNl(hicDZW, jg4Z0Io9, this.rtsRj);
            }
            sMxPLer(length);
            if (this.mTWLV) {
                this.mTWLV = false;
                eszJ2B0a(0L, 0L);
                if (hicDZW.getPosition() != 0) {
                    jg4Z0Io9.eszJ2B0a = 0L;
                    return 1;
                }
            }
            GMtmhHQ gMtmhHQ = this.qLLw0g;
            if (gMtmhHQ != null && gMtmhHQ.zDWsfFRp()) {
                return this.qLLw0g.eLbhX59K(hicDZW, jg4Z0Io9);
            }
        }
        if (!n84TFkA9(hicDZW)) {
            return -1;
        }
        int iBsO5Vo = bsO5Vo();
        int iOsx7Pl0E = this.zDWsfFRp.osx7Pl0E();
        if (iBsO5Vo > iOsx7Pl0E) {
            return 0;
        }
        int iUYRSwDm = this.zDWsfFRp.uYRSwDm();
        if ((8388608 & iUYRSwDm) != 0) {
            this.zDWsfFRp.fIz14cTt(iBsO5Vo);
            return 0;
        }
        int i10 = (4194304 & iUYRSwDm) != 0 ? 1 : 0;
        int i11 = (2096896 & iUYRSwDm) >> 8;
        boolean z10 = (iUYRSwDm & 32) != 0;
        AfGFIA afGFIA = (iUYRSwDm & 16) != 0 ? (AfGFIA) this.dUI84.get(i11) : null;
        if (afGFIA == null) {
            this.zDWsfFRp.fIz14cTt(iBsO5Vo);
            return 0;
        }
        if (this.eszJ2B0a != 2) {
            int i12 = iUYRSwDm & 15;
            j10 = -1;
            int i13 = this.ivfTYNl.get(i11, i12 - 1);
            this.ivfTYNl.put(i11, i12);
            if (i13 == i12) {
                this.zDWsfFRp.fIz14cTt(iBsO5Vo);
                return 0;
            }
            if (i12 != ((i13 + 1) & 15)) {
                afGFIA.eLbhX59K();
            }
        } else {
            j10 = -1;
        }
        if (z10) {
            int iJdF33N = this.zDWsfFRp.jdF33N();
            i10 |= (this.zDWsfFRp.jdF33N() & 64) != 0 ? 2 : 0;
            this.zDWsfFRp.sVizei(iJdF33N - 1);
        }
        boolean z11 = this.uYRSwDm;
        if (eImdmIyv(i11)) {
            this.zDWsfFRp.aNB31q(iBsO5Vo);
            afGFIA.eszJ2B0a(this.zDWsfFRp, i10);
            this.zDWsfFRp.aNB31q(iOsx7Pl0E);
        }
        if (this.eszJ2B0a != 2 && !z11 && this.uYRSwDm && length != j10) {
            this.mTWLV = true;
        }
        this.zDWsfFRp.fIz14cTt(iBsO5Vo);
        return 0;
    }

    public final boolean n84TFkA9(l1vhbl.HicDZW hicDZW) {
        byte[] bArrZDWsfFRp = this.zDWsfFRp.zDWsfFRp();
        if (9400 - this.zDWsfFRp.ivfTYNl() < 188) {
            int iEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            if (iEszJ2B0a > 0) {
                System.arraycopy(bArrZDWsfFRp, this.zDWsfFRp.ivfTYNl(), bArrZDWsfFRp, 0, iEszJ2B0a);
            }
            this.zDWsfFRp.ydGaB1bU(bArrZDWsfFRp, iEszJ2B0a);
        }
        while (this.zDWsfFRp.eszJ2B0a() < 188) {
            int iOsx7Pl0E = this.zDWsfFRp.osx7Pl0E();
            int i10 = hicDZW.read(bArrZDWsfFRp, iOsx7Pl0E, 9400 - iOsx7Pl0E);
            if (i10 == -1) {
                return false;
            }
            this.zDWsfFRp.aNB31q(iOsx7Pl0E + i10);
        }
        return true;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        byte[] bArrZDWsfFRp = this.zDWsfFRp.zDWsfFRp();
        hicDZW.oZ7qYn(bArrZDWsfFRp, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    hicDZW.uTIfLNK0(i10);
                    return true;
                }
                if (bArrZDWsfFRp[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public Qq2TyU2J(int i10) {
        this(1, i10, 112800);
    }

    public Qq2TyU2J(int i10, int i11, int i12) {
        this(i10, new QChIE25g(0L), new JQAVH(i11), i12);
    }

    public Qq2TyU2J(int i10, QChIE25g qChIE25g, AfGFIA.RFQ3AA8 rfq3aa8, int i11) {
        this.osx7Pl0E = (AfGFIA.RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl(rfq3aa8);
        this.aXYSYCVY = i11;
        this.eszJ2B0a = i10;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.eLbhX59K = arrayList;
            arrayList.add(qChIE25g);
        } else {
            this.eLbhX59K = Collections.singletonList(qChIE25g);
        }
        this.zDWsfFRp = new t3jmd7k.ZKBAd(new byte[9400], 0);
        this.oZ7qYn = new SparseBooleanArray();
        this.rjljd6i = new SparseBooleanArray();
        this.dUI84 = new SparseArray();
        this.ivfTYNl = new SparseIntArray();
        this.zPJpxWz = new ZKBAd(i11);
        this.q1ORKN = l1vhbl.JQAVH.wtGiK9b;
        this.rtsRj = -1;
        c1pvtY();
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PGzD6265 {
        public final int zDWsfFRp;
        public final t3jmd7k.GMtmhHQ eszJ2B0a = new t3jmd7k.GMtmhHQ(new byte[5]);
        public final SparseArray aXYSYCVY = new SparseArray();
        public final SparseIntArray eLbhX59K = new SparseIntArray();

        public AAnYcst(int i10) {
            this.zDWsfFRp = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0043  */
        /* JADX WARN: Code duplicated, block: B:24:0x0055  */
        /* JADX WARN: Code duplicated, block: B:27:0x005b  */
        public final AfGFIA.AAnYcst eLbhX59K(t3jmd7k.ZKBAd zKBAd, int i10) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int i11 = i10 + iIvfTYNl;
            int i12 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (zKBAd.ivfTYNl() < i11) {
                int iJdF33N = zKBAd.jdF33N();
                int iIvfTYNl2 = zKBAd.ivfTYNl() + zKBAd.jdF33N();
                if (iIvfTYNl2 > i11) {
                    break;
                }
                if (iJdF33N == 5) {
                    long jFk0tr = zKBAd.fk0tr();
                    if (jFk0tr == 1094921523) {
                        i12 = 129;
                    } else if (jFk0tr == 1161904947) {
                        i12 = 135;
                    } else if (jFk0tr == 1094921524) {
                        i12 = 172;
                    } else if (jFk0tr == 1212503619) {
                        i12 = 36;
                    }
                } else if (iJdF33N == 106) {
                    i12 = 129;
                } else if (iJdF33N == 122) {
                    i12 = 135;
                } else if (iJdF33N == 127) {
                    if (zKBAd.jdF33N() == 21) {
                        i12 = 172;
                    }
                } else if (iJdF33N == 123) {
                    i12 = BR.view;
                } else if (iJdF33N == 10) {
                    strTrim = zKBAd.eTQUrp(3).trim();
                } else if (iJdF33N == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (zKBAd.ivfTYNl() < iIvfTYNl2) {
                        String strTrim2 = zKBAd.eTQUrp(3).trim();
                        int iJdF33N2 = zKBAd.jdF33N();
                        byte[] bArr = new byte[4];
                        zKBAd.zPJpxWz(bArr, 0, 4);
                        arrayList2.add(new AfGFIA.MY3jR(strTrim2, iJdF33N2, bArr));
                    }
                    arrayList = arrayList2;
                    i12 = 89;
                } else if (iJdF33N == 111) {
                    i12 = 257;
                }
                zKBAd.sVizei(iIvfTYNl2 - zKBAd.ivfTYNl());
            }
            zKBAd.fIz14cTt(i11);
            return new AfGFIA.AAnYcst(i12, strTrim, arrayList, Arrays.copyOfRange(zKBAd.zDWsfFRp(), iIvfTYNl, i11));
        }

        @Override // xpdab8y.PGzD6265
        public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
            QChIE25g qChIE25g;
            if (zKBAd.jdF33N() != 2) {
                return;
            }
            if (Qq2TyU2J.this.eszJ2B0a == 1 || Qq2TyU2J.this.eszJ2B0a == 2 || Qq2TyU2J.this.uTIfLNK0 == 1) {
                qChIE25g = (QChIE25g) Qq2TyU2J.this.eLbhX59K.get(0);
            } else {
                qChIE25g = new QChIE25g(((QChIE25g) Qq2TyU2J.this.eLbhX59K.get(0)).eLbhX59K());
                Qq2TyU2J.this.eLbhX59K.add(qChIE25g);
            }
            if ((zKBAd.jdF33N() & 128) == 0) {
                return;
            }
            zKBAd.sVizei(1);
            int iD3penA = zKBAd.d3penA();
            int i10 = 3;
            zKBAd.sVizei(3);
            zKBAd.rjljd6i(this.eszJ2B0a, 2);
            this.eszJ2B0a.jAM6dcNA(3);
            int i11 = 13;
            Qq2TyU2J.this.rtsRj = this.eszJ2B0a.oZ7qYn(13);
            zKBAd.rjljd6i(this.eszJ2B0a, 2);
            int i12 = 4;
            this.eszJ2B0a.jAM6dcNA(4);
            zKBAd.sVizei(this.eszJ2B0a.oZ7qYn(12));
            if (Qq2TyU2J.this.eszJ2B0a == 2 && Qq2TyU2J.this.rJCQt16 == null) {
                AfGFIA.AAnYcst aAnYcst = new AfGFIA.AAnYcst(21, null, null, YcaGN.osx7Pl0E);
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.this;
                qq2TyU2J.rJCQt16 = qq2TyU2J.osx7Pl0E.eszJ2B0a(21, aAnYcst);
                if (Qq2TyU2J.this.rJCQt16 != null) {
                    Qq2TyU2J.this.rJCQt16.aXYSYCVY(qChIE25g, Qq2TyU2J.this.q1ORKN, new AfGFIA.LNd998w(iD3penA, 21, 8192));
                }
            }
            this.aXYSYCVY.clear();
            this.eLbhX59K.clear();
            int iEszJ2B0a = zKBAd.eszJ2B0a();
            while (iEszJ2B0a > 0) {
                zKBAd.rjljd6i(this.eszJ2B0a, 5);
                int iOZ7qYn = this.eszJ2B0a.oZ7qYn(8);
                this.eszJ2B0a.jAM6dcNA(i10);
                int iOZ7qYn2 = this.eszJ2B0a.oZ7qYn(i11);
                this.eszJ2B0a.jAM6dcNA(i12);
                int iOZ7qYn3 = this.eszJ2B0a.oZ7qYn(12);
                AfGFIA.AAnYcst aAnYcstELbhX59K = eLbhX59K(zKBAd, iOZ7qYn3);
                if (iOZ7qYn == 6 || iOZ7qYn == 5) {
                    iOZ7qYn = aAnYcstELbhX59K.eszJ2B0a;
                }
                iEszJ2B0a -= iOZ7qYn3 + 5;
                int i13 = Qq2TyU2J.this.eszJ2B0a == 2 ? iOZ7qYn : iOZ7qYn2;
                if (!Qq2TyU2J.this.oZ7qYn.get(i13)) {
                    AfGFIA afGFIAEszJ2B0a = (Qq2TyU2J.this.eszJ2B0a == 2 && iOZ7qYn == 21) ? Qq2TyU2J.this.rJCQt16 : Qq2TyU2J.this.osx7Pl0E.eszJ2B0a(iOZ7qYn, aAnYcstELbhX59K);
                    if (Qq2TyU2J.this.eszJ2B0a != 2 || iOZ7qYn2 < this.eLbhX59K.get(i13, 8192)) {
                        this.eLbhX59K.put(i13, iOZ7qYn2);
                        this.aXYSYCVY.put(i13, afGFIAEszJ2B0a);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.eLbhX59K.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.eLbhX59K.keyAt(i14);
                int iValueAt = this.eLbhX59K.valueAt(i14);
                Qq2TyU2J.this.oZ7qYn.put(iKeyAt, true);
                Qq2TyU2J.this.rjljd6i.put(iValueAt, true);
                AfGFIA afGFIA = (AfGFIA) this.aXYSYCVY.valueAt(i14);
                if (afGFIA != null) {
                    if (afGFIA != Qq2TyU2J.this.rJCQt16) {
                        afGFIA.aXYSYCVY(qChIE25g, Qq2TyU2J.this.q1ORKN, new AfGFIA.LNd998w(iD3penA, iKeyAt, 8192));
                    }
                    Qq2TyU2J.this.dUI84.put(iValueAt, afGFIA);
                }
            }
            if (Qq2TyU2J.this.eszJ2B0a == 2) {
                if (Qq2TyU2J.this.uYRSwDm) {
                    return;
                }
                Qq2TyU2J.this.q1ORKN.uYRSwDm();
                Qq2TyU2J.this.uTIfLNK0 = 0;
                Qq2TyU2J.this.uYRSwDm = true;
                return;
            }
            Qq2TyU2J.this.dUI84.remove(this.zDWsfFRp);
            Qq2TyU2J qq2TyU2J2 = Qq2TyU2J.this;
            qq2TyU2J2.uTIfLNK0 = qq2TyU2J2.eszJ2B0a == 1 ? 0 : Qq2TyU2J.this.uTIfLNK0 - 1;
            if (Qq2TyU2J.this.uTIfLNK0 == 0) {
                Qq2TyU2J.this.q1ORKN.uYRSwDm();
                Qq2TyU2J.this.uYRSwDm = true;
            }
        }

        @Override // xpdab8y.PGzD6265
        public void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PGzD6265 {
        public final t3jmd7k.GMtmhHQ eszJ2B0a = new t3jmd7k.GMtmhHQ(new byte[4]);

        public MY3jR() {
        }

        @Override // xpdab8y.PGzD6265
        public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
            if (zKBAd.jdF33N() == 0 && (zKBAd.jdF33N() & 128) != 0) {
                zKBAd.sVizei(6);
                int iEszJ2B0a = zKBAd.eszJ2B0a() / 4;
                for (int i10 = 0; i10 < iEszJ2B0a; i10++) {
                    zKBAd.rjljd6i(this.eszJ2B0a, 4);
                    int iOZ7qYn = this.eszJ2B0a.oZ7qYn(16);
                    this.eszJ2B0a.jAM6dcNA(3);
                    if (iOZ7qYn == 0) {
                        this.eszJ2B0a.jAM6dcNA(13);
                    } else {
                        int iOZ7qYn2 = this.eszJ2B0a.oZ7qYn(13);
                        if (Qq2TyU2J.this.dUI84.get(iOZ7qYn2) == null) {
                            Qq2TyU2J.this.dUI84.put(iOZ7qYn2, new AliKj1I(Qq2TyU2J.this.new AAnYcst(iOZ7qYn2)));
                            Qq2TyU2J.qLLw0g(Qq2TyU2J.this);
                        }
                    }
                }
                if (Qq2TyU2J.this.eszJ2B0a != 2) {
                    Qq2TyU2J.this.dUI84.remove(0);
                }
            }
        }

        @Override // xpdab8y.PGzD6265
        public void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        }
    }
}
