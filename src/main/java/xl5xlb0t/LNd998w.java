package xl5xlb0t;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements W7Cnq5 {
    public final XR9Xco aXYSYCVY;
    public final AutofillManager eLbhX59K;
    public final View eszJ2B0a;

    public LNd998w(View view, XR9Xco xR9Xco) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = xR9Xco;
        AutofillManager autofillManagerEszJ2B0a = AAnYcst.eszJ2B0a(view.getContext().getSystemService(MY3jR.eszJ2B0a()));
        if (autofillManagerEszJ2B0a == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.eLbhX59K = autofillManagerEszJ2B0a;
        view.setImportantForAutofill(1);
    }

    public final XR9Xco aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final View eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final AutofillManager eszJ2B0a() {
        return this.eLbhX59K;
    }
}
