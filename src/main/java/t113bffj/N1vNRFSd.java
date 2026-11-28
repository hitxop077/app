package t113bffj;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements MY3jR {
    public final File aXYSYCVY;
    public final long eLbhX59K;
    public etnl0dm4.AAnYcst ivfTYNl;
    public final RFQ3AA8 zDWsfFRp = new RFQ3AA8();
    public final JQAVH eszJ2B0a = new JQAVH();

    public N1vNRFSd(File file, long j10) {
        this.aXYSYCVY = file;
        this.eLbhX59K = j10;
    }

    public static MY3jR eLbhX59K(File file, long j10) {
        return new N1vNRFSd(file, j10);
    }

    @Override // t113bffj.MY3jR
    public File aXYSYCVY(wtq3v5k.XbU7b xbU7b) {
        String strAXYSYCVY = this.eszJ2B0a.aXYSYCVY(xbU7b);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(xbU7b);
        }
        try {
            etnl0dm4.AAnYcst.N1vNRFSd n1vNRFSdN84TFkA9 = zDWsfFRp().n84TFkA9(strAXYSYCVY);
            if (n1vNRFSdN84TFkA9 != null) {
                return n1vNRFSdN84TFkA9.eszJ2B0a(0);
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // t113bffj.MY3jR
    public void eszJ2B0a(wtq3v5k.XbU7b xbU7b, MY3jR.AAnYcst aAnYcst) {
        String strAXYSYCVY = this.eszJ2B0a.aXYSYCVY(xbU7b);
        this.zDWsfFRp.eszJ2B0a(strAXYSYCVY);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(xbU7b);
            }
            try {
                etnl0dm4.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
                if (aAnYcstZDWsfFRp.n84TFkA9(strAXYSYCVY) != null) {
                    this.zDWsfFRp.aXYSYCVY(strAXYSYCVY);
                    return;
                }
                etnl0dm4.AAnYcst.RFQ3AA8 rfq3aa8JAM6dcNA = aAnYcstZDWsfFRp.jAM6dcNA(strAXYSYCVY);
                if (rfq3aa8JAM6dcNA == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strAXYSYCVY);
                }
                try {
                    if (aAnYcst.eszJ2B0a(rfq3aa8JAM6dcNA.osx7Pl0E(0))) {
                        rfq3aa8JAM6dcNA.ivfTYNl();
                    }
                    rfq3aa8JAM6dcNA.aXYSYCVY();
                    this.zDWsfFRp.aXYSYCVY(strAXYSYCVY);
                } catch (Throwable th2) {
                    rfq3aa8JAM6dcNA.aXYSYCVY();
                    throw th2;
                }
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } catch (Throwable th3) {
            this.zDWsfFRp.aXYSYCVY(strAXYSYCVY);
            throw th3;
        }
    }

    public final synchronized etnl0dm4.AAnYcst zDWsfFRp() {
        try {
            if (this.ivfTYNl == null) {
                this.ivfTYNl = etnl0dm4.AAnYcst.mK94T(this.aXYSYCVY, 1, 1, this.eLbhX59K);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.ivfTYNl;
    }
}
