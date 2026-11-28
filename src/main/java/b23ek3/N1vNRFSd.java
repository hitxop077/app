package b23ek3;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements KeyListener {
    public final MY3jR aXYSYCVY;
    public final KeyListener eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public boolean eszJ2B0a(Editable editable, int i10, KeyEvent keyEvent) {
            return androidx.emoji2.text.RFQ3AA8.rjljd6i(editable, i10, keyEvent);
        }
    }

    public N1vNRFSd(KeyListener keyListener) {
        this(keyListener, new MY3jR());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.eszJ2B0a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.eszJ2B0a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.aXYSYCVY.eszJ2B0a(editable, i10, keyEvent) || this.eszJ2B0a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.eszJ2B0a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.eszJ2B0a.onKeyUp(view, editable, i10, keyEvent);
    }

    public N1vNRFSd(KeyListener keyListener, MY3jR mY3jR) {
        this.eszJ2B0a = keyListener;
        this.aXYSYCVY = mY3jR;
    }
}
