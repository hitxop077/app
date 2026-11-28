package qukrtz9r;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p497q7.SFMiYa;
import t3jmd7k.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements tbabm.JQAVH, MY3jR {
    public byte[] bBHqyf;
    public int dNE3s;
    public SurfaceTexture i2VlO;
    public final AtomicBoolean njNibPNp = new AtomicBoolean();
    public final AtomicBoolean vo5p9AUA = new AtomicBoolean(true);
    public final XbU7b gmzPK = new XbU7b();
    public final RFQ3AA8 zYD7SXW6 = new RFQ3AA8();
    public final UjGBKKw xINpNt2d = new UjGBKKw();
    public final UjGBKKw fdmP9GD = new UjGBKKw();
    public final float[] vskcqLTQ = new float[16];
    public final float[] pz7TsV = new float[16];
    public volatile int zigsCJW = 0;
    public int ca3iT = -1;

    @Override // tbabm.JQAVH
    public void aXYSYCVY(long j10, long j11, LzHtV lzHtV, MediaFormat mediaFormat) {
        this.xINpNt2d.eszJ2B0a(j11, Long.valueOf(j10));
        oZ7qYn(lzHtV.gzG2nSGx, lzHtV.aunfN, j11);
    }

    public void dUI84(int i10) {
        this.zigsCJW = i10;
    }

    public void eLbhX59K(float[] fArr, boolean z10) {
        GLES20.glClear(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        t3jmd7k.SFMiYa.dUI84();
        if (this.njNibPNp.compareAndSet(true, false)) {
            ((SurfaceTexture) t3jmd7k.MY3jR.ivfTYNl(this.i2VlO)).updateTexImage();
            t3jmd7k.SFMiYa.dUI84();
            if (this.vo5p9AUA.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.vskcqLTQ, 0);
            }
            long timestamp = this.i2VlO.getTimestamp();
            Long l10 = (Long) this.xINpNt2d.dUI84(timestamp);
            if (l10 != null) {
                this.zYD7SXW6.eLbhX59K(this.vskcqLTQ, l10.longValue());
            }
            LNd998w lNd998w = (LNd998w) this.fdmP9GD.zPJpxWz(timestamp);
            if (lNd998w != null) {
                this.gmzPK.zDWsfFRp(lNd998w);
            }
        }
        Matrix.multiplyMM(this.pz7TsV, 0, fArr, 0, this.vskcqLTQ, 0);
        this.gmzPK.eszJ2B0a(this.dNE3s, this.pz7TsV, z10);
    }

    @Override // qukrtz9r.MY3jR
    public void ivfTYNl(long j10, float[] fArr) {
        this.zYD7SXW6.ivfTYNl(j10, fArr);
    }

    public final void oZ7qYn(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.bBHqyf;
        int i11 = this.ca3iT;
        this.bBHqyf = bArr;
        if (i10 == -1) {
            i10 = this.zigsCJW;
        }
        this.ca3iT = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.bBHqyf)) {
            return;
        }
        byte[] bArr3 = this.bBHqyf;
        LNd998w lNd998wEszJ2B0a = bArr3 != null ? N1vNRFSd.eszJ2B0a(bArr3, this.ca3iT) : null;
        if (lNd998wEszJ2B0a == null || !XbU7b.eLbhX59K(lNd998wEszJ2B0a)) {
            lNd998wEszJ2B0a = LNd998w.aXYSYCVY(this.ca3iT);
        }
        this.fdmP9GD.eszJ2B0a(j10, lNd998wEszJ2B0a);
    }

    @Override // qukrtz9r.MY3jR
    public void osx7Pl0E() {
        this.xINpNt2d.eLbhX59K();
        this.zYD7SXW6.zDWsfFRp();
        this.vo5p9AUA.set(true);
    }

    public SurfaceTexture zDWsfFRp() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        t3jmd7k.SFMiYa.dUI84();
        this.gmzPK.aXYSYCVY();
        t3jmd7k.SFMiYa.dUI84();
        this.dNE3s = t3jmd7k.SFMiYa.zPJpxWz();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.dNE3s);
        this.i2VlO = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: qukrtz9r.W7Cnq5
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.njNibPNp.njNibPNp.set(true);
            }
        });
        return this.i2VlO;
    }
}
