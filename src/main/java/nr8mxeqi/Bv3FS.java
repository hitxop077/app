package nr8mxeqi;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.PxxW8Q1;
import com.google.common.collect.ANa7XE;
import com.google.common.collect.TYys0Y;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;
import muq3905x.Db8eU7XV;
import muq3905x.DrXCNOo9;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Bv3FS extends O5Z56VT6 {
    public final AtomicReference ivfTYNl;
    public final Gyx10a.AAnYcst zDWsfFRp;
    public static final TYys0Y osx7Pl0E = TYys0Y.from(new Comparator() { // from class: nr8mxeqi.LNd998w
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Bv3FS.mTWLV((Integer) obj, (Integer) obj2);
        }
    });
    public static final TYys0Y dUI84 = TYys0Y.from(new Comparator() { // from class: nr8mxeqi.N1vNRFSd
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Bv3FS.yxejkub((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg implements Comparable {
        public final boolean bBHqyf;
        public final int cOkM2;
        public final int ca3iT;
        public final boolean dNE3s;
        public final boolean fdmP9GD;
        public final boolean gzG2nSGx;
        public final int i2VlO;
        public final int kEFka3;
        public final int lw3QOa;
        public final boolean nhkrxQ;
        public final LNd998w pz7TsV;
        public final int qLTwSRg;
        public final boolean sRtu3PUY;
        public final String vskcqLTQ;
        public final int xINpNt2d;
        public final int xnFvJEz;
        public final int ytgMq;
        public final int zigsCJW;

        public AAnYcst(int i10, DrXCNOo9 drXCNOo9, int i11, LNd998w lNd998w, int i12, boolean z10) {
            int i13;
            int iMK94T;
            int iMK94T2;
            super(i10, drXCNOo9, i11);
            this.pz7TsV = lNd998w;
            this.vskcqLTQ = Bv3FS.myMyVU(this.zYD7SXW6.gmzPK);
            this.dNE3s = Bv3FS.ceTXybVl(i12, false);
            int i14 = 0;
            while (true) {
                int size = lNd998w.xnFvJEz.size();
                i13 = IntCompanionObject.MAX_VALUE;
                if (i14 >= size) {
                    iMK94T = 0;
                    i14 = Integer.MAX_VALUE;
                    break;
                } else {
                    iMK94T = Bv3FS.mK94T(this.zYD7SXW6, (String) lNd998w.xnFvJEz.get(i14), false);
                    if (iMK94T > 0) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.zigsCJW = i14;
            this.i2VlO = iMK94T;
            this.ca3iT = Bv3FS.gA0EO(this.zYD7SXW6.xINpNt2d, lNd998w.cOkM2);
            LzHtV lzHtV = this.zYD7SXW6;
            int i15 = lzHtV.xINpNt2d;
            this.bBHqyf = i15 == 0 || (i15 & 1) != 0;
            this.sRtu3PUY = (lzHtV.zYD7SXW6 & 1) != 0;
            int i16 = lzHtV.c7YX1WU9;
            this.ytgMq = i16;
            this.lw3QOa = lzHtV.unpHX;
            int i17 = lzHtV.pz7TsV;
            this.qLTwSRg = i17;
            this.fdmP9GD = (i17 == -1 || i17 <= lNd998w.ytgMq) && (i16 == -1 || i16 <= lNd998w.sRtu3PUY);
            String[] strArrHtsFy = YcaGN.htsFy();
            int i18 = 0;
            while (true) {
                if (i18 >= strArrHtsFy.length) {
                    iMK94T2 = 0;
                    i18 = Integer.MAX_VALUE;
                    break;
                } else {
                    iMK94T2 = Bv3FS.mK94T(this.zYD7SXW6, strArrHtsFy[i18], false);
                    if (iMK94T2 > 0) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            this.xnFvJEz = i18;
            this.cOkM2 = iMK94T2;
            for (int i19 = 0; i19 < lNd998w.lw3QOa.size(); i19++) {
                String str = this.zYD7SXW6.ca3iT;
                if (str != null && str.equals(lNd998w.lw3QOa.get(i19))) {
                    i13 = i19;
                    break;
                }
            }
            this.kEFka3 = i13;
            this.nhkrxQ = GAJbYy.bsO5Vo(i12) == 128;
            this.gzG2nSGx = GAJbYy.uYRSwDm(i12) == 64;
            this.xINpNt2d = zPJpxWz(i12, z10);
        }

        public static int dUI84(List list, List list2) {
            return ((AAnYcst) Collections.max(list)).compareTo((AAnYcst) Collections.max(list2));
        }

        public static UhFXwfhx rjljd6i(int i10, DrXCNOo9 drXCNOo9, LNd998w lNd998w, int[] iArr, boolean z10) {
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (int i11 = 0; i11 < drXCNOo9.njNibPNp; i11++) {
                mY3jRBuilder.eszJ2B0a(new AAnYcst(i10, drXCNOo9, i11, lNd998w, iArr[i11], z10));
            }
            return mY3jRBuilder.ivfTYNl();
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        public int eszJ2B0a() {
            return this.xINpNt2d;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public int compareTo(AAnYcst aAnYcst) {
            TYys0Y tYys0YReverse = (this.fdmP9GD && this.dNE3s) ? Bv3FS.osx7Pl0E : Bv3FS.osx7Pl0E.reverse();
            ANa7XE aNa7XEDUI84 = ANa7XE.qLLw0g().oZ7qYn(this.dNE3s, aAnYcst.dNE3s).dUI84(Integer.valueOf(this.zigsCJW), Integer.valueOf(aAnYcst.zigsCJW), TYys0Y.natural().reverse()).zDWsfFRp(this.i2VlO, aAnYcst.i2VlO).zDWsfFRp(this.ca3iT, aAnYcst.ca3iT).oZ7qYn(this.sRtu3PUY, aAnYcst.sRtu3PUY).oZ7qYn(this.bBHqyf, aAnYcst.bBHqyf).dUI84(Integer.valueOf(this.xnFvJEz), Integer.valueOf(aAnYcst.xnFvJEz), TYys0Y.natural().reverse()).zDWsfFRp(this.cOkM2, aAnYcst.cOkM2).oZ7qYn(this.fdmP9GD, aAnYcst.fdmP9GD).dUI84(Integer.valueOf(this.kEFka3), Integer.valueOf(aAnYcst.kEFka3), TYys0Y.natural().reverse()).dUI84(Integer.valueOf(this.qLTwSRg), Integer.valueOf(aAnYcst.qLTwSRg), this.pz7TsV.gzG2nSGx ? Bv3FS.osx7Pl0E.reverse() : Bv3FS.dUI84).oZ7qYn(this.nhkrxQ, aAnYcst.nhkrxQ).oZ7qYn(this.gzG2nSGx, aAnYcst.gzG2nSGx).dUI84(Integer.valueOf(this.ytgMq), Integer.valueOf(aAnYcst.ytgMq), tYys0YReverse).dUI84(Integer.valueOf(this.lw3QOa), Integer.valueOf(aAnYcst.lw3QOa), tYys0YReverse);
            Integer numValueOf = Integer.valueOf(this.qLTwSRg);
            Integer numValueOf2 = Integer.valueOf(aAnYcst.qLTwSRg);
            if (!YcaGN.eLbhX59K(this.vskcqLTQ, aAnYcst.vskcqLTQ)) {
                tYys0YReverse = Bv3FS.dUI84;
            }
            return aNa7XEDUI84.dUI84(numValueOf, numValueOf2, tYys0YReverse).zPJpxWz();
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(AAnYcst aAnYcst) {
            int i10;
            String str;
            int i11;
            LNd998w lNd998w = this.pz7TsV;
            if (!lNd998w.jjhZYMmG && ((i11 = this.zYD7SXW6.c7YX1WU9) == -1 || i11 != aAnYcst.zYD7SXW6.c7YX1WU9)) {
                return false;
            }
            if (!lNd998w.mmRtg && ((str = this.zYD7SXW6.ca3iT) == null || !TextUtils.equals(str, aAnYcst.zYD7SXW6.ca3iT))) {
                return false;
            }
            LNd998w lNd998w2 = this.pz7TsV;
            if (!lNd998w2.iAc5tE && ((i10 = this.zYD7SXW6.unpHX) == -1 || i10 != aAnYcst.zYD7SXW6.unpHX)) {
                return false;
            }
            if (lNd998w2.xDFeab8G) {
                return true;
            }
            return this.nhkrxQ == aAnYcst.nhkrxQ && this.gzG2nSGx == aAnYcst.gzG2nSGx;
        }

        public final int zPJpxWz(int i10, boolean z10) {
            if (!Bv3FS.ceTXybVl(i10, this.pz7TsV.kTQyJgB)) {
                return 0;
            }
            if (!this.fdmP9GD && !this.pz7TsV.gWHlGdCk) {
                return 0;
            }
            if (!Bv3FS.ceTXybVl(i10, false) || !this.fdmP9GD || this.zYD7SXW6.pz7TsV == -1) {
                return 1;
            }
            LNd998w lNd998w = this.pz7TsV;
            if (lNd998w.aunfN || lNd998w.gzG2nSGx) {
                return 1;
            }
            return (lNd998w.iKLSkMU1 || !z10) ? 2 : 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg {
        public final int gmzPK;
        public final int njNibPNp;
        public final DrXCNOo9 vo5p9AUA;
        public final LzHtV zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            List eszJ2B0a(int i10, DrXCNOo9 drXCNOo9, int[] iArr);
        }

        public GU39Hcg(int i10, DrXCNOo9 drXCNOo9, int i11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = drXCNOo9;
            this.gmzPK = i11;
            this.zYD7SXW6 = drXCNOo9.eLbhX59K(i11);
        }

        public abstract int eszJ2B0a();

        public abstract boolean osx7Pl0E(GU39Hcg gU39Hcg);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends GU39Hcg {
        public final boolean bBHqyf;
        public final int cOkM2;
        public final int ca3iT;
        public final int dNE3s;
        public final LNd998w fdmP9GD;
        public final int i2VlO;
        public final int lw3QOa;
        public final boolean pz7TsV;
        public final boolean sRtu3PUY;
        public final boolean vskcqLTQ;
        public final boolean xINpNt2d;
        public final boolean xnFvJEz;
        public final boolean ytgMq;
        public final int zigsCJW;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public HicDZW(int i10, DrXCNOo9 drXCNOo9, int i11, LNd998w lNd998w, int i12, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            LzHtV lzHtV;
            int i14;
            int i15;
            int i16;
            LzHtV lzHtV2;
            int i17;
            int i18;
            int i19;
            super(i10, drXCNOo9, i11);
            this.fdmP9GD = lNd998w;
            int i20 = lNd998w.tsE7SX ? 24 : 16;
            this.xnFvJEz = lNd998w.vzUOf && (i13 & i20) != 0;
            if (!z10 || (((i17 = (lzHtV2 = this.zYD7SXW6).ytgMq) != -1 && i17 > lNd998w.njNibPNp) || ((i18 = lzHtV2.lw3QOa) != -1 && i18 > lNd998w.vo5p9AUA))) {
                z11 = false;
            } else {
                float f10 = lzHtV2.qLTwSRg;
                if ((f10 == -1.0f || f10 <= lNd998w.gmzPK) && ((i19 = lzHtV2.pz7TsV) == -1 || i19 <= lNd998w.zYD7SXW6)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.xINpNt2d = z11;
            if (!z10 || (((i14 = (lzHtV = this.zYD7SXW6).ytgMq) != -1 && i14 < lNd998w.xINpNt2d) || ((i15 = lzHtV.lw3QOa) != -1 && i15 < lNd998w.fdmP9GD))) {
                z12 = false;
            } else {
                float f11 = lzHtV.qLTwSRg;
                if ((f11 == -1.0f || f11 >= lNd998w.vskcqLTQ) && ((i16 = lzHtV.pz7TsV) == -1 || i16 >= lNd998w.pz7TsV)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.vskcqLTQ = z12;
            this.pz7TsV = Bv3FS.ceTXybVl(i12, false);
            LzHtV lzHtV3 = this.zYD7SXW6;
            this.dNE3s = lzHtV3.pz7TsV;
            this.i2VlO = lzHtV3.osx7Pl0E();
            this.ca3iT = Bv3FS.gA0EO(this.zYD7SXW6.xINpNt2d, lNd998w.bBHqyf);
            int i21 = this.zYD7SXW6.xINpNt2d;
            this.bBHqyf = i21 == 0 || (i21 & 1) != 0;
            int i22 = 0;
            while (true) {
                if (i22 >= lNd998w.ca3iT.size()) {
                    i22 = IntCompanionObject.MAX_VALUE;
                    break;
                }
                String str = this.zYD7SXW6.ca3iT;
                if (str != null && str.equals(lNd998w.ca3iT.get(i22))) {
                    break;
                } else {
                    i22++;
                }
            }
            this.zigsCJW = i22;
            this.sRtu3PUY = GAJbYy.bsO5Vo(i12) == 128;
            this.ytgMq = GAJbYy.uYRSwDm(i12) == 64;
            this.lw3QOa = Bv3FS.fk0tr(this.zYD7SXW6.ca3iT);
            this.cOkM2 = uTIfLNK0(i12, i20);
        }

        public static UhFXwfhx q1ORKN(int i10, DrXCNOo9 drXCNOo9, LNd998w lNd998w, int[] iArr, int i11) {
            int iNyeBEo = Bv3FS.nyeBEo(drXCNOo9, lNd998w.dNE3s, lNd998w.i2VlO, lNd998w.zigsCJW);
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (int i12 = 0; i12 < drXCNOo9.njNibPNp; i12++) {
                int iOsx7Pl0E = drXCNOo9.eLbhX59K(i12).osx7Pl0E();
                mY3jRBuilder.eszJ2B0a(new HicDZW(i10, drXCNOo9, i12, lNd998w, iArr[i12], i11, iNyeBEo == Integer.MAX_VALUE || (iOsx7Pl0E != -1 && iOsx7Pl0E <= iNyeBEo)));
            }
            return mY3jRBuilder.ivfTYNl();
        }

        public static int qLLw0g(List list, List list2) {
            return ANa7XE.qLLw0g().dUI84((HicDZW) Collections.max(list, new Comparator() { // from class: nr8mxeqi.U080F
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.rjljd6i((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }), (HicDZW) Collections.max(list2, new Comparator() { // from class: nr8mxeqi.U080F
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.rjljd6i((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }), new Comparator() { // from class: nr8mxeqi.U080F
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.rjljd6i((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }).zDWsfFRp(list.size(), list2.size()).dUI84((HicDZW) Collections.max(list, new Comparator() { // from class: nr8mxeqi.VI3TfJlk
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.zPJpxWz((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }), (HicDZW) Collections.max(list2, new Comparator() { // from class: nr8mxeqi.VI3TfJlk
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.zPJpxWz((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }), new Comparator() { // from class: nr8mxeqi.VI3TfJlk
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Bv3FS.HicDZW.zPJpxWz((Bv3FS.HicDZW) obj, (Bv3FS.HicDZW) obj2);
                }
            }).zPJpxWz();
        }

        public static int rjljd6i(HicDZW hicDZW, HicDZW hicDZW2) {
            ANa7XE aNa7XEOZ7qYn = ANa7XE.qLLw0g().oZ7qYn(hicDZW.pz7TsV, hicDZW2.pz7TsV).zDWsfFRp(hicDZW.ca3iT, hicDZW2.ca3iT).oZ7qYn(hicDZW.bBHqyf, hicDZW2.bBHqyf).oZ7qYn(hicDZW.xINpNt2d, hicDZW2.xINpNt2d).oZ7qYn(hicDZW.vskcqLTQ, hicDZW2.vskcqLTQ).dUI84(Integer.valueOf(hicDZW.zigsCJW), Integer.valueOf(hicDZW2.zigsCJW), TYys0Y.natural().reverse()).oZ7qYn(hicDZW.sRtu3PUY, hicDZW2.sRtu3PUY).oZ7qYn(hicDZW.ytgMq, hicDZW2.ytgMq);
            if (hicDZW.sRtu3PUY && hicDZW.ytgMq) {
                aNa7XEOZ7qYn = aNa7XEOZ7qYn.zDWsfFRp(hicDZW.lw3QOa, hicDZW2.lw3QOa);
            }
            return aNa7XEOZ7qYn.zPJpxWz();
        }

        public static int zPJpxWz(HicDZW hicDZW, HicDZW hicDZW2) {
            TYys0Y tYys0YReverse = (hicDZW.xINpNt2d && hicDZW.pz7TsV) ? Bv3FS.osx7Pl0E : Bv3FS.osx7Pl0E.reverse();
            return ANa7XE.qLLw0g().dUI84(Integer.valueOf(hicDZW.dNE3s), Integer.valueOf(hicDZW2.dNE3s), hicDZW.fdmP9GD.gzG2nSGx ? Bv3FS.osx7Pl0E.reverse() : Bv3FS.dUI84).dUI84(Integer.valueOf(hicDZW.i2VlO), Integer.valueOf(hicDZW2.i2VlO), tYys0YReverse).dUI84(Integer.valueOf(hicDZW.dNE3s), Integer.valueOf(hicDZW2.dNE3s), tYys0YReverse).zPJpxWz();
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        public int eszJ2B0a() {
            return this.cOkM2;
        }

        public final int uTIfLNK0(int i10, int i11) {
            if ((this.zYD7SXW6.xINpNt2d & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 || !Bv3FS.ceTXybVl(i10, this.fdmP9GD.kTQyJgB)) {
                return 0;
            }
            if (!this.xINpNt2d && !this.fdmP9GD.tEbMphw) {
                return 0;
            }
            if (!Bv3FS.ceTXybVl(i10, false) || !this.vskcqLTQ || !this.xINpNt2d || this.zYD7SXW6.pz7TsV == -1) {
                return 1;
            }
            LNd998w lNd998w = this.fdmP9GD;
            return (lNd998w.aunfN || lNd998w.gzG2nSGx || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(HicDZW hicDZW) {
            if (!this.xnFvJEz && !YcaGN.eLbhX59K(this.zYD7SXW6.ca3iT, hicDZW.zYD7SXW6.ca3iT)) {
                return false;
            }
            if (this.fdmP9GD.rNBr2J6) {
                return true;
            }
            return this.sRtu3PUY == hicDZW.sRtu3PUY && this.ytgMq == hicDZW.ytgMq;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RkdvoZ implements com.google.android.exoplayer2.NUIvmoc {
        public static final LNd998w qIFPdAS;
        public static final com.google.android.exoplayer2.NUIvmoc.MY3jR rIHX3;
        public static final LNd998w utI2b6;
        public final SparseBooleanArray dUMDR3;
        public final boolean gWHlGdCk;
        public final int hPPIn;
        public final boolean iAc5tE;
        public final boolean iKLSkMU1;
        public final boolean jjhZYMmG;
        public final boolean kTQyJgB;
        public final boolean mmRtg;
        public final SparseArray pl7gz;
        public final boolean qfNLGfG;
        public final boolean rNBr2J6;
        public final boolean tEbMphw;
        public final boolean tsE7SX;
        public final boolean vzUOf;
        public final boolean xDFeab8G;

        static {
            LNd998w lNd998wMK94T = new N1vNRFSd().mK94T();
            utI2b6 = lNd998wMK94T;
            qIFPdAS = lNd998wMK94T;
            rIHX3 = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: nr8mxeqi.VVpVRy
                @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
                public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
                    return new Bv3FS.N1vNRFSd(bundle).mK94T();
                }
            };
        }

        public static void jAM6dcNA(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i10)).entrySet()) {
                    XbU7b xbU7b = (XbU7b) entry.getValue();
                    if (xbU7b != null) {
                        sparseArray2.put(arrayList2.size(), xbU7b);
                    }
                    arrayList2.add((Db8eU7XV) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(zDWsfFRp(1011), com.google.common.primitives.LNd998w.zPJpxWz(arrayList));
                bundle.putParcelableArrayList(zDWsfFRp(1012), t3jmd7k.RFQ3AA8.dUI84(arrayList2));
                bundle.putSparseParcelableArray(zDWsfFRp(1013), t3jmd7k.RFQ3AA8.oZ7qYn(sparseArray2));
            }
        }

        public static boolean qLLw0g(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                Db8eU7XV db8eU7XV = (Db8eU7XV) entry.getKey();
                if (!map2.containsKey(db8eU7XV) || !YcaGN.eLbhX59K(entry.getValue(), map2.get(db8eU7XV))) {
                    return false;
                }
            }
            return true;
        }

        public static boolean rjljd6i(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        public static LNd998w uTIfLNK0(Context context) {
            return new N1vNRFSd(context).mK94T();
        }

        public static int[] uYRSwDm(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                iArr[i10] = sparseBooleanArray.keyAt(i10);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String zDWsfFRp(int i10) {
            return Integer.toString(i10, 36);
        }

        public static boolean zPJpxWz(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !qLLw0g((Map) sparseArray.valueAt(i10), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        @Override // nr8mxeqi.RkdvoZ
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && LNd998w.class == obj.getClass()) {
                LNd998w lNd998w = (LNd998w) obj;
                if (super.equals(lNd998w) && this.tEbMphw == lNd998w.tEbMphw && this.vzUOf == lNd998w.vzUOf && this.tsE7SX == lNd998w.tsE7SX && this.rNBr2J6 == lNd998w.rNBr2J6 && this.gWHlGdCk == lNd998w.gWHlGdCk && this.mmRtg == lNd998w.mmRtg && this.iAc5tE == lNd998w.iAc5tE && this.jjhZYMmG == lNd998w.jjhZYMmG && this.xDFeab8G == lNd998w.xDFeab8G && this.hPPIn == lNd998w.hPPIn && this.kTQyJgB == lNd998w.kTQyJgB && this.qfNLGfG == lNd998w.qfNLGfG && this.iKLSkMU1 == lNd998w.iKLSkMU1 && rjljd6i(this.dUMDR3, lNd998w.dUMDR3) && zPJpxWz(this.pl7gz, lNd998w.pl7gz)) {
                    return true;
                }
            }
            return false;
        }

        @Override // nr8mxeqi.RkdvoZ
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.tEbMphw ? 1 : 0)) * 31) + (this.vzUOf ? 1 : 0)) * 31) + (this.tsE7SX ? 1 : 0)) * 31) + (this.rNBr2J6 ? 1 : 0)) * 31) + (this.gWHlGdCk ? 1 : 0)) * 31) + (this.mmRtg ? 1 : 0)) * 31) + (this.iAc5tE ? 1 : 0)) * 31) + (this.jjhZYMmG ? 1 : 0)) * 31) + (this.xDFeab8G ? 1 : 0)) * 31) + this.hPPIn) * 31) + (this.kTQyJgB ? 1 : 0)) * 31) + (this.qfNLGfG ? 1 : 0)) * 31) + (this.iKLSkMU1 ? 1 : 0);
        }

        public final XbU7b mTWLV(int i10, Db8eU7XV db8eU7XV) {
            Map map = (Map) this.pl7gz.get(i10);
            if (map != null) {
                return (XbU7b) map.get(db8eU7XV);
            }
            return null;
        }

        @Override // nr8mxeqi.RkdvoZ
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd eLbhX59K() {
            return new N1vNRFSd(this);
        }

        public final boolean rJCQt16(int i10, Db8eU7XV db8eU7XV) {
            Map map = (Map) this.pl7gz.get(i10);
            return map != null && map.containsKey(db8eU7XV);
        }

        @Override // nr8mxeqi.RkdvoZ, com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(zDWsfFRp(1000), this.tEbMphw);
            bundle.putBoolean(zDWsfFRp(1001), this.vzUOf);
            bundle.putBoolean(zDWsfFRp(1002), this.tsE7SX);
            bundle.putBoolean(zDWsfFRp(1015), this.rNBr2J6);
            bundle.putBoolean(zDWsfFRp(1003), this.gWHlGdCk);
            bundle.putBoolean(zDWsfFRp(1004), this.mmRtg);
            bundle.putBoolean(zDWsfFRp(1005), this.iAc5tE);
            bundle.putBoolean(zDWsfFRp(1006), this.jjhZYMmG);
            bundle.putBoolean(zDWsfFRp(1016), this.xDFeab8G);
            bundle.putInt(zDWsfFRp(1007), this.hPPIn);
            bundle.putBoolean(zDWsfFRp(1008), this.kTQyJgB);
            bundle.putBoolean(zDWsfFRp(1009), this.qfNLGfG);
            bundle.putBoolean(zDWsfFRp(1010), this.iKLSkMU1);
            jAM6dcNA(bundle, this.pl7gz);
            bundle.putIntArray(zDWsfFRp(1014), uYRSwDm(this.dUMDR3));
            return bundle;
        }

        public final boolean yxejkub(int i10) {
            return this.dUMDR3.get(i10);
        }

        public LNd998w(N1vNRFSd n1vNRFSd) {
            super(n1vNRFSd);
            this.tEbMphw = n1vNRFSd.mK94T;
            this.vzUOf = n1vNRFSd.eTQUrp;
            this.tsE7SX = n1vNRFSd.nyeBEo;
            this.rNBr2J6 = n1vNRFSd.wtGiK9b;
            this.gWHlGdCk = n1vNRFSd.jdF33N;
            this.mmRtg = n1vNRFSd.gA0EO;
            this.iAc5tE = n1vNRFSd.fk0tr;
            this.jjhZYMmG = n1vNRFSd.z3luKc;
            this.xDFeab8G = n1vNRFSd.egsKh;
            this.hPPIn = n1vNRFSd.ceTXybVl;
            this.kTQyJgB = n1vNRFSd.d3penA;
            this.qfNLGfG = n1vNRFSd.f4bPf;
            this.iKLSkMU1 = n1vNRFSd.myMyVU;
            this.pl7gz = n1vNRFSd.sgXstV;
            this.dUMDR3 = n1vNRFSd.ydGaB1bU;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparable {
        public final boolean njNibPNp;
        public final boolean vo5p9AUA;

        public RFQ3AA8(LzHtV lzHtV, int i10) {
            this.njNibPNp = (lzHtV.zYD7SXW6 & 1) != 0;
            this.vo5p9AUA = Bv3FS.ceTXybVl(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(RFQ3AA8 rfq3aa8) {
            return ANa7XE.qLLw0g().oZ7qYn(this.vo5p9AUA, rfq3aa8.vo5p9AUA).oZ7qYn(this.njNibPNp, rfq3aa8.njNibPNp).zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends GU39Hcg implements Comparable {
        public final boolean bBHqyf;
        public final int ca3iT;
        public final int dNE3s;
        public final boolean fdmP9GD;
        public final int i2VlO;
        public final boolean pz7TsV;
        public final boolean vskcqLTQ;
        public final int xINpNt2d;
        public final int zigsCJW;

        public W7Cnq5(int i10, DrXCNOo9 drXCNOo9, int i11, LNd998w lNd998w, int i12, String str) {
            int iMK94T;
            super(i10, drXCNOo9, i11);
            int i13 = 0;
            this.fdmP9GD = Bv3FS.ceTXybVl(i12, false);
            int i14 = this.zYD7SXW6.zYD7SXW6 & (~lNd998w.hPPIn);
            this.vskcqLTQ = (i14 & 1) != 0;
            this.pz7TsV = (i14 & 2) != 0;
            UhFXwfhx uhFXwfhxOf = lNd998w.qLTwSRg.isEmpty() ? UhFXwfhx.of("") : lNd998w.qLTwSRg;
            int i15 = 0;
            while (true) {
                if (i15 >= uhFXwfhxOf.size()) {
                    i15 = IntCompanionObject.MAX_VALUE;
                    iMK94T = 0;
                    break;
                } else {
                    iMK94T = Bv3FS.mK94T(this.zYD7SXW6, (String) uhFXwfhxOf.get(i15), lNd998w.nhkrxQ);
                    if (iMK94T > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.dNE3s = i15;
            this.i2VlO = iMK94T;
            int iGA0EO = Bv3FS.gA0EO(this.zYD7SXW6.xINpNt2d, lNd998w.kEFka3);
            this.zigsCJW = iGA0EO;
            this.bBHqyf = (this.zYD7SXW6.xINpNt2d & 1088) != 0;
            int iMK94T2 = Bv3FS.mK94T(this.zYD7SXW6, str, Bv3FS.myMyVU(str) == null);
            this.ca3iT = iMK94T2;
            boolean z10 = iMK94T > 0 || (lNd998w.qLTwSRg.isEmpty() && iGA0EO > 0) || this.vskcqLTQ || (this.pz7TsV && iMK94T2 > 0);
            if (Bv3FS.ceTXybVl(i12, lNd998w.kTQyJgB) && z10) {
                i13 = 1;
            }
            this.xINpNt2d = i13;
        }

        public static int dUI84(List list, List list2) {
            return ((W7Cnq5) list.get(0)).compareTo((W7Cnq5) list2.get(0));
        }

        public static UhFXwfhx rjljd6i(int i10, DrXCNOo9 drXCNOo9, LNd998w lNd998w, int[] iArr, String str) {
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (int i11 = 0; i11 < drXCNOo9.njNibPNp; i11++) {
                mY3jRBuilder.eszJ2B0a(new W7Cnq5(i10, drXCNOo9, i11, lNd998w, iArr[i11], str));
            }
            return mY3jRBuilder.ivfTYNl();
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        public int eszJ2B0a() {
            return this.xINpNt2d;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public int compareTo(W7Cnq5 w7Cnq5) {
            ANa7XE aNa7XEZDWsfFRp = ANa7XE.qLLw0g().oZ7qYn(this.fdmP9GD, w7Cnq5.fdmP9GD).dUI84(Integer.valueOf(this.dNE3s), Integer.valueOf(w7Cnq5.dNE3s), TYys0Y.natural().reverse()).zDWsfFRp(this.i2VlO, w7Cnq5.i2VlO).zDWsfFRp(this.zigsCJW, w7Cnq5.zigsCJW).oZ7qYn(this.vskcqLTQ, w7Cnq5.vskcqLTQ).dUI84(Boolean.valueOf(this.pz7TsV), Boolean.valueOf(w7Cnq5.pz7TsV), this.i2VlO == 0 ? TYys0Y.natural() : TYys0Y.natural().reverse()).zDWsfFRp(this.ca3iT, w7Cnq5.ca3iT);
            if (this.zigsCJW == 0) {
                aNa7XEZDWsfFRp = aNa7XEZDWsfFRp.rjljd6i(this.bBHqyf, w7Cnq5.bBHqyf);
            }
            return aNa7XEZDWsfFRp.zPJpxWz();
        }

        @Override // nr8mxeqi.Bv3FS.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(W7Cnq5 w7Cnq5) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements com.google.android.exoplayer2.NUIvmoc {
        public static final com.google.android.exoplayer2.NUIvmoc.MY3jR xINpNt2d = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: nr8mxeqi.SFMiYa
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
                return Bv3FS.XbU7b.eszJ2B0a(bundle);
            }
        };
        public final int gmzPK;
        public final int njNibPNp;
        public final int[] vo5p9AUA;
        public final int zYD7SXW6;

        public XbU7b(int i10, int... iArr) {
            this(i10, iArr, 0);
        }

        private static String eLbhX59K(int i10) {
            return Integer.toString(i10, 36);
        }

        public static /* synthetic */ XbU7b eszJ2B0a(Bundle bundle) {
            boolean z10 = false;
            int i10 = bundle.getInt(eLbhX59K(0), -1);
            int[] intArray = bundle.getIntArray(eLbhX59K(1));
            int i11 = bundle.getInt(eLbhX59K(2), -1);
            if (i10 >= 0 && i11 >= 0) {
                z10 = true;
            }
            t3jmd7k.MY3jR.eszJ2B0a(z10);
            t3jmd7k.MY3jR.ivfTYNl(intArray);
            return new XbU7b(i10, intArray, i11);
        }

        public boolean aXYSYCVY(int i10) {
            for (int i11 : this.vo5p9AUA) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && XbU7b.class == obj.getClass()) {
                XbU7b xbU7b = (XbU7b) obj;
                if (this.njNibPNp == xbU7b.njNibPNp && Arrays.equals(this.vo5p9AUA, xbU7b.vo5p9AUA) && this.zYD7SXW6 == xbU7b.zYD7SXW6) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.njNibPNp * 31) + Arrays.hashCode(this.vo5p9AUA)) * 31) + this.zYD7SXW6;
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(eLbhX59K(0), this.njNibPNp);
            bundle.putIntArray(eLbhX59K(1), this.vo5p9AUA);
            bundle.putInt(eLbhX59K(2), this.zYD7SXW6);
            return bundle;
        }

        public XbU7b(int i10, int[] iArr, int i11) {
            this.njNibPNp = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.vo5p9AUA = iArrCopyOf;
            this.gmzPK = iArr.length;
            this.zYD7SXW6 = i11;
            Arrays.sort(iArrCopyOf);
        }
    }

    public Bv3FS(Context context) {
        this(context, new nr8mxeqi.MY3jR.AAnYcst());
    }

    public static boolean ceTXybVl(int i10, boolean z10) {
        int iN84TFkA9 = GAJbYy.n84TFkA9(i10);
        if (iN84TFkA9 != 4) {
            return z10 && iN84TFkA9 == 3;
        }
        return true;
    }

    public static void d3penA(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, PxxW8Q1[] pxxW8Q1Arr, Gyx10a[] gyx10aArr) {
        boolean z10;
        boolean z11 = false;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= mY3jR.zDWsfFRp()) {
                z10 = true;
                break;
            }
            int iIvfTYNl = mY3jR.ivfTYNl(i12);
            Gyx10a gyx10a = gyx10aArr[i12];
            if ((iIvfTYNl == 1 || iIvfTYNl == 2) && gyx10a != null && sgXstV(iArr[i12], mY3jR.osx7Pl0E(i12), gyx10a)) {
                if (iIvfTYNl == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (i11 != -1 && i10 != -1) {
            z11 = true;
        }
        if (z10 && z11) {
            PxxW8Q1 pxxW8Q1 = new PxxW8Q1(true);
            pxxW8Q1Arr[i11] = pxxW8Q1;
            pxxW8Q1Arr[i10] = pxxW8Q1;
        }
    }

    public static int fk0tr(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    public static int gA0EO(int i10, int i11) {
        return (i10 == 0 || i10 != i11) ? Integer.bitCount(i10 & i11) : IntCompanionObject.MAX_VALUE;
    }

    public static int mK94T(LzHtV lzHtV, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(lzHtV.gmzPK)) {
            return 4;
        }
        String strMyMyVU = myMyVU(str);
        String strMyMyVU2 = myMyVU(lzHtV.gmzPK);
        if (strMyMyVU2 == null || strMyMyVU == null) {
            return (z10 && strMyMyVU2 == null) ? 1 : 0;
        }
        if (strMyMyVU2.startsWith(strMyMyVU) || strMyMyVU.startsWith(strMyMyVU2)) {
            return 3;
        }
        return YcaGN.gGesuy64(strMyMyVU2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)[0].equals(YcaGN.gGesuy64(strMyMyVU, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int mTWLV(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public static String myMyVU(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static int nyeBEo(DrXCNOo9 drXCNOo9, int i10, int i11, boolean z10) {
        int i12;
        int i13 = IntCompanionObject.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < drXCNOo9.njNibPNp; i14++) {
                LzHtV lzHtVELbhX59K = drXCNOo9.eLbhX59K(i14);
                int i15 = lzHtVELbhX59K.ytgMq;
                if (i15 > 0 && (i12 = lzHtVELbhX59K.lw3QOa) > 0) {
                    Point pointWtGiK9b = wtGiK9b(z10, i10, i11, i15, i12);
                    int i16 = lzHtVELbhX59K.ytgMq;
                    int i17 = lzHtVELbhX59K.lw3QOa;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointWtGiK9b.x * 0.98f)) && i17 >= ((int) (pointWtGiK9b.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    public static boolean sgXstV(int[][] iArr, Db8eU7XV db8eU7XV, Gyx10a gyx10a) {
        if (gyx10a == null) {
            return false;
        }
        int iELbhX59K = db8eU7XV.eLbhX59K(gyx10a.osx7Pl0E());
        for (int i10 = 0; i10 < gyx10a.length(); i10++) {
            if (GAJbYy.eImdmIyv(iArr[iELbhX59K][gyx10a.aXYSYCVY(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point wtGiK9b(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, YcaGN.q1ORKN(i15, i12)) : new Point(YcaGN.q1ORKN(i14, i13), i10);
    }

    public static /* synthetic */ int yxejkub(Integer num, Integer num2) {
        return 0;
    }

    public Pair aNB31q(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, int[] iArr2, final LNd998w lNd998w) {
        final boolean z10 = false;
        for (int i10 = 0; i10 < mY3jR.zDWsfFRp(); i10++) {
            if (2 == mY3jR.ivfTYNl(i10) && mY3jR.osx7Pl0E(i10).njNibPNp > 0) {
                z10 = true;
                break;
            }
        }
        return m7KrVcu(1, mY3jR, iArr, new GU39Hcg.MY3jR() { // from class: nr8mxeqi.GU39Hcg
            @Override // nr8mxeqi.Bv3FS.GU39Hcg.MY3jR
            public final List eszJ2B0a(int i11, DrXCNOo9 drXCNOo9, int[] iArr3) {
                return Bv3FS.AAnYcst.rjljd6i(i11, drXCNOo9, lNd998w, iArr3, z10);
            }
        }, new Comparator() { // from class: nr8mxeqi.HicDZW
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Bv3FS.AAnYcst.dUI84((List) obj, (List) obj2);
            }
        });
    }

    public final void c1pvtY(O5Z56VT6.MY3jR mY3jR, Gyx10a.MY3jR[] mY3jRArr, int i10, XR9Xco.RFQ3AA8 rfq3aa8, int i11) {
        for (int i12 = 0; i12 < mY3jRArr.length; i12++) {
            if (i11 == i12) {
                mY3jRArr[i12] = new Gyx10a.MY3jR(rfq3aa8.njNibPNp, com.google.common.primitives.LNd998w.zPJpxWz(rfq3aa8.vo5p9AUA));
            } else if (mY3jR.ivfTYNl(i12) == i10) {
                mY3jRArr[i12] = null;
            }
        }
    }

    public final SparseArray eImdmIyv(O5Z56VT6.MY3jR mY3jR, LNd998w lNd998w) {
        SparseArray sparseArray = new SparseArray();
        int iZDWsfFRp = mY3jR.zDWsfFRp();
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            Db8eU7XV db8eU7XVOsx7Pl0E = mY3jR.osx7Pl0E(i10);
            for (int i11 = 0; i11 < db8eU7XVOsx7Pl0E.njNibPNp; i11++) {
                f4bPf(sparseArray, lNd998w.lxTJQA.eLbhX59K(db8eU7XVOsx7Pl0E.aXYSYCVY(i11)), i10);
            }
        }
        Db8eU7XV db8eU7XVOZ7qYn = mY3jR.oZ7qYn();
        for (int i12 = 0; i12 < db8eU7XVOZ7qYn.njNibPNp; i12++) {
            f4bPf(sparseArray, lNd998w.lxTJQA.eLbhX59K(db8eU7XVOZ7qYn.aXYSYCVY(i12)), -1);
        }
        return sparseArray;
    }

    public final Gyx10a.MY3jR eTQUrp(O5Z56VT6.MY3jR mY3jR, LNd998w lNd998w, int i10) {
        Db8eU7XV db8eU7XVOsx7Pl0E = mY3jR.osx7Pl0E(i10);
        XbU7b xbU7bMTWLV = lNd998w.mTWLV(i10, db8eU7XVOsx7Pl0E);
        if (xbU7bMTWLV == null) {
            return null;
        }
        return new Gyx10a.MY3jR(db8eU7XVOsx7Pl0E.aXYSYCVY(xbU7bMTWLV.njNibPNp), xbU7bMTWLV.vo5p9AUA, xbU7bMTWLV.zYD7SXW6);
    }

    public final boolean egsKh(O5Z56VT6.MY3jR mY3jR, LNd998w lNd998w, int i10) {
        return lNd998w.yxejkub(i10) || lNd998w.c7YX1WU9.contains(Integer.valueOf(mY3jR.ivfTYNl(i10)));
    }

    public final void f4bPf(SparseArray sparseArray, XR9Xco.RFQ3AA8 rfq3aa8, int i10) {
        if (rfq3aa8 == null) {
            return;
        }
        int iAXYSYCVY = rfq3aa8.aXYSYCVY();
        Pair pair = (Pair) sparseArray.get(iAXYSYCVY);
        if (pair == null || ((XR9Xco.RFQ3AA8) pair.first).vo5p9AUA.isEmpty()) {
            sparseArray.put(iAXYSYCVY, Pair.create(rfq3aa8, Integer.valueOf(i10)));
        }
    }

    public Gyx10a.MY3jR fIz14cTt(int i10, Db8eU7XV db8eU7XV, int[][] iArr, LNd998w lNd998w) {
        DrXCNOo9 drXCNOo9 = null;
        RFQ3AA8 rfq3aa8 = null;
        int i11 = 0;
        for (int i12 = 0; i12 < db8eU7XV.njNibPNp; i12++) {
            DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XV.aXYSYCVY(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < drXCNOo9AXYSYCVY.njNibPNp; i13++) {
                if (ceTXybVl(iArr2[i13], lNd998w.kTQyJgB)) {
                    RFQ3AA8 rfq3aa9 = new RFQ3AA8(drXCNOo9AXYSYCVY.eLbhX59K(i13), iArr2[i13]);
                    if (rfq3aa8 == null || rfq3aa9.compareTo(rfq3aa8) > 0) {
                        drXCNOo9 = drXCNOo9AXYSYCVY;
                        i11 = i13;
                        rfq3aa8 = rfq3aa9;
                    }
                }
            }
        }
        if (drXCNOo9 == null) {
            return null;
        }
        return new Gyx10a.MY3jR(drXCNOo9, i11);
    }

    public final void hOK23P5(LNd998w lNd998w) {
        t3jmd7k.MY3jR.ivfTYNl(lNd998w);
        if (((LNd998w) this.ivfTYNl.getAndSet(lNd998w)).equals(lNd998w)) {
            return;
        }
        zDWsfFRp();
    }

    @Override // nr8mxeqi.IMpOqqn
    public boolean ivfTYNl() {
        return true;
    }

    @Override // nr8mxeqi.IMpOqqn
    /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
    public LNd998w aXYSYCVY() {
        return (LNd998w) this.ivfTYNl.get();
    }

    public final Pair m7KrVcu(int i10, O5Z56VT6.MY3jR mY3jR, int[][][] iArr, GU39Hcg.MY3jR mY3jR2, Comparator comparator) {
        int i11;
        RandomAccess randomAccessOf;
        O5Z56VT6.MY3jR mY3jR3 = mY3jR;
        ArrayList arrayList = new ArrayList();
        int iZDWsfFRp = mY3jR3.zDWsfFRp();
        int i12 = 0;
        while (i12 < iZDWsfFRp) {
            if (i10 == mY3jR3.ivfTYNl(i12)) {
                Db8eU7XV db8eU7XVOsx7Pl0E = mY3jR3.osx7Pl0E(i12);
                for (int i13 = 0; i13 < db8eU7XVOsx7Pl0E.njNibPNp; i13++) {
                    DrXCNOo9 drXCNOo9AXYSYCVY = db8eU7XVOsx7Pl0E.aXYSYCVY(i13);
                    List listEszJ2B0a = mY3jR2.eszJ2B0a(i12, drXCNOo9AXYSYCVY, iArr[i12][i13]);
                    boolean[] zArr = new boolean[drXCNOo9AXYSYCVY.njNibPNp];
                    int i14 = 0;
                    while (i14 < drXCNOo9AXYSYCVY.njNibPNp) {
                        GU39Hcg gU39Hcg = (GU39Hcg) listEszJ2B0a.get(i14);
                        int iEszJ2B0a = gU39Hcg.eszJ2B0a();
                        if (zArr[i14] || iEszJ2B0a == 0) {
                            i11 = iZDWsfFRp;
                        } else {
                            if (iEszJ2B0a == 1) {
                                randomAccessOf = UhFXwfhx.of(gU39Hcg);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gU39Hcg);
                                int i15 = i14 + 1;
                                while (i15 < drXCNOo9AXYSYCVY.njNibPNp) {
                                    GU39Hcg gU39Hcg2 = (GU39Hcg) listEszJ2B0a.get(i15);
                                    int i16 = iZDWsfFRp;
                                    if (gU39Hcg2.eszJ2B0a() == 2 && gU39Hcg.osx7Pl0E(gU39Hcg2)) {
                                        arrayList2.add(gU39Hcg2);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iZDWsfFRp = i16;
                                }
                                randomAccessOf = arrayList2;
                            }
                            i11 = iZDWsfFRp;
                            arrayList.add(randomAccessOf);
                        }
                        i14++;
                        iZDWsfFRp = i11;
                    }
                }
            }
            i12++;
            mY3jR3 = mY3jR;
            iZDWsfFRp = iZDWsfFRp;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((GU39Hcg) list.get(i17)).gmzPK;
        }
        GU39Hcg gU39Hcg3 = (GU39Hcg) list.get(0);
        return Pair.create(new Gyx10a.MY3jR(gU39Hcg3.vo5p9AUA, iArr2), Integer.valueOf(gU39Hcg3.njNibPNp));
    }

    @Override // nr8mxeqi.IMpOqqn
    public void oZ7qYn(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof LNd998w) {
            hOK23P5((LNd998w) rkdvoZ);
        }
        hOK23P5(new N1vNRFSd((LNd998w) this.ivfTYNl.get()).htsFy(rkdvoZ).mK94T());
    }

    public Pair rrOpSI(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, final int[] iArr2, final LNd998w lNd998w) {
        return m7KrVcu(2, mY3jR, iArr, new GU39Hcg.MY3jR() { // from class: nr8mxeqi.XbU7b
            @Override // nr8mxeqi.Bv3FS.GU39Hcg.MY3jR
            public final List eszJ2B0a(int i10, DrXCNOo9 drXCNOo9, int[] iArr3) {
                return Bv3FS.HicDZW.q1ORKN(i10, drXCNOo9, lNd998w, iArr3, iArr2[i10]);
            }
        }, new Comparator() { // from class: nr8mxeqi.W7Cnq5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Bv3FS.HicDZW.qLLw0g((List) obj, (List) obj2);
            }
        });
    }

    public Pair sVizei(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, final LNd998w lNd998w, final String str) {
        return m7KrVcu(3, mY3jR, iArr, new GU39Hcg.MY3jR() { // from class: nr8mxeqi.JQAVH
            @Override // nr8mxeqi.Bv3FS.GU39Hcg.MY3jR
            public final List eszJ2B0a(int i10, DrXCNOo9 drXCNOo9, int[] iArr2) {
                return Bv3FS.W7Cnq5.rjljd6i(i10, drXCNOo9, lNd998w, iArr2, str);
            }
        }, new Comparator() { // from class: nr8mxeqi.Lx1jI
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Bv3FS.W7Cnq5.dUI84((List) obj, (List) obj2);
            }
        });
    }

    @Override // nr8mxeqi.O5Z56VT6
    public final Pair uTIfLNK0(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, int[] iArr2, muq3905x.IMpOqqn.AAnYcst aAnYcst, FgkUs1 fgkUs1) {
        LNd998w lNd998w = (LNd998w) this.ivfTYNl.get();
        int iZDWsfFRp = mY3jR.zDWsfFRp();
        Gyx10a.MY3jR[] mY3jRArrYdGaB1bU = ydGaB1bU(mY3jR, iArr, iArr2, lNd998w);
        SparseArray sparseArrayEImdmIyv = eImdmIyv(mY3jR, lNd998w);
        for (int i10 = 0; i10 < sparseArrayEImdmIyv.size(); i10++) {
            Pair pair = (Pair) sparseArrayEImdmIyv.valueAt(i10);
            c1pvtY(mY3jR, mY3jRArrYdGaB1bU, sparseArrayEImdmIyv.keyAt(i10), (XR9Xco.RFQ3AA8) pair.first, ((Integer) pair.second).intValue());
        }
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            if (z3luKc(mY3jR, lNd998w, i11)) {
                mY3jRArrYdGaB1bU[i11] = eTQUrp(mY3jR, lNd998w, i11);
            }
        }
        for (int i12 = 0; i12 < iZDWsfFRp; i12++) {
            if (egsKh(mY3jR, lNd998w, i12)) {
                mY3jRArrYdGaB1bU[i12] = null;
            }
        }
        Gyx10a[] gyx10aArrEszJ2B0a = this.zDWsfFRp.eszJ2B0a(mY3jRArrYdGaB1bU, eszJ2B0a(), aAnYcst, fgkUs1);
        PxxW8Q1[] pxxW8Q1Arr = new PxxW8Q1[iZDWsfFRp];
        for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
            pxxW8Q1Arr[i13] = (lNd998w.yxejkub(i13) || lNd998w.c7YX1WU9.contains(Integer.valueOf(mY3jR.ivfTYNl(i13))) || (mY3jR.ivfTYNl(i13) != -2 && gyx10aArrEszJ2B0a[i13] == null)) ? null : PxxW8Q1.aXYSYCVY;
        }
        if (lNd998w.qfNLGfG) {
            d3penA(mY3jR, iArr, pxxW8Q1Arr, gyx10aArrEszJ2B0a);
        }
        return Pair.create(pxxW8Q1Arr, gyx10aArrEszJ2B0a);
    }

    public Gyx10a.MY3jR[] ydGaB1bU(O5Z56VT6.MY3jR mY3jR, int[][][] iArr, int[] iArr2, LNd998w lNd998w) {
        String str;
        int iZDWsfFRp = mY3jR.zDWsfFRp();
        Gyx10a.MY3jR[] mY3jRArr = new Gyx10a.MY3jR[iZDWsfFRp];
        Pair pairRrOpSI = rrOpSI(mY3jR, iArr, iArr2, lNd998w);
        if (pairRrOpSI != null) {
            mY3jRArr[((Integer) pairRrOpSI.second).intValue()] = (Gyx10a.MY3jR) pairRrOpSI.first;
        }
        Pair pairANB31q = aNB31q(mY3jR, iArr, iArr2, lNd998w);
        if (pairANB31q != null) {
            mY3jRArr[((Integer) pairANB31q.second).intValue()] = (Gyx10a.MY3jR) pairANB31q.first;
        }
        if (pairANB31q == null) {
            str = null;
        } else {
            Object obj = pairANB31q.first;
            str = ((Gyx10a.MY3jR) obj).eszJ2B0a.eLbhX59K(((Gyx10a.MY3jR) obj).aXYSYCVY[0]).gmzPK;
        }
        Pair pairSVizei = sVizei(mY3jR, iArr, lNd998w, str);
        if (pairSVizei != null) {
            mY3jRArr[((Integer) pairSVizei.second).intValue()] = (Gyx10a.MY3jR) pairSVizei.first;
        }
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            int iIvfTYNl = mY3jR.ivfTYNl(i10);
            if (iIvfTYNl != 2 && iIvfTYNl != 1 && iIvfTYNl != 3) {
                mY3jRArr[i10] = fIz14cTt(iIvfTYNl, mY3jR.osx7Pl0E(i10), iArr[i10], lNd998w);
            }
        }
        return mY3jRArr;
    }

    public final boolean z3luKc(O5Z56VT6.MY3jR mY3jR, LNd998w lNd998w, int i10) {
        return lNd998w.rJCQt16(i10, mY3jR.osx7Pl0E(i10));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RkdvoZ.MY3jR {
        public int ceTXybVl;
        public boolean d3penA;
        public boolean eTQUrp;
        public boolean egsKh;
        public boolean f4bPf;
        public boolean fk0tr;
        public boolean gA0EO;
        public boolean jdF33N;
        public boolean mK94T;
        public boolean myMyVU;
        public boolean nyeBEo;
        public final SparseArray sgXstV;
        public boolean wtGiK9b;
        public final SparseBooleanArray ydGaB1bU;
        public boolean z3luKc;

        public static SparseArray wZvYQ(SparseArray sparseArray) {
            SparseArray sparseArray2 = new SparseArray();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
            }
            return sparseArray2;
        }

        public N1vNRFSd ajI4U(boolean z10) {
            this.jdF33N = z10;
            return this;
        }

        public final void akPTh9t() {
            this.mK94T = true;
            this.eTQUrp = false;
            this.nyeBEo = true;
            this.wtGiK9b = false;
            this.jdF33N = true;
            this.gA0EO = false;
            this.fk0tr = false;
            this.z3luKc = false;
            this.egsKh = false;
            this.ceTXybVl = 0;
            this.d3penA = true;
            this.f4bPf = false;
            this.myMyVU = true;
        }

        public N1vNRFSd asrpyB(boolean z10) {
            this.f4bPf = z10;
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: ax4dV, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd z3luKc(XR9Xco xR9Xco) {
            super.z3luKc(xR9Xco);
            return this;
        }

        public N1vNRFSd baBvqf(boolean z10) {
            this.gA0EO = z10;
            return this;
        }

        public N1vNRFSd cn2fu(boolean z10) {
            this.nyeBEo = z10;
            return this;
        }

        public N1vNRFSd dhljW(boolean z10) {
            this.z3luKc = z10;
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: e13FQ6, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd jdF33N(Set set) {
            super.jdF33N(set);
            return this;
        }

        public N1vNRFSd gbFHS2(boolean z10) {
            this.wtGiK9b = z10;
            return this;
        }

        public N1vNRFSd htsFy(RkdvoZ rkdvoZ) {
            super.wtGiK9b(rkdvoZ);
            return this;
        }

        public N1vNRFSd iQPti(boolean z10) {
            this.mK94T = z10;
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: k1RnCK1W, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd egsKh(int i10, int i11, boolean z10) {
            super.egsKh(i10, i11, z10);
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: kOOHmYh, reason: merged with bridge method [inline-methods] */
        public LNd998w mK94T() {
            return new LNd998w(this);
        }

        public N1vNRFSd oFBLnx7(boolean z10) {
            this.myMyVU = z10;
            return this;
        }

        public final SparseBooleanArray oqgjooY(int[] iArr) {
            if (iArr == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
            for (int i10 : iArr) {
                sparseBooleanArray.append(i10, true);
            }
            return sparseBooleanArray;
        }

        public final N1vNRFSd pGHyP(int i10, Db8eU7XV db8eU7XV, XbU7b xbU7b) {
            Map map = (Map) this.sgXstV.get(i10);
            if (map == null) {
                map = new HashMap();
                this.sgXstV.put(i10, map);
            }
            if (map.containsKey(db8eU7XV) && YcaGN.eLbhX59K(map.get(db8eU7XV), xbU7b)) {
                return this;
            }
            map.put(db8eU7XV, xbU7b);
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: pIeOLUO0, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd ceTXybVl(Context context, boolean z10) {
            super.ceTXybVl(context, z10);
            return this;
        }

        public N1vNRFSd pXVfQS(boolean z10) {
            this.egsKh = z10;
            return this;
        }

        public N1vNRFSd qCP0O(int i10) {
            this.ceTXybVl = i10;
            return this;
        }

        @Override // nr8mxeqi.RkdvoZ.MY3jR
        /* JADX INFO: renamed from: rCZ0V, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd gA0EO(Context context) {
            super.gA0EO(context);
            return this;
        }

        public N1vNRFSd supclA(boolean z10) {
            this.eTQUrp = z10;
            return this;
        }

        public N1vNRFSd yRhi0ouT(boolean z10) {
            this.d3penA = z10;
            return this;
        }

        public final void zgyCN88q(Bundle bundle) {
            int[] intArray = bundle.getIntArray(LNd998w.zDWsfFRp(1011));
            List listELbhX59K = t3jmd7k.RFQ3AA8.eLbhX59K(Db8eU7XV.xINpNt2d, bundle.getParcelableArrayList(LNd998w.zDWsfFRp(1012)), UhFXwfhx.of());
            SparseArray sparseArrayZDWsfFRp = t3jmd7k.RFQ3AA8.zDWsfFRp(XbU7b.xINpNt2d, bundle.getSparseParcelableArray(LNd998w.zDWsfFRp(1013)), new SparseArray());
            if (intArray == null || intArray.length != listELbhX59K.size()) {
                return;
            }
            for (int i10 = 0; i10 < intArray.length; i10++) {
                pGHyP(intArray[i10], (Db8eU7XV) listELbhX59K.get(i10), (XbU7b) sparseArrayZDWsfFRp.get(i10));
            }
        }

        public N1vNRFSd zlPyDfl(boolean z10) {
            this.fk0tr = z10;
            return this;
        }

        public N1vNRFSd() {
            this.sgXstV = new SparseArray();
            this.ydGaB1bU = new SparseBooleanArray();
            akPTh9t();
        }

        public N1vNRFSd(Context context) {
            super(context);
            this.sgXstV = new SparseArray();
            this.ydGaB1bU = new SparseBooleanArray();
            akPTh9t();
        }

        public N1vNRFSd(LNd998w lNd998w) {
            super(lNd998w);
            this.ceTXybVl = lNd998w.hPPIn;
            this.mK94T = lNd998w.tEbMphw;
            this.eTQUrp = lNd998w.vzUOf;
            this.nyeBEo = lNd998w.tsE7SX;
            this.wtGiK9b = lNd998w.rNBr2J6;
            this.jdF33N = lNd998w.gWHlGdCk;
            this.gA0EO = lNd998w.mmRtg;
            this.fk0tr = lNd998w.iAc5tE;
            this.z3luKc = lNd998w.jjhZYMmG;
            this.egsKh = lNd998w.xDFeab8G;
            this.d3penA = lNd998w.kTQyJgB;
            this.f4bPf = lNd998w.qfNLGfG;
            this.myMyVU = lNd998w.iKLSkMU1;
            this.sgXstV = wZvYQ(lNd998w.pl7gz);
            this.ydGaB1bU = lNd998w.dUMDR3.clone();
        }

        public N1vNRFSd(Bundle bundle) {
            super(bundle);
            LNd998w lNd998w = LNd998w.utI2b6;
            iQPti(bundle.getBoolean(LNd998w.zDWsfFRp(1000), lNd998w.tEbMphw));
            supclA(bundle.getBoolean(LNd998w.zDWsfFRp(1001), lNd998w.vzUOf));
            cn2fu(bundle.getBoolean(LNd998w.zDWsfFRp(1002), lNd998w.tsE7SX));
            gbFHS2(bundle.getBoolean(LNd998w.zDWsfFRp(1015), lNd998w.rNBr2J6));
            ajI4U(bundle.getBoolean(LNd998w.zDWsfFRp(1003), lNd998w.gWHlGdCk));
            baBvqf(bundle.getBoolean(LNd998w.zDWsfFRp(1004), lNd998w.mmRtg));
            zlPyDfl(bundle.getBoolean(LNd998w.zDWsfFRp(1005), lNd998w.iAc5tE));
            dhljW(bundle.getBoolean(LNd998w.zDWsfFRp(1006), lNd998w.jjhZYMmG));
            pXVfQS(bundle.getBoolean(LNd998w.zDWsfFRp(1016), lNd998w.xDFeab8G));
            qCP0O(bundle.getInt(LNd998w.zDWsfFRp(1007), lNd998w.hPPIn));
            yRhi0ouT(bundle.getBoolean(LNd998w.zDWsfFRp(1008), lNd998w.kTQyJgB));
            asrpyB(bundle.getBoolean(LNd998w.zDWsfFRp(1009), lNd998w.qfNLGfG));
            oFBLnx7(bundle.getBoolean(LNd998w.zDWsfFRp(1010), lNd998w.iKLSkMU1));
            this.sgXstV = new SparseArray();
            zgyCN88q(bundle);
            this.ydGaB1bU = oqgjooY(bundle.getIntArray(LNd998w.zDWsfFRp(1014)));
        }
    }

    public Bv3FS(Context context, Gyx10a.AAnYcst aAnYcst) {
        this(LNd998w.uTIfLNK0(context), aAnYcst);
    }

    public Bv3FS(LNd998w lNd998w, Gyx10a.AAnYcst aAnYcst) {
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = new AtomicReference(lNd998w);
    }
}
