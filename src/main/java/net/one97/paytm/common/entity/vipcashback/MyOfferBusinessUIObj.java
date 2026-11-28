package net.one97.paytm.common.entity.vipcashback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001c\u0010 \u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/MyOfferBusinessUIObj;", "", "<init>", "()V", SFConstants.VIEW_TAG_STAGE, "Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "getStage", "()Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "setStage", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;)V", "isGratificationMessageVisible", "", "()Z", "setGratificationMessageVisible", "(Z)V", "isGratificationProcessed", "setGratificationProcessed", "redemptionText", "", "getRedemptionText", "()Ljava/lang/String;", "setRedemptionText", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "gratificationMessage", "getGratificationMessage", "setGratificationMessage", "rrnNo", "getRrnNo", "setRrnNo", "stageStatus", "getStageStatus", "setStageStatus", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyOfferBusinessUIObj {
    public static final int $stable = 8;
    private String gratificationMessage;
    private boolean isGratificationMessageVisible;
    private boolean isGratificationProcessed;
    private String redemptionText;
    private String rrnNo;
    private MerchantStage stage;
    private String stageStatus;
    private String title = "";

    public final String getGratificationMessage() {
        return this.gratificationMessage;
    }

    public final String getRedemptionText() {
        return this.redemptionText;
    }

    public final String getRrnNo() {
        return this.rrnNo;
    }

    public final MerchantStage getStage() {
        return this.stage;
    }

    public final String getStageStatus() {
        return this.stageStatus;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isGratificationMessageVisible, reason: from getter */
    public final boolean getIsGratificationMessageVisible() {
        return this.isGratificationMessageVisible;
    }

    /* JADX INFO: renamed from: isGratificationProcessed, reason: from getter */
    public final boolean getIsGratificationProcessed() {
        return this.isGratificationProcessed;
    }

    public final void setGratificationMessage(String str) {
        this.gratificationMessage = str;
    }

    public final void setGratificationMessageVisible(boolean z10) {
        this.isGratificationMessageVisible = z10;
    }

    public final void setGratificationProcessed(boolean z10) {
        this.isGratificationProcessed = z10;
    }

    public final void setRedemptionText(String str) {
        this.redemptionText = str;
    }

    public final void setRrnNo(String str) {
        this.rrnNo = str;
    }

    public final void setStage(MerchantStage merchantStage) {
        this.stage = merchantStage;
    }

    public final void setStageStatus(String str) {
        this.stageStatus = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
