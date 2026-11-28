package net.one97.storefront.view.viewmodel;

import android.app.Application;
import android.graphics.Color;
import androidx.lifecycle.AndroidViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.storefront.R;
import net.one97.storefront.common.CartUtils;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.cart.CJRCart;
import net.one97.storefront.modal.cart.CJRCartItem;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
public class CartBottomSheetViewModel extends AndroidViewModel {
    private double exchangeAmount;
    private boolean isHybridCart;
    private CJRCart mCart;

    public CartBottomSheetViewModel(Application application) {
        super(application);
        this.mCart = CartUtils.getCartCache();
        this.exchangeAmount = getExchangeDoubleAmount();
        this.isHybridCart = isHybridCart();
    }

    private double getExchangeDoubleAmount() {
        Iterator<CJRCartItem> it2 = this.mCart.getCartItems().iterator();
        double exchangeAmount = 0.0d;
        while (it2.hasNext()) {
            exchangeAmount += getExchangeAmount(it2.next());
        }
        return exchangeAmount;
    }

    private boolean isCarNBike(long j10) {
        return j10 == 49 || j10 == 118;
    }

    private boolean isHybridCart() {
        boolean z10 = false;
        for (CJRCartItem cJRCartItem : (ArrayList) this.mCart.getCartItems()) {
            boolean zIsCarNBike = isCarNBike(cJRCartItem.getVerticalId());
            if (zIsCarNBike) {
                z10 = true;
            }
            if (cJRCartItem.isNeedShipping() && !zIsCarNBike) {
                return false;
            }
        }
        return z10;
    }

    private boolean isShippingFree() {
        return this.mCart.getTotalShippingCharges() == null || this.mCart.getTotalShippingCharges().doubleValue() == 0.0d;
    }

    public String getAggregateItemPrice() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getAggregateItemPrice()));
    }

    public String getEffectivePrice() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getEffectivePrice()));
    }

    public String getExchangeAmount() {
        return StringUtils.getRupeesFormat(String.valueOf(this.exchangeAmount));
    }

    public String getFinalPrice() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getFinalPrice()));
    }

    public String getItemLabel() {
        int size = this.mCart.getCartItems().size();
        return String.format(getApplication().getResources().getQuantityString(R.plurals.cart_item, size), Integer.valueOf(size));
    }

    public String getLoyalityGoldback() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getPaytmGoldCashback()));
    }

    public String getPaytmDiscount() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getPaytmDiscount()));
    }

    public String getPromoCashback() {
        return StringUtils.getRupeesFormat(String.valueOf(this.mCart.getPaytmCashback()));
    }

    public String getShippingCharges() {
        Double totalShippingCharges = this.mCart.getTotalShippingCharges();
        return (totalShippingCharges == null || totalShippingCharges.doubleValue() == 0.0d) ? getApplication().getString(R.string.free) : StringUtils.getRupeesFormat(String.valueOf(totalShippingCharges));
    }

    public int getShippingChargesValueColor() {
        return Color.parseColor(isShippingFree() ? "#26d07c" : "#1d252d");
    }

    public String getShippingTitle() {
        return getApplication().getString(this.isHybridCart ? R.string.convenience_fee : R.string.shipping_charges);
    }

    public boolean showEffectivePrice() {
        return this.mCart.getEffectivePrice() >= 1.0d;
    }

    public boolean showExchangeCashback() {
        return this.exchangeAmount >= 1.0d;
    }

    public boolean showGoldCashback() {
        return this.mCart.getPaytmGoldCashback() >= 1.0d;
    }

    public boolean showPaytmDiscount() {
        return this.mCart.getPaytmDiscount() >= 1.0d;
    }

    public boolean showPromoCashback() {
        return this.mCart.getPaytmCashback() >= 1.0d;
    }

    public boolean showShippingCharges() {
        return this.mCart.getTotalShippingCharges() != null;
    }

    private double getExchangeAmount(CJRCartItem cJRCartItem) {
        try {
            return cJRCartItem.getExchange().getQuoteTotalAmount();
        } catch (Exception unused) {
            return 0.0d;
        }
    }
}
