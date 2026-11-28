package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR:\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/eventflux/model/KYCDataUpdateModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", TxnTagBottomSheetV3.EVENT_CATEGORY, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "eventPayload", "", "status", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;Z)V", "Ljava/lang/String;", "getEventCategory", "()Ljava/lang/String;", "Ljava/util/HashMap;", "getEventPayload", "()Ljava/util/HashMap;", "Z", "getStatus", "()Z", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KYCDataUpdateModel extends GU39Hcg {

    @SerializedName(TxnTagBottomSheetV3.EVENT_CATEGORY)
    private final String eventCategory;

    @SerializedName("eventPayload")
    private final HashMap<String, Object> eventPayload;

    @SerializedName("status")
    private final boolean status;

    public KYCDataUpdateModel() {
        this(null, null, false, 7, null);
    }

    public final String getEventCategory() {
        return this.eventCategory;
    }

    public final HashMap<String, Object> getEventPayload() {
        return this.eventPayload;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public /* synthetic */ KYCDataUpdateModel(String str, HashMap map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? false : z10);
    }

    public KYCDataUpdateModel(String eventCategory, HashMap<String, Object> map, boolean z10) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.eventCategory = eventCategory;
        this.eventPayload = map;
        this.status = z10;
    }
}
