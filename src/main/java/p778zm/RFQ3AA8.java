package p778zm;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R2\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lzm/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "serialVersionUID", "J", "", "mStatus", "Ljava/lang/String;", "getMStatus", "()Ljava/lang/String;", "", "mSize", "I", "getMSize", "()I", "Ljava/util/ArrayList;", "Lzm/AAnYcst;", "Lkotlin/collections/ArrayList;", "mSavedCardList", "Ljava/util/ArrayList;", "getMSavedCardList", "()Ljava/util/ArrayList;", "setMSavedCardList", "(Ljava/util/ArrayList;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("SIZE")
    private final int mSize;

    @SerializedName("STATUS")
    private final String mStatus;

    @SerializedName("serialVersionUID")
    private final long serialVersionUID = 1;

    @SerializedName("BIN_DETAILS")
    private ArrayList<AAnYcst> mSavedCardList = new ArrayList<>();

    public final ArrayList<AAnYcst> getMSavedCardList() {
        return this.mSavedCardList;
    }

    public final int getMSize() {
        return this.mSize;
    }

    public final String getMStatus() {
        return this.mStatus;
    }

    public final void setMSavedCardList(ArrayList<AAnYcst> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mSavedCardList = arrayList;
    }
}
