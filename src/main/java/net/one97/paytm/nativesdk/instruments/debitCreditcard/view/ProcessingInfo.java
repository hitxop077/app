package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/ProcessingInfo;", "", "text", "", "rightImageUrl", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getRightImageUrl", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProcessingInfo {
    public static final int $stable = 0;
    private final int rightImageUrl;
    private final String text;

    public ProcessingInfo(String text, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.rightImageUrl = i10;
    }

    public static /* synthetic */ ProcessingInfo copy$default(ProcessingInfo processingInfo, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = processingInfo.text;
        }
        if ((i11 & 2) != 0) {
            i10 = processingInfo.rightImageUrl;
        }
        return processingInfo.copy(str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRightImageUrl() {
        return this.rightImageUrl;
    }

    public final ProcessingInfo copy(String text, int rightImageUrl) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ProcessingInfo(text, rightImageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessingInfo)) {
            return false;
        }
        ProcessingInfo processingInfo = (ProcessingInfo) other;
        return Intrinsics.areEqual(this.text, processingInfo.text) && this.rightImageUrl == processingInfo.rightImageUrl;
    }

    public final int getRightImageUrl() {
        return this.rightImageUrl;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Integer.hashCode(this.rightImageUrl);
    }

    public String toString() {
        return "ProcessingInfo(text=" + this.text + ", rightImageUrl=" + this.rightImageUrl + ")";
    }
}
