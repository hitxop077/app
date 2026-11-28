package androidx.compose.runtime.saveable;

import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final HUx1xD eszJ2B0a = LksRT6.osx7Pl0E(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final W7Cnq5 invoke() {
            return null;
        }
    }

    public static final boolean eLbhX59K(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!CharsKt.isWhitespace(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final W7Cnq5 eszJ2B0a(Map map, Function1 function1) {
        return new GU39Hcg(map, function1);
    }

    public static final HUx1xD zDWsfFRp() {
        return eszJ2B0a;
    }
}
