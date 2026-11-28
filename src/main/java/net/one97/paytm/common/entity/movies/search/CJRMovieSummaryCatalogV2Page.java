package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2Page;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "id", "", "layout", "", SFAsyncDataSourceManager.DESTINATION_VIEWS, "", "Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2View;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLayout", "()Ljava/lang/String;", "setLayout", "(Ljava/lang/String;)V", "getViews", "()Ljava/util/List;", "setViews", "(Ljava/util/List;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMovieSummaryCatalogV2Page implements IJRDataModel {

    @SerializedName("id")
    private Integer id;

    @SerializedName("layout")
    private String layout;

    @SerializedName(SFAsyncDataSourceManager.DESTINATION_VIEWS)
    private List<CJRMovieSummaryCatalogV2View> views;

    public CJRMovieSummaryCatalogV2Page(Integer num, String str, List<CJRMovieSummaryCatalogV2View> list) {
        this.id = num;
        this.layout = str;
        this.views = list;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getLayout() {
        return this.layout;
    }

    public final List<CJRMovieSummaryCatalogV2View> getViews() {
        return this.views;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setLayout(String str) {
        this.layout = str;
    }

    public final void setViews(List<CJRMovieSummaryCatalogV2View> list) {
        this.views = list;
    }
}
