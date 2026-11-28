package ay2txtgj;

import com.google.android.exoplayer2.OTtpwH;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface PGzD6265 extends SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends SFMiYa.MY3jR {
        @Override // ay2txtgj.SFMiYa.MY3jR
        PGzD6265 eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RFQ3AA8 {
        public final String contentType;

        /* JADX WARN: Illegal instructions before constructor call */
        public LNd998w(String str, NUIvmoc nUIvmoc) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), nUIvmoc, 2003, 1);
            this.contentType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public MY3jR(IOException iOException, NUIvmoc nUIvmoc) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, nUIvmoc, OTtpwH.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RFQ3AA8 {
        public final Map<String, List<String>> headerFields;
        public final byte[] responseBody;
        public final int responseCode;
        public final String responseMessage;

        @Deprecated
        public N1vNRFSd(int i10, Map<String, List<String>> map, NUIvmoc nUIvmoc) {
            this(i10, null, null, map, nUIvmoc, YcaGN.osx7Pl0E);
        }

        @Deprecated
        public N1vNRFSd(int i10, String str, Map<String, List<String>> map, NUIvmoc nUIvmoc) {
            this(i10, str, null, map, nUIvmoc, YcaGN.osx7Pl0E);
        }

        public N1vNRFSd(int i10, String str, IOException iOException, Map<String, List<String>> map, NUIvmoc nUIvmoc, byte[] bArr) {
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append("Response code: ");
            sb2.append(i10);
            super(sb2.toString(), iOException, nUIvmoc, OTtpwH.ERROR_CODE_IO_BAD_HTTP_STATUS, 1);
            this.responseCode = i10;
            this.responseMessage = str;
            this.headerFields = map;
            this.responseBody = bArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends U080F {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final NUIvmoc dataSpec;
        public final int type;

        @Deprecated
        public RFQ3AA8(NUIvmoc nUIvmoc, int i10) {
            this(nUIvmoc, 2000, i10);
        }

        private static int assignErrorCode(int i10, int i11) {
            if (i10 == 2000 && i11 == 1) {
                return 2001;
            }
            return i10;
        }

        public static RFQ3AA8 createForIOException(IOException iOException, NUIvmoc nUIvmoc, int i10) {
            int i11;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i11 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i11 = 1004;
            } else {
                i11 = (message == null || !com.google.common.base.RFQ3AA8.ivfTYNl(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            return i11 == 2007 ? new MY3jR(iOException, nUIvmoc) : new RFQ3AA8(iOException, nUIvmoc, i11, i10);
        }

        public RFQ3AA8(NUIvmoc nUIvmoc, int i10, int i11) {
            super(assignErrorCode(i10, i11));
            this.dataSpec = nUIvmoc;
            this.type = i11;
        }

        @Deprecated
        public RFQ3AA8(String str, NUIvmoc nUIvmoc, int i10) {
            this(str, nUIvmoc, 2000, i10);
        }

        public RFQ3AA8(String str, NUIvmoc nUIvmoc, int i10, int i11) {
            super(str, assignErrorCode(i10, i11));
            this.dataSpec = nUIvmoc;
            this.type = i11;
        }

        @Deprecated
        public RFQ3AA8(IOException iOException, NUIvmoc nUIvmoc, int i10) {
            this(iOException, nUIvmoc, 2000, i10);
        }

        public RFQ3AA8(IOException iOException, NUIvmoc nUIvmoc, int i10, int i11) {
            super(iOException, assignErrorCode(i10, i11));
            this.dataSpec = nUIvmoc;
            this.type = i11;
        }

        @Deprecated
        public RFQ3AA8(String str, IOException iOException, NUIvmoc nUIvmoc, int i10) {
            this(str, iOException, nUIvmoc, 2000, i10);
        }

        public RFQ3AA8(String str, IOException iOException, NUIvmoc nUIvmoc, int i10, int i11) {
            super(str, iOException, assignErrorCode(i10, i11));
            this.dataSpec = nUIvmoc;
            this.type = i11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public Map aXYSYCVY;
        public final Map eszJ2B0a = new HashMap();

        public synchronized Map eszJ2B0a() {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = Collections.unmodifiableMap(new HashMap(this.eszJ2B0a));
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.aXYSYCVY;
        }
    }
}
