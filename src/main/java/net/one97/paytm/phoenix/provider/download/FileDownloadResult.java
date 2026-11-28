package net.one97.paytm.phoenix.provider.download;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/FileDownloadResult;", "", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/phoenix/provider/download/FileDownloadError;", "<init>", "(ZLnet/one97/paytm/phoenix/provider/download/FileDownloadError;)V", "getSuccess", "()Z", "getError", "()Lnet/one97/paytm/phoenix/provider/download/FileDownloadError;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileDownloadResult {
    public static final int $stable = 0;
    private final FileDownloadError error;
    private final boolean success;

    public FileDownloadResult(boolean z10, FileDownloadError fileDownloadError) {
        this.success = z10;
        this.error = fileDownloadError;
    }

    public static /* synthetic */ FileDownloadResult copy$default(FileDownloadResult fileDownloadResult, boolean z10, FileDownloadError fileDownloadError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = fileDownloadResult.success;
        }
        if ((i10 & 2) != 0) {
            fileDownloadError = fileDownloadResult.error;
        }
        return fileDownloadResult.copy(z10, fileDownloadError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FileDownloadError getError() {
        return this.error;
    }

    public final FileDownloadResult copy(boolean success, FileDownloadError error) {
        return new FileDownloadResult(success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileDownloadResult)) {
            return false;
        }
        FileDownloadResult fileDownloadResult = (FileDownloadResult) other;
        return this.success == fileDownloadResult.success && Intrinsics.areEqual(this.error, fileDownloadResult.error);
    }

    public final FileDownloadError getError() {
        return this.error;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        FileDownloadError fileDownloadError = this.error;
        return iHashCode + (fileDownloadError == null ? 0 : fileDownloadError.hashCode());
    }

    public String toString() {
        return "FileDownloadResult(success=" + this.success + ", error=" + this.error + ")";
    }
}
