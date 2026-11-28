package b23ek3;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import kotlin.jvm.internal.IntCompanionObject;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public int aXYSYCVY = IntCompanionObject.MAX_VALUE;
    public int eLbhX59K = 0;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public abstract boolean aXYSYCVY();

        public abstract InputConnection eLbhX59K(InputConnection inputConnection, EditorInfo editorInfo);

        public abstract KeyListener eszJ2B0a(KeyListener keyListener);

        public abstract void zDWsfFRp(boolean z10);
    }

    /* JADX INFO: renamed from: b23ek3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0757MY3jR extends AAnYcst {
        public final W7Cnq5 aXYSYCVY;
        public final EditText eszJ2B0a;

        public C0757MY3jR(EditText editText, boolean z10) {
            this.eszJ2B0a = editText;
            W7Cnq5 w7Cnq5 = new W7Cnq5(editText, z10);
            this.aXYSYCVY = w7Cnq5;
            editText.addTextChangedListener(w7Cnq5);
            editText.setEditableFactory(b23ek3.AAnYcst.getInstance());
        }

        @Override // b23ek3.MY3jR.AAnYcst
        public boolean aXYSYCVY() {
            return this.aXYSYCVY.aXYSYCVY();
        }

        @Override // b23ek3.MY3jR.AAnYcst
        public InputConnection eLbhX59K(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof RFQ3AA8 ? inputConnection : new RFQ3AA8(this.eszJ2B0a, inputConnection, editorInfo);
        }

        @Override // b23ek3.MY3jR.AAnYcst
        public KeyListener eszJ2B0a(KeyListener keyListener) {
            if (keyListener instanceof N1vNRFSd) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new N1vNRFSd(keyListener);
        }

        @Override // b23ek3.MY3jR.AAnYcst
        public void zDWsfFRp(boolean z10) {
            this.aXYSYCVY.zDWsfFRp(z10);
        }
    }

    public MY3jR(EditText editText, boolean z10) {
        HicDZW.oZ7qYn(editText, "editText cannot be null");
        this.eszJ2B0a = new C0757MY3jR(editText, z10);
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public InputConnection eLbhX59K(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.eszJ2B0a.eLbhX59K(inputConnection, editorInfo);
    }

    public KeyListener eszJ2B0a(KeyListener keyListener) {
        return this.eszJ2B0a.eszJ2B0a(keyListener);
    }

    public void zDWsfFRp(boolean z10) {
        this.eszJ2B0a.zDWsfFRp(z10);
    }
}
