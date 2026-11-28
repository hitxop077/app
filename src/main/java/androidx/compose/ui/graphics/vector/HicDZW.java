package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final void aXYSYCVY(List list, float[] fArr, int i10) {
        int i11 = i10 - 2;
        if (i11 >= 0) {
            list.add(new GU39Hcg.XbU7b(fArr[0], fArr[1]));
            for (int i12 = 2; i12 <= i11; i12 += 2) {
                list.add(new GU39Hcg.N1vNRFSd(fArr[i12], fArr[i12 + 1]));
            }
        }
    }

    public static final void eLbhX59K(List list, float[] fArr, int i10) {
        int i11 = i10 - 2;
        if (i11 >= 0) {
            list.add(new GU39Hcg.SFMiYa(fArr[0], fArr[1]));
            for (int i12 = 2; i12 <= i11; i12 += 2) {
                list.add(new GU39Hcg.VVpVRy(fArr[i12], fArr[i12 + 1]));
            }
        }
    }

    public static final void eszJ2B0a(char c10, ArrayList arrayList, float[] fArr, int i10) {
        if (c10 == 'z' || c10 == 'Z') {
            arrayList.add(GU39Hcg.AAnYcst.eLbhX59K);
            return;
        }
        if (c10 == 'm') {
            eLbhX59K(arrayList, fArr, i10);
            return;
        }
        if (c10 == 'M') {
            aXYSYCVY(arrayList, fArr, i10);
            return;
        }
        int i11 = 0;
        if (c10 == 'l') {
            int i12 = i10 - 2;
            while (i11 <= i12) {
                arrayList.add(new GU39Hcg.VVpVRy(fArr[i11], fArr[i11 + 1]));
                i11 += 2;
            }
            return;
        }
        if (c10 == 'L') {
            int i13 = i10 - 2;
            while (i11 <= i13) {
                arrayList.add(new GU39Hcg.N1vNRFSd(fArr[i11], fArr[i11 + 1]));
                i11 += 2;
            }
            return;
        }
        if (c10 == 'h') {
            int i14 = i10 - 1;
            while (i11 <= i14) {
                arrayList.add(new GU39Hcg.Bv3FS(fArr[i11]));
                i11++;
            }
            return;
        }
        if (c10 == 'H') {
            int i15 = i10 - 1;
            while (i11 <= i15) {
                arrayList.add(new GU39Hcg.LNd998w(fArr[i11]));
                i11++;
            }
            return;
        }
        if (c10 == 'v') {
            int i16 = i10 - 1;
            while (i11 <= i16) {
                arrayList.add(new GU39Hcg.NUIvmoc(fArr[i11]));
                i11++;
            }
            return;
        }
        if (c10 == 'V') {
            int i17 = i10 - 1;
            while (i11 <= i17) {
                arrayList.add(new GU39Hcg.O5Z56VT6(fArr[i11]));
                i11++;
            }
            return;
        }
        if (c10 == 'c') {
            int i18 = i10 - 6;
            while (i11 <= i18) {
                arrayList.add(new GU39Hcg.Lx1jI(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5]));
                i11 += 6;
            }
            return;
        }
        if (c10 == 'C') {
            int i19 = i10 - 6;
            while (i11 <= i19) {
                arrayList.add(new GU39Hcg.RFQ3AA8(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5]));
                i11 += 6;
            }
            return;
        }
        if (c10 == 's') {
            int i20 = i10 - 4;
            while (i11 <= i20) {
                arrayList.add(new GU39Hcg.VI3TfJlk(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                i11 += 4;
            }
            return;
        }
        if (c10 == 'S') {
            int i21 = i10 - 4;
            while (i11 <= i21) {
                arrayList.add(new GU39Hcg.C0511GU39Hcg(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                i11 += 4;
            }
            return;
        }
        if (c10 == 'q') {
            int i22 = i10 - 4;
            while (i11 <= i22) {
                arrayList.add(new GU39Hcg.U080F(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                i11 += 4;
            }
            return;
        }
        if (c10 == 'Q') {
            int i23 = i10 - 4;
            while (i11 <= i23) {
                arrayList.add(new GU39Hcg.W7Cnq5(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                i11 += 4;
            }
            return;
        }
        if (c10 == 't') {
            int i24 = i10 - 2;
            while (i11 <= i24) {
                arrayList.add(new GU39Hcg.Gyx10a(fArr[i11], fArr[i11 + 1]));
                i11 += 2;
            }
            return;
        }
        if (c10 == 'T') {
            int i25 = i10 - 2;
            while (i11 <= i25) {
                arrayList.add(new GU39Hcg.HicDZW(fArr[i11], fArr[i11 + 1]));
                i11 += 2;
            }
            return;
        }
        if (c10 == 'a') {
            int i26 = i10 - 7;
            for (int i27 = 0; i27 <= i26; i27 += 7) {
                arrayList.add(new GU39Hcg.JQAVH(fArr[i27], fArr[i27 + 1], fArr[i27 + 2], Float.compare(fArr[i27 + 3], 0.0f) != 0, Float.compare(fArr[i27 + 4], 0.0f) != 0, fArr[i27 + 5], fArr[i27 + 6]));
            }
            return;
        }
        if (c10 != 'A') {
            throw new IllegalArgumentException("Unknown command for: " + c10);
        }
        int i28 = i10 - 7;
        for (int i29 = 0; i29 <= i28; i29 += 7) {
            arrayList.add(new GU39Hcg.MY3jR(fArr[i29], fArr[i29 + 1], fArr[i29 + 2], Float.compare(fArr[i29 + 3], 0.0f) != 0, Float.compare(fArr[i29 + 4], 0.0f) != 0, fArr[i29 + 5], fArr[i29 + 6]));
        }
    }
}
