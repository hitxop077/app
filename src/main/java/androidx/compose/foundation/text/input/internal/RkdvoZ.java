package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final void aXYSYCVY(EditorInfo editorInfo, CharSequence charSequence, long j10, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, String[] strArr) {
        int iIvfTYNl = o5z56vt6.ivfTYNl();
        androidx.compose.ui.text.input.NUIvmoc.MY3jR mY3jR = androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY;
        int i10 = 3;
        int i11 = 6;
        if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.eszJ2B0a())) {
            if (!o5z56vt6.oZ7qYn()) {
                i11 = 0;
            }
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.ivfTYNl())) {
            i11 = 1;
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.eLbhX59K())) {
            i11 = 2;
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.zDWsfFRp())) {
            i11 = 5;
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.osx7Pl0E())) {
            i11 = 7;
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.dUI84())) {
            i11 = 3;
        } else if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.oZ7qYn())) {
            i11 = 4;
        } else if (!androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(iIvfTYNl, mY3jR.aXYSYCVY())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i11;
        o5z56vt6.dUI84();
        FjjWA4N.eszJ2B0a.eszJ2B0a(editorInfo, o5z56vt6.zDWsfFRp());
        int iOsx7Pl0E = o5z56vt6.osx7Pl0E();
        androidx.compose.ui.text.input.LksRT6.MY3jR mY3jR2 = androidx.compose.ui.text.input.LksRT6.aXYSYCVY;
        if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.oZ7qYn())) {
            i10 = 1;
        } else if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.eszJ2B0a())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i10 = 1;
        } else if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.zDWsfFRp())) {
            i10 = 2;
        } else if (!androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.dUI84())) {
            if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.zPJpxWz())) {
                i10 = 17;
            } else if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.eLbhX59K())) {
                i10 = 33;
            } else if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.osx7Pl0E())) {
                i10 = 129;
            } else if (androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.ivfTYNl())) {
                i10 = 18;
            } else {
                if (!androidx.compose.ui.text.input.LksRT6.uYRSwDm(iOsx7Pl0E, mY3jR2.aXYSYCVY())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i10 = 8194;
            }
        }
        editorInfo.inputType = i10;
        if (!o5z56vt6.oZ7qYn() && eszJ2B0a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (androidx.compose.ui.text.input.NUIvmoc.uTIfLNK0(o5z56vt6.ivfTYNl(), mY3jR.eszJ2B0a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (eszJ2B0a(editorInfo.inputType, 1)) {
            int iELbhX59K = o5z56vt6.eLbhX59K();
            androidx.compose.ui.text.input.H8UuVVi.MY3jR mY3jR3 = androidx.compose.ui.text.input.H8UuVVi.aXYSYCVY;
            if (androidx.compose.ui.text.input.H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.eszJ2B0a())) {
                editorInfo.inputType |= 4096;
            } else if (androidx.compose.ui.text.input.H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.ivfTYNl())) {
                editorInfo.inputType |= 8192;
            } else if (androidx.compose.ui.text.input.H8UuVVi.rjljd6i(iELbhX59K, mY3jR3.eLbhX59K())) {
                editorInfo.inputType |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            }
            if (o5z56vt6.aXYSYCVY()) {
                editorInfo.inputType |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            }
        }
        editorInfo.initialSelStart = androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10);
        editorInfo.initialSelEnd = androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10);
        yve55m.RFQ3AA8.osx7Pl0E(editorInfo, charSequence);
        if (strArr != null) {
            yve55m.RFQ3AA8.zDWsfFRp(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!androidx.compose.foundation.text.handwriting.LNd998w.eszJ2B0a() || androidx.compose.ui.text.input.LksRT6.uYRSwDm(o5z56vt6.osx7Pl0E(), mY3jR2.osx7Pl0E()) || androidx.compose.ui.text.input.LksRT6.uYRSwDm(o5z56vt6.osx7Pl0E(), mY3jR2.ivfTYNl())) {
            yve55m.RFQ3AA8.dUI84(editorInfo, false);
        } else {
            yve55m.RFQ3AA8.dUI84(editorInfo, true);
            LksRT6.eszJ2B0a.eszJ2B0a(editorInfo);
        }
    }

    public static /* synthetic */ void eLbhX59K(EditorInfo editorInfo, CharSequence charSequence, long j10, androidx.compose.ui.text.input.O5Z56VT6 o5z56vt6, String[] strArr, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            strArr = null;
        }
        aXYSYCVY(editorInfo, charSequence, j10, o5z56vt6, strArr);
    }

    public static final boolean eszJ2B0a(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
