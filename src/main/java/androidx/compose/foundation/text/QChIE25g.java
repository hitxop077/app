package androidx.compose.foundation.text;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static final UjGBKKw aXYSYCVY(UjGBKKw ujGBKKw, androidx.compose.ui.text.LNd998w lNd998w, androidx.compose.ui.text.ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z10, int i10, int i11, int i12, List list) {
        boolean z11;
        int i13;
        int i14;
        int i15;
        List list2;
        if (Intrinsics.areEqual(ujGBKKw.qLLw0g(), lNd998w) && Intrinsics.areEqual(ujGBKKw.zPJpxWz(), zTkvew3)) {
            z11 = z10;
            if (ujGBKKw.rjljd6i() == z11) {
                i13 = i10;
                if (androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(ujGBKKw.dUI84(), i13)) {
                    i14 = i11;
                    if (ujGBKKw.zDWsfFRp() == i14) {
                        i15 = i12;
                        if (ujGBKKw.ivfTYNl() == i15 && Intrinsics.areEqual(ujGBKKw.eszJ2B0a(), lNd998w2)) {
                            list2 = list;
                            if (Intrinsics.areEqual(ujGBKKw.oZ7qYn(), list2)) {
                                aAnYcst = aAnYcst;
                                if (ujGBKKw.aXYSYCVY() == aAnYcst) {
                                    return ujGBKKw;
                                }
                            } else {
                                aAnYcst = aAnYcst;
                            }
                        } else {
                            aAnYcst = aAnYcst;
                            list2 = list;
                        }
                    } else {
                        aAnYcst = aAnYcst;
                        i15 = i12;
                        list2 = list;
                    }
                } else {
                    aAnYcst = aAnYcst;
                    i14 = i11;
                    i15 = i12;
                    list2 = list;
                }
            }
            return new UjGBKKw(lNd998w, zTkvew3, i14, i15, z11, i13, lNd998w2, aAnYcst, list2, null);
        }
        z11 = z10;
        i13 = i10;
        i14 = i11;
        i15 = i12;
        list2 = list;
        return new UjGBKKw(lNd998w, zTkvew3, i14, i15, z11, i13, lNd998w2, aAnYcst, list2, null);
    }

    public static /* synthetic */ UjGBKKw eLbhX59K(UjGBKKw ujGBKKw, androidx.compose.ui.text.LNd998w lNd998w, androidx.compose.ui.text.ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z10, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        if ((i13 & 64) != 0) {
            i10 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
        }
        if ((i13 & 128) != 0) {
            i11 = IntCompanionObject.MAX_VALUE;
        }
        if ((i13 & 256) != 0) {
            i12 = 1;
        }
        return aXYSYCVY(ujGBKKw, lNd998w, zTkvew3, lNd998w2, aAnYcst, z10, i10, i11, i12, list);
    }

    public static final int eszJ2B0a(float f10) {
        return Math.round((float) Math.ceil(f10));
    }
}
