package ohz1s7;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public int oZ7qYn;
    public int osx7Pl0E;
    public float yxejkub;
    public String eszJ2B0a = "";
    public String aXYSYCVY = "";
    public Set eLbhX59K = Collections.EMPTY_SET;
    public String zDWsfFRp = "";
    public String ivfTYNl = null;
    public boolean dUI84 = false;
    public boolean rjljd6i = false;
    public int zPJpxWz = -1;
    public int qLLw0g = -1;
    public int q1ORKN = -1;
    public int uTIfLNK0 = -1;
    public int uYRSwDm = -1;
    public int mTWLV = -1;
    public boolean rJCQt16 = false;

    public static int nyeBEo(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public boolean aXYSYCVY() {
        return this.rJCQt16;
    }

    public LNd998w bsO5Vo(int i10) {
        this.mTWLV = i10;
        return this;
    }

    public void c1pvtY(String str) {
        this.eszJ2B0a = str;
    }

    public int dUI84() {
        return this.mTWLV;
    }

    public void eImdmIyv(String str) {
        this.aXYSYCVY = str;
    }

    public int eLbhX59K() {
        if (this.dUI84) {
            return this.osx7Pl0E;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public LNd998w eTQUrp(boolean z10) {
        this.qLLw0g = z10 ? 1 : 0;
        return this;
    }

    public int eszJ2B0a() {
        if (this.rjljd6i) {
            return this.oZ7qYn;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public float ivfTYNl() {
        return this.yxejkub;
    }

    public LNd998w jAM6dcNA(String str) {
        this.ivfTYNl = str == null ? null : com.google.common.base.RFQ3AA8.ivfTYNl(str);
        return this;
    }

    public void mK94T(String str) {
        this.zDWsfFRp = str;
    }

    public LNd998w mTWLV(boolean z10) {
        this.rJCQt16 = z10;
        return this;
    }

    public LNd998w n84TFkA9(boolean z10) {
        this.uTIfLNK0 = z10 ? 1 : 0;
        return this;
    }

    public int oZ7qYn(String str, String str2, Set set, String str3) {
        if (this.eszJ2B0a.isEmpty() && this.aXYSYCVY.isEmpty() && this.eLbhX59K.isEmpty() && this.zDWsfFRp.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iNyeBEo = nyeBEo(nyeBEo(nyeBEo(0, this.eszJ2B0a, str, 1073741824), this.aXYSYCVY, str2, 2), this.zDWsfFRp, str3, 4);
        if (iNyeBEo == -1 || !set.containsAll(this.eLbhX59K)) {
            return 0;
        }
        return iNyeBEo + (this.eLbhX59K.size() * 4);
    }

    public int osx7Pl0E() {
        return this.uYRSwDm;
    }

    public LNd998w oyaOvpOs(int i10) {
        this.uYRSwDm = i10;
        return this;
    }

    public boolean q1ORKN() {
        return this.zPJpxWz == 1;
    }

    public boolean qLLw0g() {
        return this.dUI84;
    }

    public LNd998w rJCQt16(int i10) {
        this.osx7Pl0E = i10;
        this.dUI84 = true;
        return this;
    }

    public int rjljd6i() {
        int i10 = this.q1ORKN;
        if (i10 == -1 && this.uTIfLNK0 == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.uTIfLNK0 == 1 ? 2 : 0);
    }

    public LNd998w rtsRj(float f10) {
        this.yxejkub = f10;
        return this;
    }

    public void sMxPLer(String[] strArr) {
        this.eLbhX59K = new HashSet(Arrays.asList(strArr));
    }

    public boolean uTIfLNK0() {
        return this.qLLw0g == 1;
    }

    public LNd998w uYRSwDm(int i10) {
        this.oZ7qYn = i10;
        this.rjljd6i = true;
        return this;
    }

    public LNd998w yxejkub(boolean z10) {
        this.q1ORKN = z10 ? 1 : 0;
        return this;
    }

    public String zDWsfFRp() {
        return this.ivfTYNl;
    }

    public boolean zPJpxWz() {
        return this.rjljd6i;
    }
}
