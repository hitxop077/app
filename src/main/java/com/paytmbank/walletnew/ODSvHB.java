package com.paytmbank.walletnew;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ODSvHB implements InputFilter {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Pattern eszJ2B0a;

    public ODSvHB(int i10, int i11) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(([₹]{1})?([\\s]{1})?([1-9]{1})([0-9,]{0,");
        sb2.append(i10 - 1);
        sb2.append("})?)(?:\\.[0-9]{0,");
        sb2.append(i11);
        sb2.append("})?");
        this.eszJ2B0a = Pattern.compile(sb2.toString());
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        StringBuilder sb2 = new StringBuilder(spanned);
        sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
        try {
            if (this.eszJ2B0a.matcher(sb2.toString()).matches()) {
                return null;
            }
            return "";
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.printStackTrace();
            return null;
        }
    }

    public ODSvHB(int i10, int i11, String str) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.eszJ2B0a = Pattern.compile(str);
    }
}
