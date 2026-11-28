package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.platform.KPH7ZX6;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.focus.VVpVRy $focusManager;
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.focus.VVpVRy vVpVRy, PGzD6265 pGzD6265) {
            super(1);
            this.$focusManager = vVpVRy;
            this.$state = pGzD6265;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m99invokeZmokQxo(((ye1h9u.AAnYcst) obj).osx7Pl0E());
        }

        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m99invokeZmokQxo(KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zRjljd6i = false;
            if (device != null && device.supportsSource(p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI) && !device.isVirtual() && ye1h9u.RFQ3AA8.ivfTYNl(ye1h9u.LNd998w.aXYSYCVY(keyEvent), ye1h9u.RFQ3AA8.eszJ2B0a.eszJ2B0a()) && keyEvent.getSource() != 257) {
                if (CWlPQz9u.eLbhX59K(keyEvent, 19)) {
                    zRjljd6i = this.$focusManager.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.oZ7qYn());
                } else if (CWlPQz9u.eLbhX59K(keyEvent, 20)) {
                    zRjljd6i = this.$focusManager.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.eszJ2B0a());
                } else if (CWlPQz9u.eLbhX59K(keyEvent, 21)) {
                    zRjljd6i = this.$focusManager.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.zDWsfFRp());
                } else if (CWlPQz9u.eLbhX59K(keyEvent, 22)) {
                    zRjljd6i = this.$focusManager.rjljd6i(androidx.compose.ui.focus.N1vNRFSd.aXYSYCVY.dUI84());
                } else if (CWlPQz9u.eLbhX59K(keyEvent, 23)) {
                    KPH7ZX6 kph7zx6OZ7qYn = this.$state.oZ7qYn();
                    if (kph7zx6OZ7qYn != null) {
                        kph7zx6OZ7qYn.show();
                    }
                    zRjljd6i = true;
                }
            }
            return Boolean.valueOf(zRjljd6i);
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, PGzD6265 pGzD6265, androidx.compose.ui.focus.VVpVRy vVpVRy) {
        return androidx.compose.ui.input.key.MY3jR.aXYSYCVY(jqavh, new MY3jR(vVpVRy, pGzD6265));
    }

    public static final boolean eLbhX59K(KeyEvent keyEvent, int i10) {
        return ye1h9u.W7Cnq5.aXYSYCVY(ye1h9u.LNd998w.eszJ2B0a(keyEvent)) == i10;
    }
}
