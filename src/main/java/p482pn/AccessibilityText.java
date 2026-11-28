package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: renamed from: pn.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lpn/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", ViewHolderFactory.TYPE_TEXT_HEADER, ScanNPayPaymentsConstants.BODY, "cancelButton", "postConsentMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpn/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "getBody", "getCancelButton", "getPostConsentMessage", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AccessibilityText extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final String body;

    @SerializedName("cancelButton")
    private final String cancelButton;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private final String heading;

    @SerializedName("postConsentMessage")
    private final String postConsentMessage;

    public AccessibilityText(String heading, String body, String cancelButton, String postConsentMessage) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(postConsentMessage, "postConsentMessage");
        this.heading = heading;
        this.body = body;
        this.cancelButton = cancelButton;
        this.postConsentMessage = postConsentMessage;
    }

    public static /* synthetic */ AccessibilityText copy$default(AccessibilityText accessibilityText, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accessibilityText.heading;
        }
        if ((i10 & 2) != 0) {
            str2 = accessibilityText.body;
        }
        if ((i10 & 4) != 0) {
            str3 = accessibilityText.cancelButton;
        }
        if ((i10 & 8) != 0) {
            str4 = accessibilityText.postConsentMessage;
        }
        return accessibilityText.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCancelButton() {
        return this.cancelButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPostConsentMessage() {
        return this.postConsentMessage;
    }

    public final AccessibilityText copy(String heading, String body, String cancelButton, String postConsentMessage) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(postConsentMessage, "postConsentMessage");
        return new AccessibilityText(heading, body, cancelButton, postConsentMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessibilityText)) {
            return false;
        }
        AccessibilityText accessibilityText = (AccessibilityText) other;
        return Intrinsics.areEqual(this.heading, accessibilityText.heading) && Intrinsics.areEqual(this.body, accessibilityText.body) && Intrinsics.areEqual(this.cancelButton, accessibilityText.cancelButton) && Intrinsics.areEqual(this.postConsentMessage, accessibilityText.postConsentMessage);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCancelButton() {
        return this.cancelButton;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getPostConsentMessage() {
        return this.postConsentMessage;
    }

    public int hashCode() {
        return (((((this.heading.hashCode() * 31) + this.body.hashCode()) * 31) + this.cancelButton.hashCode()) * 31) + this.postConsentMessage.hashCode();
    }

    public String toString() {
        return "AccessibilityText(heading=" + this.heading + ", body=" + this.body + ", cancelButton=" + this.cancelButton + ", postConsentMessage=" + this.postConsentMessage + ")";
    }
}
