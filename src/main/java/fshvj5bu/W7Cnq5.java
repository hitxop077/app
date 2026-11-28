package fshvj5bu;

import android.media.MediaCodec;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import nuw20tz.HUwff;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 {
    public final boolean eszJ2B0a;

    public W7Cnq5() {
        this.eszJ2B0a = dlk6iu4x.AAnYcst.aXYSYCVY(SurfaceOrderQuirk.class) != null;
    }

    public static /* synthetic */ int eszJ2B0a(W7Cnq5 w7Cnq5, EzDLb.XbU7b xbU7b, EzDLb.XbU7b xbU7b2) {
        w7Cnq5.getClass();
        return w7Cnq5.aXYSYCVY(xbU7b.osx7Pl0E()) - w7Cnq5.aXYSYCVY(xbU7b2.osx7Pl0E());
    }

    public final int aXYSYCVY(BcXKTU bcXKTU) {
        if (bcXKTU.dUI84() == MediaCodec.class) {
            return 2;
        }
        return (bcXKTU.dUI84() == HUwff.class || bcXKTU.dUI84() == n71byuu.W7Cnq5.class) ? 0 : 1;
    }

    public void eLbhX59K(List list) {
        if (this.eszJ2B0a) {
            Collections.sort(list, new Comparator() { // from class: fshvj5bu.XbU7b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return W7Cnq5.eszJ2B0a(this.njNibPNp, (EzDLb.XbU7b) obj, (EzDLb.XbU7b) obj2);
                }
            });
        }
    }
}
