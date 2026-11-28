package p670w0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements Closeable, Flushable, AutoCloseable {
    public static final String[] i2VlO = new String[128];
    public static final String[] zigsCJW;
    public boolean dNE3s;
    public boolean fdmP9GD;
    public final Writer njNibPNp;
    public String pz7TsV;
    public boolean vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;
    public int[] vo5p9AUA = new int[32];
    public int gmzPK = 0;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            i2VlO[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = i2VlO;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        zigsCJW = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public MY3jR(Writer writer) {
        oyaOvpOs(6);
        this.xINpNt2d = SFMiYa.COLON;
        this.dNE3s = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.njNibPNp = writer;
    }

    public final void bsO5Vo(boolean z10) {
        this.vskcqLTQ = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
        int i10 = this.gmzPK;
        if (i10 > 1 || (i10 == 1 && this.vo5p9AUA[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.gmzPK = 0;
    }

    public MY3jR dUI84() throws IOException {
        rrOpSI();
        return jAM6dcNA(3, "{");
    }

    public final void eTQUrp(boolean z10) {
        this.fdmP9GD = z10;
    }

    public MY3jR egsKh(Number number) throws IOException {
        if (number == null) {
            return rJCQt16();
        }
        rrOpSI();
        String string = number.toString();
        if (this.fdmP9GD || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            ivfTYNl(false);
            this.njNibPNp.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public final void eszJ2B0a() throws IOException {
        int iRtsRj = rtsRj();
        if (iRtsRj == 5) {
            this.njNibPNp.write(44);
        } else if (iRtsRj != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        yxejkub();
        n84TFkA9(4);
    }

    public MY3jR f4bPf(String str) throws IOException {
        if (str == null) {
            return rJCQt16();
        }
        rrOpSI();
        ivfTYNl(false);
        gA0EO(str);
        return this;
    }

    public MY3jR fIz14cTt(boolean z10) throws IOException {
        rrOpSI();
        ivfTYNl(false);
        this.njNibPNp.write(z10 ? "true" : SDKConstants.FALSE);
        return this;
    }

    public void flush() throws IOException {
        if (this.gmzPK == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.njNibPNp.flush();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void gA0EO(String str) throws IOException {
        String str2;
        String[] strArr = this.vskcqLTQ ? zigsCJW : i2VlO;
        this.njNibPNp.write("\"");
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.njNibPNp.write(str, i10, i11 - i10);
                    }
                    this.njNibPNp.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.njNibPNp.write(str, i10, i11 - i10);
                }
                this.njNibPNp.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.njNibPNp.write(str, i10, length - i10);
        }
        this.njNibPNp.write("\"");
    }

    public final void ivfTYNl(boolean z10) throws IOException {
        int iRtsRj = rtsRj();
        if (iRtsRj == 1) {
            n84TFkA9(2);
            yxejkub();
            return;
        }
        if (iRtsRj == 2) {
            this.njNibPNp.append(',');
            yxejkub();
            return;
        }
        if (iRtsRj == 4) {
            this.njNibPNp.append((CharSequence) this.xINpNt2d);
            n84TFkA9(5);
            return;
        }
        if (iRtsRj != 6) {
            if (iRtsRj != 7) {
                throw new IllegalStateException("Nesting problem.");
            }
            if (!this.fdmP9GD) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
        }
        if (!this.fdmP9GD && !z10) {
            throw new IllegalStateException("JSON must start with an array or an object.");
        }
        n84TFkA9(7);
    }

    public final MY3jR jAM6dcNA(int i10, String str) throws IOException {
        ivfTYNl(true);
        oyaOvpOs(i10);
        this.njNibPNp.write(str);
        return this;
    }

    public final void jdF33N(boolean z10) {
        this.dNE3s = z10;
    }

    public final void mK94T(String str) {
        if (str.length() == 0) {
            this.zYD7SXW6 = null;
            this.xINpNt2d = SFMiYa.COLON;
        } else {
            this.zYD7SXW6 = str;
            this.xINpNt2d = ": ";
        }
    }

    public final void n84TFkA9(int i10) {
        this.vo5p9AUA[this.gmzPK - 1] = i10;
    }

    public final MY3jR oZ7qYn(int i10, int i11, String str) throws IOException {
        int iRtsRj = rtsRj();
        if (iRtsRj != i11 && iRtsRj != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.pz7TsV != null) {
            throw new IllegalStateException("Dangling name: " + this.pz7TsV);
        }
        this.gmzPK--;
        if (iRtsRj == i11) {
            yxejkub();
        }
        this.njNibPNp.write(str);
        return this;
    }

    public MY3jR osx7Pl0E() throws IOException {
        rrOpSI();
        return jAM6dcNA(1, "[");
    }

    public final void oyaOvpOs(int i10) {
        int i11 = this.gmzPK;
        int[] iArr = this.vo5p9AUA;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[i11 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.vo5p9AUA = iArr2;
        }
        int[] iArr3 = this.vo5p9AUA;
        int i12 = this.gmzPK;
        this.gmzPK = i12 + 1;
        iArr3[i12] = i10;
    }

    public final boolean q1ORKN() {
        return this.vskcqLTQ;
    }

    public final boolean qLLw0g() {
        return this.dNE3s;
    }

    public MY3jR rJCQt16() throws IOException {
        if (this.pz7TsV != null) {
            if (!this.dNE3s) {
                this.pz7TsV = null;
                return this;
            }
            rrOpSI();
        }
        ivfTYNl(false);
        this.njNibPNp.write(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        return this;
    }

    public MY3jR rjljd6i() {
        return oZ7qYn(1, 2, "]");
    }

    public final void rrOpSI() throws IOException {
        if (this.pz7TsV != null) {
            eszJ2B0a();
            gA0EO(this.pz7TsV);
            this.pz7TsV = null;
        }
    }

    public final int rtsRj() {
        int i10 = this.gmzPK;
        if (i10 != 0) {
            return this.vo5p9AUA[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public boolean uTIfLNK0() {
        return this.fdmP9GD;
    }

    public MY3jR uYRSwDm(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.pz7TsV != null) {
            throw new IllegalStateException();
        }
        if (this.gmzPK == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.pz7TsV = str;
        return this;
    }

    public final void yxejkub() throws IOException {
        if (this.zYD7SXW6 == null) {
            return;
        }
        this.njNibPNp.write("\n");
        int i10 = this.gmzPK;
        for (int i11 = 1; i11 < i10; i11++) {
            this.njNibPNp.write(this.zYD7SXW6);
        }
    }

    public MY3jR z3luKc(long j10) throws IOException {
        rrOpSI();
        ivfTYNl(false);
        this.njNibPNp.write(Long.toString(j10));
        return this;
    }

    public MY3jR zPJpxWz() {
        return oZ7qYn(3, 5, "}");
    }
}
