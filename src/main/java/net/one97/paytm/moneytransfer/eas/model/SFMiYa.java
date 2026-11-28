package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SFMiYa implements IJRDataModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.SFMiYa$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/SFMiYa$MY3jR;", "Lnet/one97/paytm/moneytransfer/eas/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "data", "<init>", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)V", "component1", "()Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "copy", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)Lnet/one97/paytm/moneytransfer/eas/model/SFMiYa$MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "getData", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PaymentCombination extends SFMiYa {
        public static final int $stable = PaymentCombinationAPIResponse.$stable;

        @SerializedName("data")
        private final PaymentCombinationAPIResponse data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentCombination(PaymentCombinationAPIResponse data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ PaymentCombination copy$default(PaymentCombination paymentCombination, PaymentCombinationAPIResponse paymentCombinationAPIResponse, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                paymentCombinationAPIResponse = paymentCombination.data;
            }
            return paymentCombination.copy(paymentCombinationAPIResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentCombinationAPIResponse getData() {
            return this.data;
        }

        public final PaymentCombination copy(PaymentCombinationAPIResponse data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new PaymentCombination(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentCombination) && Intrinsics.areEqual(this.data, ((PaymentCombination) other).data);
        }

        public final PaymentCombinationAPIResponse getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "PaymentCombination(data=" + this.data + ")";
        }
    }

    public /* synthetic */ SFMiYa(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SFMiYa() {
    }
}
