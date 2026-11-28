package net.one97.paytm.common.widgets;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class W7Cnq5 implements InputFilter {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public W7Cnq5(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        try {
            StringBuilder sb2 = new StringBuilder(spanned);
            sb2.append(charSequence);
            if (sb2.toString().equals(".")) {
                return "";
            }
            StringBuilder sb3 = new StringBuilder(spanned);
            sb3.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
            String string = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append("(([1-9]{1})([0-9]{0,");
            sb4.append(this.eszJ2B0a - 1);
            sb4.append("})?)?(\\.[0-9]{0,");
            sb4.append(this.aXYSYCVY);
            sb4.append("})?");
            if (string.matches(sb4.toString())) {
                return null;
            }
            return charSequence.length() == 0 ? spanned.subSequence(i12, i13) : "";
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }
}
