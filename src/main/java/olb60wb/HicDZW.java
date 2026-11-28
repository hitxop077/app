package olb60wb;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW implements Comparable {
    public static int lw3QOa = 1;
    public float fdmP9GD;
    public MY3jR i2VlO;
    public boolean njNibPNp;
    public String vo5p9AUA;
    public int gmzPK = -1;
    public int zYD7SXW6 = -1;
    public int xINpNt2d = 0;
    public boolean vskcqLTQ = false;
    public float[] pz7TsV = new float[9];
    public float[] dNE3s = new float[9];
    public AAnYcst[] zigsCJW = new AAnYcst[16];
    public int ca3iT = 0;
    public int bBHqyf = 0;
    public boolean xnFvJEz = false;
    public int cOkM2 = -1;
    public float sRtu3PUY = 0.0f;
    public HashSet ytgMq = null;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public HicDZW(MY3jR mY3jR, String str) {
        this.i2VlO = mY3jR;
    }

    public static void dUI84() {
        lw3QOa++;
    }

    public final void eszJ2B0a(AAnYcst aAnYcst) {
        int i10 = 0;
        while (true) {
            int i11 = this.ca3iT;
            if (i10 >= i11) {
                AAnYcst[] aAnYcstArr = this.zigsCJW;
                if (i11 >= aAnYcstArr.length) {
                    this.zigsCJW = (AAnYcst[]) Arrays.copyOf(aAnYcstArr, aAnYcstArr.length * 2);
                }
                AAnYcst[] aAnYcstArr2 = this.zigsCJW;
                int i12 = this.ca3iT;
                aAnYcstArr2[i12] = aAnYcst;
                this.ca3iT = i12 + 1;
                return;
            }
            if (this.zigsCJW[i10] == aAnYcst) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void oZ7qYn(AAnYcst aAnYcst) {
        int i10 = this.ca3iT;
        int i11 = 0;
        while (i11 < i10) {
            if (this.zigsCJW[i11] == aAnYcst) {
                while (i11 < i10 - 1) {
                    AAnYcst[] aAnYcstArr = this.zigsCJW;
                    int i12 = i11 + 1;
                    aAnYcstArr[i11] = aAnYcstArr[i12];
                    i11 = i12;
                }
                this.ca3iT--;
                return;
            }
            i11++;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int compareTo(HicDZW hicDZW) {
        return this.gmzPK - hicDZW.gmzPK;
    }

    public final void q1ORKN(LNd998w lNd998w, AAnYcst aAnYcst) {
        int i10 = this.ca3iT;
        for (int i11 = 0; i11 < i10; i11++) {
            this.zigsCJW[i11].nyeBEo(lNd998w, aAnYcst, false);
        }
        this.ca3iT = 0;
    }

    public void qLLw0g(MY3jR mY3jR, String str) {
        this.i2VlO = mY3jR;
    }

    public void rjljd6i() {
        this.vo5p9AUA = null;
        this.i2VlO = MY3jR.UNKNOWN;
        this.xINpNt2d = 0;
        this.gmzPK = -1;
        this.zYD7SXW6 = -1;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = false;
        this.xnFvJEz = false;
        this.cOkM2 = -1;
        this.sRtu3PUY = 0.0f;
        int i10 = this.ca3iT;
        for (int i11 = 0; i11 < i10; i11++) {
            this.zigsCJW[i11] = null;
        }
        this.ca3iT = 0;
        this.bBHqyf = 0;
        this.njNibPNp = false;
        Arrays.fill(this.dNE3s, 0.0f);
    }

    public String toString() {
        if (this.vo5p9AUA != null) {
            return "" + this.vo5p9AUA;
        }
        return "" + this.gmzPK;
    }

    public void zPJpxWz(LNd998w lNd998w, float f10) {
        this.fdmP9GD = f10;
        this.vskcqLTQ = true;
        this.xnFvJEz = false;
        this.cOkM2 = -1;
        this.sRtu3PUY = 0.0f;
        int i10 = this.ca3iT;
        this.zYD7SXW6 = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.zigsCJW[i11].eTQUrp(lNd998w, this, false);
        }
        this.ca3iT = 0;
    }
}
