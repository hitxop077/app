package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AL02fFI extends ZTkvew3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AL02fFI(String source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // kotlinx.serialization.json.internal.ZTkvew3, kotlinx.serialization.json.internal.MY3jR
    public int d3penA() {
        int i10;
        int iIndexOf$default = this.eszJ2B0a;
        if (iIndexOf$default == -1) {
            return iIndexOf$default;
        }
        String strWtGiK9b = wtGiK9b();
        while (iIndexOf$default < strWtGiK9b.length()) {
            char cCharAt = strWtGiK9b.charAt(iIndexOf$default);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iIndexOf$default + 1) >= strWtGiK9b.length()) {
                    break;
                }
                char cCharAt2 = strWtGiK9b.charAt(i10);
                if (cCharAt2 == '*') {
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strWtGiK9b, "*/", iIndexOf$default + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 == -1) {
                        this.eszJ2B0a = strWtGiK9b.length();
                        MY3jR.mK94T(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iIndexOf$default = iIndexOf$default2 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) strWtGiK9b, '\n', iIndexOf$default + 2, false, 4, (Object) null);
                    iIndexOf$default = iIndexOf$default == -1 ? strWtGiK9b.length() : iIndexOf$default + 1;
                }
            }
        }
        this.eszJ2B0a = iIndexOf$default;
        return iIndexOf$default;
    }

    @Override // kotlinx.serialization.json.internal.MY3jR
    public byte fk0tr() {
        String strWtGiK9b = wtGiK9b();
        int iD3penA = d3penA();
        if (iD3penA >= strWtGiK9b.length() || iD3penA == -1) {
            return (byte) 10;
        }
        this.eszJ2B0a = iD3penA;
        return AAnYcst.eszJ2B0a(strWtGiK9b.charAt(iD3penA));
    }

    @Override // kotlinx.serialization.json.internal.ZTkvew3, kotlinx.serialization.json.internal.MY3jR
    public boolean osx7Pl0E() {
        int iD3penA = d3penA();
        if (iD3penA >= wtGiK9b().length() || iD3penA == -1) {
            return false;
        }
        return jdF33N(wtGiK9b().charAt(iD3penA));
    }

    @Override // kotlinx.serialization.json.internal.ZTkvew3, kotlinx.serialization.json.internal.MY3jR
    public byte qLLw0g() {
        String strWtGiK9b = wtGiK9b();
        int iD3penA = d3penA();
        if (iD3penA >= strWtGiK9b.length() || iD3penA == -1) {
            return (byte) 10;
        }
        this.eszJ2B0a = iD3penA + 1;
        return AAnYcst.eszJ2B0a(strWtGiK9b.charAt(iD3penA));
    }

    @Override // kotlinx.serialization.json.internal.ZTkvew3, kotlinx.serialization.json.internal.MY3jR
    public void uTIfLNK0(char c10) {
        String strWtGiK9b = wtGiK9b();
        int iD3penA = d3penA();
        if (iD3penA >= strWtGiK9b.length() || iD3penA == -1) {
            this.eszJ2B0a = -1;
            fIz14cTt(c10);
        }
        char cCharAt = strWtGiK9b.charAt(iD3penA);
        this.eszJ2B0a = iD3penA + 1;
        if (cCharAt == c10) {
            return;
        }
        fIz14cTt(c10);
    }
}
