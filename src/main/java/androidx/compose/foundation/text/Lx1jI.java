package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public Integer eszJ2B0a;

    public final Integer eszJ2B0a(KeyEvent keyEvent) {
        int iELbhX59K = ye1h9u.LNd998w.eLbhX59K(keyEvent);
        if ((Integer.MIN_VALUE & iELbhX59K) != 0) {
            this.eszJ2B0a = Integer.valueOf(iELbhX59K & IntCompanionObject.MAX_VALUE);
            return null;
        }
        Integer num = this.eszJ2B0a;
        if (num == null) {
            return Integer.valueOf(iELbhX59K);
        }
        this.eszJ2B0a = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iELbhX59K));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        return num2 == null ? Integer.valueOf(iELbhX59K) : num2;
    }
}
