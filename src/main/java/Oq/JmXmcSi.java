package Oq;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import p090cr.ECK8f;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JmXmcSi implements Closeable, AutoCloseable {
    public static final Logger fdmP9GD;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public final AAnYcst gmzPK;
    public final p090cr.W7Cnq5 njNibPNp;
    public final boolean vo5p9AUA;
    public final N1vNRFSd.MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        public final Logger eszJ2B0a() {
            return JmXmcSi.fdmP9GD;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(int i10, int i11, List list);

        void dUI84(int i10, Oq.AAnYcst aAnYcst, p090cr.GU39Hcg gU39Hcg);

        void eLbhX59K(boolean z10, int i10, int i11);

        void eszJ2B0a(boolean z10, int i10, p090cr.W7Cnq5 w7Cnq5, int i11);

        void ivfTYNl(boolean z10, int i10, int i11, List list);

        void oZ7qYn();

        void osx7Pl0E(int i10, long j10);

        void rjljd6i(int i10, Oq.AAnYcst aAnYcst);

        void zDWsfFRp(boolean z10, RkdvoZ rkdvoZ);

        void zPJpxWz(int i10, int i11, int i12, boolean z10);
    }

    static {
        Logger logger = Logger.getLogger(XbU7b.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        fdmP9GD = logger;
    }

    public JmXmcSi(p090cr.W7Cnq5 source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.njNibPNp = source;
        this.vo5p9AUA = z10;
        AAnYcst aAnYcst = new AAnYcst(source);
        this.gmzPK = aAnYcst;
        this.zYD7SXW6 = new N1vNRFSd.MY3jR(aAnYcst, 4096, 0, 4, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    public final void dUI84(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAXYSYCVY = (i11 & 8) != 0 ? Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255) : 0;
        rfq3aa8.eszJ2B0a(z10, i12, this.njNibPNp, xINpNt2d.aXYSYCVY(i10, i11, iAXYSYCVY));
        this.njNibPNp.skip(iAXYSYCVY);
    }

    public final boolean ivfTYNl(boolean z10, RFQ3AA8 handler) throws Exception {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.njNibPNp.ceTXybVl(9L);
            int iETQUrp = Hq.GU39Hcg.eTQUrp(this.njNibPNp);
            if (iETQUrp > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iETQUrp);
            }
            int iAXYSYCVY = Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255);
            int iAXYSYCVY2 = Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255);
            int i10 = this.njNibPNp.readInt() & IntCompanionObject.MAX_VALUE;
            if (iAXYSYCVY != 8) {
                Logger logger = fdmP9GD;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(XbU7b.eszJ2B0a.eLbhX59K(true, i10, iETQUrp, iAXYSYCVY, iAXYSYCVY2));
                }
            }
            if (z10 && iAXYSYCVY != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + XbU7b.eszJ2B0a.aXYSYCVY(iAXYSYCVY));
            }
            switch (iAXYSYCVY) {
                case 0:
                    dUI84(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 1:
                    zPJpxWz(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 2:
                    uTIfLNK0(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 3:
                    yxejkub(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 4:
                    rJCQt16(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 5:
                    uYRSwDm(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 6:
                    qLLw0g(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 7:
                    oZ7qYn(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                case 8:
                    jAM6dcNA(handler, iETQUrp, iAXYSYCVY2, i10);
                    return true;
                default:
                    this.njNibPNp.skip(iETQUrp);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void jAM6dcNA(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws Exception {
        int i13;
        try {
            if (i10 != 4) {
                throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i10);
            }
            try {
                long jZDWsfFRp = Hq.GU39Hcg.zDWsfFRp(this.njNibPNp.readInt(), 2147483647L);
                if (jZDWsfFRp == 0) {
                    throw new IOException("windowSizeIncrement was 0");
                }
                Logger logger = fdmP9GD;
                if (logger.isLoggable(Level.FINE)) {
                    i13 = i12;
                    logger.fine(XbU7b.eszJ2B0a.zDWsfFRp(true, i12, i10, jZDWsfFRp));
                } else {
                    i13 = i12;
                }
                rfq3aa8.osx7Pl0E(i13, jZDWsfFRp);
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                fdmP9GD.fine(XbU7b.eszJ2B0a.eLbhX59K(true, i12, i10, 8, i11));
                throw exc;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void oZ7qYn(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.njNibPNp.readInt();
        int i14 = this.njNibPNp.readInt();
        int i15 = i10 - 8;
        Oq.AAnYcst aAnYcstEszJ2B0a = Oq.AAnYcst.Companion.eszJ2B0a(i14);
        if (aAnYcstEszJ2B0a == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i14);
        }
        p090cr.GU39Hcg gU39HcgRE2D9ww = p090cr.GU39Hcg.EMPTY;
        if (i15 > 0) {
            gU39HcgRE2D9ww = this.njNibPNp.rE2D9ww(i15);
        }
        rfq3aa8.dUI84(i13, aAnYcstEszJ2B0a, gU39HcgRE2D9ww);
    }

    public final void osx7Pl0E(RFQ3AA8 handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.vo5p9AUA) {
            if (!ivfTYNl(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        p090cr.W7Cnq5 w7Cnq5 = this.njNibPNp;
        p090cr.GU39Hcg gU39Hcg = XbU7b.aXYSYCVY;
        p090cr.GU39Hcg gU39HcgRE2D9ww = w7Cnq5.rE2D9ww(gU39Hcg.size());
        Logger logger = fdmP9GD;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Hq.Lx1jI.qLLw0g("<< CONNECTION " + gU39HcgRE2D9ww.hex(), new Object[0]));
        }
        if (Intrinsics.areEqual(gU39Hcg, gU39HcgRE2D9ww)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + gU39HcgRE2D9ww.utf8());
    }

    public final void q1ORKN(RFQ3AA8 rfq3aa8, int i10) {
        int i11 = this.njNibPNp.readInt();
        rfq3aa8.zPJpxWz(i10, i11 & IntCompanionObject.MAX_VALUE, Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    public final void qLLw0g(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        rfq3aa8.eLbhX59K((i11 & 1) != 0, this.njNibPNp.readInt(), this.njNibPNp.readInt());
    }

    public final void rJCQt16(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            rfq3aa8.oZ7qYn();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i10);
        }
        RkdvoZ rkdvoZ = new RkdvoZ();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, i10), 6);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int iELbhX59K = Hq.GU39Hcg.eLbhX59K(this.njNibPNp.readShort(), 65535);
                int i13 = this.njNibPNp.readInt();
                if (iELbhX59K != 2) {
                    if (iELbhX59K != 4) {
                        if (iELbhX59K == 5 && (i13 < 16384 || i13 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i13);
                        }
                    } else if (i13 < 0) {
                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                rkdvoZ.oZ7qYn(iELbhX59K, i13);
                if (first != last) {
                    first += step;
                }
            }
        }
        rfq3aa8.zDWsfFRp(false, rkdvoZ);
    }

    public final List rjljd6i(int i10, int i11, int i12, int i13) throws IOException {
        this.gmzPK.dUI84(i10);
        AAnYcst aAnYcst = this.gmzPK;
        aAnYcst.oZ7qYn(aAnYcst.eszJ2B0a());
        this.gmzPK.rjljd6i(i11);
        this.gmzPK.osx7Pl0E(i12);
        this.gmzPK.zPJpxWz(i13);
        this.zYD7SXW6.qLLw0g();
        return this.zYD7SXW6.ivfTYNl();
    }

    public final void uTIfLNK0(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            q1ORKN(rfq3aa8, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    public final void uYRSwDm(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAXYSYCVY = (i11 & 8) != 0 ? Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255) : 0;
        rfq3aa8.aXYSYCVY(i12, this.njNibPNp.readInt() & IntCompanionObject.MAX_VALUE, rjljd6i(xINpNt2d.aXYSYCVY(i10 - 4, i11, iAXYSYCVY), iAXYSYCVY, i11, i12));
    }

    public final void yxejkub(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.njNibPNp.readInt();
        Oq.AAnYcst aAnYcstEszJ2B0a = Oq.AAnYcst.Companion.eszJ2B0a(i13);
        if (aAnYcstEszJ2B0a != null) {
            rfq3aa8.rjljd6i(i12, aAnYcstEszJ2B0a);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i13);
    }

    public final void zPJpxWz(RFQ3AA8 rfq3aa8, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iAXYSYCVY = (i11 & 8) != 0 ? Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255) : 0;
        if ((i11 & 32) != 0) {
            q1ORKN(rfq3aa8, i12);
            i10 -= 5;
        }
        rfq3aa8.ivfTYNl(z10, i12, -1, rjljd6i(xINpNt2d.aXYSYCVY(i10, i11, iAXYSYCVY), iAXYSYCVY, i11, i12));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Kuh1mAB7 {
        public int fdmP9GD;
        public int gmzPK;
        public final p090cr.W7Cnq5 njNibPNp;
        public int vo5p9AUA;
        public int xINpNt2d;
        public int zYD7SXW6;

        public AAnYcst(p090cr.W7Cnq5 source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.njNibPNp = source;
        }

        public final void dUI84(int i10) {
            this.xINpNt2d = i10;
        }

        public final int eszJ2B0a() {
            return this.xINpNt2d;
        }

        public final void ivfTYNl() throws IOException {
            int i10 = this.zYD7SXW6;
            int iETQUrp = Hq.GU39Hcg.eTQUrp(this.njNibPNp);
            this.xINpNt2d = iETQUrp;
            this.vo5p9AUA = iETQUrp;
            int iAXYSYCVY = Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255);
            this.gmzPK = Hq.GU39Hcg.aXYSYCVY(this.njNibPNp.readByte(), 255);
            MY3jR mY3jR = JmXmcSi.xINpNt2d;
            if (mY3jR.eszJ2B0a().isLoggable(Level.FINE)) {
                mY3jR.eszJ2B0a().fine(XbU7b.eszJ2B0a.eLbhX59K(true, this.zYD7SXW6, this.vo5p9AUA, iAXYSYCVY, this.gmzPK));
            }
            int i11 = this.njNibPNp.readInt() & IntCompanionObject.MAX_VALUE;
            this.zYD7SXW6 = i11;
            if (iAXYSYCVY == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAXYSYCVY + " != TYPE_CONTINUATION");
            }
        }

        public final void oZ7qYn(int i10) {
            this.vo5p9AUA = i10;
        }

        public final void osx7Pl0E(int i10) {
            this.gmzPK = i10;
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            while (true) {
                int i10 = this.xINpNt2d;
                if (i10 != 0) {
                    long j11 = this.njNibPNp.read(sink, Math.min(j10, i10));
                    if (j11 == -1) {
                        return -1L;
                    }
                    this.xINpNt2d -= (int) j11;
                    return j11;
                }
                this.njNibPNp.skip(this.fdmP9GD);
                this.fdmP9GD = 0;
                if ((this.gmzPK & 4) != 0) {
                    return -1L;
                }
                ivfTYNl();
            }
        }

        public final void rjljd6i(int i10) {
            this.fdmP9GD = i10;
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: timeout */
        public ECK8f getTimeout() {
            return this.njNibPNp.getTimeout();
        }

        public final void zPJpxWz(int i10) {
            this.zYD7SXW6 = i10;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
        }
    }
}
