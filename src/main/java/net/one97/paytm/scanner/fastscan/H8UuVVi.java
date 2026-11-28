package net.one97.paytm.scanner.fastscan;

import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.CWlPQz9u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(H8UuVVi.dUI84());
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.fastscan.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H8UuVVi.eLbhX59K();
        }
    });

    public static final boolean dUI84() {
        return !ArraysKt.contains(new Integer[]{null, 2, 0}, zDWsfFRp());
    }

    public static final Integer eLbhX59K() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(T4.MY3jR.eszJ2B0a.get());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Application application = (Application) objM429constructorimpl;
        if (application != null) {
            return eszJ2B0a.ivfTYNl(application);
        }
        return null;
    }

    public static final boolean osx7Pl0E() {
        return ((Boolean) aXYSYCVY.getValue()).booleanValue();
    }

    public static final Integer zDWsfFRp() {
        return (Integer) eLbhX59K.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:3:0x0002, B:5:0x001a, B:11:0x0037, B:8:0x0030, B:17:0x003f), top: B:28:0x0002 }] */
    public final Integer ivfTYNl(Context context) {
        try {
            Result.Companion companion = Result.INSTANCE;
            CWlPQz9u cWlPQz9uEszJ2B0a = CWlPQz9u.eszJ2B0a(context);
            Intrinsics.checkNotNullExpressionValue(cWlPQz9uEszJ2B0a, "from(...)");
            String[] strArrZDWsfFRp = cWlPQz9uEszJ2B0a.zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(strArrZDWsfFRp, "getCameraIdList(...)");
            for (String str : strArrZDWsfFRp) {
                androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQELbhX59K = cWlPQz9uEszJ2B0a.eLbhX59K(str);
                Intrinsics.checkNotNullExpressionValue(gMtmhHQELbhX59K, "getCameraCharacteristicsCompat(...)");
                Integer num = (Integer) gMtmhHQELbhX59K.eszJ2B0a(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 1) {
                    if (str == null) {
                        return null;
                    }
                    return (Integer) cWlPQz9uEszJ2B0a.eLbhX59K(str).eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                }
            }
            str = null;
            if (str == null) {
                return null;
            }
            return (Integer) cWlPQz9uEszJ2B0a.eLbhX59K(str).eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                Ac.HicDZW.zDWsfFRp(new RuntimeException("Error occurred while getting Camera supported hardware level", thM432exceptionOrNullimpl));
            }
            return (Integer) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
    }
}
