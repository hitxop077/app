package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "logoUrl", "Lnet/one97/paytm/pluginupi/common/model/transaction/AliKj1I;", "extendedInfo", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/AliKj1I;)V", "component1", "()Ljava/lang/String;", "component2", "()Lnet/one97/paytm/pluginupi/common/model/transaction/AliKj1I;", "copy", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/AliKj1I;)Lnet/one97/paytm/pluginupi/common/model/transaction/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLogoUrl", "Lnet/one97/paytm/pluginupi/common/model/transaction/AliKj1I;", "getExtendedInfo", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExtendedInfo extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("extendedInfo")
    private final TitleExtendedInfo extendedInfo;

    @SerializedName(CJRQRScanResultModel.KEY_LOGO_URL)
    private final String logoUrl;

    public ExtendedInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExtendedInfo copy$default(ExtendedInfo extendedInfo, String str, TitleExtendedInfo titleExtendedInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = extendedInfo.logoUrl;
        }
        if ((i10 & 2) != 0) {
            titleExtendedInfo = extendedInfo.extendedInfo;
        }
        return extendedInfo.copy(str, titleExtendedInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TitleExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final ExtendedInfo copy(String logoUrl, TitleExtendedInfo extendedInfo) {
        return new ExtendedInfo(logoUrl, extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtendedInfo)) {
            return false;
        }
        ExtendedInfo extendedInfo = (ExtendedInfo) other;
        return Intrinsics.areEqual(this.logoUrl, extendedInfo.logoUrl) && Intrinsics.areEqual(this.extendedInfo, extendedInfo.extendedInfo);
    }

    public final TitleExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public int hashCode() {
        String str = this.logoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TitleExtendedInfo titleExtendedInfo = this.extendedInfo;
        return iHashCode + (titleExtendedInfo != null ? titleExtendedInfo.hashCode() : 0);
    }

    public String toString() {
        return "ExtendedInfo(logoUrl=" + this.logoUrl + ", extendedInfo=" + this.extendedInfo + ")";
    }

    public /* synthetic */ ExtendedInfo(String str, TitleExtendedInfo titleExtendedInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : titleExtendedInfo);
    }

    public ExtendedInfo(String str, TitleExtendedInfo titleExtendedInfo) {
        this.logoUrl = str;
        this.extendedInfo = titleExtendedInfo;
    }
}
