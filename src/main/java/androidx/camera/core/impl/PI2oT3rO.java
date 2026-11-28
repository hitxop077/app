package androidx.camera.core.impl;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface PI2oT3rO extends ArqY6z {
    public static final D4KLUvX.MY3jR bsO5Vo;
    public static final D4KLUvX.MY3jR jAM6dcNA;
    public static final D4KLUvX.MY3jR mTWLV;
    public static final D4KLUvX.MY3jR n84TFkA9;
    public static final D4KLUvX.MY3jR oyaOvpOs;
    public static final D4KLUvX.MY3jR rJCQt16;
    public static final D4KLUvX.MY3jR rtsRj;
    public static final D4KLUvX.MY3jR uTIfLNK0 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.targetAspectRatio", nuw20tz.LNd998w.class);
    public static final D4KLUvX.MY3jR uYRSwDm;
    public static final D4KLUvX.MY3jR yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        Object eLbhX59K(Size size);

        Object eszJ2B0a(int i10);

        Object osx7Pl0E(v2muo1.RFQ3AA8 rfq3aa8);

        Object zDWsfFRp(int i10);
    }

    static {
        Class cls = Integer.TYPE;
        uYRSwDm = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.targetRotation", cls);
        yxejkub = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.appTargetRotation", cls);
        mTWLV = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.mirrorMode", cls);
        rJCQt16 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.targetResolution", Size.class);
        jAM6dcNA = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.defaultResolution", Size.class);
        rtsRj = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.maxResolution", Size.class);
        oyaOvpOs = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.supportedResolutions", List.class);
        n84TFkA9 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.resolutionSelector", v2muo1.RFQ3AA8.class);
        bsO5Vo = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void aNB31q(PI2oT3rO pI2oT3rO) {
        boolean zSVizei = pI2oT3rO.sVizei();
        boolean z10 = pI2oT3rO.wtGiK9b(null) != null;
        if (zSVizei && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (pI2oT3rO.sgXstV(null) != null) {
            if (zSVizei || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int bsO5Vo(int i10) {
        return ((Integer) zDWsfFRp(uYRSwDm, Integer.valueOf(i10))).intValue();
    }

    default v2muo1.RFQ3AA8 d3penA() {
        return (v2muo1.RFQ3AA8) eszJ2B0a(n84TFkA9);
    }

    default List eImdmIyv(List list) {
        List list2 = (List) zDWsfFRp(bsO5Vo, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default int egsKh(int i10) {
        return ((Integer) zDWsfFRp(mTWLV, Integer.valueOf(i10))).intValue();
    }

    default List qLLw0g(List list) {
        return (List) zDWsfFRp(oyaOvpOs, list);
    }

    default int rJCQt16(int i10) {
        return ((Integer) zDWsfFRp(yxejkub, Integer.valueOf(i10))).intValue();
    }

    default Size rjljd6i(Size size) {
        return (Size) zDWsfFRp(rtsRj, size);
    }

    default int rrOpSI() {
        return ((Integer) eszJ2B0a(uTIfLNK0)).intValue();
    }

    default boolean sVizei() {
        return ivfTYNl(uTIfLNK0);
    }

    default v2muo1.RFQ3AA8 sgXstV(v2muo1.RFQ3AA8 rfq3aa8) {
        return (v2muo1.RFQ3AA8) zDWsfFRp(n84TFkA9, rfq3aa8);
    }

    default Size wtGiK9b(Size size) {
        return (Size) zDWsfFRp(rJCQt16, size);
    }

    default Size yiLiUsMh(Size size) {
        return (Size) zDWsfFRp(jAM6dcNA, size);
    }
}
