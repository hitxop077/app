package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PI2oT3rO {
    public final List eszJ2B0a;

    public PI2oT3rO(List list) {
        this.eszJ2B0a = list;
    }

    public final boolean aXYSYCVY() {
        return !this.eszJ2B0a.isEmpty();
    }

    public final int eLbhX59K() {
        return ((Number) CollectionsKt.first(this.eszJ2B0a)).intValue();
    }

    public final void eszJ2B0a(int i10) {
        if (!this.eszJ2B0a.isEmpty()) {
            if (((Number) this.eszJ2B0a.get(0)).intValue() == i10) {
                return;
            }
            List list = this.eszJ2B0a;
            if (((Number) list.get(list.size() - 1)).intValue() == i10) {
                return;
            }
        }
        int size = this.eszJ2B0a.size();
        this.eszJ2B0a.add(Integer.valueOf(i10));
        while (size > 0) {
            int i11 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) this.eszJ2B0a.get(i11)).intValue();
            if (i10 <= iIntValue) {
                break;
            }
            this.eszJ2B0a.set(size, Integer.valueOf(iIntValue));
            size = i11;
        }
        this.eszJ2B0a.set(size, Integer.valueOf(i10));
    }

    public final int zDWsfFRp() {
        int iIntValue;
        if (!(this.eszJ2B0a.size() > 0)) {
            Gyx10a.rtsRj("Set is empty");
        }
        int iIntValue2 = ((Number) this.eszJ2B0a.get(0)).intValue();
        while (!this.eszJ2B0a.isEmpty() && ((Number) this.eszJ2B0a.get(0)).intValue() == iIntValue2) {
            List list = this.eszJ2B0a;
            list.set(0, CollectionsKt.last(list));
            List list2 = this.eszJ2B0a;
            list2.remove(list2.size() - 1);
            int size = this.eszJ2B0a.size();
            int size2 = this.eszJ2B0a.size() >>> 1;
            int i10 = 0;
            while (i10 < size2) {
                int iIntValue3 = ((Number) this.eszJ2B0a.get(i10)).intValue();
                int i11 = (i10 + 1) * 2;
                int i12 = i11 - 1;
                int iIntValue4 = ((Number) this.eszJ2B0a.get(i12)).intValue();
                if (i11 < size && (iIntValue = ((Number) this.eszJ2B0a.get(i11)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    this.eszJ2B0a.set(i10, Integer.valueOf(iIntValue));
                    this.eszJ2B0a.set(i11, Integer.valueOf(iIntValue3));
                    i10 = i11;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    this.eszJ2B0a.set(i10, Integer.valueOf(iIntValue4));
                    this.eszJ2B0a.set(i12, Integer.valueOf(iIntValue3));
                    i10 = i12;
                }
            }
        }
        return iIntValue2;
    }

    public /* synthetic */ PI2oT3rO(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }
}
