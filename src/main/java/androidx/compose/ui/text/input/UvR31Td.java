package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td implements InputConnection {
    public final boolean aXYSYCVY;
    public int eLbhX59K;
    public final AXWzg4r eszJ2B0a;
    public int ivfTYNl;
    public boolean osx7Pl0E;
    public CWlPQz9u zDWsfFRp;
    public final List dUI84 = new ArrayList();
    public boolean oZ7qYn = true;

    public UvR31Td(CWlPQz9u cWlPQz9u, AXWzg4r aXWzg4r, boolean z10) {
        this.eszJ2B0a = aXWzg4r;
        this.aXYSYCVY = z10;
        this.zDWsfFRp = cWlPQz9u;
    }

    public final void aXYSYCVY(HicDZW hicDZW) {
        eLbhX59K();
        try {
            this.dUI84.add(hicDZW);
        } finally {
            zDWsfFRp();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.oZ7qYn;
        return z10 ? eLbhX59K() : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.dUI84.clear();
        this.eLbhX59K = 0;
        this.oZ7qYn = false;
        this.eszJ2B0a.ivfTYNl(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.oZ7qYn;
        return z10 ? this.aXYSYCVY : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            aXYSYCVY(new MY3jR(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    public final void dUI84(CWlPQz9u cWlPQz9u, JmXmcSi jmXmcSi) {
        if (this.oZ7qYn) {
            osx7Pl0E(cWlPQz9u);
            if (this.osx7Pl0E) {
                jmXmcSi.zDWsfFRp(this.ivfTYNl, XR9Xco.eszJ2B0a(cWlPQz9u));
            }
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E = cWlPQz9u.osx7Pl0E();
            int iQ1ORKN = kuh1mAB7Osx7Pl0E != null ? androidx.compose.ui.text.Kuh1mAB7.q1ORKN(kuh1mAB7Osx7Pl0E.jAM6dcNA()) : -1;
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = cWlPQz9u.osx7Pl0E();
            jmXmcSi.eszJ2B0a(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.dUI84()), androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()), iQ1ORKN, kuh1mAB7Osx7Pl0E2 != null ? androidx.compose.ui.text.Kuh1mAB7.qLLw0g(kuh1mAB7Osx7Pl0E2.jAM6dcNA()) : -1);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        aXYSYCVY(new W7Cnq5(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        aXYSYCVY(new GU39Hcg(i10, i11));
        return true;
    }

    public final boolean eLbhX59K() {
        this.eLbhX59K++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return zDWsfFRp();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        aXYSYCVY(new SFMiYa());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.zDWsfFRp.oZ7qYn(), androidx.compose.ui.text.Kuh1mAB7.q1ORKN(this.zDWsfFRp.dUI84()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.osx7Pl0E = z10;
        if (z10) {
            this.ivfTYNl = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return XR9Xco.eszJ2B0a(this.zDWsfFRp);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(this.zDWsfFRp.dUI84())) {
            return null;
        }
        return BgOcqi.eszJ2B0a(this.zDWsfFRp).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return BgOcqi.aXYSYCVY(this.zDWsfFRp, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return BgOcqi.eLbhX59K(this.zDWsfFRp, i10).toString();
    }

    public final void ivfTYNl(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    public final void osx7Pl0E(CWlPQz9u cWlPQz9u) {
        this.zDWsfFRp = cWlPQz9u;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    aXYSYCVY(new YcaGN(0, this.zDWsfFRp.oZ7qYn().length()));
                    break;
                case R.id.cut:
                    ivfTYNl(277);
                    break;
                case R.id.copy:
                    ivfTYNl(278);
                    break;
                case R.id.paste:
                    ivfTYNl(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iEszJ2B0a;
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.eLbhX59K();
                    break;
                case 3:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.dUI84();
                    break;
                case 4:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.oZ7qYn();
                    break;
                case 5:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.zDWsfFRp();
                    break;
                case 6:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.aXYSYCVY();
                    break;
                case 7:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.osx7Pl0E();
                    break;
                default:
                    iEszJ2B0a = NUIvmoc.aXYSYCVY.eszJ2B0a();
                    break;
            }
        } else {
            iEszJ2B0a = NUIvmoc.aXYSYCVY.eszJ2B0a();
        }
        this.eszJ2B0a.eLbhX59K(iEszJ2B0a);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = this.oZ7qYn;
        if (!z14) {
            return z14;
        }
        boolean z15 = false;
        boolean z16 = (i10 & 1) != 0;
        boolean z17 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z18 = (i10 & 16) != 0;
            boolean z19 = (i10 & 8) != 0;
            boolean z20 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z15 = true;
            }
            if (z18 || z19 || z20 || z15) {
                z11 = z15;
                z10 = z20;
                z13 = z19;
                z12 = z18;
            } else if (i11 >= 34) {
                z12 = true;
                z13 = true;
                z10 = true;
                z11 = true;
            } else {
                z11 = z15;
                z12 = true;
                z13 = true;
                z10 = true;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
            z13 = true;
        }
        this.eszJ2B0a.aXYSYCVY(z16, z17, z12, z13, z10, z11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        this.eszJ2B0a.eszJ2B0a(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            aXYSYCVY(new O0DWnU(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.oZ7qYn;
        if (z10) {
            aXYSYCVY(new QLaNltKD(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.oZ7qYn;
        if (!z10) {
            return z10;
        }
        aXYSYCVY(new YcaGN(i10, i11));
        return true;
    }

    public final boolean zDWsfFRp() {
        int i10 = this.eLbhX59K - 1;
        this.eLbhX59K = i10;
        if (i10 == 0 && !this.dUI84.isEmpty()) {
            this.eszJ2B0a.zDWsfFRp(CollectionsKt.toMutableList((Collection) this.dUI84));
            this.dUI84.clear();
        }
        return this.eLbhX59K > 0;
    }
}
