package p596tg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public final int aXYSYCVY(W7Cnq5 record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (record.oZ7qYn()) {
            return record.ivfTYNl();
        }
        return 20;
    }

    public final int eszJ2B0a(W7Cnq5 record) {
        Intrinsics.checkNotNullParameter(record, "record");
        int iIvfTYNl = record.ivfTYNl();
        if (record.osx7Pl0E().length == 0) {
            return iIvfTYNl;
        }
        int length = record.osx7Pl0E().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArrAXYSYCVY = record.aXYSYCVY();
            int i12 = (i10 < 0 || i10 >= iArrAXYSYCVY.length) ? 0 : iArrAXYSYCVY[i10];
            if (i12 == 1) {
                i11 += 3;
            }
            if (i12 == 2 || i12 == 3) {
                i11++;
            }
            i10++;
        }
        return iIvfTYNl + i11;
    }
}
