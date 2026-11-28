package net.one97.paytm.nativesdk.Utils;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001:\u00014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\u001aR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0007R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u00048\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010%R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\u00048\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010\u0007R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010%R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b\u0015\u0010\u0007R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010%¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/FeesAndDiscountsManager;", "", "<init>", "()V", "Landroidx/lifecycle/ZKBAd;", "", "getTotalAmount", "()Landroidx/lifecycle/ZKBAd;", "", "updateTotalAmount", "", "amount", "label", "setConvenienceFee", "(Ljava/lang/String;Ljava/lang/String;)V", "setPlatformFee", "setDiscount", "", "showAdditionalFees", "setAdditionalFee", "(Z)V", "isLoading", "setLoaderVisibility", "clearFees", "clear", "getConvenienceFeeAmount", "()Ljava/lang/String;", "getPlatformFeeAmount", "getDiscountAmount", "hasAnyVisibleFees", "()Z", "calculateTotalAmount", "()D", "getFormattedTotalAmount", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/Utils/FeesAndDiscountsManager$FeeValue;", "_convenienceFee", "Landroidx/lifecycle/AfGFIA;", "convenienceFee", "Landroidx/lifecycle/ZKBAd;", "getConvenienceFee", "_platformFee", "platformFee", "getPlatformFee", "_discount", "discount", "getDiscount", "_additionalFees", "additionalFees", "getAdditionalFees", "_isLoading", "_totalAmount", "FeeValue", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeesAndDiscountsManager {
    public static final int $stable;
    public static final FeesAndDiscountsManager INSTANCE;
    private static final AfGFIA _additionalFees;
    private static final AfGFIA _convenienceFee;
    private static final AfGFIA _discount;
    private static final AfGFIA _isLoading;
    private static final AfGFIA _platformFee;
    private static final AfGFIA _totalAmount;
    private static final ZKBAd additionalFees;
    private static final ZKBAd convenienceFee;
    private static final ZKBAd discount;
    private static final ZKBAd isLoading;
    private static final ZKBAd platformFee;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/FeesAndDiscountsManager$FeeValue;", "", "amount", "", "label", "isVisible", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAmount", "()Ljava/lang/String;", "getLabel", "()Z", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FeeValue {
        public static final int $stable = 0;
        private final String amount;
        private final boolean isVisible;
        private final String label;

        public FeeValue() {
            this(null, null, false, 7, null);
        }

        public static /* synthetic */ FeeValue copy$default(FeeValue feeValue, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = feeValue.amount;
            }
            if ((i10 & 2) != 0) {
                str2 = feeValue.label;
            }
            if ((i10 & 4) != 0) {
                z10 = feeValue.isVisible;
            }
            return feeValue.copy(str, str2, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsVisible() {
            return this.isVisible;
        }

        public final FeeValue copy(String amount, String label, boolean isVisible) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(label, "label");
            return new FeeValue(amount, label, isVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeeValue)) {
                return false;
            }
            FeeValue feeValue = (FeeValue) other;
            return Intrinsics.areEqual(this.amount, feeValue.amount) && Intrinsics.areEqual(this.label, feeValue.label) && this.isVisible == feeValue.isVisible;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return (((this.amount.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.isVisible);
        }

        public final boolean isVisible() {
            return this.isVisible;
        }

        public String toString() {
            return "FeeValue(amount=" + this.amount + ", label=" + this.label + ", isVisible=" + this.isVisible + ")";
        }

        public FeeValue(String amount, String label, boolean z10) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(label, "label");
            this.amount = amount;
            this.label = label;
            this.isVisible = z10;
        }

        public /* synthetic */ FeeValue(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "0" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? false : z10);
        }
    }

    static {
        FeesAndDiscountsManager feesAndDiscountsManager = new FeesAndDiscountsManager();
        INSTANCE = feesAndDiscountsManager;
        AfGFIA afGFIA = new AfGFIA();
        _convenienceFee = afGFIA;
        convenienceFee = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        _platformFee = afGFIA2;
        platformFee = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA();
        _discount = afGFIA3;
        discount = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA();
        _additionalFees = afGFIA4;
        additionalFees = afGFIA4;
        AfGFIA afGFIA5 = new AfGFIA();
        _isLoading = afGFIA5;
        isLoading = afGFIA5;
        _totalAmount = new AfGFIA();
        feesAndDiscountsManager.clear();
        $stable = 8;
    }

    private FeesAndDiscountsManager() {
    }

    @JvmStatic
    public static final ZKBAd getTotalAmount() {
        return _totalAmount;
    }

    private final void updateTotalAmount() {
        _totalAmount.postValue(Double.valueOf(calculateTotalAmount()));
    }

    public final double calculateTotalAmount() {
        double d10;
        try {
            String amount = MerchantBL.getMerchantInstance().getAmount();
            Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
            d10 = AmountFormatUtils.parseDouble(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null));
        } catch (Exception unused) {
            d10 = 0.0d;
        }
        double d11 = AmountFormatUtils.parseDouble(StringsKt.replace$default(getConvenienceFeeAmount(), ",", "", false, 4, (Object) null));
        return ((d10 + d11) + AmountFormatUtils.parseDouble(StringsKt.replace$default(getPlatformFeeAmount(), ",", "", false, 4, (Object) null))) - AmountFormatUtils.parseDouble(StringsKt.replace$default(getDiscountAmount(), ",", "", false, 4, (Object) null));
    }

    public final void clear() {
        clearFees();
        _isLoading.setValue(Boolean.FALSE);
    }

    public final void clearFees() {
        int i10 = 7;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        String str2 = null;
        boolean z10 = false;
        _convenienceFee.setValue(new FeeValue(str, str2, z10, i10, defaultConstructorMarker));
        _platformFee.setValue(new FeeValue(str, str2, z10, i10, defaultConstructorMarker));
        _discount.setValue(new FeeValue(str, str2, z10, i10, defaultConstructorMarker));
        _additionalFees.setValue(Boolean.FALSE);
        updateTotalAmount();
    }

    public final ZKBAd getAdditionalFees() {
        return additionalFees;
    }

    public final ZKBAd getConvenienceFee() {
        return convenienceFee;
    }

    public final String getConvenienceFeeAmount() {
        String amount;
        FeeValue feeValue = (FeeValue) _convenienceFee.getValue();
        return (feeValue == null || (amount = feeValue.getAmount()) == null) ? "0" : amount;
    }

    public final ZKBAd getDiscount() {
        return discount;
    }

    public final String getDiscountAmount() {
        String amount;
        FeeValue feeValue = (FeeValue) _discount.getValue();
        return (feeValue == null || (amount = feeValue.getAmount()) == null) ? "0" : amount;
    }

    public final String getFormattedTotalAmount() {
        return AmountFormatUtils.priceWithDecimal(String.valueOf(calculateTotalAmount()));
    }

    public final ZKBAd getPlatformFee() {
        return platformFee;
    }

    public final String getPlatformFeeAmount() {
        String amount;
        FeeValue feeValue = (FeeValue) _platformFee.getValue();
        return (feeValue == null || (amount = feeValue.getAmount()) == null) ? "0" : amount;
    }

    public final boolean hasAnyVisibleFees() {
        FeeValue feeValue;
        FeeValue feeValue2;
        FeeValue feeValue3 = (FeeValue) _convenienceFee.getValue();
        return (feeValue3 != null && feeValue3.isVisible()) || ((feeValue = (FeeValue) _platformFee.getValue()) != null && feeValue.isVisible()) || Intrinsics.areEqual(_additionalFees.getValue(), Boolean.TRUE) || ((feeValue2 = (FeeValue) _discount.getValue()) != null && feeValue2.isVisible());
    }

    public final ZKBAd isLoading() {
        return isLoading;
    }

    public final void setAdditionalFee(boolean showAdditionalFees) {
        _additionalFees.setValue(Boolean.valueOf(showAdditionalFees));
    }

    public final void setConvenienceFee(String amount, String label) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(label, "label");
        _convenienceFee.setValue(new FeeValue(amount, label, amount.length() > 0 && !Intrinsics.areEqual(amount, "0")));
        updateTotalAmount();
    }

    public final void setDiscount(String amount, String label) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(label, "label");
        _discount.setValue(new FeeValue(amount, label, amount.length() > 0 && !Intrinsics.areEqual(amount, "0")));
        updateTotalAmount();
    }

    public final void setLoaderVisibility(boolean isLoading2) {
        _isLoading.setValue(Boolean.valueOf(isLoading2));
    }

    public final void setPlatformFee(String amount, String label) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(label, "label");
        _platformFee.setValue(new FeeValue(amount, label, amount.length() > 0 && !Intrinsics.areEqual(amount, "0")));
        updateTotalAmount();
    }
}
