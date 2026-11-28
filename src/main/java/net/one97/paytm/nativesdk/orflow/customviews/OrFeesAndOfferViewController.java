package net.one97.paytm.nativesdk.orflow.customviews;

import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/customviews/OrFeesAndOfferViewController;", "", "Lnet/one97/paytm/nativesdk/orflow/customviews/IOrFeeAndOfferViewCommunicator;", "communicator", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/customviews/IOrFeeAndOfferViewCommunicator;)V", "Landroidx/databinding/ObservableInt;", "mPlatformFeesVisibility", "Landroidx/databinding/ObservableInt;", "getMPlatformFeesVisibility", "()Landroidx/databinding/ObservableInt;", "Landroidx/databinding/JQAVH;", "", "mPlatformFeeAmount", "Landroidx/databinding/JQAVH;", "getMPlatformFeeAmount", "()Landroidx/databinding/JQAVH;", "mConvFeeVisibility", "getMConvFeeVisibility", "mConvenienceFeeAmount", "getMConvenienceFeeAmount", "mInstantDiscountVisibility", "getMInstantDiscountVisibility", "mInstantDiscountAmount", "getMInstantDiscountAmount", "platformFeeLabel", "getPlatformFeeLabel", "convenienceFeeFeeLabel", "getConvenienceFeeFeeLabel", "discountLabel", "getDiscountLabel", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrFeesAndOfferViewController {
    public static final int $stable = 8;
    private final JQAVH convenienceFeeFeeLabel;
    private final JQAVH discountLabel;
    private final ObservableInt mConvFeeVisibility;
    private final JQAVH mConvenienceFeeAmount;
    private final JQAVH mInstantDiscountAmount;
    private final ObservableInt mInstantDiscountVisibility;
    private final JQAVH mPlatformFeeAmount;
    private final ObservableInt mPlatformFeesVisibility;
    private final JQAVH platformFeeLabel;

    public final JQAVH getConvenienceFeeFeeLabel() {
        return this.convenienceFeeFeeLabel;
    }

    public final JQAVH getDiscountLabel() {
        return this.discountLabel;
    }

    public final ObservableInt getMConvFeeVisibility() {
        return this.mConvFeeVisibility;
    }

    public final JQAVH getMConvenienceFeeAmount() {
        return this.mConvenienceFeeAmount;
    }

    public final JQAVH getMInstantDiscountAmount() {
        return this.mInstantDiscountAmount;
    }

    public final ObservableInt getMInstantDiscountVisibility() {
        return this.mInstantDiscountVisibility;
    }

    public final JQAVH getMPlatformFeeAmount() {
        return this.mPlatformFeeAmount;
    }

    public final ObservableInt getMPlatformFeesVisibility() {
        return this.mPlatformFeesVisibility;
    }

    public final JQAVH getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    public OrFeesAndOfferViewController(IOrFeeAndOfferViewCommunicator iOrFeeAndOfferViewCommunicator) {
        Intrinsics.checkNotNullParameter(iOrFeeAndOfferViewCommunicator, lqJkkIVotwJU.JmOKr);
        this.mPlatformFeesVisibility = new ObservableInt(8);
        this.mPlatformFeeAmount = new JQAVH("");
        this.mConvFeeVisibility = new ObservableInt(8);
        this.mConvenienceFeeAmount = new JQAVH("");
        this.mInstantDiscountVisibility = new ObservableInt(8);
        this.mInstantDiscountAmount = new JQAVH("");
        this.platformFeeLabel = new JQAVH(iOrFeeAndOfferViewCommunicator.getDefaultPlatformFeeLabel());
        this.convenienceFeeFeeLabel = new JQAVH(iOrFeeAndOfferViewCommunicator.getDefaultConvenienceFeeLabel());
        this.discountLabel = new JQAVH(iOrFeeAndOfferViewCommunicator.getDefaultDiscountLabel());
    }
}
