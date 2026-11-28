package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public float[] aXYSYCVY = new float[64];
    public ArrayList eszJ2B0a;

    public static /* synthetic */ ArrayList eLbhX59K(JQAVH jqavh, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        return jqavh.aXYSYCVY(str, arrayList);
    }

    public final ArrayList aXYSYCVY(String str, ArrayList arrayList) {
        int i10;
        char cCharAt;
        int i11;
        int length = str.length();
        int i12 = 0;
        while (i12 < length && Intrinsics.compare((int) str.charAt(i12), 32) <= 0) {
            i12++;
        }
        while (length > i12 && Intrinsics.compare((int) str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i13 = 0;
        while (i12 < length) {
            while (true) {
                i10 = i12 + 1;
                cCharAt = str.charAt(i12);
                int i14 = cCharAt | ' ';
                if ((i14 - 97) * (i14 - 122) <= 0 && i14 != 101) {
                    break;
                }
                if (i10 >= length) {
                    cCharAt = 0;
                    break;
                }
                i12 = i10;
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i13 = 0;
                    while (true) {
                        if (i10 >= length || Intrinsics.compare((int) str.charAt(i10), 32) > 0) {
                            long jEszJ2B0a = AAnYcst.eszJ2B0a(str, i10, length);
                            i11 = (int) (jEszJ2B0a >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jEszJ2B0a & 4294967295L));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = this.aXYSYCVY;
                                int i15 = i13 + 1;
                                fArr[i13] = fIntBitsToFloat;
                                if (i15 >= fArr.length) {
                                    float[] fArr2 = new float[i15 * 2];
                                    this.aXYSYCVY = fArr2;
                                    ArraysKt.copyInto(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i13 = i15;
                            }
                            while (i11 < length && str.charAt(i11) == ',') {
                                i11++;
                            }
                            if (i11 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i10 = i11;
                        } else {
                            i10++;
                        }
                    }
                    i10 = i11;
                }
                HicDZW.eszJ2B0a(cCharAt, arrayList, this.aXYSYCVY, i13);
            }
            i12 = i10;
        }
        return arrayList;
    }

    public final JQAVH eszJ2B0a(String str) {
        ArrayList arrayList = this.eszJ2B0a;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.eszJ2B0a = arrayList;
        } else {
            arrayList.clear();
        }
        aXYSYCVY(str, arrayList);
        return this;
    }

    public final List zDWsfFRp() {
        ArrayList arrayList = this.eszJ2B0a;
        return arrayList != null ? arrayList : CollectionsKt.emptyList();
    }
}
