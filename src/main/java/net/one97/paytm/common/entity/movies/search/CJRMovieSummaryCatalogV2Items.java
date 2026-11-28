package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2Items;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "itemId", "", "startTime", "", "endTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;)V", "getItemId", "()Ljava/lang/Integer;", "setItemId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartTime", "()Ljava/lang/Object;", "setStartTime", "(Ljava/lang/Object;)V", "getEndTime", "setEndTime", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMovieSummaryCatalogV2Items extends CJRHomePageItem {

    @SerializedName("end_time")
    private Object endTime;

    @SerializedName("item_id")
    private Integer itemId;

    @SerializedName("start_time")
    private Object startTime;

    public CJRMovieSummaryCatalogV2Items(Integer num, Object obj, Object obj2) {
        this.itemId = num;
        this.startTime = obj;
        this.endTime = obj2;
    }

    public final Object getEndTime() {
        return this.endTime;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final Object getStartTime() {
        return this.startTime;
    }

    public final void setEndTime(Object obj) {
        this.endTime = obj;
    }

    public final void setItemId(Integer num) {
        this.itemId = num;
    }

    public final void setStartTime(Object obj) {
        this.startTime = obj;
    }
}
