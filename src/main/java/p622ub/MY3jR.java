package p622ub;

import java.util.Arrays;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements Comparable {
    public static final char[] xINpNt2d;
    public final byte[] njNibPNp;
    public int vo5p9AUA;
    public static final C2279MY3jR gmzPK = new C2279MY3jR(null);
    public static final MY3jR zYD7SXW6 = new MY3jR(new byte[0], null);

    /* JADX INFO: renamed from: ub.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2279MY3jR {
        public /* synthetic */ C2279MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY(byte[] byteArray) {
            Intrinsics.checkNotNullParameter(byteArray, "byteArray");
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new MY3jR(byteArray, defaultConstructorMarker, defaultConstructorMarker);
        }

        public final MY3jR eszJ2B0a() {
            return MY3jR.zYD7SXW6;
        }

        public C2279MY3jR() {
        }
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        xINpNt2d = charArray;
    }

    public /* synthetic */ MY3jR(byte[] bArr, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, obj);
    }

    public static /* synthetic */ MY3jR qLLw0g(MY3jR mY3jR, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = mY3jR.rjljd6i();
        }
        return mY3jR.zPJpxWz(i10, i11);
    }

    public final byte dUI84(int i10) {
        if (i10 >= 0 && i10 < rjljd6i()) {
            return this.njNibPNp[i10];
        }
        throw new IndexOutOfBoundsException("index (" + i10 + ") is out of byte string bounds: [0.." + rjljd6i() + ')');
    }

    public boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || MY3jR.class != obj.getClass()) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        byte[] bArr = mY3jR.njNibPNp;
        int length = bArr.length;
        byte[] bArr2 = this.njNibPNp;
        if (length != bArr2.length) {
            return false;
        }
        int i11 = mY3jR.vo5p9AUA;
        if (i11 == 0 || (i10 = this.vo5p9AUA) == 0 || i11 == i10) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.vo5p9AUA;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.njNibPNp);
        this.vo5p9AUA = iHashCode;
        return iHashCode;
    }

    public final byte[] oZ7qYn() {
        return this.njNibPNp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY3jR other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other == this) {
            return 0;
        }
        byte[] bArr = this.njNibPNp;
        byte[] bArr2 = other.njNibPNp;
        int iMin = Math.min(rjljd6i(), other.rjljd6i());
        for (int i10 = 0; i10 < iMin; i10++) {
            int iCompare = Intrinsics.compare(UByte.m447constructorimpl(bArr[i10]) & UByte.MAX_VALUE, UByte.m447constructorimpl(bArr2[i10]) & UByte.MAX_VALUE);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Intrinsics.compare(rjljd6i(), other.rjljd6i());
    }

    public final int rjljd6i() {
        return this.njNibPNp.length;
    }

    public String toString() {
        if (RFQ3AA8.eLbhX59K(this)) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(rjljd6i());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22 + (rjljd6i() * 2));
        sb2.append("ByteString(size=");
        sb2.append(strValueOf);
        sb2.append(" hex=");
        byte[] bArr = this.njNibPNp;
        int iRjljd6i = rjljd6i();
        for (int i10 = 0; i10 < iRjljd6i; i10++) {
            byte b10 = bArr[i10];
            char[] cArr = xINpNt2d;
            sb2.append(cArr[(b10 >>> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        sb2.append(')');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final MY3jR zPJpxWz(int i10, int i11) {
        return i10 == i11 ? zYD7SXW6 : new MY3jR(this.njNibPNp, i10, i11);
    }

    public MY3jR(byte[] bArr, Object obj) {
        this.njNibPNp = bArr;
    }

    public /* synthetic */ MY3jR(byte[] bArr, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? bArr.length : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(byte[] data, int i10, int i11) {
        this(ArraysKt.copyOfRange(data, i10, i11), null);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
