package yse280u;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.collection.AliKj1I;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final AliKj1I eszJ2B0a = new AliKj1I(0, 1, null);

    public final TypedValue aXYSYCVY(Resources resources, int i10) {
        TypedValue typedValue;
        synchronized (this) {
            typedValue = (TypedValue) this.eszJ2B0a.eLbhX59K(i10);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i10, typedValue, true);
                this.eszJ2B0a.mTWLV(i10, typedValue);
            }
        }
        return typedValue;
    }

    public final void eszJ2B0a() {
        synchronized (this) {
            this.eszJ2B0a.rjljd6i();
            Unit unit = Unit.INSTANCE;
        }
    }
}
