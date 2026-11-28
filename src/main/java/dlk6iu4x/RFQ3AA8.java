package dlk6iu4x;

import androidx.camera.core.impl.Xad7syi;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static List eszJ2B0a(Xad7syi xad7syi) {
        ArrayList arrayList = new ArrayList();
        if (xad7syi.eszJ2B0a(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.q1ORKN())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (xad7syi.eszJ2B0a(SurfaceOrderQuirk.class, SurfaceOrderQuirk.dUI84())) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (xad7syi.eszJ2B0a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.oZ7qYn())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (xad7syi.eszJ2B0a(LowMemoryQuirk.class, LowMemoryQuirk.dUI84())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (xad7syi.eszJ2B0a(LargeJpegImageQuirk.class, LargeJpegImageQuirk.zPJpxWz())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (xad7syi.eszJ2B0a(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.qLLw0g())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        if (xad7syi.eszJ2B0a(ImageCaptureFailedForSpecificCombinationQuirk.class, ImageCaptureFailedForSpecificCombinationQuirk.zPJpxWz())) {
            arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
        }
        if (xad7syi.eszJ2B0a(PreviewGreenTintQuirk.class, PreviewGreenTintQuirk.oZ7qYn())) {
            arrayList.add(PreviewGreenTintQuirk.eszJ2B0a);
        }
        return arrayList;
    }
}
