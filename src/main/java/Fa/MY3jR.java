package Fa;

import p269io.netty.util.internal.logging.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum MY3jR {
    TRACE(RFQ3AA8.TRACE),
    DEBUG(RFQ3AA8.DEBUG),
    INFO(RFQ3AA8.INFO),
    WARN(RFQ3AA8.WARN),
    ERROR(RFQ3AA8.ERROR);

    private final RFQ3AA8 internalLevel;

    MY3jR(RFQ3AA8 rfq3aa8) {
        this.internalLevel = rfq3aa8;
    }

    public RFQ3AA8 toInternalLevel() {
        return this.internalLevel;
    }
}
