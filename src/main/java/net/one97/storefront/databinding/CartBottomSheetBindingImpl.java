package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.view.viewmodel.CartBottomSheetViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CartBottomSheetBindingImpl extends CartBottomSheetBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.crossIcon, 16);
        sparseIntArray.put(R.id.payment_summary_text, 17);
        sparseIntArray.put(R.id.cart_total_label, 18);
        sparseIntArray.put(R.id.paytm_discount_label, 19);
        sparseIntArray.put(R.id.amount_payable_label, 20);
        sparseIntArray.put(R.id.amount_payable_divider, 21);
        sparseIntArray.put(R.id.exchange_cashback_label, 22);
        sparseIntArray.put(R.id.promocode_cashback_label, 23);
        sparseIntArray.put(R.id.gold_cashback_label, 24);
        sparseIntArray.put(R.id.promocode_cashback_divider, 25);
        sparseIntArray.put(R.id.effective_price_label, 26);
    }

    public CartBottomSheetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 27, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String str2;
        String effectivePrice;
        String str3;
        String str4;
        String aggregateItemPrice;
        String promoCashback;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str5;
        String shippingCharges;
        String finalPrice;
        String paytmDiscount;
        String exchangeAmount;
        String loyalityGoldback;
        boolean zShowGoldCashback;
        boolean zShowExchangeCashback;
        boolean zShowEffectivePrice;
        boolean zShowShippingCharges;
        int shippingChargesValueColor;
        boolean zShowPaytmDiscount;
        boolean zShowPromoCashback;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CartBottomSheetViewModel cartBottomSheetViewModel = this.mViewModel;
        long j14 = j10 & 3;
        String shippingTitle = null;
        if (j14 != 0) {
            if (cartBottomSheetViewModel != null) {
                shippingTitle = cartBottomSheetViewModel.getShippingTitle();
                effectivePrice = cartBottomSheetViewModel.getEffectivePrice();
                shippingCharges = cartBottomSheetViewModel.getShippingCharges();
                finalPrice = cartBottomSheetViewModel.getFinalPrice();
                aggregateItemPrice = cartBottomSheetViewModel.getAggregateItemPrice();
                promoCashback = cartBottomSheetViewModel.getPromoCashback();
                zShowExchangeCashback = cartBottomSheetViewModel.showExchangeCashback();
                zShowEffectivePrice = cartBottomSheetViewModel.showEffectivePrice();
                zShowShippingCharges = cartBottomSheetViewModel.showShippingCharges();
                shippingChargesValueColor = cartBottomSheetViewModel.getShippingChargesValueColor();
                paytmDiscount = cartBottomSheetViewModel.getPaytmDiscount();
                zShowPaytmDiscount = cartBottomSheetViewModel.showPaytmDiscount();
                zShowPromoCashback = cartBottomSheetViewModel.showPromoCashback();
                exchangeAmount = cartBottomSheetViewModel.getExchangeAmount();
                loyalityGoldback = cartBottomSheetViewModel.getLoyalityGoldback();
                zShowGoldCashback = cartBottomSheetViewModel.showGoldCashback();
            } else {
                effectivePrice = null;
                shippingCharges = null;
                finalPrice = null;
                aggregateItemPrice = null;
                promoCashback = null;
                paytmDiscount = null;
                exchangeAmount = null;
                loyalityGoldback = null;
                zShowGoldCashback = false;
                zShowExchangeCashback = false;
                zShowEffectivePrice = false;
                zShowShippingCharges = false;
                shippingChargesValueColor = 0;
                zShowPaytmDiscount = false;
                zShowPromoCashback = false;
            }
            if (j14 != 0) {
                j10 |= zShowExchangeCashback ? 32L : 16L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zShowEffectivePrice ? 512L : 256L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zShowShippingCharges ? 8L : 4L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zShowPaytmDiscount ? 8192L : 4096L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zShowPromoCashback ? 2048L : 1024L;
            }
            if ((j10 & 3) != 0) {
                j10 |= zShowGoldCashback ? 128L : 64L;
            }
            int i17 = zShowExchangeCashback ? 0 : 8;
            int i18 = zShowEffectivePrice ? 0 : 8;
            int i19 = zShowShippingCharges ? 0 : 8;
            int i20 = zShowPaytmDiscount ? 0 : 8;
            int i21 = zShowPromoCashback ? 0 : 8;
            int i22 = zShowGoldCashback ? 0 : 8;
            String str6 = shippingCharges;
            str3 = shippingTitle;
            shippingTitle = finalPrice;
            str4 = str6;
            i16 = shippingChargesValueColor;
            str = exchangeAmount;
            str2 = loyalityGoldback;
            i15 = i22;
            i14 = i17;
            str5 = paytmDiscount;
            i13 = i18;
            j12 = 0;
            i12 = i20;
            j11 = j10;
            i11 = i19;
            i10 = i21;
            j13 = 3;
        } else {
            j11 = j10;
            j12 = 0;
            j13 = 3;
            str = null;
            str2 = null;
            effectivePrice = null;
            str3 = null;
            str4 = null;
            aggregateItemPrice = null;
            promoCashback = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            str5 = null;
        }
        if ((j11 & j13) != j12) {
            cozkde5.XbU7b.osx7Pl0E(this.amountPayableValue, shippingTitle);
            cozkde5.XbU7b.osx7Pl0E(this.cartTotalValue, aggregateItemPrice);
            this.discountGroup.setVisibility(i12);
            this.effectivePriceGroup.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.effectivePriceValue, effectivePrice);
            this.exchangeCashbackGroup.setVisibility(i14);
            cozkde5.XbU7b.osx7Pl0E(this.exchangeCashbackValue, str);
            cozkde5.XbU7b.osx7Pl0E(this.goldCashbackValue, str2);
            this.loyalityGoldbackGroup.setVisibility(i15);
            cozkde5.XbU7b.osx7Pl0E(this.paytmDiscountValue, str5);
            this.promocodeCashbackGroup.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.promocodeCashbackValue, promoCashback);
            this.shippingChargesGroup.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.shippingChargesLabel, str3);
            cozkde5.XbU7b.osx7Pl0E(this.shippingChargesValue, str4);
            this.shippingChargesValue.setTextColor(i16);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.viewModel != i10) {
            return false;
        }
        setViewModel((CartBottomSheetViewModel) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.CartBottomSheetBinding
    public void setViewModel(CartBottomSheetViewModel cartBottomSheetViewModel) {
        this.mViewModel = cartBottomSheetViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    private CartBottomSheetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (View) objArr[21], (TextView) objArr[20], (TextView) objArr[5], (TextView) objArr[18], (TextView) objArr[1], (View) objArr[16], (Group) objArr[11], (Group) objArr[15], (TextView) objArr[26], (TextView) objArr[9], (Group) objArr[12], (TextView) objArr[22], (TextView) objArr[6], (TextView) objArr[24], (TextView) objArr[8], (Group) objArr[14], (TextView) objArr[17], (TextView) objArr[19], (TextView) objArr[4], (View) objArr[25], (Group) objArr[13], (TextView) objArr[23], (TextView) objArr[7], (Group) objArr[10], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.amountPayableValue.setTag(null);
        this.cartTotalValue.setTag(null);
        this.discountGroup.setTag(null);
        this.effectivePriceGroup.setTag(null);
        this.effectivePriceValue.setTag(null);
        this.exchangeCashbackGroup.setTag(null);
        this.exchangeCashbackValue.setTag(null);
        this.goldCashbackValue.setTag(null);
        this.loyalityGoldbackGroup.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.paytmDiscountValue.setTag(null);
        this.promocodeCashbackGroup.setTag(null);
        this.promocodeCashbackValue.setTag(null);
        this.shippingChargesGroup.setTag(null);
        this.shippingChargesLabel.setTag(null);
        this.shippingChargesValue.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
