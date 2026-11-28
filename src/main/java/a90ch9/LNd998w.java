package a90ch9;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w {
    public final View aXYSYCVY;
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static ViewStructure aXYSYCVY(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        public static ViewStructure eLbhX59K(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j10);
        }

        public static AutofillId eszJ2B0a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newAutofillId(autofillId, j10);
        }

        public static void ivfTYNl(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        public static void osx7Pl0E(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }

        public static void zDWsfFRp(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Bundle eszJ2B0a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void eszJ2B0a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    public LNd998w(ContentCaptureSession contentCaptureSession, View view) {
        this.eszJ2B0a = contentCaptureSession;
        this.aXYSYCVY = view;
    }

    public static LNd998w osx7Pl0E(ContentCaptureSession contentCaptureSession, View view) {
        return new LNd998w(contentCaptureSession, view);
    }

    public XbU7b aXYSYCVY(AutofillId autofillId, long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return XbU7b.rjljd6i(AAnYcst.eLbhX59K(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), autofillId, j10));
        }
        return null;
    }

    public void eLbhX59K(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            AAnYcst.ivfTYNl(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), autofillId, charSequence);
        }
    }

    public AutofillId eszJ2B0a(long j10) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionEszJ2B0a = a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a);
        a90ch9.AAnYcst aAnYcstEszJ2B0a = N1vNRFSd.eszJ2B0a(this.aXYSYCVY);
        Objects.requireNonNull(aAnYcstEszJ2B0a);
        return AAnYcst.eszJ2B0a(contentCaptureSessionEszJ2B0a, aAnYcstEszJ2B0a.eszJ2B0a(), j10);
    }

    public void ivfTYNl(long[] jArr) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            ContentCaptureSession contentCaptureSessionEszJ2B0a = a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a);
            a90ch9.AAnYcst aAnYcstEszJ2B0a = N1vNRFSd.eszJ2B0a(this.aXYSYCVY);
            Objects.requireNonNull(aAnYcstEszJ2B0a);
            AAnYcst.osx7Pl0E(contentCaptureSessionEszJ2B0a, aAnYcstEszJ2B0a.eszJ2B0a(), jArr);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureAXYSYCVY = AAnYcst.aXYSYCVY(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), this.aXYSYCVY);
            MY3jR.eszJ2B0a(viewStructureAXYSYCVY).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            AAnYcst.zDWsfFRp(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), viewStructureAXYSYCVY);
            ContentCaptureSession contentCaptureSessionEszJ2B0a2 = a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a);
            a90ch9.AAnYcst aAnYcstEszJ2B0a2 = N1vNRFSd.eszJ2B0a(this.aXYSYCVY);
            Objects.requireNonNull(aAnYcstEszJ2B0a2);
            AAnYcst.osx7Pl0E(contentCaptureSessionEszJ2B0a2, aAnYcstEszJ2B0a2.eszJ2B0a(), jArr);
            ViewStructure viewStructureAXYSYCVY2 = AAnYcst.aXYSYCVY(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), this.aXYSYCVY);
            MY3jR.eszJ2B0a(viewStructureAXYSYCVY2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            AAnYcst.zDWsfFRp(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), viewStructureAXYSYCVY2);
        }
    }

    public void zDWsfFRp(List list) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            RFQ3AA8.eszJ2B0a(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), list);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureAXYSYCVY = AAnYcst.aXYSYCVY(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), this.aXYSYCVY);
            MY3jR.eszJ2B0a(viewStructureAXYSYCVY).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            AAnYcst.zDWsfFRp(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), viewStructureAXYSYCVY);
            for (int i11 = 0; i11 < list.size(); i11++) {
                AAnYcst.zDWsfFRp(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), (ViewStructure) list.get(i11));
            }
            ViewStructure viewStructureAXYSYCVY2 = AAnYcst.aXYSYCVY(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), this.aXYSYCVY);
            MY3jR.eszJ2B0a(viewStructureAXYSYCVY2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            AAnYcst.zDWsfFRp(a90ch9.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), viewStructureAXYSYCVY2);
        }
    }
}
