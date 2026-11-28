package J6;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: renamed from: J6.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0088AAnYcst {
        public final ClosedRange aXYSYCVY;
        public final float eszJ2B0a;

        public C0088AAnYcst(float f10, ClosedRange supportedZoomRange) {
            Intrinsics.checkNotNullParameter(supportedZoomRange, "supportedZoomRange");
            this.eszJ2B0a = f10;
            this.aXYSYCVY = supportedZoomRange;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final RFQ3AA8 aXYSYCVY;
        public final int dUI84;
        public final RFQ3AA8 eLbhX59K;
        public final long eszJ2B0a;
        public final String ivfTYNl;
        public final int oZ7qYn;
        public final long osx7Pl0E;
        public final C0088AAnYcst qLLw0g;
        public final boolean rjljd6i;
        public final int zDWsfFRp;
        public final Q6.N1vNRFSd zPJpxWz;

        public MY3jR(long j10, RFQ3AA8 resolution, RFQ3AA8 rfq3aa8, int i10, String str, long j11, int i11, int i12, boolean z10, Q6.N1vNRFSd n1vNRFSd, C0088AAnYcst c0088AAnYcst) {
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = resolution;
            this.eLbhX59K = rfq3aa8;
            this.zDWsfFRp = i10;
            this.ivfTYNl = str;
            this.osx7Pl0E = j11;
            this.dUI84 = i11;
            this.oZ7qYn = i12;
            this.rjljd6i = z10;
            this.zPJpxWz = n1vNRFSd;
            this.qLLw0g = c0088AAnYcst;
        }

        public final C0088AAnYcst aXYSYCVY() {
            return this.qLLw0g;
        }

        public final RFQ3AA8 dUI84() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && this.osx7Pl0E == mY3jR.osx7Pl0E && this.dUI84 == mY3jR.dUI84 && this.oZ7qYn == mY3jR.oZ7qYn && this.rjljd6i == mY3jR.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g);
        }

        public final long eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31;
            RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            int iHashCode2 = (((iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31;
            String str = this.ivfTYNl;
            int iHashCode3 = (((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + Integer.hashCode(this.dUI84)) * 31) + Integer.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
            Q6.N1vNRFSd n1vNRFSd = this.zPJpxWz;
            int iHashCode4 = (iHashCode3 + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
            C0088AAnYcst c0088AAnYcst = this.qLLw0g;
            return iHashCode4 + (c0088AAnYcst != null ? c0088AAnYcst.hashCode() : 0);
        }

        public final int ivfTYNl() {
            return this.dUI84;
        }

        public final RFQ3AA8 oZ7qYn() {
            return this.aXYSYCVY;
        }

        public final Q6.N1vNRFSd osx7Pl0E() {
            return this.zPJpxWz;
        }

        public final boolean qLLw0g() {
            return this.rjljd6i;
        }

        public final int rjljd6i() {
            return this.oZ7qYn;
        }

        public final int zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public final long zPJpxWz() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "AnalysisMetadata(analysisDurationMillis=" + this.eszJ2B0a + ", resolution=" + this.aXYSYCVY + ", previewResolution=" + this.eLbhX59K + ", failedAttempts=" + this.zDWsfFRp + YiyAhAFssd.ZArUdaeUxkiBDhS + this.ivfTYNl + ", wastedTime=" + this.osx7Pl0E + ", nullImageFrames=" + this.dUI84 + ", totalImageFrames=" + this.oZ7qYn + ", isLowLight=" + this.rjljd6i + ", pixelMetadata=" + this.zPJpxWz + ", autoZoomMetadata=" + this.qLLw0g + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public AAnYcst(List barcodes, MY3jR metadata) {
        Intrinsics.checkNotNullParameter(barcodes, "barcodes");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.eszJ2B0a = barcodes;
        this.aXYSYCVY = metadata;
    }

    public final MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "BarcodeData(barcodes=" + this.eszJ2B0a + ", metadata=" + this.aXYSYCVY + ")";
    }
}
