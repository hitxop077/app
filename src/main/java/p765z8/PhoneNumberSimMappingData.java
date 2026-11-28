package p765z8;

import android.telephony.SubscriptionInfo;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: z8.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lz8/JQAVH;", "", "", "phoneNumber", "Landroid/telephony/SubscriptionInfo;", SFMiYa.AUTOMATIC_SUBSCRIPTION_INFO, "<init>", "(Ljava/lang/String;Landroid/telephony/SubscriptionInfo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "Landroid/telephony/SubscriptionInfo;", "()Landroid/telephony/SubscriptionInfo;", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoneNumberSimMappingData {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName(SFMiYa.AUTOMATIC_SUBSCRIPTION_INFO)
    private final SubscriptionInfo subscriptionInfo;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("phoneNumber")
    private final String phoneNumber;

    public PhoneNumberSimMappingData(String phoneNumber, SubscriptionInfo subscriptionInfo) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(subscriptionInfo, "subscriptionInfo");
        this.phoneNumber = phoneNumber;
        this.subscriptionInfo = subscriptionInfo;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final SubscriptionInfo getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneNumberSimMappingData)) {
            return false;
        }
        PhoneNumberSimMappingData phoneNumberSimMappingData = (PhoneNumberSimMappingData) other;
        return Intrinsics.areEqual(this.phoneNumber, phoneNumberSimMappingData.phoneNumber) && Intrinsics.areEqual(this.subscriptionInfo, phoneNumberSimMappingData.subscriptionInfo);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        return (this.phoneNumber.hashCode() * 31) + this.subscriptionInfo.hashCode();
    }

    public String toString() {
        return "PhoneNumberSimMappingData(phoneNumber=" + this.phoneNumber + ", subscriptionInfo=" + this.subscriptionInfo + ")";
    }
}
