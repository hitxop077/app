package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class J91M57db implements C5n1dZn {
    public final Executor aXYSYCVY;
    public boolean dUI84;
    public final jo3h9.XbU7b eLbhX59K;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ eszJ2B0a;
    public androidx.camera.core.XbU7b oZ7qYn;
    public boolean osx7Pl0E;
    public androidx.camera.core.impl.BcXKTU rjljd6i;
    public AAnYcst zPJpxWz;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public final AtomicBoolean aXYSYCVY = new AtomicBoolean(true);
        public final Executor eLbhX59K;
        public ImageWriter eszJ2B0a;

        public AAnYcst(Executor executor) {
            this.eLbhX59K = executor;
        }

        public void aXYSYCVY() {
            this.aXYSYCVY.set(false);
        }

        public boolean eLbhX59K(final androidx.camera.core.LNd998w lNd998w) {
            ImageWriter imageWriter;
            Image imageSgXstV = lNd998w.sgXstV();
            if (this.aXYSYCVY.get() && (imageWriter = this.eszJ2B0a) != null && imageSgXstV != null) {
                try {
                    t1b23036.MY3jR.zDWsfFRp(imageWriter, imageSgXstV);
                    t1b23036.MY3jR.ivfTYNl(this.eszJ2B0a, new ImageWriter.OnImageReleasedListener() { // from class: w1kfa9.OkJT6HP
                        @Override // android.media.ImageWriter.OnImageReleasedListener
                        public final void onImageReleased(ImageWriter imageWriter2) {
                            lNd998w.close();
                        }
                    }, this.eLbhX59K);
                    return true;
                } catch (IllegalStateException e10) {
                    nuw20tz.BcXKTU.eLbhX59K("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
                }
            }
            return false;
        }

        public void ivfTYNl() {
            aXYSYCVY();
            ImageWriter imageWriter = this.eszJ2B0a;
            if (imageWriter != null) {
                imageWriter.close();
            }
        }

        public void zDWsfFRp(ImageWriter imageWriter) {
            if (this.aXYSYCVY.get()) {
                if (this.eszJ2B0a != null) {
                    nuw20tz.BcXKTU.q1ORKN("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                    this.eszJ2B0a.close();
                }
                this.eszJ2B0a = imageWriter;
            }
        }
    }

    public J91M57db(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, Executor executor) {
        this.osx7Pl0E = false;
        this.dUI84 = false;
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = executor;
        this.osx7Pl0E = OQ2mkx.eszJ2B0a(gMtmhHQ, 4);
        this.dUI84 = h0lz8lnm.N1vNRFSd.aXYSYCVY(ZslDisablerQuirk.class) != null;
        this.eLbhX59K = new jo3h9.XbU7b(3, new jo3h9.RFQ3AA8.MY3jR() { // from class: w1kfa9.Vq0zTrP6
            @Override // jo3h9.RFQ3AA8.MY3jR
            public final void eszJ2B0a(Object obj) {
                ((androidx.camera.core.LNd998w) obj).close();
            }
        });
    }

    public static /* synthetic */ void rjljd6i(J91M57db j91M57db, androidx.camera.core.impl.IGmZk iGmZk) {
        j91M57db.getClass();
        try {
            androidx.camera.core.LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
            if (lNd998wZDWsfFRp != null) {
                j91M57db.eLbhX59K.eLbhX59K(lNd998wZDWsfFRp);
            }
        } catch (IllegalStateException e10) {
            nuw20tz.BcXKTU.eLbhX59K("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    public static /* synthetic */ void zPJpxWz(androidx.camera.core.XbU7b xbU7b, AAnYcst aAnYcst) {
        xbU7b.zPJpxWz();
        aAnYcst.ivfTYNl();
    }

    @Override // w1kfa9.C5n1dZn
    public void aXYSYCVY(androidx.camera.core.impl.EzDLb.AAnYcst aAnYcst) {
        qLLw0g();
        if (this.zDWsfFRp) {
            aAnYcst.nyeBEo(1);
            return;
        }
        if (this.dUI84) {
            aAnYcst.nyeBEo(1);
            return;
        }
        Map mapUTIfLNK0 = uTIfLNK0(this.eszJ2B0a);
        if (!this.osx7Pl0E || mapUTIfLNK0.isEmpty() || !mapUTIfLNK0.containsKey(34) || !uYRSwDm(this.eszJ2B0a, 34)) {
            aAnYcst.nyeBEo(1);
            return;
        }
        Size size = (Size) mapUTIfLNK0.get(34);
        androidx.camera.core.N1vNRFSd n1vNRFSd = new androidx.camera.core.N1vNRFSd(size.getWidth(), size.getHeight(), 34, 9);
        final androidx.camera.core.XbU7b xbU7b = new androidx.camera.core.XbU7b(n1vNRFSd);
        Surface surface = xbU7b.getSurface();
        Objects.requireNonNull(surface);
        androidx.camera.core.impl.FtzTzIH2 ftzTzIH2 = new androidx.camera.core.impl.FtzTzIH2(surface, new Size(xbU7b.getWidth(), xbU7b.getHeight()), 34);
        final AAnYcst aAnYcst2 = new AAnYcst(this.aXYSYCVY);
        this.oZ7qYn = xbU7b;
        this.rjljd6i = ftzTzIH2;
        this.zPJpxWz = aAnYcst2;
        xbU7b.dUI84(new androidx.camera.core.impl.IGmZk.MY3jR() { // from class: w1kfa9.RVm1H
            @Override // androidx.camera.core.impl.IGmZk.MY3jR
            public final void eszJ2B0a(androidx.camera.core.impl.IGmZk iGmZk) {
                J91M57db.rjljd6i(this.eszJ2B0a, iGmZk);
            }
        }, dqrdahh.MY3jR.eLbhX59K());
        ftzTzIH2.qLLw0g().yxejkub(new Runnable() { // from class: w1kfa9.BUkEd
            @Override // java.lang.Runnable
            public final void run() {
                J91M57db.zPJpxWz(xbU7b, aAnYcst2);
            }
        }, this.aXYSYCVY);
        aAnYcst.q1ORKN(ftzTzIH2);
        aAnYcst.ivfTYNl(n1vNRFSd.uTIfLNK0());
        aAnYcst.qLLw0g(new MY3jR(aAnYcst2));
        aAnYcst.c1pvtY(new InputConfiguration(xbU7b.getWidth(), xbU7b.getHeight(), xbU7b.eszJ2B0a()));
    }

    @Override // w1kfa9.C5n1dZn
    public boolean dUI84(androidx.camera.core.LNd998w lNd998w) {
        AAnYcst aAnYcst = this.zPJpxWz;
        if (aAnYcst != null) {
            return aAnYcst.eLbhX59K(lNd998w);
        }
        return false;
    }

    @Override // w1kfa9.C5n1dZn
    public boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // w1kfa9.C5n1dZn
    public void eszJ2B0a() {
        qLLw0g();
    }

    @Override // w1kfa9.C5n1dZn
    public void ivfTYNl(boolean z10) {
        if (this.zDWsfFRp != z10 && z10) {
            q1ORKN();
        }
        this.zDWsfFRp = z10;
    }

    @Override // w1kfa9.C5n1dZn
    public boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    @Override // w1kfa9.C5n1dZn
    public androidx.camera.core.LNd998w osx7Pl0E() {
        try {
            return (androidx.camera.core.LNd998w) this.eLbhX59K.eszJ2B0a();
        } catch (NoSuchElementException unused) {
            nuw20tz.BcXKTU.eLbhX59K("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    public final void q1ORKN() {
        jo3h9.XbU7b xbU7b = this.eLbhX59K;
        while (!xbU7b.isEmpty()) {
            ((androidx.camera.core.LNd998w) xbU7b.eszJ2B0a()).close();
        }
    }

    public final void qLLw0g() {
        androidx.camera.core.XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b != null) {
            xbU7b.ivfTYNl();
            this.oZ7qYn = null;
        }
        AAnYcst aAnYcst = this.zPJpxWz;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
            this.zPJpxWz = null;
        }
        q1ORKN();
        androidx.camera.core.impl.BcXKTU bcXKTU = this.rjljd6i;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
            this.rjljd6i = null;
        }
    }

    public final Map uTIfLNK0(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) gMtmhHQ.eszJ2B0a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            nuw20tz.BcXKTU.eLbhX59K("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new irvr1b.LNd998w(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    public final boolean uYRSwDm(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) gMtmhHQ.eszJ2B0a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    @Override // w1kfa9.C5n1dZn
    public void zDWsfFRp(boolean z10) {
        this.ivfTYNl = z10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR extends CameraCaptureSession.StateCallback {
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                this.eszJ2B0a.zDWsfFRp(t1b23036.MY3jR.eLbhX59K(inputSurface, 1));
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }
    }
}
