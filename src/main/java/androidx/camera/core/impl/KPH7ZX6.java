package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KPH7ZX6 {
    public final List eszJ2B0a;

    public KPH7ZX6() {
        this.eszJ2B0a = new ArrayList();
    }

    public static void aXYSYCVY(List list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    aXYSYCVY(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    public final List eLbhX59K(int i10) {
        ArrayList arrayList = new ArrayList();
        aXYSYCVY(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean eszJ2B0a(S9Hj6Bxi s9Hj6Bxi) {
        return this.eszJ2B0a.add(s9Hj6Bxi);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[RETURN] */
    public List zDWsfFRp(List list) {
        int i10;
        boolean zZPJpxWz;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.eszJ2B0a.size()) {
            return null;
        }
        List listELbhX59K = eLbhX59K(this.eszJ2B0a.size());
        S9Hj6Bxi[] s9Hj6BxiArr = new S9Hj6Bxi[list.size()];
        Iterator it2 = listELbhX59K.iterator();
        do {
            i10 = 0;
            if (it2.hasNext()) {
                int[] iArr = (int[]) it2.next();
                zZPJpxWz = true;
                while (i10 < this.eszJ2B0a.size()) {
                    if (iArr[i10] < list.size()) {
                        zZPJpxWz &= ((S9Hj6Bxi) this.eszJ2B0a.get(i10)).zPJpxWz((S9Hj6Bxi) list.get(iArr[i10]));
                        if (!zZPJpxWz) {
                            break;
                        }
                        s9Hj6BxiArr[iArr[i10]] = (S9Hj6Bxi) this.eszJ2B0a.get(i10);
                    }
                    i10++;
                }
            }
            if (i10 != 0) {
                return Arrays.asList(s9Hj6BxiArr);
            }
            return null;
        } while (!zZPJpxWz);
        i10 = 1;
        if (i10 != 0) {
            return Arrays.asList(s9Hj6BxiArr);
        }
        return null;
    }

    public KPH7ZX6(S9Hj6Bxi... s9Hj6BxiArr) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a = arrayList;
        Collections.addAll(arrayList, s9Hj6BxiArr);
    }
}
