package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2View;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "items", "", "Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2Items;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "setItems", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMovieSummaryCatalogV2View implements IJRDataModel {

    @SerializedName("items")
    private List<CJRMovieSummaryCatalogV2Items> items;

    public CJRMovieSummaryCatalogV2View(List<CJRMovieSummaryCatalogV2Items> list) {
        this.items = list;
    }

    public final List<CJRMovieSummaryCatalogV2Items> getItems() {
        return this.items;
    }

    public final void setItems(List<CJRMovieSummaryCatalogV2Items> list) {
        this.items = list;
    }
}
