package p289jd;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Ljd/MY3jR;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Ljd/AAnYcst;", "cashbackEventType", "", Item.KEY_TAG, "scratchCardIds", "action", "<init>", "(Ljd/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "Ljd/AAnYcst;", "()Ljd/AAnYcst;", "setCashbackEventType", "(Ljd/AAnYcst;)V", "aXYSYCVY", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "eLbhX59K", "zDWsfFRp", "getAction", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MY3jR extends GU39Hcg {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName(Item.KEY_TAG)
    private final String tag;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("scratchCardIds")
    private final String scratchCardIds;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public transient AAnYcst cashbackEventType;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("action")
    private final String action;

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getScratchCardIds() {
        return this.scratchCardIds;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final AAnYcst getCashbackEventType() {
        return this.cashbackEventType;
    }

    public MY3jR(AAnYcst cashbackEventType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cashbackEventType, "cashbackEventType");
        this.cashbackEventType = cashbackEventType;
        this.tag = str;
        this.scratchCardIds = str2;
        this.action = str3;
    }
}
