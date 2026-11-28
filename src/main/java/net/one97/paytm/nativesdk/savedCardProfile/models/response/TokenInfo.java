package net.one97.paytm.nativesdk.savedCardProfile.models.response;

import easypay.manager.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenInfo;", "", "<init>", "()V", "tokenIndexNumber", "", "getTokenIndexNumber", "()Ljava/lang/String;", Constants.EXTRA_BANK_SCHEME, "getCardScheme", "tokenExpiry", "getTokenExpiry", "issuingBankName", "getIssuingBankName", "cardSuffix", "getCardSuffix", "tokenUniqueReference", "getTokenUniqueReference", "panUniqueReference", "getPanUniqueReference", "cardExpiry", "getCardExpiry", "()Ljava/lang/Object;", "cardType", "getCardType", "displayName", "getDisplayName", "tokenSuffix", "getTokenSuffix", "tokenStatus", "getTokenStatus", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenInfo {
    public static final int $stable = 8;
    private final Object cardExpiry;
    private final String cardScheme;
    private final String cardSuffix;
    private final String cardType;
    private final String displayName;
    private final String issuingBankName;
    private final String panUniqueReference;
    private final String tokenExpiry;
    private final String tokenIndexNumber;
    private final String tokenStatus;
    private final String tokenSuffix;
    private final String tokenUniqueReference;

    public final Object getCardExpiry() {
        return this.cardExpiry;
    }

    public final String getCardScheme() {
        return this.cardScheme;
    }

    public final String getCardSuffix() {
        return this.cardSuffix;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getIssuingBankName() {
        return this.issuingBankName;
    }

    public final String getPanUniqueReference() {
        return this.panUniqueReference;
    }

    public final String getTokenExpiry() {
        return this.tokenExpiry;
    }

    public final String getTokenIndexNumber() {
        return this.tokenIndexNumber;
    }

    public final String getTokenStatus() {
        return this.tokenStatus;
    }

    public final String getTokenSuffix() {
        return this.tokenSuffix;
    }

    public final String getTokenUniqueReference() {
        return this.tokenUniqueReference;
    }
}
