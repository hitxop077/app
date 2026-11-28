package net.one97.paytm.recharge.model.v4;

import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JB\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/Data;", "T", "", "dataState", "Lnet/one97/paytm/recharge/model/v4/DataState;", "data", "message", "", "exception", "Lcom/paytm/network/model/NetworkCustomError;", "<init>", "(Lnet/one97/paytm/recharge/model/v4/DataState;Ljava/lang/Object;Ljava/lang/String;Lcom/paytm/network/model/NetworkCustomError;)V", "getDataState", "()Lnet/one97/paytm/recharge/model/v4/DataState;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMessage", "()Ljava/lang/String;", "getException", "()Lcom/paytm/network/model/NetworkCustomError;", "setException", "(Lcom/paytm/network/model/NetworkCustomError;)V", "component1", "component2", "component3", "component4", "copy", "(Lnet/one97/paytm/recharge/model/v4/DataState;Ljava/lang/Object;Ljava/lang/String;Lcom/paytm/network/model/NetworkCustomError;)Lnet/one97/paytm/recharge/model/v4/Data;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Data<T> {
    private final T data;
    private final DataState dataState;
    private NetworkCustomError exception;
    private final String message;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Data(DataState dataState) {
        this(dataState, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(dataState, "dataState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, DataState dataState, Object obj, String str, NetworkCustomError networkCustomError, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            dataState = data.dataState;
        }
        if ((i10 & 2) != 0) {
            obj = data.data;
        }
        if ((i10 & 4) != 0) {
            str = data.message;
        }
        if ((i10 & 8) != 0) {
            networkCustomError = data.exception;
        }
        return data.copy(dataState, obj, str, networkCustomError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DataState getDataState() {
        return this.dataState;
    }

    public final T component2() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NetworkCustomError getException() {
        return this.exception;
    }

    public final Data<T> copy(DataState dataState, T data, String message, NetworkCustomError exception) {
        Intrinsics.checkNotNullParameter(dataState, "dataState");
        return new Data<>(dataState, data, message, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return this.dataState == data.dataState && Intrinsics.areEqual(this.data, data.data) && Intrinsics.areEqual(this.message, data.message) && Intrinsics.areEqual(this.exception, data.exception);
    }

    public final T getData() {
        return this.data;
    }

    public final DataState getDataState() {
        return this.dataState;
    }

    public final NetworkCustomError getException() {
        return this.exception;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = this.dataState.hashCode() * 31;
        T t10 = this.data;
        int iHashCode2 = (iHashCode + (t10 == null ? 0 : t10.hashCode())) * 31;
        String str = this.message;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        NetworkCustomError networkCustomError = this.exception;
        return iHashCode3 + (networkCustomError != null ? networkCustomError.hashCode() : 0);
    }

    public final void setException(NetworkCustomError networkCustomError) {
        this.exception = networkCustomError;
    }

    public String toString() {
        return "Data(dataState=" + this.dataState + ", data=" + this.data + ", message=" + this.message + ", exception=" + this.exception + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Data(DataState dataState, T t10) {
        this(dataState, t10, null, null, 12, null);
        Intrinsics.checkNotNullParameter(dataState, "dataState");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Data(DataState dataState, T t10, String str) {
        this(dataState, t10, str, null, 8, null);
        Intrinsics.checkNotNullParameter(dataState, "dataState");
    }

    public Data(DataState dataState, T t10, String str, NetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(dataState, "dataState");
        this.dataState = dataState;
        this.data = t10;
        this.message = str;
        this.exception = networkCustomError;
    }

    public /* synthetic */ Data(DataState dataState, Object obj, String str, NetworkCustomError networkCustomError, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dataState, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : networkCustomError);
    }
}
