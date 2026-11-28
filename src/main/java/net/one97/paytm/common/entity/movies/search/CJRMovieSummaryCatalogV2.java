package net.one97.paytm.common.entity.movies.search;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", RFQ3AA8.GTM_KEY_PAGE, "", "Lnet/one97/paytm/common/entity/movies/search/CJRMovieSummaryCatalogV2Page;", "getPage", "()Ljava/util/List;", "setPage", "(Ljava/util/List;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMovieSummaryCatalogV2 extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(RFQ3AA8.GTM_KEY_PAGE)
    private List<CJRMovieSummaryCatalogV2Page> page;

    public final List<CJRMovieSummaryCatalogV2Page> getPage() {
        return this.page;
    }

    public final void setPage(List<CJRMovieSummaryCatalogV2Page> list) {
        this.page = list;
    }
}
