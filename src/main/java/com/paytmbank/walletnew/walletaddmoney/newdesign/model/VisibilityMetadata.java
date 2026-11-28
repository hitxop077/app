package com.paytmbank.walletnew.walletaddmoney.newdesign.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.MYv3LMK;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/newdesign/model/VisibilityMetadata;", "Lcom/paytmbank/walletnew/MYv3LMK;", "", "allowedWalletRbiStated", "", "rolloutPercentage", "minimumAppVersion", "allowedCasaAccountTypes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/paytmbank/walletnew/walletaddmoney/newdesign/model/VisibilityMetadata;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAllowedWalletRbiStated", "Ljava/lang/Integer;", "getRolloutPercentage", "getMinimumAppVersion", "getAllowedCasaAccountTypes", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisibilityMetadata extends MYv3LMK {

    @SerializedName("allowed_casa_account_types")
    private final String allowedCasaAccountTypes;

    @SerializedName("allowed_wallet_rbi_states")
    private final String allowedWalletRbiStated;

    @SerializedName("minimum_app_version")
    private final String minimumAppVersion;

    @SerializedName("rollout_percentage")
    private final Integer rolloutPercentage;

    public VisibilityMetadata() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ VisibilityMetadata copy$default(VisibilityMetadata visibilityMetadata, String str, Integer num, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = visibilityMetadata.allowedWalletRbiStated;
        }
        if ((i10 & 2) != 0) {
            num = visibilityMetadata.rolloutPercentage;
        }
        if ((i10 & 4) != 0) {
            str2 = visibilityMetadata.minimumAppVersion;
        }
        if ((i10 & 8) != 0) {
            str3 = visibilityMetadata.allowedCasaAccountTypes;
        }
        return visibilityMetadata.copy(str, num, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAllowedWalletRbiStated() {
        return this.allowedWalletRbiStated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMinimumAppVersion() {
        return this.minimumAppVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAllowedCasaAccountTypes() {
        return this.allowedCasaAccountTypes;
    }

    public final VisibilityMetadata copy(String allowedWalletRbiStated, Integer rolloutPercentage, String minimumAppVersion, String allowedCasaAccountTypes) {
        return new VisibilityMetadata(allowedWalletRbiStated, rolloutPercentage, minimumAppVersion, allowedCasaAccountTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisibilityMetadata)) {
            return false;
        }
        VisibilityMetadata visibilityMetadata = (VisibilityMetadata) other;
        return Intrinsics.areEqual(this.allowedWalletRbiStated, visibilityMetadata.allowedWalletRbiStated) && Intrinsics.areEqual(this.rolloutPercentage, visibilityMetadata.rolloutPercentage) && Intrinsics.areEqual(this.minimumAppVersion, visibilityMetadata.minimumAppVersion) && Intrinsics.areEqual(this.allowedCasaAccountTypes, visibilityMetadata.allowedCasaAccountTypes);
    }

    public final String getAllowedCasaAccountTypes() {
        return this.allowedCasaAccountTypes;
    }

    public final String getAllowedWalletRbiStated() {
        return this.allowedWalletRbiStated;
    }

    public final String getMinimumAppVersion() {
        return this.minimumAppVersion;
    }

    public final Integer getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    public int hashCode() {
        String str = this.allowedWalletRbiStated;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.rolloutPercentage;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.minimumAppVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.allowedCasaAccountTypes;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "VisibilityMetadata(allowedWalletRbiStated=" + this.allowedWalletRbiStated + ", rolloutPercentage=" + this.rolloutPercentage + ", minimumAppVersion=" + this.minimumAppVersion + ", allowedCasaAccountTypes=" + this.allowedCasaAccountTypes + ")";
    }

    public /* synthetic */ VisibilityMetadata(String str, Integer num, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : num, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3);
    }

    public VisibilityMetadata(String str, Integer num, String str2, String str3) {
        this.allowedWalletRbiStated = str;
        this.rolloutPercentage = num;
        this.minimumAppVersion = str2;
        this.allowedCasaAccountTypes = str3;
    }
}
