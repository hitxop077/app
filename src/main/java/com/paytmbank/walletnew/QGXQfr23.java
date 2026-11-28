package com.paytmbank.walletnew;

import android.text.method.PasswordTransformationMethod;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QGXQfr23 extends PasswordTransformationMethod {
    public static char njNibPNp = 11044;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CharSequence {
        public CharSequence njNibPNp;

        public MY3jR(CharSequence charSequence) {
            this.njNibPNp = charSequence;
        }

        @Override // java.lang.CharSequence
        public char charAt(int i10) {
            return QGXQfr23.njNibPNp;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.njNibPNp.length();
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i10, int i11) {
            return this.njNibPNp.subSequence(i10, i11);
        }
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        return new MY3jR(charSequence);
    }
}
