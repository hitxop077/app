package fshvj5bu;

import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd {
    public final ImageCaptureFailedForSpecificCombinationQuirk eszJ2B0a = (ImageCaptureFailedForSpecificCombinationQuirk) dlk6iu4x.AAnYcst.aXYSYCVY(ImageCaptureFailedForSpecificCombinationQuirk.class);
    public final PreviewGreenTintQuirk aXYSYCVY = (PreviewGreenTintQuirk) dlk6iu4x.AAnYcst.aXYSYCVY(PreviewGreenTintQuirk.class);

    public boolean eszJ2B0a(String str, Collection collection) {
        ImageCaptureFailedForSpecificCombinationQuirk imageCaptureFailedForSpecificCombinationQuirk = this.eszJ2B0a;
        if (imageCaptureFailedForSpecificCombinationQuirk != null) {
            return imageCaptureFailedForSpecificCombinationQuirk.qLLw0g(str, collection);
        }
        if (this.aXYSYCVY != null) {
            return PreviewGreenTintQuirk.rjljd6i(str, collection);
        }
        return false;
    }
}
