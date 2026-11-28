package p759z2;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String fileUniqueId, String reason, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = fileUniqueId;
            this.aXYSYCVY = reason;
            this.eLbhX59K = i10;
        }

        public final String aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "DownloadFailed(fileUniqueId=" + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ", reasonInt=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String fileUniqueId) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            this.eszJ2B0a = fileUniqueId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "DownloadPending(fileUniqueId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: z2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2390MY3jR extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2390MY3jR(String fileUniqueId) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            this.eszJ2B0a = fileUniqueId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2390MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C2390MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "DownloadCancelledOrUnknown(fileUniqueId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends MY3jR {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final int zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String fileUniqueId, int i10, int i11, int i12) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            this.eszJ2B0a = fileUniqueId;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
        }

        public final int aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eLbhX59K == n1vNRFSd.eLbhX59K && this.zDWsfFRp == n1vNRFSd.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "DownloadRunning(fileUniqueId=" + this.eszJ2B0a + ", downloaded=" + this.aXYSYCVY + ", total=" + this.eLbhX59K + ", progressPercentage=" + this.zDWsfFRp + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final int osx7Pl0E;
        public final int zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String fileUniqueId, int i10, int i11, int i12, String reason, int i13) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = fileUniqueId;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = reason;
            this.osx7Pl0E = i13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && this.zDWsfFRp == rfq3aa8.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && this.osx7Pl0E == rfq3aa8.osx7Pl0E;
        }

        public int hashCode() {
            return (((((((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + Integer.hashCode(this.osx7Pl0E);
        }

        public String toString() {
            return "DownloadPause(fileUniqueId=" + this.eszJ2B0a + ", downloaded=" + this.aXYSYCVY + ", total=" + this.eLbhX59K + ", progressPercentage=" + this.zDWsfFRp + ", reason=" + this.ivfTYNl + ", reasonInt=" + this.osx7Pl0E + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends MY3jR {
        public final int aXYSYCVY;
        public final Uri eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String fileUniqueId, int i10, Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.eszJ2B0a = fileUniqueId;
            this.aXYSYCVY = i10;
            this.eLbhX59K = uri;
        }

        public final Uri aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "DownloadSuccess(fileUniqueId=" + this.eszJ2B0a + ", total=" + this.aXYSYCVY + ", uri=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends MY3jR {
        public final String aXYSYCVY;
        public final long eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(long j10, String fileUniqueId) {
            super(null);
            Intrinsics.checkNotNullParameter(fileUniqueId, "fileUniqueId");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = fileUniqueId;
        }

        public final long aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Long.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "DownloadStarted(id=" + this.eszJ2B0a + ", fileUniqueId=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
