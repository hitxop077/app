package net.one97.paytm.nativesdk.network.response;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/ResultState;", "T", "", "<init>", "()V", "Success", "Error", "Lnet/one97/paytm/nativesdk/network/response/ResultState$Error;", "Lnet/one97/paytm/nativesdk/network/response/ResultState$Success;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ResultState<T> {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0002B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JD\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/ResultState$Error;", "T", "Lnet/one97/paytm/nativesdk/network/response/ResultState;", "throwable", "", "lastData", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/network/response/ResultInfo;", "statusCode", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/network/response/ResultInfo;Ljava/lang/Integer;)V", "getThrowable", "()Ljava/lang/Throwable;", "getLastData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getResultInfo", "()Lnet/one97/paytm/nativesdk/network/response/ResultInfo;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Throwable;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/network/response/ResultInfo;Ljava/lang/Integer;)Lnet/one97/paytm/nativesdk/network/response/ResultState$Error;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error<T> extends ResultState<T> {
        public static final int $stable = 8;
        private final T lastData;
        private final ResultInfo resultInfo;
        private final Integer statusCode;
        private final Throwable throwable;

        public Error(Throwable th2, T t10, ResultInfo resultInfo, Integer num) {
            super(null);
            this.throwable = th2;
            this.lastData = t10;
            this.resultInfo = resultInfo;
            this.statusCode = num;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Error copy$default(Error error, Throwable th2, Object obj, ResultInfo resultInfo, Integer num, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                th2 = error.throwable;
            }
            if ((i10 & 2) != 0) {
                obj = error.lastData;
            }
            if ((i10 & 4) != 0) {
                resultInfo = error.resultInfo;
            }
            if ((i10 & 8) != 0) {
                num = error.statusCode;
            }
            return error.copy(th2, obj, resultInfo, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final T component2() {
            return this.lastData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final Error<T> copy(Throwable throwable, T lastData, ResultInfo resultInfo, Integer statusCode) {
            return new Error<>(throwable, lastData, resultInfo, statusCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.lastData, error.lastData) && Intrinsics.areEqual(this.resultInfo, error.resultInfo) && Intrinsics.areEqual(this.statusCode, error.statusCode);
        }

        public final T getLastData() {
            return this.lastData;
        }

        public final ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th2 = this.throwable;
            int iHashCode = (th2 == null ? 0 : th2.hashCode()) * 31;
            T t10 = this.lastData;
            int iHashCode2 = (iHashCode + (t10 == null ? 0 : t10.hashCode())) * 31;
            ResultInfo resultInfo = this.resultInfo;
            int iHashCode3 = (iHashCode2 + (resultInfo == null ? 0 : resultInfo.hashCode())) * 31;
            Integer num = this.statusCode;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Error(throwable=" + this.throwable + ", lastData=" + this.lastData + ", resultInfo=" + this.resultInfo + ", statusCode=" + this.statusCode + ")";
        }

        public /* synthetic */ Error(Throwable th2, Object obj, ResultInfo resultInfo, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(th2, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : resultInfo, (i10 & 8) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/network/response/ResultState$Success;", "T", "Lnet/one97/paytm/nativesdk/network/response/ResultState;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lnet/one97/paytm/nativesdk/network/response/ResultState$Success;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success<T> extends ResultState<T> {
        public static final int $stable = 0;
        private final T data;

        public Success(T t10) {
            super(null);
            this.data = t10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = success.data;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        public final Success<T> copy(T data) {
            return new Success<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t10 = this.data;
            if (t10 == null) {
                return 0;
            }
            return t10.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public /* synthetic */ ResultState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ResultState() {
    }
}
