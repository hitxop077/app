package h0lz8lnm;

import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.MHwrO;
import androidx.camera.core.impl.Xad7syi;
import java.util.ArrayList;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static DuA2vx eszJ2B0a(String str, GMtmhHQ gMtmhHQ) {
        Xad7syi xad7syiEszJ2B0a = MHwrO.aXYSYCVY().eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        if (xad7syiEszJ2B0a.eszJ2B0a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(gMtmhHQ));
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(gMtmhHQ));
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.uTIfLNK0(gMtmhHQ))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.q1ORKN(gMtmhHQ))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(gMtmhHQ));
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.uTIfLNK0())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.dUI84())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.uYRSwDm())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.oZ7qYn(gMtmhHQ))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.rjljd6i())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.dUI84(gMtmhHQ))) {
            arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
        }
        if (xad7syiEszJ2B0a.eszJ2B0a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.oZ7qYn())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        DuA2vx duA2vx = new DuA2vx(arrayList);
        BcXKTU.eszJ2B0a("CameraQuirks", "camera2 CameraQuirks = " + DuA2vx.zDWsfFRp(duA2vx));
        return duA2vx;
    }
}
