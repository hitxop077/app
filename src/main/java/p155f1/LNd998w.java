package p155f1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final List aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public LNd998w(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        ArrayList arrayList = new ArrayList();
        this.aXYSYCVY = arrayList;
        arrayList.add(new AAnYcst(mY3jR, new int[]{1}));
    }

    public void aXYSYCVY(int[] iArr, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i10;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        AAnYcst aAnYcstEszJ2B0a = eszJ2B0a(i10);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrIvfTYNl = new AAnYcst(this.eszJ2B0a, iArr2).zPJpxWz(i10, 1).aXYSYCVY(aAnYcstEszJ2B0a)[1].ivfTYNl();
        int length2 = i10 - iArrIvfTYNl.length;
        for (int i11 = 0; i11 < length2; i11++) {
            iArr[length + i11] = 0;
        }
        System.arraycopy(iArrIvfTYNl, 0, iArr, length + length2, iArrIvfTYNl.length);
    }

    public final AAnYcst eszJ2B0a(int i10) {
        if (i10 >= this.aXYSYCVY.size()) {
            List list = this.aXYSYCVY;
            AAnYcst aAnYcstRjljd6i = (AAnYcst) list.get(list.size() - 1);
            for (int size = this.aXYSYCVY.size(); size <= i10; size++) {
                MY3jR mY3jR = this.eszJ2B0a;
                aAnYcstRjljd6i = aAnYcstRjljd6i.rjljd6i(new AAnYcst(mY3jR, new int[]{1, mY3jR.eLbhX59K((size - 1) + mY3jR.zDWsfFRp())}));
                this.aXYSYCVY.add(aAnYcstRjljd6i);
            }
        }
        return (AAnYcst) this.aXYSYCVY.get(i10);
    }
}
