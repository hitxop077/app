package pahtxf;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa {
    public final ExtraSupportedOutputSizeQuirk aXYSYCVY = (ExtraSupportedOutputSizeQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(ExtraSupportedOutputSizeQuirk.class);
    public final N1vNRFSd eLbhX59K;
    public final String eszJ2B0a;

    public SFMiYa(String str) {
        this.eszJ2B0a = str;
        this.eLbhX59K = new N1vNRFSd(str);
    }

    public Size[] aXYSYCVY(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        eszJ2B0a(arrayList, i10);
        eLbhX59K(arrayList, i10);
        if (arrayList.isEmpty()) {
            BcXKTU.q1ORKN("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public final void eLbhX59K(List list, int i10) {
        List listEszJ2B0a = this.eLbhX59K.eszJ2B0a(i10);
        if (listEszJ2B0a.isEmpty()) {
            return;
        }
        list.removeAll(listEszJ2B0a);
    }

    public final void eszJ2B0a(List list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.aXYSYCVY;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrDUI84 = extraSupportedOutputSizeQuirk.dUI84(i10);
        if (sizeArrDUI84.length > 0) {
            list.addAll(Arrays.asList(sizeArrDUI84));
        }
    }
}
