package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/TransactionsInfo;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "isSuccessful", "", "()Z", "setSuccessful", "(Z)V", "isStageCompleted", "setStageCompleted", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "cashBackText", "getCashBackText", "setCashBackText", SFConstants.VIEW_TAG_STAGE, "", "getStage", "()I", "setStage", "(I)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionsInfo extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("cashBackText")
    private String cashBackText;

    @SerializedName("isStageCompleted")
    private boolean isStageCompleted;

    @SerializedName("isSuccessful")
    private boolean isSuccessful;

    @SerializedName("message")
    private String message;

    @SerializedName(SFConstants.VIEW_TAG_STAGE)
    private int stage;

    public final String getCashBackText() {
        return this.cashBackText;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: isStageCompleted, reason: from getter */
    public final boolean getIsStageCompleted() {
        return this.isStageCompleted;
    }

    /* JADX INFO: renamed from: isSuccessful, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    public final void setCashBackText(String str) {
        this.cashBackText = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStage(int i10) {
        this.stage = i10;
    }

    public final void setStageCompleted(boolean z10) {
        this.isStageCompleted = z10;
    }

    public final void setSuccessful(boolean z10) {
        this.isSuccessful = z10;
    }
}
