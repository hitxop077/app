package net.one97.paytm.v2.features.cashbacklanding.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/model/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "beforeTime", "Ljava/lang/String;", "getBeforeTime", "()Ljava/lang/String;", "setBeforeTime", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "", "excludedIds", "Ljava/util/ArrayList;", "getExcludedIds", "()Ljava/util/ArrayList;", "setExcludedIds", "(Ljava/util/ArrayList;)V", "remainingTypes", "getRemainingTypes", "setRemainingTypes", "Lnet/one97/paytm/v2/features/cashbacklanding/model/MY3jR;", "cardOfferDataList", "getCardOfferDataList", "setCardOfferDataList", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("beforeTime")
    private String beforeTime;

    @SerializedName("data")
    private ArrayList<MY3jR> cardOfferDataList;

    @SerializedName("excludedIds")
    private ArrayList<Long> excludedIds;

    @SerializedName("remainingTypes")
    private ArrayList<String> remainingTypes;

    public final String getBeforeTime() {
        return this.beforeTime;
    }

    public final ArrayList<MY3jR> getCardOfferDataList() {
        return this.cardOfferDataList;
    }

    public final ArrayList<Long> getExcludedIds() {
        return this.excludedIds;
    }

    public final ArrayList<String> getRemainingTypes() {
        return this.remainingTypes;
    }

    public final void setBeforeTime(String str) {
        this.beforeTime = str;
    }

    public final void setCardOfferDataList(ArrayList<MY3jR> arrayList) {
        this.cardOfferDataList = arrayList;
    }

    public final void setExcludedIds(ArrayList<Long> arrayList) {
        this.excludedIds = arrayList;
    }

    public final void setRemainingTypes(ArrayList<String> arrayList) {
        this.remainingTypes = arrayList;
    }
}
