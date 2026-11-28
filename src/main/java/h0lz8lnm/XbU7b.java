package h0lz8lnm;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.Xad7syi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {
    public static List eszJ2B0a(Xad7syi xad7syi) {
        ArrayList arrayList = new ArrayList();
        if (xad7syi.eszJ2B0a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.dUI84())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (xad7syi.eszJ2B0a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.rjljd6i())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        if (xad7syi.eszJ2B0a(Nexus4AndroidLTargetAspectRatioQuirk.class, Nexus4AndroidLTargetAspectRatioQuirk.oZ7qYn())) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (xad7syi.eszJ2B0a(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.c1pvtY())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (xad7syi.eszJ2B0a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.dUI84())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (xad7syi.eszJ2B0a(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.dUI84())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (xad7syi.eszJ2B0a(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.dUI84())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (xad7syi.eszJ2B0a(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.q1ORKN())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (xad7syi.eszJ2B0a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.oZ7qYn())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (xad7syi.eszJ2B0a(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.oZ7qYn())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (xad7syi.eszJ2B0a(TextureViewIsClosedQuirk.class, TextureViewIsClosedQuirk.dUI84())) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (xad7syi.eszJ2B0a(CaptureSessionOnClosedNotCalledQuirk.class, CaptureSessionOnClosedNotCalledQuirk.dUI84())) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (xad7syi.eszJ2B0a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.dUI84())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (xad7syi.eszJ2B0a(ZslDisablerQuirk.class, ZslDisablerQuirk.zPJpxWz())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (xad7syi.eszJ2B0a(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.zPJpxWz())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (xad7syi.eszJ2B0a(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.oyaOvpOs())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (xad7syi.eszJ2B0a(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.dUI84())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (xad7syi.eszJ2B0a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.oZ7qYn())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (xad7syi.eszJ2B0a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.dUI84())) {
            arrayList.add(PreviewUnderExposureQuirk.eszJ2B0a);
        }
        if (xad7syi.eszJ2B0a(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.dUI84())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}
