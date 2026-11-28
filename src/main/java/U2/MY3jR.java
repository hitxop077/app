package U2;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends Exception {
    public static final int $stable = 8;
    private final String changelogApiStatusCode;
    private final NetworkCustomError error;
    private final int errorCode;
    private final IJRPaytmDataModel errorResponse;
    private final String message;
    private final Long purgeResyncTimestamp;

    /* JADX INFO: renamed from: U2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0197MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[NetworkCustomError.ErrorType.values().length];
            try {
                iArr[NetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    public /* synthetic */ MY3jR(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String str, Long l10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, iJRPaytmDataModel, networkCustomError, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : l10);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String str, Long l10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mY3jR.errorCode;
        }
        if ((i11 & 2) != 0) {
            iJRPaytmDataModel = mY3jR.errorResponse;
        }
        if ((i11 & 4) != 0) {
            networkCustomError = mY3jR.error;
        }
        if ((i11 & 8) != 0) {
            str = mY3jR.changelogApiStatusCode;
        }
        if ((i11 & 16) != 0) {
            l10 = mY3jR.purgeResyncTimestamp;
        }
        Long l11 = l10;
        NetworkCustomError networkCustomError2 = networkCustomError;
        return mY3jR.copy(i10, iJRPaytmDataModel, networkCustomError2, str, l11);
    }

    public final int component1() {
        return this.errorCode;
    }

    public final IJRPaytmDataModel component2() {
        return this.errorResponse;
    }

    public final NetworkCustomError component3() {
        return this.error;
    }

    public final String component4() {
        return this.changelogApiStatusCode;
    }

    public final Long component5() {
        return this.purgeResyncTimestamp;
    }

    public final MY3jR copy(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String str, Long l10) {
        return new MY3jR(i10, iJRPaytmDataModel, networkCustomError, str, l10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.errorCode == mY3jR.errorCode && Intrinsics.areEqual(this.errorResponse, mY3jR.errorResponse) && Intrinsics.areEqual(this.error, mY3jR.error) && Intrinsics.areEqual(this.changelogApiStatusCode, mY3jR.changelogApiStatusCode) && Intrinsics.areEqual(this.purgeResyncTimestamp, mY3jR.purgeResyncTimestamp);
    }

    public final String getChangelogApiStatusCode() {
        return this.changelogApiStatusCode;
    }

    public final NetworkCustomError getError() {
        return this.error;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final IJRPaytmDataModel getErrorResponse() {
        return this.errorResponse;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final Long getPurgeResyncTimestamp() {
        return this.purgeResyncTimestamp;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.errorResponse;
        int iHashCode2 = (iHashCode + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        NetworkCustomError networkCustomError = this.error;
        int iHashCode3 = (iHashCode2 + (networkCustomError == null ? 0 : networkCustomError.hashCode())) * 31;
        String str = this.changelogApiStatusCode;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.purgeResyncTimestamp;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "MPCApiError(errorCode=" + this.errorCode + ", errorResponse=" + this.errorResponse + ", error=" + this.error + ", changelogApiStatusCode=" + this.changelogApiStatusCode + ", purgeResyncTimestamp=" + this.purgeResyncTimestamp + ")";
    }

    public MY3jR(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, String str, Long l10) {
        String alertMessage;
        this.errorCode = i10;
        this.errorResponse = iJRPaytmDataModel;
        this.error = networkCustomError;
        this.changelogApiStatusCode = str;
        this.purgeResyncTimestamp = l10;
        NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
        if ((errorType == null ? -1 : C0197MY3jR.eszJ2B0a[errorType.ordinal()]) == 1) {
            alertMessage = "Could not connect to the internet, please check your connection and try again.";
        } else if (networkCustomError == null || (alertMessage = networkCustomError.getAlertMessage()) == null) {
            alertMessage = "Oops, something went wrong! Please try again.";
        }
        this.message = alertMessage;
    }
}
