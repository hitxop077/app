package net.one97.storefront.modal.cart;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/modal/cart/CJROriginGAData;", "", "mGridType", "", "mPrevScreenName", "mPrevScreenType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMGridType", "()Ljava/lang/String;", "getMPrevScreenName", "getMPrevScreenType", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJROriginGAData {
    public static final int $stable = 0;

    @SerializedName("grid_type")
    private final String mGridType;

    @SerializedName(GAUtil.KEY_PREV_SCREEN_NAME)
    private final String mPrevScreenName;

    @SerializedName(GAUtil.KEY_PREV_SCREEN_TYPE)
    private final String mPrevScreenType;

    public CJROriginGAData(String str, String str2, String str3) {
        this.mGridType = str;
        this.mPrevScreenName = str2;
        this.mPrevScreenType = str3;
    }

    public static /* synthetic */ CJROriginGAData copy$default(CJROriginGAData cJROriginGAData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJROriginGAData.mGridType;
        }
        if ((i10 & 2) != 0) {
            str2 = cJROriginGAData.mPrevScreenName;
        }
        if ((i10 & 4) != 0) {
            str3 = cJROriginGAData.mPrevScreenType;
        }
        return cJROriginGAData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMGridType() {
        return this.mGridType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMPrevScreenName() {
        return this.mPrevScreenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMPrevScreenType() {
        return this.mPrevScreenType;
    }

    public final CJROriginGAData copy(String mGridType, String mPrevScreenName, String mPrevScreenType) {
        return new CJROriginGAData(mGridType, mPrevScreenName, mPrevScreenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJROriginGAData)) {
            return false;
        }
        CJROriginGAData cJROriginGAData = (CJROriginGAData) other;
        return Intrinsics.areEqual(this.mGridType, cJROriginGAData.mGridType) && Intrinsics.areEqual(this.mPrevScreenName, cJROriginGAData.mPrevScreenName) && Intrinsics.areEqual(this.mPrevScreenType, cJROriginGAData.mPrevScreenType);
    }

    public final String getMGridType() {
        return this.mGridType;
    }

    public final String getMPrevScreenName() {
        return this.mPrevScreenName;
    }

    public final String getMPrevScreenType() {
        return this.mPrevScreenType;
    }

    public int hashCode() {
        String str = this.mGridType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mPrevScreenName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mPrevScreenType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CJROriginGAData(mGridType=" + this.mGridType + ", mPrevScreenName=" + this.mPrevScreenName + ", mPrevScreenType=" + this.mPrevScreenType + ")";
    }
}
