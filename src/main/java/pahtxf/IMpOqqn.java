package pahtxf;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.CuakH3s9;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn {
    public final boolean eszJ2B0a;

    public IMpOqqn() {
        this.eszJ2B0a = h0lz8lnm.N1vNRFSd.aXYSYCVY(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public boolean aXYSYCVY(List list, boolean z10) {
        if (!this.eszJ2B0a || !z10) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it2.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public CuakH3s9 eszJ2B0a(CuakH3s9 cuakH3s9) {
        CuakH3s9.MY3jR mY3jR = new CuakH3s9.MY3jR();
        mY3jR.bsO5Vo(cuakH3s9.qLLw0g());
        Iterator it2 = cuakH3s9.rjljd6i().iterator();
        while (it2.hasNext()) {
            mY3jR.osx7Pl0E((BcXKTU) it2.next());
        }
        mY3jR.ivfTYNl(cuakH3s9.dUI84());
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        c1570MY3jR.osx7Pl0E(CaptureRequest.FLASH_MODE, 0);
        mY3jR.ivfTYNl(c1570MY3jR.eszJ2B0a());
        return mY3jR.oZ7qYn();
    }
}
