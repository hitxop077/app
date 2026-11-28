package net.one97.storefront.widgets.component.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/widgets/component/model/RatingData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "question", "", "getQuestion", "()Ljava/lang/String;", "type", "getType", "list", "", "Lnet/one97/storefront/widgets/component/model/RatingL1;", "getList", "()Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("options")
    private final List<RatingL1> list;

    @SerializedName("question")
    private final String question = "";

    @SerializedName("type")
    private final String type = "";

    public final List<RatingL1> getList() {
        return this.list;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getType() {
        return this.type;
    }
}
