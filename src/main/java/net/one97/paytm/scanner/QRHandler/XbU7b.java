package net.one97.paytm.scanner.QRHandler;

import com.google.zxing.VI3TfJlk;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class XbU7b {
    public boolean aXYSYCVY;
    public Long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b {
        public String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String qrData) {
            super(null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.eLbhX59K = qrData;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends XbU7b {
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String qrData, boolean z10, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.eLbhX59K = qrData;
            this.zDWsfFRp = z10;
            this.ivfTYNl = str;
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends XbU7b {
        public String eLbhX59K;

        public MY3jR(String str) {
            super(null);
            this.eLbhX59K = str;
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends XbU7b {
        public String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String qrData) {
            super(null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.eLbhX59K = qrData;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XbU7b {
        public final Mm.LNd998w eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Mm.LNd998w scannedQrData) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedQrData, "scannedQrData");
            this.eLbhX59K = scannedQrData;
        }

        public final Mm.LNd998w ivfTYNl() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends XbU7b {
        public String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String qrData) {
            super(null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.eLbhX59K = qrData;
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.scanner.QRHandler.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1967XbU7b extends XbU7b {
        public String eLbhX59K;
        public VI3TfJlk zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1967XbU7b(String qrData, VI3TfJlk result) {
            super(null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            Intrinsics.checkNotNullParameter(result, "result");
            this.eLbhX59K = qrData;
            this.zDWsfFRp = result;
        }

        public final VI3TfJlk ivfTYNl() {
            return this.zDWsfFRp;
        }
    }

    public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public final Long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(Long l10) {
        this.eszJ2B0a = l10;
    }

    public XbU7b() {
    }
}
