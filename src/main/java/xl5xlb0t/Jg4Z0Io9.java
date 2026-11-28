package xl5xlb0t;

import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 extends AutofillManager$AutofillCallback {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

    public final void aXYSYCVY(LNd998w lNd998w) {
        lNd998w.eszJ2B0a().unregisterCallback(O5Z56VT6.eszJ2B0a(this));
    }

    public final void eszJ2B0a(LNd998w lNd998w) {
        lNd998w.eszJ2B0a().registerCallback(O5Z56VT6.eszJ2B0a(this));
    }

    public void onAutofillEvent(View view, int i10, int i11) {
        super.onAutofillEvent(view, i10, i11);
    }
}
