package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CashbackAdsScratchCardStatus;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "gratify", "", "getGratify", "()Ljava/lang/Boolean;", "setGratify", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", PayUtility.CREATED_AT, "", "getCreatedAt", "()Ljava/lang/Long;", "setCreatedAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackAdsScratchCardStatus extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("created_at")
    private Long createdAt;

    @SerializedName("gratify")
    private Boolean gratify;

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final Boolean getGratify() {
        return this.gratify;
    }

    public final void setCreatedAt(Long l10) {
        this.createdAt = l10;
    }

    public final void setGratify(Boolean bool) {
        this.gratify = bool;
    }
}
