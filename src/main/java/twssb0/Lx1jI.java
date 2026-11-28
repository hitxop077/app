package twssb0;

import android.util.Pair;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import l1vhbl.H8UuVVi;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.O5Z56VT6;
import l1vhbl.RkdvoZ;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements l1vhbl.GU39Hcg, XR9Xco {
    public static final l1vhbl.VVpVRy eImdmIyv = new l1vhbl.VVpVRy() { // from class: twssb0.JQAVH
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return Lx1jI.qLLw0g();
        }
    };
    public final ZKBAd aXYSYCVY;
    public long bsO5Vo;
    public MotionPhotoMetadata c1pvtY;
    public final VVpVRy dUI84;
    public final ZKBAd eLbhX59K;
    public final int eszJ2B0a;
    public final ZKBAd ivfTYNl;
    public l1vhbl.JQAVH jAM6dcNA;
    public int mTWLV;
    public int n84TFkA9;
    public final List oZ7qYn;
    public final ArrayDeque osx7Pl0E;
    public long[][] oyaOvpOs;
    public int q1ORKN;
    public long qLLw0g;
    public int rJCQt16;
    public int rjljd6i;
    public MY3jR[] rtsRj;
    public int sMxPLer;
    public ZKBAd uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public final ZKBAd zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final NUIvmoc aXYSYCVY;
        public final LksRT6 eLbhX59K;
        public final U080F eszJ2B0a;
        public int ivfTYNl;
        public final RkdvoZ zDWsfFRp;

        public MY3jR(U080F u080f, NUIvmoc nUIvmoc, LksRT6 lksRT6) {
            this.eszJ2B0a = u080f;
            this.aXYSYCVY = nUIvmoc;
            this.eLbhX59K = lksRT6;
            this.zDWsfFRp = "audio/true-hd".equals(u080f.osx7Pl0E.ca3iT) ? new RkdvoZ() : null;
        }
    }

    public Lx1jI() {
        this(0);
    }

    public static int n84TFkA9(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(8);
        int iQ1ORKN = q1ORKN(zKBAd.uYRSwDm());
        if (iQ1ORKN != 0) {
            return iQ1ORKN;
        }
        zKBAd.sVizei(4);
        while (zKBAd.eszJ2B0a() > 0) {
            int iQ1ORKN2 = q1ORKN(zKBAd.uYRSwDm());
            if (iQ1ORKN2 != 0) {
                return iQ1ORKN2;
            }
        }
        return 0;
    }

    public static boolean nyeBEo(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    public static int q1ORKN(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] qLLw0g() {
        return new l1vhbl.GU39Hcg[]{new Lx1jI()};
    }

    public static long rJCQt16(NUIvmoc nUIvmoc, long j10, long j11) {
        int iYxejkub = yxejkub(nUIvmoc, j10);
        return iYxejkub == -1 ? j11 : Math.min(nUIvmoc.eLbhX59K[iYxejkub], j11);
    }

    public static long[][] uTIfLNK0(MY3jR[] mY3jRArr) {
        long[][] jArr = new long[mY3jRArr.length][];
        int[] iArr = new int[mY3jRArr.length];
        long[] jArr2 = new long[mY3jRArr.length];
        boolean[] zArr = new boolean[mY3jRArr.length];
        for (int i10 = 0; i10 < mY3jRArr.length; i10++) {
            jArr[i10] = new long[mY3jRArr[i10].aXYSYCVY.aXYSYCVY];
            jArr2[i10] = mY3jRArr[i10].aXYSYCVY.osx7Pl0E[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < mY3jRArr.length) {
            long j11 = LongCompanionObject.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < mY3jRArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            NUIvmoc nUIvmoc = mY3jRArr[i12].aXYSYCVY;
            j10 += (long) nUIvmoc.zDWsfFRp[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = nUIvmoc.osx7Pl0E[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    public static boolean wtGiK9b(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    public static int yxejkub(NUIvmoc nUIvmoc, long j10) {
        int iEszJ2B0a = nUIvmoc.eszJ2B0a(j10);
        return iEszJ2B0a == -1 ? nUIvmoc.aXYSYCVY(j10) : iEszJ2B0a;
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.jAM6dcNA = jqavh;
    }

    public final void bsO5Vo(twssb0.MY3jR.C2272MY3jR c2272MY3jR) {
        Metadata metadata;
        Metadata metadata2;
        NUIvmoc nUIvmoc;
        long j10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.sMxPLer == 1;
        O5Z56VT6 o5z56vt6 = new O5Z56VT6();
        twssb0.MY3jR.AAnYcst aAnYcstDUI84 = c2272MY3jR.dUI84(1969517665);
        if (aAnYcstDUI84 != null) {
            Pair pairNyeBEo = AAnYcst.nyeBEo(aAnYcstDUI84);
            Metadata metadata3 = (Metadata) pairNyeBEo.first;
            Metadata metadata4 = (Metadata) pairNyeBEo.second;
            if (metadata3 != null) {
                o5z56vt6.eLbhX59K(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        twssb0.MY3jR.C2272MY3jR c2272MY3jROsx7Pl0E = c2272MY3jR.osx7Pl0E(1835365473);
        Metadata metadataUYRSwDm = c2272MY3jROsx7Pl0E != null ? AAnYcst.uYRSwDm(c2272MY3jROsx7Pl0E) : null;
        List listETQUrp = AAnYcst.eTQUrp(c2272MY3jR, o5z56vt6, -9223372036854775807L, null, (this.eszJ2B0a & 1) != 0, z10, new com.google.common.base.GU39Hcg() { // from class: twssb0.HicDZW
            @Override // com.google.common.base.GU39Hcg
            public final Object apply(Object obj) {
                return Lx1jI.zPJpxWz((U080F) obj);
            }
        });
        l1vhbl.JQAVH jqavh = (l1vhbl.JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA);
        long j11 = -9223372036854775807L;
        int i10 = -1;
        int i11 = 0;
        for (int size = listETQUrp.size(); i11 < size; size = size) {
            NUIvmoc nUIvmoc2 = (NUIvmoc) listETQUrp.get(i11);
            if (nUIvmoc2.aXYSYCVY == 0) {
                metadata2 = metadata2;
            } else {
                U080F u080f = nUIvmoc2.eszJ2B0a;
                long j12 = u080f.ivfTYNl;
                if (j12 != -9223372036854775807L) {
                    nUIvmoc = nUIvmoc2;
                    j10 = j12;
                } else {
                    nUIvmoc = nUIvmoc2;
                    j10 = nUIvmoc.oZ7qYn;
                }
                long jMax = Math.max(j11, j10);
                MY3jR mY3jR = new MY3jR(u080f, nUIvmoc, jqavh.rJCQt16(i11, u080f.aXYSYCVY));
                int i12 = "audio/true-hd".equals(u080f.osx7Pl0E.ca3iT) ? nUIvmoc.ivfTYNl * 16 : nUIvmoc.ivfTYNl + 30;
                LzHtV.AAnYcst aAnYcstAXYSYCVY = u080f.osx7Pl0E.aXYSYCVY();
                aAnYcstAXYSYCVY.bzHsCEa(i12);
                if (u080f.aXYSYCVY == 2 && j10 > 0) {
                    int i13 = nUIvmoc.aXYSYCVY;
                    if (i13 > 1) {
                        aAnYcstAXYSYCVY.fIz14cTt(i13 / (j10 / 1000000.0f));
                    }
                }
                GU39Hcg.qLLw0g(u080f.aXYSYCVY, o5z56vt6, aAnYcstAXYSYCVY);
                metadataUYRSwDm = metadataUYRSwDm;
                GU39Hcg.q1ORKN(u080f.aXYSYCVY, metadata2, metadataUYRSwDm, aAnYcstAXYSYCVY, metadata, this.oZ7qYn.isEmpty() ? null : new Metadata(this.oZ7qYn));
                mY3jR.eLbhX59K.aXYSYCVY(aAnYcstAXYSYCVY.gA0EO());
                int size2 = (u080f.aXYSYCVY == 2 && i10 == -1) ? arrayList.size() : i10;
                arrayList.add(mY3jR);
                i10 = size2;
                j11 = jMax;
            }
            i11++;
            metadata2 = metadata2;
            listETQUrp = listETQUrp;
        }
        this.n84TFkA9 = i10;
        this.bsO5Vo = j11;
        MY3jR[] mY3jRArr = (MY3jR[]) arrayList.toArray(new MY3jR[0]);
        this.rtsRj = mY3jRArr;
        this.oyaOvpOs = uTIfLNK0(mY3jRArr);
        jqavh.uYRSwDm();
        jqavh.osx7Pl0E(this);
    }

    public final boolean c1pvtY(l1vhbl.HicDZW hicDZW) throws IGWlX {
        twssb0.MY3jR.C2272MY3jR c2272MY3jR;
        if (this.q1ORKN == 0) {
            if (!hicDZW.ivfTYNl(this.ivfTYNl.zDWsfFRp(), 0, 8, true)) {
                oyaOvpOs();
                return false;
            }
            this.q1ORKN = 8;
            this.ivfTYNl.fIz14cTt(0);
            this.qLLw0g = this.ivfTYNl.fk0tr();
            this.zPJpxWz = this.ivfTYNl.uYRSwDm();
        }
        long j10 = this.qLLw0g;
        if (j10 == 1) {
            hicDZW.readFully(this.ivfTYNl.zDWsfFRp(), 8, 8);
            this.q1ORKN += 8;
            this.qLLw0g = this.ivfTYNl.ceTXybVl();
        } else if (j10 == 0) {
            long length = hicDZW.getLength();
            if (length == -1 && (c2272MY3jR = (twssb0.MY3jR.C2272MY3jR) this.osx7Pl0E.peek()) != null) {
                length = c2272MY3jR.aXYSYCVY;
            }
            if (length != -1) {
                this.qLLw0g = (length - hicDZW.getPosition()) + ((long) this.q1ORKN);
            }
        }
        if (this.qLLw0g < this.q1ORKN) {
            throw IGWlX.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (nyeBEo(this.zPJpxWz)) {
            long position = hicDZW.getPosition();
            long j11 = this.qLLw0g;
            int i10 = this.q1ORKN;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.zPJpxWz == 1835365473) {
                jAM6dcNA(hicDZW);
            }
            this.osx7Pl0E.push(new twssb0.MY3jR.C2272MY3jR(this.zPJpxWz, j12));
            if (this.qLLw0g == this.q1ORKN) {
                rtsRj(j12);
            } else {
                uYRSwDm();
            }
        } else if (wtGiK9b(this.zPJpxWz)) {
            t3jmd7k.MY3jR.osx7Pl0E(this.q1ORKN == 8);
            t3jmd7k.MY3jR.osx7Pl0E(this.qLLw0g <= 2147483647L);
            ZKBAd zKBAd = new ZKBAd((int) this.qLLw0g);
            System.arraycopy(this.ivfTYNl.zDWsfFRp(), 0, zKBAd.zDWsfFRp(), 0, 8);
            this.uTIfLNK0 = zKBAd;
            this.rjljd6i = 1;
        } else {
            sMxPLer(hicDZW.getPosition() - ((long) this.q1ORKN));
            this.uTIfLNK0 = null;
            this.rjljd6i = 1;
        }
        return true;
    }

    public final boolean eImdmIyv(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        boolean z10;
        long j10 = this.qLLw0g - ((long) this.q1ORKN);
        long position = hicDZW.getPosition() + j10;
        ZKBAd zKBAd = this.uTIfLNK0;
        if (zKBAd == null) {
            if (j10 < 262144) {
                hicDZW.uTIfLNK0((int) j10);
            } else {
                jg4Z0Io9.eszJ2B0a = hicDZW.getPosition() + j10;
                z10 = true;
            }
            rtsRj(position);
            return (z10 || this.rjljd6i == 2) ? false : true;
        }
        hicDZW.readFully(zKBAd.zDWsfFRp(), this.q1ORKN, (int) j10);
        if (this.zPJpxWz == 1718909296) {
            this.sMxPLer = n84TFkA9(zKBAd);
        } else if (!this.osx7Pl0E.isEmpty()) {
            ((twssb0.MY3jR.C2272MY3jR) this.osx7Pl0E.peek()).ivfTYNl(new twssb0.MY3jR.AAnYcst(this.zPJpxWz, zKBAd));
        }
        z10 = false;
        rtsRj(position);
        if (z10) {
        }
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        long j11;
        long jRJCQt16;
        long j12;
        long j13;
        int iAXYSYCVY;
        if (((MY3jR[]) t3jmd7k.MY3jR.ivfTYNl(this.rtsRj)).length == 0) {
            return new XR9Xco.MY3jR(H8UuVVi.eLbhX59K);
        }
        int i10 = this.n84TFkA9;
        if (i10 != -1) {
            NUIvmoc nUIvmoc = this.rtsRj[i10].aXYSYCVY;
            int iYxejkub = yxejkub(nUIvmoc, j10);
            if (iYxejkub == -1) {
                return new XR9Xco.MY3jR(H8UuVVi.eLbhX59K);
            }
            long j14 = nUIvmoc.osx7Pl0E[iYxejkub];
            j11 = nUIvmoc.eLbhX59K[iYxejkub];
            if (j14 >= j10 || iYxejkub >= nUIvmoc.aXYSYCVY - 1 || (iAXYSYCVY = nUIvmoc.aXYSYCVY(j10)) == -1 || iAXYSYCVY == iYxejkub) {
                j13 = -1;
                j12 = -9223372036854775807L;
            } else {
                j12 = nUIvmoc.osx7Pl0E[iAXYSYCVY];
                j13 = nUIvmoc.eLbhX59K[iAXYSYCVY];
            }
            jRJCQt16 = j13;
            j10 = j14;
        } else {
            j11 = LongCompanionObject.MAX_VALUE;
            jRJCQt16 = -1;
            j12 = -9223372036854775807L;
        }
        int i11 = 0;
        while (true) {
            MY3jR[] mY3jRArr = this.rtsRj;
            if (i11 >= mY3jRArr.length) {
                break;
            }
            if (i11 != this.n84TFkA9) {
                NUIvmoc nUIvmoc2 = mY3jRArr[i11].aXYSYCVY;
                long jRJCQt17 = rJCQt16(nUIvmoc2, j10, j11);
                if (j12 != -9223372036854775807L) {
                    jRJCQt16 = rJCQt16(nUIvmoc2, j12, jRJCQt16);
                }
                j11 = jRJCQt17;
            }
            i11++;
        }
        H8UuVVi h8UuVVi = new H8UuVVi(j10, j11);
        return j12 == -9223372036854775807L ? new XR9Xco.MY3jR(h8UuVVi) : new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(j12, jRJCQt16));
    }

    public final int eTQUrp(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        int iELbhX59K = this.dUI84.eLbhX59K(hicDZW, jg4Z0Io9, this.oZ7qYn);
        if (iELbhX59K == 1 && jg4Z0Io9.eszJ2B0a == 0) {
            uYRSwDm();
        }
        return iELbhX59K;
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.osx7Pl0E.clear();
        this.q1ORKN = 0;
        this.uYRSwDm = -1;
        this.yxejkub = 0;
        this.mTWLV = 0;
        this.rJCQt16 = 0;
        if (j10 == 0) {
            if (this.rjljd6i != 3) {
                uYRSwDm();
                return;
            } else {
                this.dUI84.dUI84();
                this.oZ7qYn.clear();
                return;
            }
        }
        MY3jR[] mY3jRArr = this.rtsRj;
        if (mY3jRArr != null) {
            for (MY3jR mY3jR : mY3jRArr) {
                jdF33N(mY3jR, j11);
                RkdvoZ rkdvoZ = mY3jR.zDWsfFRp;
                if (rkdvoZ != null) {
                    rkdvoZ.aXYSYCVY();
                }
            }
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        while (true) {
            int i10 = this.rjljd6i;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return mK94T(hicDZW, jg4Z0Io9);
                    }
                    if (i10 == 3) {
                        return eTQUrp(hicDZW, jg4Z0Io9);
                    }
                    throw new IllegalStateException();
                }
                if (eImdmIyv(hicDZW, jg4Z0Io9)) {
                    return 1;
                }
            } else if (!c1pvtY(hicDZW)) {
                return -1;
            }
        }
    }

    public final void jAM6dcNA(l1vhbl.HicDZW hicDZW) {
        this.zDWsfFRp.myMyVU(8);
        hicDZW.oZ7qYn(this.zDWsfFRp.zDWsfFRp(), 0, 8);
        AAnYcst.ivfTYNl(this.zDWsfFRp);
        hicDZW.uTIfLNK0(this.zDWsfFRp.ivfTYNl());
        hicDZW.zPJpxWz();
    }

    public final void jdF33N(MY3jR mY3jR, long j10) {
        NUIvmoc nUIvmoc = mY3jR.aXYSYCVY;
        int iEszJ2B0a = nUIvmoc.eszJ2B0a(j10);
        if (iEszJ2B0a == -1) {
            iEszJ2B0a = nUIvmoc.aXYSYCVY(j10);
        }
        mY3jR.ivfTYNl = iEszJ2B0a;
    }

    public final int mK94T(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        int i10;
        long position = hicDZW.getPosition();
        if (this.uYRSwDm == -1) {
            int iMTWLV = mTWLV(position);
            this.uYRSwDm = iMTWLV;
            if (iMTWLV == -1) {
                return -1;
            }
        }
        MY3jR mY3jR = ((MY3jR[]) YcaGN.zPJpxWz(this.rtsRj))[this.uYRSwDm];
        LksRT6 lksRT6 = mY3jR.eLbhX59K;
        int i11 = mY3jR.ivfTYNl;
        NUIvmoc nUIvmoc = mY3jR.aXYSYCVY;
        long j10 = nUIvmoc.eLbhX59K[i11];
        int i12 = nUIvmoc.zDWsfFRp[i11];
        RkdvoZ rkdvoZ = mY3jR.zDWsfFRp;
        long j11 = (j10 - position) + ((long) this.yxejkub);
        if (j11 < 0 || j11 >= 262144) {
            jg4Z0Io9.eszJ2B0a = j10;
            return 1;
        }
        if (mY3jR.eszJ2B0a.dUI84 == 1) {
            j11 += 8;
            i12 -= 8;
        }
        hicDZW.uTIfLNK0((int) j11);
        U080F u080f = mY3jR.eszJ2B0a;
        if (u080f.zPJpxWz == 0) {
            if ("audio/ac4".equals(u080f.osx7Pl0E.ca3iT)) {
                if (this.mTWLV == 0) {
                    q57uv07c.RFQ3AA8.eszJ2B0a(i12, this.zDWsfFRp);
                    lksRT6.eLbhX59K(this.zDWsfFRp, 7);
                    this.mTWLV += 7;
                }
                i12 += 7;
            } else if (rkdvoZ != null) {
                rkdvoZ.zDWsfFRp(hicDZW);
            }
            while (true) {
                int i13 = this.mTWLV;
                if (i13 >= i12) {
                    break;
                }
                int iIvfTYNl = lksRT6.ivfTYNl(hicDZW, i12 - i13, false);
                this.yxejkub += iIvfTYNl;
                this.mTWLV += iIvfTYNl;
                this.rJCQt16 -= iIvfTYNl;
            }
        } else {
            byte[] bArrZDWsfFRp = this.eLbhX59K.zDWsfFRp();
            bArrZDWsfFRp[0] = 0;
            bArrZDWsfFRp[1] = 0;
            bArrZDWsfFRp[2] = 0;
            int i14 = mY3jR.eszJ2B0a.zPJpxWz;
            int i15 = 4 - i14;
            while (this.mTWLV < i12) {
                int i16 = this.rJCQt16;
                if (i16 == 0) {
                    hicDZW.readFully(bArrZDWsfFRp, i15, i14);
                    this.yxejkub += i14;
                    this.eLbhX59K.fIz14cTt(0);
                    int iUYRSwDm = this.eLbhX59K.uYRSwDm();
                    if (iUYRSwDm < 0) {
                        throw IGWlX.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.rJCQt16 = iUYRSwDm;
                    this.aXYSYCVY.fIz14cTt(0);
                    lksRT6.eLbhX59K(this.aXYSYCVY, 4);
                    this.mTWLV += 4;
                    i12 += i15;
                } else {
                    int iIvfTYNl2 = lksRT6.ivfTYNl(hicDZW, i16, false);
                    this.yxejkub += iIvfTYNl2;
                    this.mTWLV += iIvfTYNl2;
                    this.rJCQt16 -= iIvfTYNl2;
                }
            }
        }
        int i17 = i12;
        NUIvmoc nUIvmoc2 = mY3jR.aXYSYCVY;
        long j12 = nUIvmoc2.osx7Pl0E[i11];
        int i18 = nUIvmoc2.dUI84[i11];
        if (rkdvoZ != null) {
            i10 = 0;
            rkdvoZ.eLbhX59K(lksRT6, j12, i18, i17, 0, null);
            if (i11 + 1 == mY3jR.aXYSYCVY.aXYSYCVY) {
                rkdvoZ.eszJ2B0a(lksRT6, null);
            }
        } else {
            i10 = 0;
            lksRT6.osx7Pl0E(j12, i18, i17, 0, null);
        }
        mY3jR.ivfTYNl++;
        this.uYRSwDm = -1;
        this.yxejkub = i10;
        this.mTWLV = i10;
        this.rJCQt16 = i10;
        return i10;
    }

    public final int mTWLV(long j10) {
        int i10 = -1;
        int i11 = -1;
        long j11 = LongCompanionObject.MAX_VALUE;
        boolean z10 = true;
        long j12 = LongCompanionObject.MAX_VALUE;
        boolean z11 = true;
        long j13 = LongCompanionObject.MAX_VALUE;
        for (int i12 = 0; i12 < ((MY3jR[]) YcaGN.zPJpxWz(this.rtsRj)).length; i12++) {
            MY3jR mY3jR = this.rtsRj[i12];
            int i13 = mY3jR.ivfTYNl;
            NUIvmoc nUIvmoc = mY3jR.aXYSYCVY;
            if (i13 != nUIvmoc.aXYSYCVY) {
                long j14 = nUIvmoc.eLbhX59K[i13];
                long j15 = ((long[][]) YcaGN.zPJpxWz(this.oyaOvpOs))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= 262144;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j12 = j15;
                    i11 = i12;
                    j13 = j16;
                }
                if (j15 < j11) {
                    z10 = z12;
                    j11 = j15;
                    i10 = i12;
                }
            }
        }
        return (j11 == LongCompanionObject.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        return SFMiYa.zDWsfFRp(hicDZW, (this.eszJ2B0a & 2) != 0);
    }

    public final void oyaOvpOs() {
        if (this.sMxPLer != 2 || (this.eszJ2B0a & 2) == 0) {
            return;
        }
        l1vhbl.JQAVH jqavh = (l1vhbl.JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.jAM6dcNA);
        jqavh.rJCQt16(0, 4).aXYSYCVY(new LzHtV.AAnYcst().jNLC3lHE(this.c1pvtY == null ? null : new Metadata(this.c1pvtY)).gA0EO());
        jqavh.uYRSwDm();
        jqavh.osx7Pl0E(new XR9Xco.AAnYcst(-9223372036854775807L));
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.bsO5Vo;
    }

    public final void rtsRj(long j10) {
        while (!this.osx7Pl0E.isEmpty() && ((twssb0.MY3jR.C2272MY3jR) this.osx7Pl0E.peek()).aXYSYCVY == j10) {
            twssb0.MY3jR.C2272MY3jR c2272MY3jR = (twssb0.MY3jR.C2272MY3jR) this.osx7Pl0E.pop();
            if (c2272MY3jR.eszJ2B0a == 1836019574) {
                bsO5Vo(c2272MY3jR);
                this.osx7Pl0E.clear();
                this.rjljd6i = 2;
            } else if (!this.osx7Pl0E.isEmpty()) {
                ((twssb0.MY3jR.C2272MY3jR) this.osx7Pl0E.peek()).zDWsfFRp(c2272MY3jR);
            }
        }
        if (this.rjljd6i != 2) {
            uYRSwDm();
        }
    }

    public final void sMxPLer(long j10) {
        if (this.zPJpxWz == 1836086884) {
            int i10 = this.q1ORKN;
            this.c1pvtY = new MotionPhotoMetadata(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.qLLw0g - ((long) i10));
        }
    }

    public final void uYRSwDm() {
        this.rjljd6i = 0;
        this.q1ORKN = 0;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }

    public Lx1jI(int i10) {
        this.eszJ2B0a = i10;
        this.rjljd6i = (i10 & 4) != 0 ? 3 : 0;
        this.dUI84 = new VVpVRy();
        this.oZ7qYn = new ArrayList();
        this.ivfTYNl = new ZKBAd(16);
        this.osx7Pl0E = new ArrayDeque();
        this.aXYSYCVY = new ZKBAd(t3jmd7k.H8UuVVi.eszJ2B0a);
        this.eLbhX59K = new ZKBAd(4);
        this.zDWsfFRp = new ZKBAd();
        this.uYRSwDm = -1;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }

    public static /* synthetic */ U080F zPJpxWz(U080F u080f) {
        return u080f;
    }
}
