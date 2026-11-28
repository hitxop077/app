package Fm;

import Ac.HicDZW;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.util.SizeF;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import n0wir8t.Lx1jI;
import net.one97.paytm.scanner.models.CameraAttribute;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static CameraAttribute zDWsfFRp;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = AAnYcst.class.getSimpleName();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Fm.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.aXYSYCVY();
        }
    });

    public static final CameraManager aXYSYCVY() {
        return (CameraManager) Ec.MY3jR.eszJ2B0a().getContext().getSystemService("camera");
    }

    public final String dUI84() {
        return aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    public final CameraAttribute eLbhX59K() {
        float f10;
        float f11;
        float f12;
        DynamicRangeProfiles dynamicRangeProfilesEszJ2B0a;
        CameraAttribute cameraAttribute = zDWsfFRp;
        if (cameraAttribute != null) {
            Objects.toString(cameraAttribute);
            return zDWsfFRp;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String strOsx7Pl0E = osx7Pl0E();
            Set supportedProfiles = null;
            if (strOsx7Pl0E == null) {
                return null;
            }
            CameraManager cameraManagerZDWsfFRp = zDWsfFRp();
            CameraCharacteristics cameraCharacteristics = cameraManagerZDWsfFRp != null ? cameraManagerZDWsfFRp.getCameraCharacteristics(strOsx7Pl0E) : null;
            float[] fArr = cameraCharacteristics != null ? (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS) : null;
            float f13 = 0.0f;
            int i10 = 0;
            if (fArr == null) {
                f10 = 0.0f;
                f11 = 0.0f;
            } else {
                if (fArr.length == 0) {
                    f10 = 0.0f;
                    f11 = 0.0f;
                } else if (fArr.length > 1) {
                    ArraysKt.sort(fArr);
                    f11 = fArr[0];
                    f10 = fArr[fArr.length - 1];
                } else {
                    f11 = fArr[0];
                    f10 = 0.0f;
                }
            }
            SizeF sizeF = cameraCharacteristics != null ? (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE) : null;
            float[] fArr2 = cameraCharacteristics != null ? (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES) : null;
            if (fArr2 == null) {
                f12 = 0.0f;
            } else {
                if (fArr2.length == 0) {
                    f12 = 0.0f;
                } else if (fArr2.length > 1) {
                    ArraysKt.sort(fArr2);
                    f13 = fArr2[0];
                    f12 = fArr2[fArr2.length - 1];
                } else {
                    float f14 = fArr2[0];
                    f12 = 0.0f;
                    f13 = f14;
                }
            }
            float f15 = f10 / f11;
            int[] iArr = cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES) : null;
            if (iArr != null) {
                int length = iArr.length;
                int i11 = 0;
                while (i10 < length) {
                    if (iArr[i10] == 18) {
                        i11 = 1;
                    }
                    i10++;
                }
                i10 = i11;
            }
            if (i10 != 0) {
                if (Build.VERSION.SDK_INT >= 33 && cameraCharacteristics != null && (dynamicRangeProfilesEszJ2B0a = Lx1jI.eszJ2B0a(cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
                    supportedProfiles = dynamicRangeProfilesEszJ2B0a.getSupportedProfiles();
                }
                Objects.toString(supportedProfiles);
            }
            CameraAttribute cameraAttribute2 = new CameraAttribute(Float.valueOf(f11), Float.valueOf(f10), Float.valueOf(f13), Float.valueOf(f12), sizeF, Float.valueOf(f15), supportedProfiles);
            zDWsfFRp = cameraAttribute2;
            return cameraAttribute2;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(Result.m429constructorimpl(ResultKt.createFailure(th2)));
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
                HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
            }
            return zDWsfFRp;
        }
    }

    public final Integer ivfTYNl() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d A[RETURN] */
    public final String osx7Pl0E() {
        String[] cameraIdList;
        Integer num;
        CameraManager cameraManagerZDWsfFRp = zDWsfFRp();
        if (cameraManagerZDWsfFRp != null && (cameraIdList = cameraManagerZDWsfFRp.getCameraIdList()) != null) {
            for (String str : cameraIdList) {
                CameraManager cameraManagerZDWsfFRp2 = eszJ2B0a.zDWsfFRp();
                CameraCharacteristics cameraCharacteristics = cameraManagerZDWsfFRp2 != null ? cameraManagerZDWsfFRp2.getCameraCharacteristics(str) : null;
                if (cameraCharacteristics != null && (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)) != null && num.intValue() == 1) {
                    if (str == null) {
                        return str;
                    }
                }
            }
            str = null;
            if (str == null) {
                return str;
            }
        }
        return null;
    }

    public final CameraManager zDWsfFRp() {
        return (CameraManager) eLbhX59K.getValue();
    }
}
