package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PGzD6265 extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;
    private QLaNltKD unfinishedMessage;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends PGzD6265 {
        private static final long serialVersionUID = 3283890091615336259L;

        public MY3jR(String str) {
            super(str);
        }
    }

    public PGzD6265(String str) {
        super(str);
        this.unfinishedMessage = null;
    }

    public static PGzD6265 invalidEndTag() {
        return new PGzD6265("Protocol message end-group tag did not match expected tag.");
    }

    public static PGzD6265 invalidTag() {
        return new PGzD6265("Protocol message contained an invalid tag (zero).");
    }

    public static PGzD6265 invalidUtf8() {
        return new PGzD6265("Protocol message had invalid UTF-8.");
    }

    public static MY3jR invalidWireType() {
        return new MY3jR("Protocol message tag had invalid wire type.");
    }

    public static PGzD6265 malformedVarint() {
        return new PGzD6265("CodedInputStream encountered a malformed varint.");
    }

    public static PGzD6265 negativeSize() {
        return new PGzD6265("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static PGzD6265 parseFailure() {
        return new PGzD6265("Failed to parse the message.");
    }

    public static PGzD6265 recursionLimitExceeded() {
        return new PGzD6265("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public static PGzD6265 sizeLimitExceeded() {
        return new PGzD6265("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static PGzD6265 truncatedMessage() {
        return new PGzD6265("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public QLaNltKD getUnfinishedMessage() {
        return this.unfinishedMessage;
    }

    public PGzD6265 setUnfinishedMessage(QLaNltKD qLaNltKD) {
        this.unfinishedMessage = qLaNltKD;
        return this;
    }

    public IOException unwrapIOException() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public PGzD6265(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.unfinishedMessage = null;
    }

    public PGzD6265(String str, IOException iOException) {
        super(str, iOException);
        this.unfinishedMessage = null;
    }
}
