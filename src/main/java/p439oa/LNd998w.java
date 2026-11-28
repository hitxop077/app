package p439oa;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p738ya.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements CharSequence, Appendable {
    public int fdmP9GD;
    public char[] gmzPK;
    public final XbU7b njNibPNp;
    public List vo5p9AUA;
    public int vskcqLTQ;
    public boolean xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements CharSequence {
        public String gmzPK;
        public final int njNibPNp;
        public final int vo5p9AUA;

        public MY3jR(int i10, int i11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
        }

        public int aXYSYCVY() {
            return this.vo5p9AUA - this.njNibPNp;
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ char charAt(int i10) {
            return eszJ2B0a(i10);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof CharSequence)) {
                return false;
            }
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() != length()) {
                return false;
            }
            return LNd998w.this.uYRSwDm(this.njNibPNp, charSequence, 0, length());
        }

        public char eszJ2B0a(int i10) {
            int i11 = this.njNibPNp + i10;
            if (i10 < 0) {
                throw new IllegalArgumentException(("index is negative: " + i10).toString());
            }
            if (i11 < this.vo5p9AUA) {
                return LNd998w.this.zPJpxWz(i11);
            }
            throw new IllegalArgumentException(("index (" + i10 + ") should be less than length (" + length() + ')').toString());
        }

        public int hashCode() {
            String str = this.gmzPK;
            return str != null ? str.hashCode() : LNd998w.this.q1ORKN(this.njNibPNp, this.vo5p9AUA);
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ int length() {
            return aXYSYCVY();
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException(("start is negative: " + i10).toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(("start (" + i10 + ") should be less or equal to end (" + i11 + ')').toString());
            }
            int i12 = this.vo5p9AUA;
            int i13 = this.njNibPNp;
            if (i11 <= i12 - i13) {
                return i10 == i11 ? "" : LNd998w.this.new MY3jR(i10 + i13, i13 + i11);
            }
            throw new IllegalArgumentException(("end should be less than length (" + length() + ')').toString());
        }

        @Override // java.lang.CharSequence
        public String toString() {
            String str = this.gmzPK;
            if (str != null) {
                return str;
            }
            String string = LNd998w.this.dUI84(this.njNibPNp, this.vo5p9AUA).toString();
            this.gmzPK = string;
            return string;
        }
    }

    public LNd998w(XbU7b pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.njNibPNp = pool;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c10) {
        char[] cArrUTIfLNK0 = uTIfLNK0();
        char[] cArr = this.gmzPK;
        Intrinsics.checkNotNull(cArr);
        int length = cArr.length;
        int i10 = this.fdmP9GD;
        cArrUTIfLNK0[length - i10] = c10;
        this.zYD7SXW6 = null;
        this.fdmP9GD = i10 - 1;
        this.vskcqLTQ = length() + 1;
        return this;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return rjljd6i(i10);
    }

    public final CharSequence dUI84(int i10, int i11) {
        if (i10 == i11) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(i11 - i10);
        for (int i12 = i10 - (i10 % EmiUtil.EMI_PLAN_REQUEST_CODE); i12 < i11; i12 += EmiUtil.EMI_PLAN_REQUEST_CODE) {
            char[] cArrOsx7Pl0E = osx7Pl0E(i12);
            int iMin = Math.min(i11 - i12, EmiUtil.EMI_PLAN_REQUEST_CODE);
            for (int iMax = Math.max(0, i10 - i12); iMax < iMin; iMax++) {
                sb2.append(cArrOsx7Pl0E[iMax]);
            }
        }
        return sb2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CharSequence)) {
            return false;
        }
        CharSequence charSequence = (CharSequence) obj;
        if (length() != charSequence.length()) {
            return false;
        }
        return uYRSwDm(0, charSequence, 0, length());
    }

    public int hashCode() {
        String str = this.zYD7SXW6;
        return str != null ? str.hashCode() : q1ORKN(0, length());
    }

    public final char[] ivfTYNl() {
        char[] cArr = (char[]) this.njNibPNp.nTsRtF9();
        char[] cArr2 = this.gmzPK;
        this.gmzPK = cArr;
        this.fdmP9GD = cArr.length;
        this.xINpNt2d = false;
        if (cArr2 != null) {
            List list = this.vo5p9AUA;
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                this.vo5p9AUA = arrayList;
                arrayList.add(cArr2);
                list2 = arrayList;
            }
            list2.add(cArr);
        }
        return cArr;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return qLLw0g();
    }

    public final Void mTWLV(int i10) {
        if (this.xINpNt2d) {
            throw new IllegalStateException("Buffer is already released");
        }
        throw new IndexOutOfBoundsException(i10 + " is not in range [0; " + oZ7qYn() + ')');
    }

    public final int oZ7qYn() {
        char[] cArr = this.gmzPK;
        Intrinsics.checkNotNull(cArr);
        return cArr.length - this.fdmP9GD;
    }

    public final char[] osx7Pl0E(int i10) {
        List list = this.vo5p9AUA;
        if (list != null) {
            char[] cArr = this.gmzPK;
            Intrinsics.checkNotNull(cArr);
            return (char[]) list.get(i10 / cArr.length);
        }
        if (i10 >= 2048) {
            mTWLV(i10);
            throw new KotlinNothingValueException();
        }
        char[] cArr2 = this.gmzPK;
        if (cArr2 != null) {
            return cArr2;
        }
        mTWLV(i10);
        throw new KotlinNothingValueException();
    }

    public final int q1ORKN(int i10, int i11) {
        int iZPJpxWz = 0;
        while (i10 < i11) {
            iZPJpxWz = (iZPJpxWz * 31) + zPJpxWz(i10);
            i10++;
        }
        return iZPJpxWz;
    }

    public int qLLw0g() {
        return this.vskcqLTQ;
    }

    public char rjljd6i(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("index is negative: " + i10).toString());
        }
        if (i10 < length()) {
            return zPJpxWz(i10);
        }
        throw new IllegalArgumentException(("index " + i10 + " is not in range [0, " + length() + ')').toString());
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("startIndex (" + i10 + ") should be less or equal to endIndex (" + i11 + ')').toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex is negative: " + i10).toString());
        }
        if (i11 <= length()) {
            return new MY3jR(i10, i11);
        }
        throw new IllegalArgumentException(("endIndex (" + i11 + ") is greater than length (" + length() + ')').toString());
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.zYD7SXW6;
        if (str != null) {
            return str;
        }
        String string = dUI84(0, length()).toString();
        this.zYD7SXW6 = string;
        return string;
    }

    public final char[] uTIfLNK0() {
        if (this.fdmP9GD == 0) {
            return ivfTYNl();
        }
        char[] cArr = this.gmzPK;
        Intrinsics.checkNotNull(cArr);
        return cArr;
    }

    public final boolean uYRSwDm(int i10, CharSequence charSequence, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            if (zPJpxWz(i10 + i13) != charSequence.charAt(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    public final void yxejkub() {
        List list = this.vo5p9AUA;
        if (list != null) {
            this.gmzPK = null;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.njNibPNp.nyeBEo(list.get(i10));
            }
        } else {
            char[] cArr = this.gmzPK;
            if (cArr != null) {
                this.njNibPNp.nyeBEo(cArr);
            }
            this.gmzPK = null;
        }
        this.xINpNt2d = true;
        this.vo5p9AUA = null;
        this.zYD7SXW6 = null;
        this.vskcqLTQ = 0;
        this.fdmP9GD = 0;
    }

    public final char zPJpxWz(int i10) {
        char[] cArrOsx7Pl0E = osx7Pl0E(i10);
        char[] cArr = this.gmzPK;
        Intrinsics.checkNotNull(cArr);
        return cArrOsx7Pl0E[i10 % cArr.length];
    }

    public /* synthetic */ LNd998w(XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? XbU7b.eszJ2B0a() : xbU7b);
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            return this;
        }
        int i12 = i10;
        while (i12 < i11) {
            char[] cArrUTIfLNK0 = uTIfLNK0();
            int length = cArrUTIfLNK0.length;
            int i13 = this.fdmP9GD;
            int i14 = length - i13;
            int iMin = Math.min(i11 - i12, i13);
            for (int i15 = 0; i15 < iMin; i15++) {
                cArrUTIfLNK0[i14 + i15] = charSequence.charAt(i12 + i15);
            }
            i12 += iMin;
            this.fdmP9GD -= iMin;
        }
        this.zYD7SXW6 = null;
        this.vskcqLTQ = length() + (i11 - i10);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        return charSequence == null ? this : append(charSequence, 0, charSequence.length());
    }
}
