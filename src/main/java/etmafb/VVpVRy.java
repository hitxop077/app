package etmafb;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VVpVRy {
    public View aXYSYCVY;
    public int[] bsO5Vo;
    public int ceTXybVl;
    public float d3penA;
    public int eLbhX59K;
    public View egsKh;
    public Interpolator f4bPf;
    public int fk0tr;
    public Lx1jI[] gA0EO;
    public String ivfTYNl;
    public int[] jAM6dcNA;
    public HashMap jdF33N;
    public float mTWLV;
    public boolean myMyVU;
    public String[] n84TFkA9;
    public HashMap nyeBEo;
    public double[] oyaOvpOs;
    public gyka8qtx.AAnYcst q1ORKN;
    public gyka8qtx.AAnYcst[] qLLw0g;
    public float rJCQt16;
    public double[] rtsRj;
    public HashMap wtGiK9b;
    public int z3luKc;
    public Rect eszJ2B0a = new Rect();
    public boolean zDWsfFRp = false;
    public int osx7Pl0E = -1;
    public U080F dUI84 = new U080F();
    public U080F oZ7qYn = new U080F();
    public Bv3FS rjljd6i = new Bv3FS();
    public Bv3FS zPJpxWz = new Bv3FS();
    public float uTIfLNK0 = Float.NaN;
    public float uYRSwDm = 0.0f;
    public float yxejkub = 1.0f;
    public int sMxPLer = 4;
    public float[] c1pvtY = new float[4];
    public ArrayList eImdmIyv = new ArrayList();
    public float[] mK94T = new float[1];
    public ArrayList eTQUrp = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Interpolator {
        public final /* synthetic */ gyka8qtx.RFQ3AA8 eszJ2B0a;

        public MY3jR(gyka8qtx.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.eszJ2B0a.eszJ2B0a(f10);
        }
    }

    public VVpVRy(View view) {
        int i10 = LNd998w.osx7Pl0E;
        this.fk0tr = i10;
        this.z3luKc = i10;
        this.egsKh = null;
        this.ceTXybVl = i10;
        this.d3penA = Float.NaN;
        this.f4bPf = null;
        this.myMyVU = false;
        egsKh(view);
    }

    public static Interpolator mTWLV(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new MY3jR(gyka8qtx.RFQ3AA8.eLbhX59K(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    public void aXYSYCVY(ArrayList arrayList) {
        this.eTQUrp.addAll(arrayList);
    }

    public View bsO5Vo() {
        return this.aXYSYCVY;
    }

    public boolean c1pvtY(View view, float f10, long j10, gyka8qtx.LNd998w lNd998w) {
        lmnzse.XbU7b.LNd998w lNd998w2;
        boolean zRjljd6i;
        View view2;
        View view3;
        float f11;
        double d10;
        View view4 = view;
        float fDUI84 = dUI84(f10, null);
        int i10 = this.ceTXybVl;
        if (i10 != LNd998w.osx7Pl0E) {
            float f12 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fDUI84 / f12)) * f12;
            float f13 = (fDUI84 % f12) / f12;
            if (!Float.isNaN(this.d3penA)) {
                f13 = (f13 + this.d3penA) % 1.0f;
            }
            Interpolator interpolator = this.f4bPf;
            fDUI84 = ((interpolator != null ? interpolator.getInterpolation(f13) : ((double) f13) > 0.5d ? 1.0f : 0.0f) * f12) + fFloor;
        }
        float f14 = fDUI84;
        HashMap map = this.wtGiK9b;
        if (map != null) {
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                ((lmnzse.LNd998w) it2.next()).oZ7qYn(view4, f14);
            }
        }
        HashMap map2 = this.nyeBEo;
        if (map2 != null) {
            lNd998w2 = null;
            boolean zOZ7qYn = false;
            for (lmnzse.XbU7b xbU7b : map2.values()) {
                if (xbU7b instanceof lmnzse.XbU7b.LNd998w) {
                    lNd998w2 = (lmnzse.XbU7b.LNd998w) xbU7b;
                } else {
                    zOZ7qYn |= xbU7b.oZ7qYn(view4, f14, j10, lNd998w);
                    view4 = view;
                }
            }
            zRjljd6i = zOZ7qYn;
        } else {
            lNd998w2 = null;
            zRjljd6i = false;
        }
        gyka8qtx.AAnYcst[] aAnYcstArr = this.qLLw0g;
        int i11 = 1;
        if (aAnYcstArr != null) {
            double d11 = f14;
            aAnYcstArr[0].zDWsfFRp(d11, this.rtsRj);
            this.qLLw0g[0].dUI84(d11, this.oyaOvpOs);
            gyka8qtx.AAnYcst aAnYcst = this.q1ORKN;
            if (aAnYcst != null) {
                double[] dArr = this.rtsRj;
                if (dArr.length > 0) {
                    aAnYcst.zDWsfFRp(d11, dArr);
                    this.q1ORKN.dUI84(d11, this.oyaOvpOs);
                }
            }
            if (this.myMyVU) {
                view3 = view;
                f11 = 0.0f;
                d10 = d11;
            } else {
                d10 = d11;
                f11 = 0.0f;
                this.dUI84.c1pvtY(f14, view, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, null, this.zDWsfFRp);
                f14 = f14;
                view3 = view;
                this.zDWsfFRp = false;
            }
            if (this.z3luKc != LNd998w.osx7Pl0E) {
                if (this.egsKh == null) {
                    this.egsKh = ((View) view3.getParent()).findViewById(this.z3luKc);
                }
                View view5 = this.egsKh;
                if (view5 != null) {
                    float top = (view5.getTop() + this.egsKh.getBottom()) / 2.0f;
                    float left = (this.egsKh.getLeft() + this.egsKh.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap map3 = this.wtGiK9b;
            if (map3 != null) {
                for (gyka8qtx.JQAVH jqavh : map3.values()) {
                    if (jqavh instanceof lmnzse.LNd998w.C1551LNd998w) {
                        double[] dArr2 = this.oyaOvpOs;
                        if (dArr2.length > 1) {
                            ((lmnzse.LNd998w.C1551LNd998w) jqavh).rjljd6i(view3, f14, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (lNd998w2 != null) {
                double[] dArr3 = this.oyaOvpOs;
                view2 = view;
                float f15 = f14;
                f14 = f15;
                zRjljd6i |= lNd998w2.rjljd6i(view2, lNd998w, f15, j10, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
            }
            int i12 = i11;
            while (true) {
                gyka8qtx.AAnYcst[] aAnYcstArr2 = this.qLLw0g;
                if (i12 >= aAnYcstArr2.length) {
                    break;
                }
                aAnYcstArr2[i12].ivfTYNl(d10, this.c1pvtY);
                lmnzse.MY3jR.aXYSYCVY((androidx.constraintlayout.widget.MY3jR) this.dUI84.cOkM2.get(this.n84TFkA9[i12 - 1]), view2, this.c1pvtY);
                i12++;
            }
            Bv3FS bv3FS = this.rjljd6i;
            if (bv3FS.vo5p9AUA == 0) {
                if (f14 <= f11) {
                    view2.setVisibility(bv3FS.gmzPK);
                } else if (f14 >= 1.0f) {
                    view2.setVisibility(this.zPJpxWz.gmzPK);
                } else if (this.zPJpxWz.gmzPK != bv3FS.gmzPK) {
                    view2.setVisibility(0);
                }
            }
            Lx1jI[] lx1jIArr = this.gA0EO;
            if (lx1jIArr != null && lx1jIArr.length > 0) {
                Lx1jI lx1jI = lx1jIArr[0];
                throw 0;
            }
        } else {
            view2 = view;
            i11 = 1;
            U080F u080f = this.dUI84;
            float f16 = u080f.xINpNt2d;
            U080F u080f2 = this.oZ7qYn;
            float f17 = f16 + ((u080f2.xINpNt2d - f16) * f14);
            float f18 = u080f.fdmP9GD;
            float f19 = f18 + ((u080f2.fdmP9GD - f18) * f14);
            float f20 = u080f.vskcqLTQ;
            float f21 = u080f2.vskcqLTQ;
            float f22 = u080f.pz7TsV;
            float f23 = u080f2.pz7TsV;
            float f24 = f17 + 0.5f;
            int i13 = (int) f24;
            float f25 = f19 + 0.5f;
            int i14 = (int) f25;
            int i15 = (int) (f24 + ((f21 - f20) * f14) + f20);
            int i16 = (int) (f25 + ((f23 - f22) * f14) + f22);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f21 != f20 || f23 != f22 || this.zDWsfFRp) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                this.zDWsfFRp = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap map4 = this.jdF33N;
        if (map4 != null) {
            for (lmnzse.RFQ3AA8 rfq3aa8 : map4.values()) {
                if (rfq3aa8 instanceof lmnzse.RFQ3AA8.LNd998w) {
                    double[] dArr4 = this.oyaOvpOs;
                    ((lmnzse.RFQ3AA8.LNd998w) rfq3aa8).oZ7qYn(view2, f14, dArr4[0], dArr4[i11]);
                } else {
                    rfq3aa8.dUI84(view2, f14);
                }
            }
        }
        return zRjljd6i;
    }

    public void ceTXybVl(int i10, int i11, float f10, long j10) {
        String[] strArr;
        androidx.constraintlayout.widget.MY3jR mY3jR;
        lmnzse.XbU7b xbU7bDUI84;
        androidx.constraintlayout.widget.MY3jR mY3jR2;
        Integer num;
        lmnzse.LNd998w lNd998wDUI84;
        androidx.constraintlayout.widget.MY3jR mY3jR3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i12 = this.fk0tr;
        if (i12 != LNd998w.osx7Pl0E) {
            this.dUI84.zigsCJW = i12;
        }
        this.rjljd6i.zPJpxWz(this.zPJpxWz, hashSet2);
        ArrayList<LNd998w> arrayList = this.eTQUrp;
        if (arrayList != null) {
            for (LNd998w lNd998w : arrayList) {
                if (lNd998w instanceof GU39Hcg) {
                    GU39Hcg gU39Hcg = (GU39Hcg) lNd998w;
                    sMxPLer(new U080F(i10, i11, gU39Hcg, this.dUI84, this.oZ7qYn));
                    int i13 = gU39Hcg.dUI84;
                    if (i13 != LNd998w.osx7Pl0E) {
                        this.osx7Pl0E = i13;
                    }
                } else {
                    lNd998w.oZ7qYn(map);
                    lNd998w.zDWsfFRp(hashSet2);
                }
            }
        }
        int i14 = 0;
        char c10 = 1;
        if (!hashSet2.isEmpty()) {
            this.wtGiK9b = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (LNd998w lNd998w2 : this.eTQUrp) {
                        HashMap map2 = lNd998w2.ivfTYNl;
                        if (map2 != null && (mY3jR3 = (androidx.constraintlayout.widget.MY3jR) map2.get(str2)) != null) {
                            sparseArray.append(lNd998w2.eszJ2B0a, mY3jR3);
                        }
                    }
                    lNd998wDUI84 = lmnzse.LNd998w.osx7Pl0E(str, sparseArray);
                } else {
                    lNd998wDUI84 = lmnzse.LNd998w.dUI84(str);
                }
                if (lNd998wDUI84 != null) {
                    lNd998wDUI84.zDWsfFRp(str);
                    this.wtGiK9b.put(str, lNd998wDUI84);
                }
            }
            ArrayList<LNd998w> arrayList2 = this.eTQUrp;
            if (arrayList2 != null) {
                for (LNd998w lNd998w3 : arrayList2) {
                    if (lNd998w3 instanceof N1vNRFSd) {
                        lNd998w3.eszJ2B0a(this.wtGiK9b);
                    }
                }
            }
            this.rjljd6i.eszJ2B0a(this.wtGiK9b, 0);
            this.zPJpxWz.eszJ2B0a(this.wtGiK9b, 100);
            for (String str3 : this.wtGiK9b.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                gyka8qtx.JQAVH jqavh = (gyka8qtx.JQAVH) this.wtGiK9b.get(str3);
                if (jqavh != null) {
                    jqavh.ivfTYNl(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.nyeBEo == null) {
                this.nyeBEo = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.nyeBEo.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (LNd998w lNd998w4 : this.eTQUrp) {
                            HashMap map3 = lNd998w4.ivfTYNl;
                            if (map3 != null && (mY3jR2 = (androidx.constraintlayout.widget.MY3jR) map3.get(str5)) != null) {
                                sparseArray2.append(lNd998w4.eszJ2B0a, mY3jR2);
                            }
                        }
                        xbU7bDUI84 = lmnzse.XbU7b.osx7Pl0E(str4, sparseArray2);
                    } else {
                        xbU7bDUI84 = lmnzse.XbU7b.dUI84(str4, j10);
                    }
                    if (xbU7bDUI84 != null) {
                        xbU7bDUI84.eLbhX59K(str4);
                        this.nyeBEo.put(str4, xbU7bDUI84);
                    }
                }
            }
            ArrayList<LNd998w> arrayList3 = this.eTQUrp;
            if (arrayList3 != null) {
                for (LNd998w lNd998w5 : arrayList3) {
                }
            }
            for (String str6 : this.nyeBEo.keySet()) {
                ((lmnzse.XbU7b) this.nyeBEo.get(str6)).zDWsfFRp(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size = this.eImdmIyv.size();
        int i15 = size + 2;
        U080F[] u080fArr = new U080F[i15];
        u080fArr[0] = this.dUI84;
        u080fArr[size + 1] = this.oZ7qYn;
        if (this.eImdmIyv.size() > 0 && this.osx7Pl0E == -1) {
            this.osx7Pl0E = 0;
        }
        Iterator it2 = this.eImdmIyv.iterator();
        int i16 = 1;
        while (it2.hasNext()) {
            u080fArr[i16] = (U080F) it2.next();
            i16++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.oZ7qYn.cOkM2.keySet()) {
            if (this.dUI84.cOkM2.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.n84TFkA9 = strArr2;
        this.bsO5Vo = new int[strArr2.length];
        int i17 = 0;
        while (true) {
            strArr = this.n84TFkA9;
            if (i17 >= strArr.length) {
                break;
            }
            String str8 = strArr[i17];
            this.bsO5Vo[i17] = 0;
            for (int i18 = 0; i18 < i15; i18++) {
                if (u080fArr[i18].cOkM2.containsKey(str8) && (mY3jR = (androidx.constraintlayout.widget.MY3jR) u080fArr[i18].cOkM2.get(str8)) != null) {
                    int[] iArr = this.bsO5Vo;
                    iArr[i17] = iArr[i17] + mY3jR.dUI84();
                    break;
                }
            }
            i17++;
        }
        boolean z10 = u080fArr[0].zigsCJW != LNd998w.osx7Pl0E;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i19 = 1; i19 < i15; i19++) {
            u080fArr[i19].oZ7qYn(u080fArr[i19 - 1], zArr, this.n84TFkA9, z10);
        }
        int i20 = 0;
        for (int i21 = 1; i21 < length; i21++) {
            if (zArr[i21]) {
                i20++;
            }
        }
        this.jAM6dcNA = new int[i20];
        int i22 = 2;
        int iMax = Math.max(2, i20);
        this.rtsRj = new double[iMax];
        this.oyaOvpOs = new double[iMax];
        int i23 = 0;
        for (int i24 = 1; i24 < length; i24++) {
            if (zArr[i24]) {
                this.jAM6dcNA[i23] = i24;
                i23++;
            }
        }
        int[] iArr2 = {i15, this.jAM6dcNA.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i15];
        for (int i25 = 0; i25 < i15; i25++) {
            u080fArr[i25].rjljd6i(dArr[i25], this.jAM6dcNA);
            dArr2[i25] = u080fArr[i25].gmzPK;
        }
        int i26 = 0;
        while (true) {
            int[] iArr3 = this.jAM6dcNA;
            if (i26 >= iArr3.length) {
                break;
            }
            if (iArr3[i26] < U080F.kEFka3.length) {
                String str9 = U080F.kEFka3[this.jAM6dcNA[i26]] + " [";
                for (int i27 = 0; i27 < i15; i27++) {
                    str9 = str9 + dArr[i27][i26];
                }
            }
            i26++;
        }
        this.qLLw0g = new gyka8qtx.AAnYcst[this.n84TFkA9.length + 1];
        int i28 = 0;
        while (true) {
            String[] strArr3 = this.n84TFkA9;
            if (i28 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i28];
            double[] dArr3 = null;
            int i29 = i14;
            int i30 = i29;
            double[][] dArr4 = null;
            while (i29 < i15) {
                char c11 = c10;
                if (u080fArr[i29].yxejkub(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i15];
                        int[] iArr4 = new int[i22];
                        iArr4[c11] = u080fArr[i29].uTIfLNK0(str10);
                        iArr4[i14] = i15;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    }
                    U080F u080f = u080fArr[i29];
                    dArr3[i30] = u080f.gmzPK;
                    u080f.q1ORKN(str10, dArr4[i30], 0);
                    i30++;
                }
                i29++;
                c10 = c11;
                i22 = 2;
                i14 = 0;
            }
            i28++;
            this.qLLw0g[i28] = gyka8qtx.AAnYcst.eszJ2B0a(this.osx7Pl0E, Arrays.copyOf(dArr3, i30), (double[][]) Arrays.copyOf(dArr4, i30));
            c10 = c10;
            i22 = 2;
            i14 = 0;
        }
        char c12 = c10;
        this.qLLw0g[0] = gyka8qtx.AAnYcst.eszJ2B0a(this.osx7Pl0E, dArr2, dArr);
        if (u080fArr[0].zigsCJW != LNd998w.osx7Pl0E) {
            int[] iArr5 = new int[i15];
            double[] dArr5 = new double[i15];
            int[] iArr6 = new int[2];
            iArr6[c12] = 2;
            iArr6[0] = i15;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i31 = 0; i31 < i15; i31++) {
                U080F u080f2 = u080fArr[i31];
                iArr5[i31] = u080f2.zigsCJW;
                dArr5[i31] = u080f2.gmzPK;
                double[] dArr7 = dArr6[i31];
                dArr7[0] = u080f2.xINpNt2d;
                dArr7[c12] = u080f2.fdmP9GD;
            }
            this.q1ORKN = gyka8qtx.AAnYcst.aXYSYCVY(iArr5, dArr5, dArr6);
        }
        this.jdF33N = new HashMap();
        if (this.eTQUrp != null) {
            float fRtsRj = Float.NaN;
            for (String str11 : hashSet3) {
                lmnzse.RFQ3AA8 rfq3aa8Osx7Pl0E = lmnzse.RFQ3AA8.osx7Pl0E(str11);
                if (rfq3aa8Osx7Pl0E != null) {
                    if (rfq3aa8Osx7Pl0E.ivfTYNl() && Float.isNaN(fRtsRj)) {
                        fRtsRj = rtsRj();
                    }
                    rfq3aa8Osx7Pl0E.eLbhX59K(str11);
                    this.jdF33N.put(str11, rfq3aa8Osx7Pl0E);
                }
            }
            for (LNd998w lNd998w6 : this.eTQUrp) {
            }
            Iterator it3 = this.jdF33N.values().iterator();
            while (it3.hasNext()) {
                ((lmnzse.RFQ3AA8) it3.next()).zDWsfFRp(fRtsRj);
            }
        }
    }

    public void d3penA(VVpVRy vVpVRy) {
        this.dUI84.eImdmIyv(vVpVRy, vVpVRy.dUI84);
        this.oZ7qYn.eImdmIyv(vVpVRy, vVpVRy.oZ7qYn);
    }

    public final float dUI84(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.yxejkub;
            if (f12 != 1.0d) {
                float f13 = this.uYRSwDm;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        gyka8qtx.RFQ3AA8 rfq3aa8 = this.dUI84.njNibPNp;
        float f14 = Float.NaN;
        for (U080F u080f : this.eImdmIyv) {
            gyka8qtx.RFQ3AA8 rfq3aa9 = u080f.njNibPNp;
            if (rfq3aa9 != null) {
                float f15 = u080f.gmzPK;
                if (f15 < f10) {
                    rfq3aa8 = rfq3aa9;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = u080f.gmzPK;
                }
            }
        }
        if (rfq3aa8 != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) rfq3aa8.eszJ2B0a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) rfq3aa8.aXYSYCVY(d10);
            }
        }
        return f10;
    }

    public final void eImdmIyv(U080F u080f) {
        u080f.n84TFkA9((int) this.aXYSYCVY.getX(), (int) this.aXYSYCVY.getY(), this.aXYSYCVY.getWidth(), this.aXYSYCVY.getHeight());
    }

    public int eLbhX59K(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrOZ7qYn = this.qLLw0g[0].oZ7qYn();
        if (iArr != null) {
            Iterator it2 = this.eImdmIyv.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                iArr[i10] = ((U080F) it2.next()).sRtu3PUY;
                i10++;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < dArrOZ7qYn.length; i12++) {
            this.qLLw0g[0].zDWsfFRp(dArrOZ7qYn[i12], this.rtsRj);
            this.dUI84.zPJpxWz(dArrOZ7qYn[i12], this.jAM6dcNA, this.rtsRj, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    public void eTQUrp(Rect rect, Rect rect2, int i10, int i11, int i12) {
        if (i10 == 1) {
            int i13 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i12 - ((i13 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 2) {
            int i14 = rect.left + rect.right;
            rect2.left = i11 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i14 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 == 3) {
            int i15 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i15 / 2);
            rect2.top = i12 - ((i15 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i16 = rect.left + rect.right;
        rect2.left = i11 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i16 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    public void egsKh(View view) {
        this.aXYSYCVY = view;
        this.eLbhX59K = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.ivfTYNl = ((ConstraintLayout.LayoutParams) layoutParams).eszJ2B0a();
        }
    }

    public void eszJ2B0a(LNd998w lNd998w) {
        this.eTQUrp.add(lNd998w);
    }

    public void fk0tr(Rect rect, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, int i10, int i11) {
        VVpVRy vVpVRy;
        Rect rect2;
        int i12 = rfq3aa8.zDWsfFRp;
        if (i12 != 0) {
            vVpVRy = this;
            rect2 = rect;
            vVpVRy.eTQUrp(rect2, this.eszJ2B0a, i12, i10, i11);
        } else {
            vVpVRy = this;
            rect2 = rect;
        }
        U080F u080f = vVpVRy.dUI84;
        u080f.gmzPK = 0.0f;
        u080f.zYD7SXW6 = 0.0f;
        eImdmIyv(u080f);
        vVpVRy.dUI84.n84TFkA9(rect2.left, rect2.top, rect2.width(), rect2.height());
        androidx.constraintlayout.widget.RFQ3AA8.MY3jR mY3jRJdF33N = rfq3aa8.jdF33N(vVpVRy.eLbhX59K);
        vVpVRy.dUI84.eszJ2B0a(mY3jRJdF33N);
        vVpVRy.uTIfLNK0 = mY3jRJdF33N.zDWsfFRp.dUI84;
        vVpVRy.rjljd6i.q1ORKN(rect2, rfq3aa8, i12, vVpVRy.eLbhX59K);
        vVpVRy.z3luKc = mY3jRJdF33N.osx7Pl0E.rjljd6i;
        androidx.constraintlayout.widget.RFQ3AA8.C0575RFQ3AA8 c0575rfq3aa8 = mY3jRJdF33N.zDWsfFRp;
        vVpVRy.ceTXybVl = c0575rfq3aa8.qLLw0g;
        vVpVRy.d3penA = c0575rfq3aa8.zPJpxWz;
        Context context = vVpVRy.aXYSYCVY.getContext();
        androidx.constraintlayout.widget.RFQ3AA8.C0575RFQ3AA8 c0575rfq3aa9 = mY3jRJdF33N.zDWsfFRp;
        vVpVRy.f4bPf = mTWLV(context, c0575rfq3aa9.uTIfLNK0, c0575rfq3aa9.q1ORKN, c0575rfq3aa9.uYRSwDm);
    }

    public void gA0EO(View view) {
        U080F u080f = this.dUI84;
        u080f.gmzPK = 0.0f;
        u080f.zYD7SXW6 = 0.0f;
        u080f.n84TFkA9(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.rjljd6i.uTIfLNK0(view);
    }

    public void ivfTYNl(float f10, float[] fArr, int i10) {
        this.qLLw0g[0].zDWsfFRp(dUI84(f10, null), this.rtsRj);
        this.dUI84.uYRSwDm(this.jAM6dcNA, this.rtsRj, fArr, i10);
    }

    public void jAM6dcNA(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float fDUI84 = dUI84(f10, this.mK94T);
        HashMap map = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh = map == null ? null : (gyka8qtx.JQAVH) map.get("translationX");
        HashMap map2 = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh2 = map2 == null ? null : (gyka8qtx.JQAVH) map2.get("translationY");
        HashMap map3 = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh3 = map3 == null ? null : (gyka8qtx.JQAVH) map3.get("rotation");
        HashMap map4 = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh4 = map4 == null ? null : (gyka8qtx.JQAVH) map4.get("scaleX");
        HashMap map5 = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh5 = map5 == null ? null : (gyka8qtx.JQAVH) map5.get("scaleY");
        HashMap map6 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa8 = map6 == null ? null : (lmnzse.RFQ3AA8) map6.get("translationX");
        HashMap map7 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa9 = map7 == null ? null : (lmnzse.RFQ3AA8) map7.get("translationY");
        HashMap map8 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa10 = map8 == null ? null : (lmnzse.RFQ3AA8) map8.get("rotation");
        HashMap map9 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa11 = map9 == null ? null : (lmnzse.RFQ3AA8) map9.get("scaleX");
        HashMap map10 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa12 = map10 != null ? (lmnzse.RFQ3AA8) map10.get("scaleY") : null;
        gyka8qtx.VI3TfJlk vI3TfJlk = new gyka8qtx.VI3TfJlk();
        vI3TfJlk.aXYSYCVY();
        vI3TfJlk.zDWsfFRp(jqavh3, fDUI84);
        vI3TfJlk.oZ7qYn(jqavh, jqavh2, fDUI84);
        vI3TfJlk.osx7Pl0E(jqavh4, jqavh5, fDUI84);
        vI3TfJlk.eLbhX59K(rfq3aa10, fDUI84);
        vI3TfJlk.dUI84(rfq3aa8, rfq3aa9, fDUI84);
        vI3TfJlk.ivfTYNl(rfq3aa11, rfq3aa12, fDUI84);
        gyka8qtx.AAnYcst aAnYcst = this.q1ORKN;
        if (aAnYcst != null) {
            double[] dArr = this.rtsRj;
            if (dArr.length > 0) {
                double d10 = fDUI84;
                aAnYcst.zDWsfFRp(d10, dArr);
                this.q1ORKN.dUI84(d10, this.oyaOvpOs);
                this.dUI84.bsO5Vo(f11, f12, fArr, this.jAM6dcNA, this.oyaOvpOs, this.rtsRj);
            }
            vI3TfJlk.eszJ2B0a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.qLLw0g == null) {
            U080F u080f = this.oZ7qYn;
            float f13 = u080f.xINpNt2d;
            U080F u080f2 = this.dUI84;
            float f14 = f13 - u080f2.xINpNt2d;
            float f15 = u080f.fdmP9GD - u080f2.fdmP9GD;
            float f16 = (u080f.vskcqLTQ - u080f2.vskcqLTQ) + f14;
            float f17 = f15 + (u080f.pz7TsV - u080f2.pz7TsV);
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            vI3TfJlk.aXYSYCVY();
            vI3TfJlk.zDWsfFRp(jqavh3, fDUI84);
            vI3TfJlk.oZ7qYn(jqavh, jqavh2, fDUI84);
            vI3TfJlk.osx7Pl0E(jqavh4, jqavh5, fDUI84);
            vI3TfJlk.eLbhX59K(rfq3aa10, fDUI84);
            vI3TfJlk.dUI84(rfq3aa8, rfq3aa9, fDUI84);
            vI3TfJlk.ivfTYNl(rfq3aa11, rfq3aa12, fDUI84);
            vI3TfJlk.eszJ2B0a(f11, f12, i10, i11, fArr);
            return;
        }
        double dDUI84 = dUI84(fDUI84, this.mK94T);
        this.qLLw0g[0].dUI84(dDUI84, this.oyaOvpOs);
        this.qLLw0g[0].zDWsfFRp(dDUI84, this.rtsRj);
        float f18 = this.mK94T[0];
        while (true) {
            double[] dArr2 = this.oyaOvpOs;
            if (i12 >= dArr2.length) {
                this.dUI84.bsO5Vo(f11, f12, fArr, this.jAM6dcNA, dArr2, this.rtsRj);
                vI3TfJlk.eszJ2B0a(f11, f12, i10, i11, fArr);
                return;
            } else {
                dArr2[i12] = dArr2[i12] * ((double) f18);
                i12++;
            }
        }
    }

    public void jdF33N(int i10) {
        this.fk0tr = i10;
    }

    public void mK94T() {
        this.zDWsfFRp = true;
    }

    public float n84TFkA9() {
        return this.dUI84.fdmP9GD;
    }

    public void nyeBEo(View view) {
        U080F u080f = this.dUI84;
        u080f.gmzPK = 0.0f;
        u080f.zYD7SXW6 = 0.0f;
        this.myMyVU = true;
        u080f.n84TFkA9(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.oZ7qYn.n84TFkA9(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.rjljd6i.uTIfLNK0(view);
        this.zPJpxWz.uTIfLNK0(view);
    }

    public int oZ7qYn() {
        return this.dUI84.ca3iT;
    }

    public float oyaOvpOs() {
        return this.dUI84.xINpNt2d;
    }

    public void q1ORKN(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float fDUI84 = dUI84(f10, this.mK94T);
        gyka8qtx.AAnYcst[] aAnYcstArr = this.qLLw0g;
        int i10 = 0;
        if (aAnYcstArr == null) {
            U080F u080f = this.oZ7qYn;
            float f13 = u080f.xINpNt2d;
            U080F u080f2 = this.dUI84;
            float f14 = f13 - u080f2.xINpNt2d;
            float f15 = u080f.fdmP9GD - u080f2.fdmP9GD;
            float f16 = (u080f.vskcqLTQ - u080f2.vskcqLTQ) + f14;
            float f17 = (u080f.pz7TsV - u080f2.pz7TsV) + f15;
            fArr[0] = (f14 * (1.0f - f11)) + (f16 * f11);
            fArr[1] = (f15 * (1.0f - f12)) + (f17 * f12);
            return;
        }
        double d10 = fDUI84;
        aAnYcstArr[0].dUI84(d10, this.oyaOvpOs);
        this.qLLw0g[0].zDWsfFRp(d10, this.rtsRj);
        float f18 = this.mK94T[0];
        while (true) {
            dArr = this.oyaOvpOs;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f18);
            i10++;
        }
        gyka8qtx.AAnYcst aAnYcst = this.q1ORKN;
        if (aAnYcst == null) {
            this.dUI84.bsO5Vo(f11, f12, fArr, this.jAM6dcNA, dArr, this.rtsRj);
            return;
        }
        double[] dArr2 = this.rtsRj;
        if (dArr2.length > 0) {
            aAnYcst.zDWsfFRp(d10, dArr2);
            this.q1ORKN.dUI84(d10, this.oyaOvpOs);
            this.dUI84.bsO5Vo(f11, f12, fArr, this.jAM6dcNA, this.oyaOvpOs, this.rtsRj);
        }
    }

    public float qLLw0g() {
        return this.rJCQt16;
    }

    public U080F rJCQt16(int i10) {
        return (U080F) this.eImdmIyv.get(i10);
    }

    public void rjljd6i(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.qLLw0g[0].zDWsfFRp(d10, dArr);
        this.qLLw0g[0].dUI84(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.dUI84.qLLw0g(d10, this.jAM6dcNA, dArr, fArr, dArr2, fArr2);
    }

    public final float rtsRj() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d10 = 0.0d;
        double d11 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dEszJ2B0a = f11;
            gyka8qtx.RFQ3AA8 rfq3aa8 = this.dUI84.njNibPNp;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (U080F u080f : this.eImdmIyv) {
                gyka8qtx.RFQ3AA8 rfq3aa9 = u080f.njNibPNp;
                float f14 = f10;
                if (rfq3aa9 != null) {
                    float f15 = u080f.gmzPK;
                    if (f15 < f11) {
                        f13 = f15;
                        rfq3aa8 = rfq3aa9;
                    } else if (Float.isNaN(f12)) {
                        f12 = u080f.gmzPK;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (rfq3aa8 != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dEszJ2B0a = (((float) rfq3aa8.eszJ2B0a((f11 - f13) / f17)) * f17) + f13;
            }
            this.qLLw0g[0].zDWsfFRp(dEszJ2B0a, this.rtsRj);
            int i11 = i10;
            float f18 = fHypot;
            this.dUI84.zPJpxWz(dEszJ2B0a, this.jAM6dcNA, this.rtsRj, fArr, 0);
            fHypot = i11 > 0 ? (float) (((double) f18) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0]))) : f18;
            d10 = fArr[0];
            d11 = fArr[1];
            i10 = i11 + 1;
            f10 = f16;
        }
        return fHypot;
    }

    public final void sMxPLer(U080F u080f) {
        int iBinarySearch = Collections.binarySearch(this.eImdmIyv, u080f);
        if (iBinarySearch == 0) {
            float f10 = u080f.zYD7SXW6;
        }
        this.eImdmIyv.add((-iBinarySearch) - 1, u080f);
    }

    public String toString() {
        return " start: x: " + this.dUI84.xINpNt2d + " y: " + this.dUI84.fdmP9GD + " end: x: " + this.oZ7qYn.xINpNt2d + " y: " + this.oZ7qYn.fdmP9GD;
    }

    public int uTIfLNK0() {
        int iMax = this.dUI84.vo5p9AUA;
        Iterator it2 = this.eImdmIyv.iterator();
        while (it2.hasNext()) {
            iMax = Math.max(iMax, ((U080F) it2.next()).vo5p9AUA);
        }
        return Math.max(iMax, this.oZ7qYn.vo5p9AUA);
    }

    public float uYRSwDm() {
        return this.oZ7qYn.xINpNt2d;
    }

    public void wtGiK9b(Rect rect, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, int i10, int i11) {
        VVpVRy vVpVRy;
        int i12 = rfq3aa8.zDWsfFRp;
        if (i12 != 0) {
            vVpVRy = this;
            vVpVRy.eTQUrp(rect, this.eszJ2B0a, i12, i10, i11);
            rect = vVpVRy.eszJ2B0a;
        } else {
            vVpVRy = this;
        }
        U080F u080f = vVpVRy.oZ7qYn;
        u080f.gmzPK = 1.0f;
        u080f.zYD7SXW6 = 1.0f;
        eImdmIyv(u080f);
        vVpVRy.oZ7qYn.n84TFkA9(rect.left, rect.top, rect.width(), rect.height());
        vVpVRy.oZ7qYn.eszJ2B0a(rfq3aa8.jdF33N(vVpVRy.eLbhX59K));
        vVpVRy.zPJpxWz.q1ORKN(rect, rfq3aa8, i12, vVpVRy.eLbhX59K);
    }

    public float yxejkub() {
        return this.oZ7qYn.fdmP9GD;
    }

    public void z3luKc(lmnzse.N1vNRFSd n1vNRFSd, View view, int i10, int i11, int i12) {
        U080F u080f = this.dUI84;
        u080f.gmzPK = 0.0f;
        u080f.zYD7SXW6 = 0.0f;
        Rect rect = new Rect();
        if (i10 == 1 || i10 == 2) {
            throw null;
        }
        this.dUI84.n84TFkA9(rect.left, rect.top, rect.width(), rect.height());
        throw null;
    }

    public void zDWsfFRp(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / (i11 - 1);
        HashMap map = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh = map == null ? null : (gyka8qtx.JQAVH) map.get("translationX");
        HashMap map2 = this.wtGiK9b;
        gyka8qtx.JQAVH jqavh2 = map2 == null ? null : (gyka8qtx.JQAVH) map2.get("translationY");
        HashMap map3 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa8 = map3 == null ? null : (lmnzse.RFQ3AA8) map3.get("translationX");
        HashMap map4 = this.jdF33N;
        lmnzse.RFQ3AA8 rfq3aa9 = map4 != null ? (lmnzse.RFQ3AA8) map4.get("translationY") : null;
        int i12 = 0;
        while (i12 < i11) {
            float fMin = i12 * f11;
            float f12 = this.yxejkub;
            float f13 = 0.0f;
            if (f12 != f10) {
                float f14 = this.uYRSwDm;
                if (fMin < f14) {
                    fMin = 0.0f;
                }
                if (fMin > f14 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f14) * f12, f10);
                }
            }
            double dEszJ2B0a = fMin;
            gyka8qtx.RFQ3AA8 rfq3aa10 = this.dUI84.njNibPNp;
            float f15 = Float.NaN;
            for (U080F u080f : this.eImdmIyv) {
                gyka8qtx.RFQ3AA8 rfq3aa11 = u080f.njNibPNp;
                if (rfq3aa11 != null) {
                    float f16 = u080f.gmzPK;
                    if (f16 < fMin) {
                        f13 = f16;
                        rfq3aa10 = rfq3aa11;
                    } else if (Float.isNaN(f15)) {
                        f15 = u080f.gmzPK;
                    }
                }
            }
            if (rfq3aa10 != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                float f17 = f15 - f13;
                dEszJ2B0a = (((float) rfq3aa10.eszJ2B0a((fMin - f13) / f17)) * f17) + f13;
            }
            this.qLLw0g[0].zDWsfFRp(dEszJ2B0a, this.rtsRj);
            gyka8qtx.AAnYcst aAnYcst = this.q1ORKN;
            if (aAnYcst != null) {
                double[] dArr = this.rtsRj;
                if (dArr.length > 0) {
                    aAnYcst.zDWsfFRp(dEszJ2B0a, dArr);
                }
            }
            int i13 = i12 * 2;
            this.dUI84.zPJpxWz(dEszJ2B0a, this.jAM6dcNA, this.rtsRj, fArr, i13);
            if (rfq3aa8 != null) {
                fArr[i13] = fArr[i13] + rfq3aa8.eszJ2B0a(fMin);
            } else if (jqavh != null) {
                fArr[i13] = fArr[i13] + jqavh.eszJ2B0a(fMin);
            }
            if (rfq3aa9 != null) {
                int i14 = i13 + 1;
                fArr[i14] = fArr[i14] + rfq3aa9.eszJ2B0a(fMin);
            } else if (jqavh2 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + jqavh2.eszJ2B0a(fMin);
            }
            i12++;
            i11 = i10;
            f10 = 1.0f;
        }
    }

    public float zPJpxWz() {
        return this.mTWLV;
    }

    public void osx7Pl0E(boolean z10) {
        Lx1jI[] lx1jIArr;
        if (!zkhTrzmEWKTQ.jAVibwwqGWQ.equals(etmafb.MY3jR.zDWsfFRp(this.aXYSYCVY)) || (lx1jIArr = this.gA0EO) == null || lx1jIArr.length <= 0) {
            return;
        }
        Lx1jI lx1jI = lx1jIArr[0];
        throw null;
    }
}
