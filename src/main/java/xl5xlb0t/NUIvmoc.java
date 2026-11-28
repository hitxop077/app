package xl5xlb0t;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    public final boolean aXYSYCVY(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    public final void dUI84(ViewStructure viewStructure, AutofillId autofillId, int i10) {
        viewStructure.setAutofillId(autofillId, i10);
    }

    public final boolean eLbhX59K(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    public final AutofillId eszJ2B0a(ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    public final boolean ivfTYNl(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    public final void oZ7qYn(ViewStructure viewStructure, int i10) {
        viewStructure.setAutofillType(i10);
    }

    public final void osx7Pl0E(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    public final CharSequence rjljd6i(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    public final boolean zDWsfFRp(AutofillValue autofillValue) {
        return autofillValue.isText();
    }
}
