package Oq;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XR9Xco implements Closeable, AutoCloseable {
    public final N1vNRFSd.AAnYcst fdmP9GD;
    public final p090cr.N1vNRFSd gmzPK;
    public final p090cr.XbU7b njNibPNp;
    public final boolean vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;
    public static final MY3jR vskcqLTQ = new MY3jR(null);
    public static final Logger pz7TsV = Logger.getLogger(XbU7b.class.getName());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public XR9Xco(p090cr.XbU7b sink, boolean z10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.njNibPNp = sink;
        this.vo5p9AUA = z10;
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        this.gmzPK = n1vNRFSd;
        this.zYD7SXW6 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
        this.fdmP9GD = new N1vNRFSd.AAnYcst(0, false, n1vNRFSd, 3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.xINpNt2d = true;
            this.njNibPNp.close();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void dUI84(int i10, int i11, p090cr.N1vNRFSd n1vNRFSd, int i12) {
        oZ7qYn(i10, i12, 0, i11);
        if (i12 > 0) {
            p090cr.XbU7b xbU7b = this.njNibPNp;
            Intrinsics.checkNotNull(n1vNRFSd);
            xbU7b.write(n1vNRFSd, i12);
        }
    }

    public final void eszJ2B0a(RkdvoZ peerSettings) {
        Intrinsics.checkNotNullParameter(peerSettings, "peerSettings");
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                this.zYD7SXW6 = peerSettings.ivfTYNl(this.zYD7SXW6);
                if (peerSettings.aXYSYCVY() != -1) {
                    this.fdmP9GD.ivfTYNl(peerSettings.aXYSYCVY());
                }
                oZ7qYn(0, 0, 4, 1);
                this.njNibPNp.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.xINpNt2d) {
                throw new IOException("closed");
            }
            this.njNibPNp.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void ivfTYNl() {
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                if (this.vo5p9AUA) {
                    Logger logger = pz7TsV;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(Hq.Lx1jI.qLLw0g(">> CONNECTION " + XbU7b.aXYSYCVY.hex(), new Object[0]));
                    }
                    this.njNibPNp.kuaYnerb(XbU7b.aXYSYCVY);
                    this.njNibPNp.flush();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jAM6dcNA(int i10, long j10) {
        while (j10 > 0) {
            long jMin = Math.min(this.zYD7SXW6, j10);
            j10 -= jMin;
            oZ7qYn(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.njNibPNp.write(this.gmzPK, jMin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final void oZ7qYn(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        if (i12 != 8) {
            Logger logger = pz7TsV;
            if (logger.isLoggable(Level.FINE)) {
                i14 = i10;
                i15 = i11;
                i16 = i12;
                i17 = i13;
                logger.fine(XbU7b.eszJ2B0a.eLbhX59K(false, i14, i15, i16, i17));
            } else {
                i14 = i10;
                i15 = i11;
                i16 = i12;
                i17 = i13;
            }
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.zYD7SXW6) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.zYD7SXW6 + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i14).toString());
        }
        Hq.GU39Hcg.egsKh(this.njNibPNp, i15);
        this.njNibPNp.bJd1xA(i16 & 255);
        this.njNibPNp.bJd1xA(i17 & 255);
        this.njNibPNp.yiLiUsMh(Integer.MAX_VALUE & i14);
    }

    public final void osx7Pl0E(boolean z10, int i10, p090cr.N1vNRFSd n1vNRFSd, int i11) {
        synchronized (this) {
            if (this.xINpNt2d) {
                throw new IOException("closed");
            }
            dUI84(i10, z10 ? 1 : 0, n1vNRFSd, i11);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void q1ORKN(boolean z10, int i10, int i11) {
        synchronized (this) {
            if (this.xINpNt2d) {
                throw new IOException("closed");
            }
            oZ7qYn(0, 8, 6, z10 ? 1 : 0);
            this.njNibPNp.yiLiUsMh(i10);
            this.njNibPNp.yiLiUsMh(i11);
            this.njNibPNp.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int qLLw0g() {
        return this.zYD7SXW6;
    }

    public final void rJCQt16(int i10, long j10) {
        int i11;
        long j11;
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                if (j10 == 0 || j10 > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
                }
                Logger logger = pz7TsV;
                if (logger.isLoggable(Level.FINE)) {
                    i11 = i10;
                    j11 = j10;
                    logger.fine(XbU7b.eszJ2B0a.zDWsfFRp(false, i11, 4, j11));
                } else {
                    i11 = i10;
                    j11 = j10;
                }
                oZ7qYn(i11, 4, 8, 0);
                this.njNibPNp.yiLiUsMh((int) j11);
                this.njNibPNp.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rjljd6i(int i10, AAnYcst errorCode, byte[] debugData) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(debugData, "debugData");
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                if (errorCode.getHttpCode() == -1) {
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                oZ7qYn(0, debugData.length + 8, 7, 0);
                this.njNibPNp.yiLiUsMh(i10);
                this.njNibPNp.yiLiUsMh(errorCode.getHttpCode());
                if (!(debugData.length == 0)) {
                    this.njNibPNp.pGHyP(debugData);
                }
                this.njNibPNp.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uTIfLNK0(int i10, int i11, List requestHeaders) {
        int i12 = 4;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                this.fdmP9GD.dUI84(requestHeaders);
                long size = this.gmzPK.size();
                int iMin = (int) Math.min(((long) this.zYD7SXW6) - 4, size);
                int i13 = iMin + 4;
                long j10 = iMin;
                if (size != j10) {
                    i12 = 0;
                }
                oZ7qYn(i10, i13, 5, i12);
                this.njNibPNp.yiLiUsMh(i11 & IntCompanionObject.MAX_VALUE);
                this.njNibPNp.write(this.gmzPK, j10);
                if (size > j10) {
                    jAM6dcNA(i10, size - j10);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uYRSwDm(int i10, AAnYcst errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        synchronized (this) {
            if (this.xINpNt2d) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            oZ7qYn(i10, 4, 3, 0);
            this.njNibPNp.yiLiUsMh(errorCode.getHttpCode());
            this.njNibPNp.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void yxejkub(RkdvoZ settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                oZ7qYn(0, settings.rjljd6i() * 6, 4, 0);
                for (int i10 = 0; i10 < 10; i10++) {
                    if (settings.osx7Pl0E(i10)) {
                        this.njNibPNp.cS1hSU(i10);
                        this.njNibPNp.yiLiUsMh(settings.eszJ2B0a(i10));
                    }
                }
                this.njNibPNp.flush();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zPJpxWz(boolean z10, int i10, List headerBlock) {
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        synchronized (this) {
            try {
                if (this.xINpNt2d) {
                    throw new IOException("closed");
                }
                this.fdmP9GD.dUI84(headerBlock);
                long size = this.gmzPK.size();
                long jMin = Math.min(this.zYD7SXW6, size);
                int i11 = size == jMin ? 4 : 0;
                if (z10) {
                    i11 |= 1;
                }
                oZ7qYn(i10, (int) jMin, 1, i11);
                this.njNibPNp.write(this.gmzPK, jMin);
                if (size > jMin) {
                    jAM6dcNA(i10, size - jMin);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
