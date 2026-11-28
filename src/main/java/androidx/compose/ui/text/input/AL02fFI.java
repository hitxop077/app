package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AL02fFI {
    public static final boolean dUI84(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void ivfTYNl(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.ZQB7k
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                AL02fFI.osx7Pl0E(runnable, j10);
            }
        });
    }

    public static final void oZ7qYn(EditorInfo editorInfo, O5Z56VT6 o5z56vt6, CWlPQz9u cWlPQz9u) {
        int iIvfTYNl = o5z56vt6.ivfTYNl();
        NUIvmoc.MY3jR mY3jR = NUIvmoc.aXYSYCVY;
        int i10 = 6;
        if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.eszJ2B0a())) {
            if (!o5z56vt6.oZ7qYn()) {
                i10 = 0;
            }
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.ivfTYNl())) {
            i10 = 1;
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.eLbhX59K())) {
            i10 = 2;
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.zDWsfFRp())) {
            i10 = 5;
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.osx7Pl0E())) {
            i10 = 7;
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.dUI84())) {
            i10 = 3;
        } else if (NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.oZ7qYn())) {
            i10 = 4;
        } else if (!NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.aXYSYCVY())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i10;
        o5z56vt6.dUI84();
        int iOsx7Pl0E = o5z56vt6.osx7Pl0E();
        LksRT6.MY3jR mY3jR2 = LksRT6.aXYSYCVY;
        if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.oZ7qYn())) {
            editorInfo.inputType = 1;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.eszJ2B0a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.zDWsfFRp())) {
            editorInfo.inputType = 2;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.dUI84())) {
            editorInfo.inputType = 3;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.zPJpxWz())) {
            editorInfo.inputType = 17;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.eLbhX59K())) {
            editorInfo.inputType = 33;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.osx7Pl0E())) {
            editorInfo.inputType = 129;
        } else if (LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.ivfTYNl())) {
            editorInfo.inputType = 18;
        } else {
            if (!LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.aXYSYCVY())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!o5z56vt6.oZ7qYn() && dUI84(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (NUIvmoc.uTIfLNK0(o5z56vt6.ivfTYNl(), mY3jR.eszJ2B0a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (dUI84(editorInfo.inputType, 1)) {
            int iELbhX59K = o5z56vt6.eLbhX59K();
            H8UuVVi.MY3jR mY3jR3 = H8UuVVi.aXYSYCVY;
            if (H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.eszJ2B0a())) {
                editorInfo.inputType |= 4096;
            } else if (H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.ivfTYNl())) {
                editorInfo.inputType |= 8192;
            } else if (H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.eLbhX59K())) {
                editorInfo.inputType |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            }
            if (o5z56vt6.aXYSYCVY()) {
                editorInfo.inputType |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            }
        }
        editorInfo.initialSelStart = androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(cWlPQz9u.dUI84());
        editorInfo.initialSelEnd = androidx.compose.ui.text.Kuh1mAB7.rjljd6i(cWlPQz9u.dUI84());
        yve55m.RFQ3AA8.osx7Pl0E(editorInfo, cWlPQz9u.oZ7qYn());
        editorInfo.imeOptions |= 33554432;
    }

    public static final void osx7Pl0E(Runnable runnable, long j10) {
        runnable.run();
    }

    public static final void rjljd6i(EditorInfo editorInfo) {
        if (androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            androidx.emoji2.text.RFQ3AA8.eLbhX59K().c1pvtY(editorInfo);
        }
    }

    public static final Executor zDWsfFRp(final Choreographer choreographer) {
        return new Executor() { // from class: androidx.compose.ui.text.input.ZTkvew3
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                AL02fFI.ivfTYNl(choreographer, runnable);
            }
        };
    }
}
