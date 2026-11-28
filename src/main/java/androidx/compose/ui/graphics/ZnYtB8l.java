package androidx.compose.ui.graphics;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZnYtB8l {
    public static final Shader aXYSYCVY(long j10, float f10, List list, List list2, int i10) {
        dUI84(list, list2);
        int iZDWsfFRp = zDWsfFRp(list);
        return new RadialGradient(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), f10, ivfTYNl(list, iZDWsfFRp), osx7Pl0E(list2, list, iZDWsfFRp), DrXCNOo9.eszJ2B0a(i10));
    }

    public static final void dUI84(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    public static final Shader eLbhX59K(long j10, List list, List list2) {
        dUI84(list, list2);
        int iZDWsfFRp = zDWsfFRp(list);
        return new SweepGradient(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), ivfTYNl(list, iZDWsfFRp), osx7Pl0E(list2, list, iZDWsfFRp));
    }

    public static final Shader eszJ2B0a(long j10, long j11, List list, List list2, int i10) {
        dUI84(list, list2);
        int iZDWsfFRp = zDWsfFRp(list);
        return new LinearGradient(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10), fu36n3.W7Cnq5.uTIfLNK0(j11), fu36n3.W7Cnq5.uYRSwDm(j11), ivfTYNl(list, iZDWsfFRp), osx7Pl0E(list2, list, iZDWsfFRp), DrXCNOo9.eszJ2B0a(i10));
    }

    public static final int[] ivfTYNl(List list, int i10) {
        int i11;
        int i12 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i12 < size) {
                iArr[i12] = IvVqPzQ.qLLw0g(((ANa7XE) list.get(i12)).sMxPLer());
                i12++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i10];
        int lastIndex = CollectionsKt.getLastIndex(list);
        int size2 = list.size();
        int i13 = 0;
        while (i12 < size2) {
            long jSMxPLer = ((ANa7XE) list.get(i12)).sMxPLer();
            if (ANa7XE.mTWLV(jSMxPLer) == 0.0f) {
                if (i12 == 0) {
                    i11 = i13 + 1;
                    iArr2[i13] = IvVqPzQ.qLLw0g(ANa7XE.uTIfLNK0(((ANa7XE) list.get(1)).sMxPLer(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i12 == lastIndex) {
                    i11 = i13 + 1;
                    iArr2[i13] = IvVqPzQ.qLLw0g(ANa7XE.uTIfLNK0(((ANa7XE) list.get(i12 - 1)).sMxPLer(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i14 = i13 + 1;
                    iArr2[i13] = IvVqPzQ.qLLw0g(ANa7XE.uTIfLNK0(((ANa7XE) list.get(i12 - 1)).sMxPLer(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i13 += 2;
                    iArr2[i14] = IvVqPzQ.qLLw0g(ANa7XE.uTIfLNK0(((ANa7XE) list.get(i12 + 1)).sMxPLer(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                i13 = i11;
            } else {
                iArr2[i13] = IvVqPzQ.qLLw0g(jSMxPLer);
                i13++;
            }
            i12++;
        }
        return iArr2;
    }

    public static final float[] osx7Pl0E(List list, List list2, int i10) {
        if (i10 == 0) {
            if (list != null) {
                return CollectionsKt.toFloatArray(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i10];
        fArr[0] = list != null ? ((Number) list.get(0)).floatValue() : 0.0f;
        int lastIndex = CollectionsKt.getLastIndex(list2);
        int i11 = 1;
        for (int i12 = 1; i12 < lastIndex; i12++) {
            long jSMxPLer = ((ANa7XE) list2.get(i12)).sMxPLer();
            float fFloatValue = list != null ? ((Number) list.get(i12)).floatValue() : i12 / CollectionsKt.getLastIndex(list2);
            int i13 = i11 + 1;
            fArr[i11] = fFloatValue;
            if (ANa7XE.mTWLV(jSMxPLer) == 0.0f) {
                i11 += 2;
                fArr[i13] = fFloatValue;
            } else {
                i11 = i13;
            }
        }
        fArr[i11] = list != null ? ((Number) list.get(CollectionsKt.getLastIndex(list2))).floatValue() : 1.0f;
        return fArr;
    }

    public static final int zDWsfFRp(List list) {
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int lastIndex = CollectionsKt.getLastIndex(list);
        for (int i11 = 1; i11 < lastIndex; i11++) {
            if (ANa7XE.mTWLV(((ANa7XE) list.get(i11)).sMxPLer()) == 0.0f) {
                i10++;
            }
        }
        return i10;
    }
}
