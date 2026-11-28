package net.one97.paytm.nativesdk.widget.maskedittext;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/maskedittext/RawText;", "", "<init>", "()V", "value", "", "text", "getText", "()Ljava/lang/String;", "subtractFromString", "", "range", "Lnet/one97/paytm/nativesdk/widget/maskedittext/Range;", "addToString", "", "newString", "start", "maxLength", "length", "charAt", "", "position", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RawText {
    public static final int $stable = 8;
    private String text = "";

    public final int addToString(String newString, int start, int maxLength) {
        String strSubstring;
        if (newString != null) {
            String strSubstring2 = "";
            if (!Intrinsics.areEqual(newString, "")) {
                if (start < 0) {
                    throw new IllegalArgumentException("Start position must be non-negative");
                }
                if (start > this.text.length()) {
                    throw new IllegalArgumentException("Start position must be less than the actual text length");
                }
                int length = newString.length();
                if (start > 0) {
                    strSubstring = this.text.substring(0, start);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = "";
                }
                if (start >= 0 && start < this.text.length()) {
                    String str = this.text;
                    strSubstring2 = str.substring(start, str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                }
                if (this.text.length() + newString.length() > maxLength) {
                    length = maxLength - this.text.length();
                    newString = newString.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(newString, "substring(...)");
                }
                this.text = strSubstring + newString + strSubstring2;
                return length;
            }
        }
        return 0;
    }

    public final char charAt(int position) {
        return this.text.charAt(position);
    }

    public final String getText() {
        return this.text;
    }

    public final int length() {
        return this.text.length();
    }

    public final void subtractFromString(Range range) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(range, "range");
        String strSubstring2 = "";
        if (range.getStart() <= 0 || range.getStart() > this.text.length()) {
            strSubstring = "";
        } else {
            strSubstring = this.text.substring(0, range.getStart());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (range.getEnd() >= 0 && range.getEnd() < this.text.length()) {
            strSubstring2 = this.text.substring(range.getEnd(), this.text.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        this.text = strSubstring + strSubstring2;
    }
}
