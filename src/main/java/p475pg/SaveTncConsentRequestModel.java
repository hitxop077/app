package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pg.IMpOqqn, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lpg/IMpOqqn;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "mode", "Ljava/util/ArrayList;", "Lpg/ItX6BnZf;", "Lkotlin/collections/ArrayList;", "tncList", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/String;Ljava/util/ArrayList;)Lpg/IMpOqqn;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMode", "Ljava/util/ArrayList;", "getTncList", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SaveTncConsentRequestModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("mode")
    private final String mode;

    @SerializedName("tnCList")
    private final ArrayList<TNCData> tncList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveTncConsentRequestModel copy$default(SaveTncConsentRequestModel saveTncConsentRequestModel, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = saveTncConsentRequestModel.mode;
        }
        if ((i10 & 2) != 0) {
            arrayList = saveTncConsentRequestModel.tncList;
        }
        return saveTncConsentRequestModel.copy(str, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final ArrayList<TNCData> component2() {
        return this.tncList;
    }

    public final SaveTncConsentRequestModel copy(String mode, ArrayList<TNCData> tncList) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(tncList, "tncList");
        return new SaveTncConsentRequestModel(mode, tncList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveTncConsentRequestModel)) {
            return false;
        }
        SaveTncConsentRequestModel saveTncConsentRequestModel = (SaveTncConsentRequestModel) other;
        return Intrinsics.areEqual(this.mode, saveTncConsentRequestModel.mode) && Intrinsics.areEqual(this.tncList, saveTncConsentRequestModel.tncList);
    }

    public final String getMode() {
        return this.mode;
    }

    public final ArrayList<TNCData> getTncList() {
        return this.tncList;
    }

    public int hashCode() {
        return (this.mode.hashCode() * 31) + this.tncList.hashCode();
    }

    public String toString() {
        return "SaveTncConsentRequestModel(mode=" + this.mode + ", tncList=" + this.tncList + ")";
    }

    public SaveTncConsentRequestModel(String str, ArrayList<TNCData> tncList) {
        Intrinsics.checkNotNullParameter(str, fhlIYZ.EZSQkREvwV);
        Intrinsics.checkNotNullParameter(tncList, "tncList");
        this.mode = str;
        this.tncList = tncList;
    }
}
