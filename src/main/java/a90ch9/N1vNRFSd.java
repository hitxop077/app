package a90ch9;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static ContentCaptureSession eszJ2B0a(View view) {
            return view.getContentCaptureSession();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static AutofillId eszJ2B0a(View view) {
            return view.getAutofillId();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void eszJ2B0a(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }
    }

    public static LNd998w aXYSYCVY(View view) {
        ContentCaptureSession contentCaptureSessionEszJ2B0a;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionEszJ2B0a = AAnYcst.eszJ2B0a(view)) == null) {
            return null;
        }
        return LNd998w.osx7Pl0E(contentCaptureSessionEszJ2B0a, view);
    }

    public static void eLbhX59K(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            RFQ3AA8.eszJ2B0a(view, i10);
        }
    }

    public static a90ch9.AAnYcst eszJ2B0a(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return a90ch9.AAnYcst.aXYSYCVY(MY3jR.eszJ2B0a(view));
        }
        return null;
    }
}
