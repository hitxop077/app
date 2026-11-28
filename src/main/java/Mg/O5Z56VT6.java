package Mg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class O5Z56VT6 {
    public NUIvmoc aXYSYCVY;
    public final int eszJ2B0a;

    public O5Z56VT6(int i10, NUIvmoc item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = item;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return this.eszJ2B0a == o5z56vt6.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, o5z56vt6.aXYSYCVY);
    }

    public final NUIvmoc eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "UTHDetailsBottomSheetModel(type=" + this.eszJ2B0a + ", item=" + this.aXYSYCVY + ")";
    }
}
