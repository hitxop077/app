package i2uzw;

import androidx.camera.core.impl.Xad7syi;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static List eszJ2B0a(Xad7syi xad7syi) {
        ArrayList arrayList = new ArrayList();
        if (xad7syi.eszJ2B0a(SurfaceViewStretchedQuirk.class, SurfaceViewStretchedQuirk.zPJpxWz())) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (xad7syi.eszJ2B0a(SurfaceViewNotCroppedByParentQuirk.class, SurfaceViewNotCroppedByParentQuirk.dUI84())) {
            arrayList.add(new SurfaceViewNotCroppedByParentQuirk());
        }
        return arrayList;
    }
}
