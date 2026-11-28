package com.paytm.contactsSdk.models;

import androidx.work.XR9Xco;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/paytm/contactsSdk/models/ApiFailureModel;", "", "Landroidx/work/XR9Xco$MY3jR;", "workerResult", "Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;", "errorType", "<init>", "(Landroidx/work/XR9Xco$MY3jR;Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;)V", "component1", "()Landroidx/work/XR9Xco$MY3jR;", "component2", "()Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;", "copy", "(Landroidx/work/XR9Xco$MY3jR;Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;)Lcom/paytm/contactsSdk/models/ApiFailureModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Landroidx/work/XR9Xco$MY3jR;", "getWorkerResult", "Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;", "getErrorType", "ErrorType", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApiFailureModel {
    private final ErrorType errorType;
    private final XR9Xco.MY3jR workerResult;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/contactsSdk/models/ApiFailureModel$ErrorType;", "", "value", "", "(Ljava/lang/String;II)V", Constants.AUTH_ERROR, SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ErrorType {
        AUTH_ERROR(0),
        DEFAULT(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        ErrorType(int i10) {
        }

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    public ApiFailureModel(XR9Xco.MY3jR workerResult, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(workerResult, "workerResult");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.workerResult = workerResult;
        this.errorType = errorType;
    }

    public static /* synthetic */ ApiFailureModel copy$default(ApiFailureModel apiFailureModel, XR9Xco.MY3jR mY3jR, ErrorType errorType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = apiFailureModel.workerResult;
        }
        if ((i10 & 2) != 0) {
            errorType = apiFailureModel.errorType;
        }
        return apiFailureModel.copy(mY3jR, errorType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final XR9Xco.MY3jR getWorkerResult() {
        return this.workerResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorType getErrorType() {
        return this.errorType;
    }

    public final ApiFailureModel copy(XR9Xco.MY3jR workerResult, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(workerResult, "workerResult");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new ApiFailureModel(workerResult, errorType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiFailureModel)) {
            return false;
        }
        ApiFailureModel apiFailureModel = (ApiFailureModel) other;
        return Intrinsics.areEqual(this.workerResult, apiFailureModel.workerResult) && this.errorType == apiFailureModel.errorType;
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    public final XR9Xco.MY3jR getWorkerResult() {
        return this.workerResult;
    }

    public int hashCode() {
        return this.errorType.hashCode() + (this.workerResult.hashCode() * 31);
    }

    public String toString() {
        return "ApiFailureModel(workerResult=" + this.workerResult + ", errorType=" + this.errorType + ")";
    }
}
