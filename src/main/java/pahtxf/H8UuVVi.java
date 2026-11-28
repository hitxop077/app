package pahtxf;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi {
    public static final Size aXYSYCVY = new Size(320, 240);
    public static final Comparator eLbhX59K = new irvr1b.LNd998w();
    public final RepeatingStreamConstraintForVideoRecordingQuirk eszJ2B0a = (RepeatingStreamConstraintForVideoRecordingQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    public Size[] eszJ2B0a(Size[] sizeArr) {
        if (this.eszJ2B0a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.dUI84()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (eLbhX59K.compare(size, aXYSYCVY) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
