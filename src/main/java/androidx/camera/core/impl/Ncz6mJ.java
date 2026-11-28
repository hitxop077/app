package androidx.camera.core.impl;

import android.util.Range;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface Ncz6mJ extends o6e1e5.Gyx10a, IDClkQ0 {
    public static final D4KLUvX.MY3jR ceTXybVl;
    public static final D4KLUvX.MY3jR d3penA;
    public static final D4KLUvX.MY3jR eTQUrp;
    public static final D4KLUvX.MY3jR egsKh;
    public static final D4KLUvX.MY3jR f4bPf;
    public static final D4KLUvX.MY3jR fk0tr;
    public static final D4KLUvX.MY3jR gA0EO;
    public static final D4KLUvX.MY3jR jdF33N;
    public static final D4KLUvX.MY3jR nyeBEo;
    public static final D4KLUvX.MY3jR wtGiK9b;
    public static final D4KLUvX.MY3jR z3luKc;
    public static final D4KLUvX.MY3jR sMxPLer = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.defaultSessionConfig", EzDLb.class);
    public static final D4KLUvX.MY3jR c1pvtY = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.defaultCaptureConfig", CuakH3s9.class);
    public static final D4KLUvX.MY3jR eImdmIyv = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.sessionConfigUnpacker", EzDLb.N1vNRFSd.class);
    public static final D4KLUvX.MY3jR mK94T = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.captureConfigUnpacker", CuakH3s9.AAnYcst.class);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst extends nuw20tz.I1KGSb0S {
        Ncz6mJ ivfTYNl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements l0cqwz.ZnYtB8l.AAnYcst {
        public MY3jR() {
        }

        @Override // l0cqwz.ZnYtB8l.AAnYcst
        public l0cqwz.ZnYtB8l eszJ2B0a(l0cqwz.PGzD6265 pGzD6265) {
            return new l0cqwz.TPlO3(pGzD6265);
        }
    }

    static {
        Class cls = Integer.TYPE;
        eTQUrp = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        nyeBEo = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.sessionType", cls);
        wtGiK9b = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.targetFrameRate", Range.class);
        jdF33N = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class);
        Class cls2 = Boolean.TYPE;
        gA0EO = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.zslDisabled", cls2);
        fk0tr = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.highResolutionDisabled", cls2);
        z3luKc = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.captureType", CkUmZ9.AAnYcst.class);
        egsKh = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.previewStabilizationMode", cls);
        ceTXybVl = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.videoStabilizationMode", cls);
        d3penA = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.takePictureManagerProvider", l0cqwz.ZnYtB8l.AAnYcst.class);
        f4bPf = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.streamUseCase", PxxW8Q1.class);
    }

    default PxxW8Q1 bzHsCEa() {
        PxxW8Q1 pxxW8Q1 = (PxxW8Q1) zDWsfFRp(f4bPf, PxxW8Q1.DEFAULT);
        Objects.requireNonNull(pxxW8Q1);
        return pxxW8Q1;
    }

    default EzDLb eTQUrp() {
        return (EzDLb) eszJ2B0a(sMxPLer);
    }

    default Range fIz14cTt(Range range) {
        return (Range) zDWsfFRp(wtGiK9b, range);
    }

    default boolean fk0tr(boolean z10) {
        return ((Boolean) zDWsfFRp(fk0tr, Boolean.valueOf(z10))).booleanValue();
    }

    default boolean gOqrBax(boolean z10) {
        return ((Boolean) zDWsfFRp(gA0EO, Boolean.valueOf(z10))).booleanValue();
    }

    default boolean hOK23P5() {
        Boolean bool = (Boolean) zDWsfFRp(jdF33N, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    default EzDLb.N1vNRFSd htsFy(EzDLb.N1vNRFSd n1vNRFSd) {
        return (EzDLb.N1vNRFSd) zDWsfFRp(eImdmIyv, n1vNRFSd);
    }

    default CkUmZ9.AAnYcst jNLC3lHE() {
        return (CkUmZ9.AAnYcst) eszJ2B0a(z3luKc);
    }

    default CuakH3s9.AAnYcst mTWLV(CuakH3s9.AAnYcst aAnYcst) {
        return (CuakH3s9.AAnYcst) zDWsfFRp(mK94T, aAnYcst);
    }

    default CuakH3s9 myMyVU(CuakH3s9 cuakH3s9) {
        return (CuakH3s9) zDWsfFRp(c1pvtY, cuakH3s9);
    }

    default int n84TFkA9() {
        return ((Integer) zDWsfFRp(egsKh, 0)).intValue();
    }

    default boolean oqgjooY() {
        return ivfTYNl(wtGiK9b);
    }

    default int oyaOvpOs(int i10) {
        return ((Integer) zDWsfFRp(eTQUrp, Integer.valueOf(i10))).intValue();
    }

    default int q1ORKN(int i10) {
        return ((Integer) zDWsfFRp(nyeBEo, Integer.valueOf(i10))).intValue();
    }

    default int rtsRj() {
        return ((Integer) zDWsfFRp(ceTXybVl, 0)).intValue();
    }

    default EzDLb uTIfLNK0(EzDLb ezDLb) {
        return (EzDLb) zDWsfFRp(sMxPLer, ezDLb);
    }

    default l0cqwz.ZnYtB8l.AAnYcst yxejkub() {
        l0cqwz.ZnYtB8l.AAnYcst aAnYcst = (l0cqwz.ZnYtB8l.AAnYcst) zDWsfFRp(d3penA, new MY3jR());
        Objects.requireNonNull(aAnYcst);
        return aAnYcst;
    }
}
