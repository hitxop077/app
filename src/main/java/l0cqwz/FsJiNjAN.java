package l0cqwz;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class FsJiNjAN {
    public final nhyo99.XR9Xco aXYSYCVY;
    public nhyo99.LksRT6 dUI84;
    public final CameraCharacteristics eLbhX59K;
    public final Executor eszJ2B0a;
    public MY3jR ivfTYNl;
    public final boolean mTWLV;
    public nhyo99.LksRT6 oZ7qYn;
    public nhyo99.LksRT6 osx7Pl0E;
    public nhyo99.LksRT6 q1ORKN;
    public nhyo99.LksRT6 qLLw0g;
    public nhyo99.LksRT6 rjljd6i;
    public nhyo99.LksRT6 uTIfLNK0;
    public nhyo99.LksRT6 uYRSwDm;
    public final DuA2vx yxejkub;
    public H8UuVVi zDWsfFRp;
    public nhyo99.LksRT6 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static AAnYcst eLbhX59K(Kuh1mAB7 kuh1mAB7, androidx.camera.core.LNd998w lNd998w) {
            return new W7Cnq5(kuh1mAB7, lNd998w);
        }

        public abstract Kuh1mAB7 aXYSYCVY();

        public abstract androidx.camera.core.LNd998w eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR ivfTYNl(int i10, List list) {
            return new XbU7b(new nhyo99.JmXmcSi(), new nhyo99.JmXmcSi(), i10, list);
        }

        public abstract int aXYSYCVY();

        public abstract List eLbhX59K();

        public abstract nhyo99.JmXmcSi eszJ2B0a();

        public abstract nhyo99.JmXmcSi zDWsfFRp();
    }

    public FsJiNjAN(Executor executor, CameraCharacteristics cameraCharacteristics, nhyo99.XR9Xco xR9Xco) {
        this(executor, cameraCharacteristics, xR9Xco, dlk6iu4x.AAnYcst.eLbhX59K());
    }

    public static /* synthetic */ void aXYSYCVY(final FsJiNjAN fsJiNjAN, final AAnYcst aAnYcst) {
        fsJiNjAN.getClass();
        if (aAnYcst.aXYSYCVY().q1ORKN()) {
            aAnYcst.eszJ2B0a().close();
        } else {
            fsJiNjAN.eszJ2B0a.execute(new Runnable() { // from class: l0cqwz.O0DWnU
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.qLLw0g(aAnYcst);
                }
            });
        }
    }

    public static /* synthetic */ void zDWsfFRp(final FsJiNjAN fsJiNjAN, final AAnYcst aAnYcst) {
        fsJiNjAN.getClass();
        if (!aAnYcst.aXYSYCVY().q1ORKN()) {
            fsJiNjAN.eszJ2B0a.execute(new Runnable() { // from class: l0cqwz.UvR31Td
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.uTIfLNK0(aAnYcst);
                }
            });
        } else {
            BcXKTU.q1ORKN("ProcessingNode", "The postview image is closed due to request aborted");
            aAnYcst.eszJ2B0a().close();
        }
    }

    public Void jAM6dcNA(MY3jR mY3jR) {
        this.ivfTYNl = mY3jR;
        mY3jR.eszJ2B0a().eszJ2B0a(new wodoxfe.MY3jR() { // from class: l0cqwz.UjGBKKw
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                FsJiNjAN.aXYSYCVY(this.eszJ2B0a, (FsJiNjAN.AAnYcst) obj);
            }
        });
        mY3jR.zDWsfFRp().eszJ2B0a(new wodoxfe.MY3jR() { // from class: l0cqwz.QChIE25g
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                FsJiNjAN.zDWsfFRp(this.eszJ2B0a, (FsJiNjAN.AAnYcst) obj);
            }
        });
        this.osx7Pl0E = new I1KGSb0S();
        this.dUI84 = new IMpOqqn(this.yxejkub);
        this.zPJpxWz = new ItX6BnZf();
        this.oZ7qYn = new JQAVH();
        this.rjljd6i = new GMtmhHQ();
        this.qLLw0g = new EY5bX();
        this.uTIfLNK0 = new RkdvoZ();
        if (mY3jR.aXYSYCVY() != 35 && !this.mTWLV) {
            return null;
        }
        this.q1ORKN = new ZKBAd();
        return null;
    }

    public final nuw20tz.B7egvu.HicDZW mTWLV(nhyo99.RkdvoZ rkdvoZ, nuw20tz.B7egvu.GU39Hcg gU39Hcg) throws nuw20tz.TPlO3 {
        if (this.zDWsfFRp == null) {
            if (this.eLbhX59K == null) {
                throw new nuw20tz.TPlO3(0, "CameraCharacteristics is null, DngCreator cannot be created", null);
            }
            if (rkdvoZ.eszJ2B0a().zPJpxWz() == null) {
                throw new nuw20tz.TPlO3(0, "CameraCaptureResult is null, DngCreator cannot be created", null);
            }
            CameraCharacteristics cameraCharacteristics = this.eLbhX59K;
            Objects.requireNonNull(cameraCharacteristics);
            CaptureResult captureResultZPJpxWz = rkdvoZ.eszJ2B0a().zPJpxWz();
            Objects.requireNonNull(captureResultZPJpxWz);
            this.zDWsfFRp = new H8UuVVi(cameraCharacteristics, captureResultZPJpxWz);
        }
        H8UuVVi h8UuVVi = this.zDWsfFRp;
        androidx.camera.core.LNd998w lNd998w = (androidx.camera.core.LNd998w) rkdvoZ.eLbhX59K();
        int iOsx7Pl0E = rkdvoZ.osx7Pl0E();
        Objects.requireNonNull(gU39Hcg);
        return h8UuVVi.apply(H8UuVVi.MY3jR.zDWsfFRp(lNd998w, iOsx7Pl0E, gU39Hcg));
    }

    public void qLLw0g(AAnYcst aAnYcst) {
        final Kuh1mAB7 kuh1mAB7AXYSYCVY = aAnYcst.aXYSYCVY();
        try {
            boolean z10 = true;
            if (this.ivfTYNl.eLbhX59K().size() <= 1) {
                z10 = false;
            }
            if (aAnYcst.aXYSYCVY().uTIfLNK0()) {
                final androidx.camera.core.LNd998w lNd998wZPJpxWz = zPJpxWz(aAnYcst);
                dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.QLaNltKD
                    @Override // java.lang.Runnable
                    public final void run() {
                        kuh1mAB7AXYSYCVY.rJCQt16(lNd998wZPJpxWz);
                    }
                });
                return;
            }
            final nuw20tz.B7egvu.HicDZW hicDZWQ1ORKN = q1ORKN(aAnYcst);
            if (z10 && !kuh1mAB7AXYSYCVY.qLLw0g().rtsRj()) {
                return;
            }
            dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    kuh1mAB7AXYSYCVY.jAM6dcNA(hicDZWQ1ORKN);
                }
            });
        } catch (OutOfMemoryError e10) {
            rJCQt16(kuh1mAB7AXYSYCVY, new nuw20tz.TPlO3(0, "Processing failed due to low memory.", e10));
        } catch (RuntimeException e11) {
            rJCQt16(kuh1mAB7AXYSYCVY, new nuw20tz.TPlO3(0, "Processing failed.", e11));
        } catch (nuw20tz.TPlO3 e12) {
            rJCQt16(kuh1mAB7AXYSYCVY, e12);
        }
    }

    public final void rJCQt16(final Kuh1mAB7 kuh1mAB7, final nuw20tz.TPlO3 tPlO3) {
        dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.BgOcqi
            @Override // java.lang.Runnable
            public final void run() {
                kuh1mAB7.n84TFkA9(tPlO3);
            }
        });
    }

    public final nhyo99.RkdvoZ rjljd6i(nhyo99.RkdvoZ rkdvoZ, int i10) {
        wodoxfe.HicDZW.rjljd6i(jo3h9.AAnYcst.rjljd6i(rkdvoZ.ivfTYNl()));
        nhyo99.RkdvoZ rkdvoZ2 = (nhyo99.RkdvoZ) this.zPJpxWz.apply(rkdvoZ);
        nhyo99.LksRT6 lksRT6 = this.uYRSwDm;
        if (lksRT6 != null) {
            rkdvoZ2 = (nhyo99.RkdvoZ) lksRT6.apply(rkdvoZ2);
        }
        return (nhyo99.RkdvoZ) this.oZ7qYn.apply(JQAVH.AAnYcst.eLbhX59K(rkdvoZ2, i10));
    }

    public void uTIfLNK0(AAnYcst aAnYcst) {
        final Kuh1mAB7 kuh1mAB7AXYSYCVY = aAnYcst.aXYSYCVY();
        try {
            nhyo99.RkdvoZ rkdvoZ = (nhyo99.RkdvoZ) this.osx7Pl0E.apply(aAnYcst);
            int iIvfTYNl = rkdvoZ.ivfTYNl();
            wodoxfe.HicDZW.aXYSYCVY(iIvfTYNl == 35 || iIvfTYNl == 256 || iIvfTYNl == 4101, String.format("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: %s", Integer.valueOf(iIvfTYNl)));
            final Bitmap bitmap = (Bitmap) this.uTIfLNK0.apply(rkdvoZ);
            dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: l0cqwz.CWlPQz9u
                @Override // java.lang.Runnable
                public final void run() {
                    kuh1mAB7AXYSYCVY.oyaOvpOs(bitmap);
                }
            });
        } catch (Exception e10) {
            aAnYcst.eszJ2B0a().close();
            BcXKTU.zDWsfFRp("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    public final nuw20tz.B7egvu.HicDZW yxejkub(nhyo99.RkdvoZ rkdvoZ, nuw20tz.B7egvu.GU39Hcg gU39Hcg, int i10) {
        nhyo99.RkdvoZ rkdvoZRjljd6i = (nhyo99.RkdvoZ) this.dUI84.apply(IMpOqqn.MY3jR.eLbhX59K(rkdvoZ, i10));
        if (rkdvoZRjljd6i.rjljd6i() || this.uYRSwDm != null) {
            rkdvoZRjljd6i = rjljd6i(rkdvoZRjljd6i, i10);
        }
        nhyo99.LksRT6 lksRT6 = this.rjljd6i;
        Objects.requireNonNull(gU39Hcg);
        return (nuw20tz.B7egvu.HicDZW) lksRT6.apply(GMtmhHQ.MY3jR.eLbhX59K(rkdvoZRjljd6i, gU39Hcg));
    }

    public androidx.camera.core.LNd998w zPJpxWz(AAnYcst aAnYcst) {
        Kuh1mAB7 kuh1mAB7AXYSYCVY = aAnYcst.aXYSYCVY();
        nhyo99.RkdvoZ rkdvoZ = (nhyo99.RkdvoZ) this.osx7Pl0E.apply(aAnYcst);
        List listELbhX59K = this.ivfTYNl.eLbhX59K();
        wodoxfe.HicDZW.eszJ2B0a(!listELbhX59K.isEmpty());
        int iIntValue = ((Integer) listELbhX59K.get(0)).intValue();
        if ((rkdvoZ.ivfTYNl() == 35 || this.uYRSwDm != null || this.mTWLV) && iIntValue == 256) {
            nhyo99.RkdvoZ rkdvoZRjljd6i = (nhyo99.RkdvoZ) this.dUI84.apply(IMpOqqn.MY3jR.eLbhX59K(rkdvoZ, kuh1mAB7AXYSYCVY.eLbhX59K()));
            if (this.uYRSwDm != null) {
                rkdvoZRjljd6i = rjljd6i(rkdvoZRjljd6i, kuh1mAB7AXYSYCVY.eLbhX59K());
            }
            rkdvoZ = (nhyo99.RkdvoZ) this.q1ORKN.apply(rkdvoZRjljd6i);
        }
        androidx.camera.core.LNd998w lNd998w = (androidx.camera.core.LNd998w) this.qLLw0g.apply(rkdvoZ);
        if (listELbhX59K.size() > 1) {
            kuh1mAB7AXYSYCVY.qLLw0g().n84TFkA9(lNd998w.getFormat(), true);
        }
        return lNd998w;
    }

    public FsJiNjAN(Executor executor, CameraCharacteristics cameraCharacteristics, nhyo99.XR9Xco xR9Xco, DuA2vx duA2vx) {
        if (dlk6iu4x.AAnYcst.aXYSYCVY(LowMemoryQuirk.class) != null) {
            this.eszJ2B0a = dqrdahh.MY3jR.osx7Pl0E(executor);
        } else {
            this.eszJ2B0a = executor;
        }
        this.aXYSYCVY = xR9Xco;
        this.eLbhX59K = cameraCharacteristics;
        this.yxejkub = duA2vx;
        this.mTWLV = duA2vx.eszJ2B0a(IncorrectJpegMetadataQuirk.class);
    }

    public nuw20tz.B7egvu.HicDZW q1ORKN(AAnYcst aAnYcst) throws nuw20tz.TPlO3 {
        List listELbhX59K = this.ivfTYNl.eLbhX59K();
        wodoxfe.HicDZW.eszJ2B0a(!listELbhX59K.isEmpty());
        boolean z10 = false;
        Integer num = (Integer) listELbhX59K.get(0);
        int iIntValue = num.intValue();
        wodoxfe.HicDZW.aXYSYCVY(jo3h9.AAnYcst.rjljd6i(iIntValue) || jo3h9.AAnYcst.zPJpxWz(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        Kuh1mAB7 kuh1mAB7AXYSYCVY = aAnYcst.aXYSYCVY();
        wodoxfe.HicDZW.aXYSYCVY(kuh1mAB7AXYSYCVY.zDWsfFRp() != null, "OutputFileOptions cannot be empty");
        nhyo99.RkdvoZ rkdvoZ = (nhyo99.RkdvoZ) this.osx7Pl0E.apply(aAnYcst);
        if (listELbhX59K.size() <= 1) {
            if (iIntValue != 32) {
                nuw20tz.B7egvu.GU39Hcg gU39HcgZDWsfFRp = kuh1mAB7AXYSYCVY.zDWsfFRp();
                Objects.requireNonNull(gU39HcgZDWsfFRp);
                return yxejkub(rkdvoZ, gU39HcgZDWsfFRp, kuh1mAB7AXYSYCVY.eLbhX59K());
            }
            nuw20tz.B7egvu.GU39Hcg gU39HcgZDWsfFRp2 = kuh1mAB7AXYSYCVY.zDWsfFRp();
            Objects.requireNonNull(gU39HcgZDWsfFRp2);
            return mTWLV(rkdvoZ, gU39HcgZDWsfFRp2);
        }
        if (kuh1mAB7AXYSYCVY.zDWsfFRp() != null && kuh1mAB7AXYSYCVY.dUI84() != null) {
            z10 = true;
        }
        wodoxfe.HicDZW.aXYSYCVY(z10, lLImZ.dGUh);
        if (rkdvoZ.ivfTYNl() != 32) {
            nuw20tz.B7egvu.GU39Hcg gU39HcgDUI84 = kuh1mAB7AXYSYCVY.dUI84();
            Objects.requireNonNull(gU39HcgDUI84);
            nuw20tz.B7egvu.HicDZW hicDZWYxejkub = yxejkub(rkdvoZ, gU39HcgDUI84, kuh1mAB7AXYSYCVY.eLbhX59K());
            kuh1mAB7AXYSYCVY.qLLw0g().n84TFkA9(256, true);
            return hicDZWYxejkub;
        }
        nuw20tz.B7egvu.GU39Hcg gU39HcgZDWsfFRp3 = kuh1mAB7AXYSYCVY.zDWsfFRp();
        Objects.requireNonNull(gU39HcgZDWsfFRp3);
        nuw20tz.B7egvu.HicDZW hicDZWMTWLV = mTWLV(rkdvoZ, gU39HcgZDWsfFRp3);
        kuh1mAB7AXYSYCVY.qLLw0g().n84TFkA9(32, true);
        return hicDZWMTWLV;
    }

    public void uYRSwDm() {
    }
}
