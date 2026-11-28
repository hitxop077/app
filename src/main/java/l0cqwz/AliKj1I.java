package l0cqwz;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.IDClkQ0;
import androidx.camera.core.impl.IvVqPzQ;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AliKj1I {
    public static final fshvj5bu.AAnYcst dUI84 = new fshvj5bu.AAnYcst();
    public static int osx7Pl0E;
    public final androidx.camera.core.impl.CuakH3s9 aXYSYCVY;
    public final XR9Xco eLbhX59K;
    public final IvVqPzQ eszJ2B0a;
    public final XR9Xco.RFQ3AA8 ivfTYNl;
    public final FsJiNjAN zDWsfFRp;

    public AliKj1I(IvVqPzQ ivVqPzQ, Size size, CameraCharacteristics cameraCharacteristics, nuw20tz.SFMiYa sFMiYa, boolean z10, RNKsLmd rNKsLmd) {
        irvr1b.LksRT6.aXYSYCVY();
        this.eszJ2B0a = ivVqPzQ;
        this.aXYSYCVY = androidx.camera.core.impl.CuakH3s9.MY3jR.zPJpxWz(ivVqPzQ).oZ7qYn();
        XR9Xco xR9Xco = new XR9Xco();
        this.eLbhX59K = xR9Xco;
        Executor executorGbFHS2 = ivVqPzQ.gbFHS2(dqrdahh.MY3jR.eLbhX59K());
        Objects.requireNonNull(executorGbFHS2);
        FsJiNjAN fsJiNjAN = new FsJiNjAN(executorGbFHS2, cameraCharacteristics, null);
        this.zDWsfFRp = fsJiNjAN;
        ArrayList arrayList = new ArrayList();
        if (ivVqPzQ.wZvYQ() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            arrayList.add(Integer.valueOf(rjljd6i()));
        }
        int inputFormat = ivVqPzQ.getInputFormat();
        ivVqPzQ.oFBLnx7();
        XR9Xco.RFQ3AA8 rfq3aa8UYRSwDm = XR9Xco.RFQ3AA8.uYRSwDm(size, inputFormat, arrayList, z10, null, rNKsLmd);
        this.ivfTYNl = rfq3aa8UYRSwDm;
        fsJiNjAN.jAM6dcNA(xR9Xco.rtsRj(rfq3aa8UYRSwDm));
    }

    public final VVpVRy aXYSYCVY(int i10, androidx.camera.core.impl.Q5YIo q5YIo, FtRxP0tp ftRxP0tp, VX4rr vX4rr) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(q5YIo.hashCode());
        List<androidx.camera.core.impl.IJQvNt> listEszJ2B0a = q5YIo.eszJ2B0a();
        Objects.requireNonNull(listEszJ2B0a);
        for (androidx.camera.core.impl.IJQvNt iJQvNt : listEszJ2B0a) {
            androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR = new androidx.camera.core.impl.CuakH3s9.MY3jR();
            mY3jR.bsO5Vo(this.aXYSYCVY.qLLw0g());
            mY3jR.ivfTYNl(this.aXYSYCVY.dUI84());
            mY3jR.eszJ2B0a(ftRxP0tp.rJCQt16());
            mY3jR.osx7Pl0E(this.ivfTYNl.q1ORKN());
            if (this.ivfTYNl.ivfTYNl().size() > 1 && this.ivfTYNl.zPJpxWz() != null) {
                mY3jR.osx7Pl0E(this.ivfTYNl.zPJpxWz());
            }
            boolean zQ1ORKN = q1ORKN();
            if (zQ1ORKN) {
                BcXKTU bcXKTUDUI84 = this.ivfTYNl.dUI84();
                Objects.requireNonNull(bcXKTUDUI84);
                mY3jR.osx7Pl0E(bcXKTUDUI84);
            }
            mY3jR.oyaOvpOs(zQ1ORKN);
            if (jo3h9.AAnYcst.rjljd6i(this.ivfTYNl.zDWsfFRp()) || jo3h9.AAnYcst.zPJpxWz(this.ivfTYNl.zDWsfFRp())) {
                if (dUI84.eszJ2B0a()) {
                    mY3jR.zDWsfFRp(androidx.camera.core.impl.CuakH3s9.rjljd6i, Integer.valueOf(ftRxP0tp.uYRSwDm()));
                }
                mY3jR.zDWsfFRp(androidx.camera.core.impl.CuakH3s9.zPJpxWz, Integer.valueOf(dUI84(ftRxP0tp)));
            }
            mY3jR.ivfTYNl(iJQvNt.eszJ2B0a().dUI84());
            mY3jR.dUI84(strValueOf, Integer.valueOf(iJQvNt.getId()));
            mY3jR.jAM6dcNA(i10);
            mY3jR.eLbhX59K(this.ivfTYNl.eszJ2B0a());
            if (this.ivfTYNl.ivfTYNl().size() > 1 && this.ivfTYNl.rjljd6i() != null) {
                mY3jR.eLbhX59K(this.ivfTYNl.rjljd6i());
            }
            arrayList.add(mY3jR.oZ7qYn());
        }
        return new VVpVRy(arrayList, vX4rr);
    }

    public int dUI84(FtRxP0tp ftRxP0tp) {
        boolean z10 = ftRxP0tp.q1ORKN() != null;
        boolean zOZ7qYn = irvr1b.RkdvoZ.oZ7qYn(ftRxP0tp.rjljd6i(), this.ivfTYNl.qLLw0g());
        if (z10 && zOZ7qYn) {
            return ftRxP0tp.oZ7qYn() == 0 ? 100 : 95;
        }
        return ftRxP0tp.qLLw0g();
    }

    public final androidx.camera.core.impl.Q5YIo eLbhX59K() {
        androidx.camera.core.impl.Q5YIo q5YIoDhljW = this.eszJ2B0a.dhljW(nuw20tz.EY5bX.aXYSYCVY());
        Objects.requireNonNull(q5YIoDhljW);
        return q5YIoDhljW;
    }

    public void eszJ2B0a() {
        irvr1b.LksRT6.aXYSYCVY();
        this.eLbhX59K.uYRSwDm();
        this.zDWsfFRp.uYRSwDm();
    }

    public wodoxfe.N1vNRFSd ivfTYNl(FtRxP0tp ftRxP0tp, VX4rr vX4rr, kh5243.N1vNRFSd n1vNRFSd) {
        irvr1b.LksRT6.aXYSYCVY();
        androidx.camera.core.impl.Q5YIo q5YIoELbhX59K = eLbhX59K();
        int i10 = osx7Pl0E;
        osx7Pl0E = i10 + 1;
        return new wodoxfe.N1vNRFSd(aXYSYCVY(i10, q5YIoELbhX59K, ftRxP0tp, vX4rr), zDWsfFRp(i10, q5YIoELbhX59K, ftRxP0tp, vX4rr, n1vNRFSd));
    }

    public int oZ7qYn() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.eLbhX59K.rjljd6i();
    }

    public EzDLb.AAnYcst osx7Pl0E(Size size) {
        EzDLb.AAnYcst aAnYcstJAM6dcNA = EzDLb.AAnYcst.jAM6dcNA(this.eszJ2B0a, size);
        aAnYcstJAM6dcNA.oZ7qYn(this.ivfTYNl.q1ORKN());
        if (this.ivfTYNl.ivfTYNl().size() > 1 && this.ivfTYNl.zPJpxWz() != null) {
            aAnYcstJAM6dcNA.oZ7qYn(this.ivfTYNl.zPJpxWz());
        }
        if (this.ivfTYNl.dUI84() != null) {
            aAnYcstJAM6dcNA.eImdmIyv(this.ivfTYNl.dUI84());
        }
        return aAnYcstJAM6dcNA;
    }

    public final boolean q1ORKN() {
        return this.ivfTYNl.dUI84() != null;
    }

    public void qLLw0g(androidx.camera.core.AAnYcst.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        this.eLbhX59K.jAM6dcNA(mY3jR);
    }

    public final int rjljd6i() {
        Integer num = (Integer) this.eszJ2B0a.zDWsfFRp(IvVqPzQ.hOK23P5, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.eszJ2B0a.zDWsfFRp(IDClkQ0.zPJpxWz, null);
        if (num2 == null || num2.intValue() != 4101) {
            return (num2 == null || num2.intValue() != 32) ? 256 : 32;
        }
        return 4101;
    }

    public void uTIfLNK0(Kuh1mAB7 kuh1mAB7) {
        irvr1b.LksRT6.aXYSYCVY();
        this.ivfTYNl.oZ7qYn().accept(kuh1mAB7);
    }

    public final Kuh1mAB7 zDWsfFRp(int i10, androidx.camera.core.impl.Q5YIo q5YIo, FtRxP0tp ftRxP0tp, VX4rr vX4rr, kh5243.N1vNRFSd n1vNRFSd) {
        return new Kuh1mAB7(q5YIo, ftRxP0tp, vX4rr, n1vNRFSd, i10);
    }

    public void zPJpxWz(ZnYtB8l.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        this.ivfTYNl.aXYSYCVY().accept(mY3jR);
    }
}
