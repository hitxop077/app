package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public String eLbhX59K;
    public int eszJ2B0a;
    public final ZKBAd aXYSYCVY = new ZKBAd();
    public StringBuilder zDWsfFRp = new StringBuilder();

    public static /* synthetic */ boolean aNB31q(MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return mY3jR.ydGaB1bU(z10);
    }

    public static /* synthetic */ Void mK94T(MY3jR mY3jR, String str, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i11 & 2) != 0) {
            i10 = mY3jR.eszJ2B0a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return mY3jR.eImdmIyv(str, i10, str2);
    }

    public static final double yxejkub(long j10, boolean z10) {
        if (!z10) {
            return Math.pow(10.0d, -j10);
        }
        if (z10) {
            return Math.pow(10.0d, j10);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int aXYSYCVY(int i10) {
        int iEgsKh = egsKh(i10);
        if (iEgsKh == -1) {
            mK94T(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = iEgsKh + 1;
        char cCharAt = wtGiK9b().charAt(iEgsKh);
        if (cCharAt == 'u') {
            return zDWsfFRp(wtGiK9b(), i11);
        }
        char cAXYSYCVY = AAnYcst.aXYSYCVY(cCharAt);
        if (cAXYSYCVY != 0) {
            this.zDWsfFRp.append(cAXYSYCVY);
            return i11;
        }
        mK94T(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void bsO5Vo() {
        this.eLbhX59K = null;
    }

    public final void c1pvtY() {
        if (qLLw0g() == 10) {
            return;
        }
        mK94T(this, "Expected EOF after parsing, but had " + wtGiK9b().charAt(this.eszJ2B0a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void ceTXybVl(boolean z10) {
        ArrayList arrayList = new ArrayList();
        byte bFk0tr = fk0tr();
        if (bFk0tr != 8 && bFk0tr != 6) {
            rtsRj();
            return;
        }
        while (true) {
            byte bFk0tr2 = fk0tr();
            if (bFk0tr2 != 1) {
                if (bFk0tr2 == 8 || bFk0tr2 == 6) {
                    arrayList.add(Byte.valueOf(bFk0tr2));
                } else if (bFk0tr2 == 9) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 8) {
                        throw AliKj1I.osx7Pl0E(this.eszJ2B0a, "found ] instead of } at path: " + this.aXYSYCVY, wtGiK9b());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bFk0tr2 == 7) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 6) {
                        throw AliKj1I.osx7Pl0E(this.eszJ2B0a, "found } instead of ] at path: " + this.aXYSYCVY, wtGiK9b());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bFk0tr2 == 10) {
                    mK94T(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                qLLw0g();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z10) {
                rtsRj();
            } else {
                zPJpxWz();
            }
        }
    }

    public abstract int d3penA();

    public final boolean dUI84(int i10) {
        int iEgsKh = egsKh(i10);
        if (iEgsKh >= wtGiK9b().length() || iEgsKh == -1) {
            mK94T(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = iEgsKh + 1;
        int iCharAt = wtGiK9b().charAt(iEgsKh) | ' ';
        if (iCharAt == 102) {
            rjljd6i("alse", i11);
            return false;
        }
        if (iCharAt == 116) {
            rjljd6i("rue", i11);
            return true;
        }
        mK94T(this, "Expected valid boolean literal prefix, but had '" + rtsRj() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final Void eImdmIyv(String message, int i10, String hint) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw AliKj1I.osx7Pl0E(i10, message + " at path: " + this.aXYSYCVY.eszJ2B0a() + str, wtGiK9b());
    }

    public final int eLbhX59K(int i10, int i11) {
        ivfTYNl(i10, i11);
        return aXYSYCVY(i11 + 1);
    }

    public final void eTQUrp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) f4bPf(0, this.eszJ2B0a), key, 0, false, 6, (Object) null);
        throw new LksRT6("Encountered an unknown key '" + key + "' at offset " + iLastIndexOf$default + " at path: " + this.aXYSYCVY.eszJ2B0a() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) AliKj1I.rjljd6i(wtGiK9b(), iLastIndexOf$default)));
    }

    public abstract int egsKh(int i10);

    public String f4bPf(int i10, int i11) {
        return wtGiK9b().subSequence(i10, i11).toString();
    }

    public final void fIz14cTt(char c10) {
        int i10 = this.eszJ2B0a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.eszJ2B0a = i10 - 1;
                String strRtsRj = rtsRj();
                this.eszJ2B0a = i10;
                if (Intrinsics.areEqual(strRtsRj, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    eImdmIyv("Expected string literal but 'null' literal was found", this.eszJ2B0a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th2) {
                this.eszJ2B0a = i10;
                throw th2;
            }
        }
        String strELbhX59K = AAnYcst.eLbhX59K(AAnYcst.eszJ2B0a(c10));
        int i11 = this.eszJ2B0a;
        int i12 = i11 - 1;
        mK94T(this, "Expected " + strELbhX59K + ", but had '" + ((i11 == wtGiK9b().length() || i12 < 0) ? "EOF" : String.valueOf(wtGiK9b().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public byte fk0tr() {
        CharSequence charSequenceWtGiK9b = wtGiK9b();
        int i10 = this.eszJ2B0a;
        while (true) {
            int iEgsKh = egsKh(i10);
            if (iEgsKh == -1) {
                this.eszJ2B0a = iEgsKh;
                return (byte) 10;
            }
            char cCharAt = charSequenceWtGiK9b.charAt(iEgsKh);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.eszJ2B0a = iEgsKh;
                return AAnYcst.eszJ2B0a(cCharAt);
            }
            i10 = iEgsKh + 1;
        }
    }

    public abstract String gA0EO(String str, boolean z10);

    public void ivfTYNl(int i10, int i11) {
        this.zDWsfFRp.append(wtGiK9b(), i10, i11);
    }

    public final String jAM6dcNA(CharSequence source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        char cCharAt = source.charAt(i11);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iEgsKh = egsKh(eLbhX59K(i10, i11));
                if (iEgsKh == -1) {
                    mK94T(this, "Unexpected EOF", iEgsKh, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                z10 = true;
                i10 = iEgsKh;
                i11 = i10;
            } else {
                i11++;
                if (i11 >= source.length()) {
                    ivfTYNl(i10, i11);
                    int iEgsKh2 = egsKh(i11);
                    if (iEgsKh2 == -1) {
                        mK94T(this, "Unexpected EOF", iEgsKh2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    i10 = iEgsKh2;
                    i11 = i10;
                    z10 = true;
                } else {
                    continue;
                }
            }
            cCharAt = source.charAt(i11);
        }
        String strF4bPf = !z10 ? f4bPf(i10, i11) : n84TFkA9(i10, i11);
        this.eszJ2B0a = i11 + 1;
        return strF4bPf;
    }

    public final boolean jdF33N(char c10) {
        return (c10 == ',' || c10 == ':' || c10 == ']' || c10 == '}') ? false : true;
    }

    public final long mTWLV() {
        long jUYRSwDm = uYRSwDm();
        if (qLLw0g() == 10) {
            return jUYRSwDm;
        }
        AAnYcst.eLbhX59K((byte) 10);
        int i10 = this.eszJ2B0a;
        int i11 = i10 - 1;
        mK94T(this, "Expected input to contain a single valid number, but got '" + ((i10 == wtGiK9b().length() || i11 < 0) ? "EOF" : String.valueOf(wtGiK9b().charAt(i11))) + "' after it", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String myMyVU() {
        String str = this.eLbhX59K;
        Intrinsics.checkNotNull(str);
        this.eLbhX59K = null;
        return str;
    }

    public final String n84TFkA9(int i10, int i11) {
        ivfTYNl(i10, i11);
        String string = this.zDWsfFRp.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.zDWsfFRp.setLength(0);
        return string;
    }

    public final int nyeBEo(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        mK94T(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean oZ7qYn() {
        boolean z10;
        int iD3penA = d3penA();
        if (iD3penA == wtGiK9b().length()) {
            mK94T(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (wtGiK9b().charAt(iD3penA) == '\"') {
            iD3penA++;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zDUI84 = dUI84(iD3penA);
        if (!z10) {
            return zDUI84;
        }
        if (this.eszJ2B0a == wtGiK9b().length()) {
            mK94T(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (wtGiK9b().charAt(this.eszJ2B0a) == '\"') {
            this.eszJ2B0a++;
            return zDUI84;
        }
        mK94T(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract boolean osx7Pl0E();

    public final String oyaOvpOs() {
        String strRtsRj = rtsRj();
        if (!Intrinsics.areEqual(strRtsRj, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) || !sVizei()) {
            return strRtsRj;
        }
        mK94T(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final byte q1ORKN(byte b10) {
        byte bQLLw0g = qLLw0g();
        if (bQLLw0g == b10) {
            return bQLLw0g;
        }
        String strELbhX59K = AAnYcst.eLbhX59K(b10);
        int i10 = this.eszJ2B0a;
        int i11 = i10 - 1;
        mK94T(this, "Expected " + strELbhX59K + ", but had '" + ((i10 == wtGiK9b().length() || i11 < 0) ? "EOF" : String.valueOf(wtGiK9b().charAt(i11))) + "' instead", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public abstract byte qLLw0g();

    public final String rJCQt16() {
        return this.eLbhX59K != null ? myMyVU() : zPJpxWz();
    }

    public final void rjljd6i(String str, int i10) {
        if (wtGiK9b().length() - i10 < str.length()) {
            mK94T(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (wtGiK9b().charAt(i10 + i11) | ' ')) {
                mK94T(this, "Expected valid boolean literal prefix, but had '" + rtsRj() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.eszJ2B0a = i10 + str.length();
    }

    public final String rtsRj() {
        if (this.eLbhX59K != null) {
            return myMyVU();
        }
        int iD3penA = d3penA();
        if (iD3penA >= wtGiK9b().length() || iD3penA == -1) {
            mK94T(this, "EOF", iD3penA, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bEszJ2B0a = AAnYcst.eszJ2B0a(wtGiK9b().charAt(iD3penA));
        if (bEszJ2B0a == 1) {
            return rJCQt16();
        }
        if (bEszJ2B0a != 0) {
            mK94T(this, "Expected beginning of the string, but got " + wtGiK9b().charAt(iD3penA), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z10 = false;
        while (AAnYcst.eszJ2B0a(wtGiK9b().charAt(iD3penA)) == 0) {
            iD3penA++;
            if (iD3penA >= wtGiK9b().length()) {
                ivfTYNl(this.eszJ2B0a, iD3penA);
                int iEgsKh = egsKh(iD3penA);
                if (iEgsKh == -1) {
                    this.eszJ2B0a = iD3penA;
                    return n84TFkA9(0, 0);
                }
                iD3penA = iEgsKh;
                z10 = true;
            }
        }
        String strF4bPf = !z10 ? f4bPf(this.eszJ2B0a, iD3penA) : n84TFkA9(this.eszJ2B0a, iD3penA);
        this.eszJ2B0a = iD3penA;
        return strF4bPf;
    }

    public final boolean sVizei() {
        return wtGiK9b().charAt(this.eszJ2B0a - 1) != '\"';
    }

    public final boolean sgXstV() {
        int iD3penA = d3penA();
        CharSequence charSequenceWtGiK9b = wtGiK9b();
        if (iD3penA >= charSequenceWtGiK9b.length() || iD3penA == -1 || charSequenceWtGiK9b.charAt(iD3penA) != ',') {
            return false;
        }
        this.eszJ2B0a++;
        return true;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) wtGiK9b()) + "', currentPosition=" + this.eszJ2B0a + ')';
    }

    public abstract void uTIfLNK0(char c10);

    public final long uYRSwDm() {
        boolean z10;
        boolean z11;
        int iEgsKh = egsKh(d3penA());
        if (iEgsKh >= wtGiK9b().length() || iEgsKh == -1) {
            mK94T(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (wtGiK9b().charAt(iEgsKh) == '\"') {
            iEgsKh++;
            if (iEgsKh == wtGiK9b().length()) {
                mK94T(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iEgsKh;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        loop0: while (true) {
            z11 = false;
            while (true) {
                if (i10 == wtGiK9b().length()) {
                    break loop0;
                }
                char cCharAt = wtGiK9b().charAt(i10);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z12) {
                    if (i10 == iEgsKh) {
                        mK94T(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    i10++;
                    z12 = true;
                } else if (cCharAt != '-' || !z12) {
                    if (cCharAt != '+' || !z12) {
                        if (cCharAt != '-') {
                            if (AAnYcst.eszJ2B0a(cCharAt) != 0) {
                                break loop0;
                            }
                            i10++;
                            int i11 = cCharAt - '0';
                            if (i11 < 0 || i11 >= 10) {
                                mK94T(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            if (z12) {
                                j11 = (j11 * ((long) 10)) + ((long) i11);
                            } else {
                                j10 = (j10 * ((long) 10)) - ((long) i11);
                                if (j10 > 0) {
                                    mK94T(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new KotlinNothingValueException();
                                }
                            }
                        } else {
                            if (i10 != iEgsKh) {
                                mK94T(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            i10++;
                            z13 = true;
                        }
                    } else {
                        if (i10 == iEgsKh) {
                            mK94T(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                        i10++;
                    }
                }
                z11 = true;
            }
            if (i10 == iEgsKh) {
                mK94T(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i10++;
        }
        boolean z14 = i10 != iEgsKh;
        if (iEgsKh == i10 || (z13 && iEgsKh == i10 - 1)) {
            mK94T(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (!z14) {
                mK94T(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (wtGiK9b().charAt(i10) != '\"') {
                mK94T(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i10++;
        }
        this.eszJ2B0a = i10;
        if (z12) {
            double dYxejkub = j10 * yxejkub(j11, z11);
            if (dYxejkub > 9.223372036854776E18d || dYxejkub < -9.223372036854776E18d) {
                mK94T(this, "Numeric value overflow", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (Math.floor(dYxejkub) != dYxejkub) {
                mK94T(this, "Can't convert " + dYxejkub + " to Long", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j10 = (long) dYxejkub;
        }
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        mK94T(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract CharSequence wtGiK9b();

    public final boolean ydGaB1bU(boolean z10) {
        int iEgsKh = egsKh(d3penA());
        int length = wtGiK9b().length() - iEgsKh;
        if (length < 4 || iEgsKh == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if (p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.charAt(i10) != wtGiK9b().charAt(iEgsKh + i10)) {
                return false;
            }
        }
        if (length > 4 && AAnYcst.eszJ2B0a(wtGiK9b().charAt(iEgsKh + 4)) == 0) {
            return false;
        }
        if (!z10) {
            return true;
        }
        this.eszJ2B0a = iEgsKh + 4;
        return true;
    }

    public final String z3luKc(boolean z10) {
        String strRJCQt16;
        byte bFk0tr = fk0tr();
        if (z10) {
            if (bFk0tr != 1 && bFk0tr != 0) {
                return null;
            }
            strRJCQt16 = rtsRj();
        } else {
            if (bFk0tr != 1) {
                return null;
            }
            strRJCQt16 = rJCQt16();
        }
        this.eLbhX59K = strRJCQt16;
        return strRJCQt16;
    }

    public final int zDWsfFRp(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.zDWsfFRp.append((char) ((nyeBEo(charSequence, i10) << 12) + (nyeBEo(charSequence, i10 + 1) << 8) + (nyeBEo(charSequence, i10 + 2) << 4) + nyeBEo(charSequence, i10 + 3)));
            return i11;
        }
        this.eszJ2B0a = i10;
        sMxPLer();
        if (this.eszJ2B0a + 4 < charSequence.length()) {
            return zDWsfFRp(charSequence, this.eszJ2B0a);
        }
        mK94T(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String zPJpxWz();

    public void sMxPLer() {
    }
}
