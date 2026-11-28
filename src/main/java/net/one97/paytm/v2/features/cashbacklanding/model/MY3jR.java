package net.one97.paytm.v2.features.cashbacklanding.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p411nc.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/model/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "cardType", "Ljava/lang/String;", "getCardType", "()Ljava/lang/String;", "setCardType", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "", "scratchableImage", "Ljava/lang/Integer;", "getScratchableImage", "()Ljava/lang/Integer;", "setScratchableImage", "(Ljava/lang/Integer;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "unscratchedCardData", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "getUnscratchedCardData", "()Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "setUnscratchedCardData", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)V", "lockedCardData", "getLockedCardData", "setLockedCardData", "Lnc/Jg4Z0Io9;", "activeOfferData", "Lnc/Jg4Z0Io9;", "getActiveOfferData", "()Lnc/Jg4Z0Io9;", "setActiveOfferData", "(Lnc/Jg4Z0Io9;)V", "Lnc/MY3jR;", "newOfferData", "Lnc/MY3jR;", "getNewOfferData", "()Lnc/MY3jR;", "setNewOfferData", "(Lnc/MY3jR;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("activeOfferData")
    private Jg4Z0Io9 activeOfferData;

    @SerializedName("type")
    private String cardType;

    @SerializedName("lockedCardData")
    private ScratchCard lockedCardData;

    @SerializedName("message")
    private String message;

    @SerializedName("newOfferData")
    private p411nc.MY3jR newOfferData;

    @SerializedName("scratchableImage")
    private Integer scratchableImage;

    @SerializedName("unscratchedCardData")
    private ScratchCard unscratchedCardData;

    public boolean equals(Object other) {
        String str;
        String id2;
        String id3;
        String id4;
        if ((other instanceof MY3jR) && ((str = this.cardType) == null || str.equals(((MY3jR) other).cardType))) {
            ScratchCard scratchCard = this.unscratchedCardData;
            if (scratchCard != null) {
                MY3jR mY3jR = (MY3jR) other;
                if (mY3jR.unscratchedCardData != null && scratchCard != null && (id4 = scratchCard.getId()) != null) {
                    ScratchCard scratchCard2 = mY3jR.unscratchedCardData;
                    if (id4.equals(scratchCard2 != null ? scratchCard2.getId() : null)) {
                        return true;
                    }
                }
            }
            ScratchCard scratchCard3 = this.lockedCardData;
            if (scratchCard3 != null) {
                MY3jR mY3jR2 = (MY3jR) other;
                if (mY3jR2.lockedCardData != null && scratchCard3 != null && (id3 = scratchCard3.getId()) != null) {
                    ScratchCard scratchCard4 = mY3jR2.lockedCardData;
                    if (id3.equals(scratchCard4 != null ? scratchCard4.getId() : null)) {
                        return true;
                    }
                }
            }
            Jg4Z0Io9 jg4Z0Io9 = this.activeOfferData;
            if (jg4Z0Io9 != null) {
                MY3jR mY3jR3 = (MY3jR) other;
                if (mY3jR3.activeOfferData != null && jg4Z0Io9 != null && (id2 = jg4Z0Io9.getId()) != null) {
                    Jg4Z0Io9 jg4Z0Io10 = mY3jR3.activeOfferData;
                    if (id2.equals(jg4Z0Io10 != null ? jg4Z0Io10.getId() : null)) {
                        return true;
                    }
                }
            }
            p411nc.MY3jR mY3jR4 = this.newOfferData;
            if (mY3jR4 != null) {
                MY3jR mY3jR5 = (MY3jR) other;
                if (mY3jR5.newOfferData != null && mY3jR4 != null) {
                    Integer numValueOf = Integer.valueOf(mY3jR4.getId());
                    p411nc.MY3jR mY3jR6 = mY3jR5.newOfferData;
                    if (numValueOf.equals(mY3jR6 != null ? Integer.valueOf(mY3jR6.getId()) : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Jg4Z0Io9 getActiveOfferData() {
        return this.activeOfferData;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final ScratchCard getLockedCardData() {
        return this.lockedCardData;
    }

    public final String getMessage() {
        return this.message;
    }

    public final p411nc.MY3jR getNewOfferData() {
        return this.newOfferData;
    }

    public final Integer getScratchableImage() {
        return this.scratchableImage;
    }

    public final ScratchCard getUnscratchedCardData() {
        return this.unscratchedCardData;
    }

    public final void setActiveOfferData(Jg4Z0Io9 jg4Z0Io9) {
        this.activeOfferData = jg4Z0Io9;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setLockedCardData(ScratchCard scratchCard) {
        this.lockedCardData = scratchCard;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setNewOfferData(p411nc.MY3jR mY3jR) {
        this.newOfferData = mY3jR;
    }

    public final void setScratchableImage(Integer num) {
        this.scratchableImage = num;
    }

    public final void setUnscratchedCardData(ScratchCard scratchCard) {
        this.unscratchedCardData = scratchCard;
    }
}
