package Ag;

import android.text.method.PasswordTransformationMethod;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MY3jR extends PasswordTransformationMethod {
    public static char njNibPNp = 9679;

    /* JADX INFO: renamed from: Ag.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0003MY3jR implements CharSequence {
        public CharSequence njNibPNp;

        public C0003MY3jR(CharSequence charSequence) {
            this.njNibPNp = charSequence;
        }

        @Override // java.lang.CharSequence
        public char charAt(int i10) {
            return MY3jR.njNibPNp;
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
        return new C0003MY3jR(charSequence);
    }
}
