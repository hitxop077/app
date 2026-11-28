package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR&\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/ScratchCardSectionListData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "scratchCardList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "getScratchCardList", "()Ljava/util/ArrayList;", "setScratchCardList", "(Ljava/util/ArrayList;)V", "beforeTime", "", "getBeforeTime", "()Ljava/lang/Long;", "setBeforeTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "isNext", "", "()Z", "setNext", "(Z)V", "excludedIds", "getExcludedIds", "setExcludedIds", "gratificationSummary", "Lnet/one97/paytm/common/entity/vipcashback/GratificationSummaryData;", "getGratificationSummary", "setGratificationSummary", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScratchCardSectionListData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("beforeTime")
    private Long beforeTime;

    @SerializedName("excludedIds")
    private ArrayList<Long> excludedIds;

    @SerializedName("gratificationSummary")
    private ArrayList<GratificationSummaryData> gratificationSummary;

    @SerializedName("isNext")
    private boolean isNext;

    @SerializedName("scratchCardList")
    private ArrayList<ScratchCard> scratchCardList;

    public final Long getBeforeTime() {
        return this.beforeTime;
    }

    public final ArrayList<Long> getExcludedIds() {
        return this.excludedIds;
    }

    public final ArrayList<GratificationSummaryData> getGratificationSummary() {
        return this.gratificationSummary;
    }

    public final ArrayList<ScratchCard> getScratchCardList() {
        return this.scratchCardList;
    }

    /* JADX INFO: renamed from: isNext, reason: from getter */
    public final boolean getIsNext() {
        return this.isNext;
    }

    public final void setBeforeTime(Long l10) {
        this.beforeTime = l10;
    }

    public final void setExcludedIds(ArrayList<Long> arrayList) {
        this.excludedIds = arrayList;
    }

    public final void setGratificationSummary(ArrayList<GratificationSummaryData> arrayList) {
        this.gratificationSummary = arrayList;
    }

    public final void setNext(boolean z10) {
        this.isNext = z10;
    }

    public final void setScratchCardList(ArrayList<ScratchCard> arrayList) {
        this.scratchCardList = arrayList;
    }
}
