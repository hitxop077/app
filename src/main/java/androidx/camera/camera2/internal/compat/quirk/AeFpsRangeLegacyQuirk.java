package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AeFpsRangeLegacyQuirk implements AeFpsRangeQuirk {
    public final Range eszJ2B0a;

    public AeFpsRangeLegacyQuirk(GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = rjljd6i((Range[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    public static boolean oZ7qYn(GMtmhHQ gMtmhHQ) {
        Integer num = (Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public final Range dUI84(Range range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / 1000;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / 1000;
        }
        return new Range(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    @Override // androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk
    public Range ivfTYNl() {
        Range range = this.eszJ2B0a;
        return range != null ? range : GAJbYy.eszJ2B0a;
    }

    public final Range rjljd6i(Range[] rangeArr) {
        Range range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range2 : rangeArr) {
                Range rangeDUI84 = dUI84(range2);
                if (((Integer) rangeDUI84.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeDUI84.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeDUI84;
                }
            }
        }
        return range;
    }
}
