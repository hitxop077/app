package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    private BgOcqi unfinishedMessage;
    private boolean wasThrownFromInputStream;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends IMpOqqn {
        private static final long serialVersionUID = 3283890091615336259L;

        public MY3jR(String str) {
            super(str);
        }
    }

    public IMpOqqn(String str) {
        super(str);
        this.unfinishedMessage = null;
    }

    public static IMpOqqn invalidEndTag() {
        return new IMpOqqn("Protocol message end-group tag did not match expected tag.");
    }

    public static IMpOqqn invalidTag() {
        return new IMpOqqn("Protocol message contained an invalid tag (zero).");
    }

    public static IMpOqqn invalidUtf8() {
        return new IMpOqqn("Protocol message had invalid UTF-8.");
    }

    public static MY3jR invalidWireType() {
        return new MY3jR("Protocol message tag had invalid wire type.");
    }

    public static IMpOqqn malformedVarint() {
        return new IMpOqqn("CodedInputStream encountered a malformed varint.");
    }

    public static IMpOqqn negativeSize() {
        return new IMpOqqn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static IMpOqqn parseFailure() {
        return new IMpOqqn("Failed to parse the message.");
    }

    public static IMpOqqn recursionLimitExceeded() {
        return new IMpOqqn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static IMpOqqn sizeLimitExceeded() {
        return new IMpOqqn("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static IMpOqqn truncatedMessage() {
        return new IMpOqqn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public boolean getThrownFromInputStream() {
        return this.wasThrownFromInputStream;
    }

    public BgOcqi getUnfinishedMessage() {
        return this.unfinishedMessage;
    }

    public void setThrownFromInputStream() {
        this.wasThrownFromInputStream = true;
    }

    public IMpOqqn setUnfinishedMessage(BgOcqi bgOcqi) {
        this.unfinishedMessage = bgOcqi;
        return this;
    }

    public IOException unwrapIOException() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public IMpOqqn(Exception exc) {
        super(exc.getMessage(), exc);
        this.unfinishedMessage = null;
    }

    public IMpOqqn(String str, Exception exc) {
        super(str, exc);
        this.unfinishedMessage = null;
    }

    public IMpOqqn(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.unfinishedMessage = null;
    }

    public IMpOqqn(String str, IOException iOException) {
        super(str, iOException);
        this.unfinishedMessage = null;
    }
}
