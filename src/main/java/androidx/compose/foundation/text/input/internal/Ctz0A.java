package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.ui.platform.TEyEX;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Ctz0A implements InputConnection {
    public final boolean aXYSYCVY;
    public androidx.compose.ui.text.input.CWlPQz9u dUI84;
    public final androidx.compose.foundation.text.PGzD6265 eLbhX59K;
    public final KpPYc30 eszJ2B0a;
    public final TEyEX ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public boolean rjljd6i;
    public final androidx.compose.foundation.text.selection.ZKBAd zDWsfFRp;
    public final List zPJpxWz = new ArrayList();
    public boolean qLLw0g = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.text.input.HicDZW) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.text.input.HicDZW hicDZW) {
            Ctz0A.this.eLbhX59K(hicDZW);
        }
    }

    public Ctz0A(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, KpPYc30 kpPYc30, boolean z10, androidx.compose.foundation.text.PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, TEyEX tEyEX) {
        this.eszJ2B0a = kpPYc30;
        this.aXYSYCVY = z10;
        this.eLbhX59K = pGzD6265;
        this.zDWsfFRp = zKBAd;
        this.ivfTYNl = tEyEX;
        this.dUI84 = cWlPQz9u;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.qLLw0g;
        return z10 ? zDWsfFRp() : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.zPJpxWz.clear();
        this.osx7Pl0E = 0;
        this.qLLw0g = false;
        this.eszJ2B0a.ivfTYNl(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.qLLw0g;
        return z10 ? this.aXYSYCVY : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            eLbhX59K(new androidx.compose.ui.text.input.MY3jR(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    public final void dUI84(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        this.dUI84 = cWlPQz9u;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        eLbhX59K(new androidx.compose.ui.text.input.W7Cnq5(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        eLbhX59K(new androidx.compose.ui.text.input.GU39Hcg(i10, i11));
        return true;
    }

    public final void eLbhX59K(androidx.compose.ui.text.input.HicDZW hicDZW) {
        zDWsfFRp();
        try {
            this.zPJpxWz.add(hicDZW);
        } finally {
            ivfTYNl();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return ivfTYNl();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        eLbhX59K(new androidx.compose.ui.text.input.SFMiYa());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.dUI84.oZ7qYn(), androidx.compose.ui.text.Kuh1mAB7.q1ORKN(this.dUI84.dUI84()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.rjljd6i = z10;
        if (z10) {
            this.oZ7qYn = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return OhhnIqrf.aXYSYCVY(this.dUI84);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(this.dUI84.dUI84())) {
            return null;
        }
        return androidx.compose.ui.text.input.BgOcqi.eszJ2B0a(this.dUI84).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return androidx.compose.ui.text.input.BgOcqi.aXYSYCVY(this.dUI84, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return androidx.compose.ui.text.input.BgOcqi.eLbhX59K(this.dUI84, i10).toString();
    }

    public final boolean ivfTYNl() {
        int i10 = this.osx7Pl0E - 1;
        this.osx7Pl0E = i10;
        if (i10 == 0 && !this.zPJpxWz.isEmpty()) {
            this.eszJ2B0a.zDWsfFRp(CollectionsKt.toMutableList((Collection) this.zPJpxWz));
            this.zPJpxWz.clear();
        }
        return this.osx7Pl0E > 0;
    }

    public final void oZ7qYn(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, FtRxP0tp ftRxP0tp) {
        if (this.qLLw0g) {
            dUI84(cWlPQz9u);
            if (this.rjljd6i) {
                ftRxP0tp.zDWsfFRp(this.oZ7qYn, OhhnIqrf.aXYSYCVY(cWlPQz9u));
            }
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E = cWlPQz9u.osx7Pl0E();
            int iQ1ORKN = kuh1mAB7Osx7Pl0E != null ? androidx.compose.ui.text.Kuh1mAB7.q1ORKN(kuh1mAB7Osx7Pl0E.jAM6dcNA()) : -1;
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = cWlPQz9u.osx7Pl0E();
            ftRxP0tp.eszJ2B0a(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(cWlPQz9u.dUI84()), androidx.compose.ui.text.Kuh1mAB7.qLLw0g(cWlPQz9u.dUI84()), iQ1ORKN, kuh1mAB7Osx7Pl0E2 != null ? androidx.compose.ui.text.Kuh1mAB7.qLLw0g(kuh1mAB7Osx7Pl0E2.jAM6dcNA()) : -1);
        }
    }

    public final void osx7Pl0E(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    eLbhX59K(new androidx.compose.ui.text.input.YcaGN(0, this.dUI84.oZ7qYn().length()));
                    break;
                case R.id.cut:
                    osx7Pl0E(277);
                    break;
                case R.id.copy:
                    osx7Pl0E(278);
                    break;
                case R.id.paste:
                    osx7Pl0E(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iEszJ2B0a;
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.eLbhX59K();
                    break;
                case 3:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.dUI84();
                    break;
                case 4:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.oZ7qYn();
                    break;
                case 5:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.zDWsfFRp();
                    break;
                case 6:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY();
                    break;
                case 7:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.osx7Pl0E();
                    break;
                default:
                    iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.eszJ2B0a();
                    break;
            }
        } else {
            iEszJ2B0a = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.eszJ2B0a();
        }
        this.eszJ2B0a.eLbhX59K(iEszJ2B0a);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            RFQ3AA8.eszJ2B0a.aXYSYCVY(this.eLbhX59K, this.zDWsfFRp, handwritingGesture, this.ivfTYNl, executor, intConsumer, new MY3jR());
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return RFQ3AA8.eszJ2B0a.zDWsfFRp(this.eLbhX59K, this.zDWsfFRp, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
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
        boolean z14 = this.qLLw0g;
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
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        this.eszJ2B0a.eszJ2B0a(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            eLbhX59K(new androidx.compose.ui.text.input.O0DWnU(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.qLLw0g;
        if (z10) {
            eLbhX59K(new androidx.compose.ui.text.input.QLaNltKD(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.qLLw0g;
        if (!z10) {
            return z10;
        }
        eLbhX59K(new androidx.compose.ui.text.input.YcaGN(i10, i11));
        return true;
    }

    public final boolean zDWsfFRp() {
        this.osx7Pl0E++;
        return true;
    }
}
