package androidx.collection;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public int aXYSYCVY;
    public int[] eszJ2B0a;

    public /* synthetic */ VVpVRy(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ String ivfTYNl(VVpVRy vVpVRy, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = p497q7.SFMiYa.ELLIPSIZE;
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return vVpVRy.zDWsfFRp(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof VVpVRy) {
            VVpVRy vVpVRy = (VVpVRy) obj;
            int i10 = vVpVRy.aXYSYCVY;
            int i11 = this.aXYSYCVY;
            if (i10 == i11) {
                int[] iArr = this.eszJ2B0a;
                int[] iArr2 = vVpVRy.eszJ2B0a;
                IntRange intRangeUntil = RangesKt.until(0, i11);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (iArr[first] == iArr2[first]) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    public final int eszJ2B0a(int i10) {
        if (i10 >= 0 && i10 < this.aXYSYCVY) {
            return this.eszJ2B0a[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i10);
        sb2.append(" must be in 0..");
        sb2.append(this.aXYSYCVY - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public int hashCode() {
        int[] iArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Integer.hashCode(iArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final int osx7Pl0E() {
        if (eLbhX59K()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.eszJ2B0a[this.aXYSYCVY - 1];
    }

    public String toString() {
        return ivfTYNl(this, null, "[", "]", 0, null, 25, null);
    }

    public final String zDWsfFRp(CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        int[] iArr = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i12 == i10) {
                sb2.append(truncated);
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i12 != 0) {
                sb2.append(separator);
            }
            sb2.append(i13);
        }
        sb2.append(postfix);
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public VVpVRy(int i10) {
        this.eszJ2B0a = i10 == 0 ? NUIvmoc.eszJ2B0a() : new int[i10];
    }
}
