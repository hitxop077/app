package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZTkvew3 extends MY3jR {
    public final String ivfTYNl;

    public ZTkvew3(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.ivfTYNl = source;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public int d3penA() {
        char cCharAt;
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            return i10;
        }
        String strWtGiK9b = wtGiK9b();
        while (i10 < strWtGiK9b.length() && ((cCharAt = strWtGiK9b.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.eszJ2B0a = i10;
        return i10;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public int egsKh(int i10) {
        if (i10 < wtGiK9b().length()) {
            return i10;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public String gA0EO(String keyToMatch, boolean z10) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i10 = this.eszJ2B0a;
        try {
            if (qLLw0g() == 6 && Intrinsics.areEqual(z3luKc(z10), keyToMatch)) {
                bsO5Vo();
                if (qLLw0g() == 5) {
                    return z3luKc(z10);
                }
            }
            return null;
        } finally {
            this.eszJ2B0a = i10;
            bsO5Vo();
        }
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    /* JADX INFO: renamed from: m7KrVcu, reason: merged with bridge method [inline-methods] */
    public String wtGiK9b() {
        return this.ivfTYNl;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public boolean osx7Pl0E() {
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            return false;
        }
        String strWtGiK9b = wtGiK9b();
        while (i10 < strWtGiK9b.length()) {
            char cCharAt = strWtGiK9b.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.eszJ2B0a = i10;
                return jdF33N(cCharAt);
            }
            i10++;
        }
        this.eszJ2B0a = i10;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public byte qLLw0g() {
        String strWtGiK9b = wtGiK9b();
        int i10 = this.eszJ2B0a;
        while (i10 != -1 && i10 < strWtGiK9b.length()) {
            int i11 = i10 + 1;
            char cCharAt = strWtGiK9b.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.eszJ2B0a = i11;
                return AAnYcst.eszJ2B0a(cCharAt);
            }
            i10 = i11;
        }
        this.eszJ2B0a = strWtGiK9b.length();
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public void uTIfLNK0(char c10) {
        if (this.eszJ2B0a == -1) {
            fIz14cTt(c10);
        }
        String strWtGiK9b = wtGiK9b();
        int i10 = this.eszJ2B0a;
        while (i10 < strWtGiK9b.length()) {
            int i11 = i10 + 1;
            char cCharAt = strWtGiK9b.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.eszJ2B0a = i11;
                if (cCharAt == c10) {
                    return;
                } else {
                    fIz14cTt(c10);
                }
            }
            i10 = i11;
        }
        this.eszJ2B0a = -1;
        fIz14cTt(c10);
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public String zPJpxWz() {
        uTIfLNK0(Typography.quote);
        int i10 = this.eszJ2B0a;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) wtGiK9b(), Typography.quote, i10, false, 4, (Object) null);
        if (iIndexOf$default != -1) {
            for (int i11 = i10; i11 < iIndexOf$default; i11++) {
                if (wtGiK9b().charAt(i11) == '\\') {
                    return jAM6dcNA(wtGiK9b(), this.eszJ2B0a, i11);
                }
            }
            this.eszJ2B0a = iIndexOf$default + 1;
            String strSubstring = wtGiK9b().substring(i10, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        rtsRj();
        String strELbhX59K = AAnYcst.eLbhX59K((byte) 1);
        int i12 = this.eszJ2B0a;
        MY3jR.mK94T(this, "Expected " + strELbhX59K + ", but had '" + ((i12 == wtGiK9b().length() || i12 < 0) ? "EOF" : String.valueOf(wtGiK9b().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new KotlinNothingValueException();
    }
}
