package net.one97.storefront.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/storefront/utils/SFPaytmTrace;", "", "<init>", "()V", "", "method", "", "startHighPriorityItemTrace", "(I)V", "stopHighPriorityItemTrace", "LD7/RFQ3AA8;", "eventFluxTrace", "LD7/RFQ3AA8;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPaytmTrace {
    private static D7.RFQ3AA8 eventFluxTrace;
    public static final SFPaytmTrace INSTANCE = new SFPaytmTrace();
    public static final int $stable = 8;

    private SFPaytmTrace() {
    }

    public final void startHighPriorityItemTrace(int method) {
        String str;
        if (method == SFConstants.UPDATE_CACHE_ITEM) {
            str = SFConstants.INSERT_UPDATE_ITEM;
        } else {
            str = method == SFConstants.DELETE_CACHE_ITEM ? SFConstants.DELETE_ITEM : "";
        }
        D7.RFQ3AA8 rfq3aa8 = eventFluxTrace;
        if (rfq3aa8 != null) {
            if (rfq3aa8 != null) {
                rfq3aa8.osx7Pl0E();
            }
            eventFluxTrace = null;
        }
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg(SFConstants.EVENT_FLUX_HOME, str));
        eventFluxTrace = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("EventFlux_Home_" + str);
        }
    }

    public final void stopHighPriorityItemTrace() {
        D7.RFQ3AA8 rfq3aa8 = eventFluxTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        eventFluxTrace = null;
    }
}
