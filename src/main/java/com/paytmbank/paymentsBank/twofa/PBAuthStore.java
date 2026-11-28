package com.paytmbank.paymentsBank.twofa;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBAuthStore;", "", "<init>", "()V", "pbAuthService", "Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;", "getPbAuthService", "()Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;", "setPbAuthService", "(Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;)V", "pbServiceDelegate", "Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "getPbServiceDelegate", "()Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "setPbServiceDelegate", "(Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;)V", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBAuthStore {
    public static final PBAuthStore INSTANCE = new PBAuthStore();
    private static PBAuthServiceV2 pbAuthService;
    private static PBServiceDelegate pbServiceDelegate;

    private PBAuthStore() {
    }

    public final PBAuthServiceV2 getPbAuthService() {
        return pbAuthService;
    }

    public final PBServiceDelegate getPbServiceDelegate() {
        return pbServiceDelegate;
    }

    public final void setPbAuthService(PBAuthServiceV2 pBAuthServiceV2) {
        pbAuthService = pBAuthServiceV2;
    }

    public final void setPbServiceDelegate(PBServiceDelegate pBServiceDelegate) {
        pbServiceDelegate = pBServiceDelegate;
    }
}
