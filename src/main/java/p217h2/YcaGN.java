package p217h2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lh2/YcaGN;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "searchableKeywordsList", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getSearchableKeywordsList", "()Ljava/util/List;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class YcaGN implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("searchable_keywords")
    private final List<String> searchableKeywordsList;

    public YcaGN(List<String> list) {
        this.searchableKeywordsList = list;
    }

    public final List<String> getSearchableKeywordsList() {
        return this.searchableKeywordsList;
    }
}
