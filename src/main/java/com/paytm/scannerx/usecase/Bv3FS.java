package com.paytm.scannerx.usecase;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import androidx.camera.camera2.internal.compat.CWlPQz9u;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements JQAVH {
    public final Lazy aXYSYCVY;
    public final CWlPQz9u eszJ2B0a;

    public Bv3FS(CWlPQz9u cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.eszJ2B0a = cameraManager;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: com.paytm.scannerx.usecase.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.aXYSYCVY(this.njNibPNp);
            }
        });
    }

    public static final ClosedRange aXYSYCVY(Bv3FS bv3FS) {
        return bv3FS.eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    public final ClosedRange eLbhX59K() {
        Object objM429constructorimpl;
        String str;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo;
        try {
            Result.Companion companion = Result.INSTANCE;
            String[] strArrZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(strArrZDWsfFRp, "getCameraIdList(...)");
            int length = strArrZDWsfFRp.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    str = null;
                    break;
                }
                str = strArrZDWsfFRp[i10];
                GMtmhHQ gMtmhHQELbhX59K = this.eszJ2B0a.eLbhX59K(str);
                Intrinsics.checkNotNullExpressionValue(gMtmhHQELbhX59K, "getCameraCharacteristicsCompat(...)");
                Integer num = (Integer) gMtmhHQELbhX59K.eszJ2B0a(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 1) {
                    break;
                }
                i10++;
            }
            if (str == null) {
                closedFloatingPointRangeRangeTo = null;
            } else {
                GMtmhHQ gMtmhHQELbhX59K2 = this.eszJ2B0a.eLbhX59K(str);
                Intrinsics.checkNotNullExpressionValue(gMtmhHQELbhX59K2, "getCameraCharacteristicsCompat(...)");
                if (Build.VERSION.SDK_INT >= 30) {
                    Range range = (Range) gMtmhHQELbhX59K2.eszJ2B0a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
                    if (range != null) {
                        Object lower = range.getLower();
                        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                        float fFloatValue = ((Number) lower).floatValue();
                        Object upper = range.getUpper();
                        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(fFloatValue, ((Number) upper).floatValue());
                    } else {
                        closedFloatingPointRangeRangeTo = null;
                    }
                } else {
                    Float f10 = (Float) gMtmhHQELbhX59K2.eszJ2B0a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
                    if (f10 != null) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(1.0f, f10.floatValue());
                    } else {
                        closedFloatingPointRangeRangeTo = null;
                    }
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(closedFloatingPointRangeRangeTo);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (ClosedRange) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    @Override // com.paytm.scannerx.usecase.JQAVH
    public ClosedRange invoke() {
        return zDWsfFRp();
    }

    public final ClosedRange zDWsfFRp() {
        return (ClosedRange) this.aXYSYCVY.getValue();
    }
}
