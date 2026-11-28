package p500qb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements Comparable {
    public final int njNibPNp;
    public final int vo5p9AUA;

    public MY3jR(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Digits must be non-negative, but was " + i11).toString());
    }

    public boolean equals(Object obj) {
        return (obj instanceof MY3jR) && compareTo((MY3jR) obj) == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY3jR other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(this.vo5p9AUA, other.vo5p9AUA);
        return Intrinsics.compare(osx7Pl0E(iMax), other.osx7Pl0E(iMax));
    }

    public int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final int osx7Pl0E(int i10) {
        int i11 = this.vo5p9AUA;
        if (i10 == i11) {
            return this.njNibPNp;
        }
        return i10 > i11 ? this.njNibPNp * LNd998w.aXYSYCVY()[i10 - this.vo5p9AUA] : this.njNibPNp / LNd998w.aXYSYCVY()[this.vo5p9AUA - i10];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = LNd998w.aXYSYCVY()[this.vo5p9AUA];
        sb2.append(this.njNibPNp / i10);
        sb2.append('.');
        sb2.append(StringsKt.removePrefix(String.valueOf(i10 + (this.njNibPNp % i10)), (CharSequence) "1"));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
