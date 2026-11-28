package net.one97.storefront.view.viewholder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.common.CartUtils;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.listeners.VSVariantBottomSheetRVAdapterListener;
import net.one97.storefront.modal.cart.CJRCartItem;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VSVariantBottomSheetRVAdapterViewHolder extends RecyclerView.GMtmhHQ {
    private TextView actualPriceTV;
    private View addItemBtn;
    private TextView addToCartLayout;
    private TextView capacityTV;
    private TextView discountPercTV;
    private View editCartLayout;
    private ImageView iconIV;
    private TextView itemCountTV;
    private VSVariantBottomSheetRVAdapterListener mListener;
    private TextView offerPriceTV;
    private TextView offerTagTV;

    public VSVariantBottomSheetRVAdapterViewHolder(View view, VSVariantBottomSheetRVAdapterListener vSVariantBottomSheetRVAdapterListener) {
        super(view);
        this.mListener = vSVariantBottomSheetRVAdapterListener;
        this.offerPriceTV = (TextView) view.findViewById(R.id.offerPriceTV);
        TextView textView = (TextView) view.findViewById(R.id.addToCartLayout);
        this.addToCartLayout = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.WGMCB1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.lambda$new$0(view2);
            }
        });
        this.itemCountTV = (TextView) view.findViewById(R.id.itemCountTV);
        TextView textView2 = (TextView) view.findViewById(R.id.actualPriceTV);
        this.actualPriceTV = textView2;
        textView2.setPaintFlags(textView2.getPaintFlags() | 16);
        this.discountPercTV = (TextView) view.findViewById(R.id.discountPercentTV);
        this.editCartLayout = view.findViewById(R.id.editCartLayout);
        View viewFindViewById = view.findViewById(R.id.addItemBtn);
        this.addItemBtn = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.XxnYoM8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.lambda$new$1(view2);
            }
        });
        view.findViewById(R.id.removeItemBtn).setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ZUn3V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.lambda$new$2(view2);
            }
        });
        this.offerTagTV = (TextView) view.findViewById(R.id.offerTagTV);
        this.iconIV = (ImageView) view.findViewById(R.id.iconIV);
        this.capacityTV = (TextView) view.findViewById(R.id.capacityTV);
    }

    private String getCapacity(CJRGridProduct cJRGridProduct) {
        try {
            return cJRGridProduct.getAttribute().getCapacity();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    private String getIconUrl(CJRGridProduct cJRGridProduct) {
        try {
            return cJRGridProduct.getPromoData().get(0).getOffer().getIcon();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    private String getPromoText(CJRGridProduct cJRGridProduct) {
        try {
            return cJRGridProduct.getPromoData().get(0).getOffer().getText();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    private boolean isAddItemButtonEnabled(CJRGridProduct cJRGridProduct) {
        long j10 = SFUtils.toLong(cJRGridProduct.getProductID());
        CJRCartItem item = CartUtils.getItem(j10);
        return CartUtils.hasItemWithId(j10) && item != null && ((long) item.getQuantity()) < item.getMaximumPurchasableQty();
    }

    private boolean isSingleRedemptionType(CJRGridProduct cJRGridProduct) {
        try {
            return SFConstants.SINGLE_REDEMPTION.equalsIgnoreCase(cJRGridProduct.getPromoData().get(0).getOffer().getType());
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        this.mListener.onAddToCartClick(getAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        this.mListener.onAddToCartClick(getAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(View view) {
        this.mListener.onRemoveFromCartClick(getAdapterPosition());
    }

    private void setCartDetails(CJRGridProduct cJRGridProduct) {
        long j10 = SFUtils.toLong(cJRGridProduct.getProductID());
        this.addToCartLayout.setVisibility((CartUtils.hasItemWithId(j10) && this.mListener.isItemInStock()) ? 8 : 0);
        this.editCartLayout.setVisibility(this.addToCartLayout.getVisibility() == 0 ? 8 : 0);
        this.addItemBtn.setEnabled(isAddItemButtonEnabled(cJRGridProduct));
        this.itemCountTV.setText(String.valueOf(CartUtils.itemCountInCart(j10)));
    }

    public void bind() {
        CJRGridProduct cJRGridProduct = this.mListener.getProducts().get(getAdapterPosition());
        this.addToCartLayout.setEnabled(this.mListener.isItemInStock());
        TextView textView = this.addToCartLayout;
        textView.setText(textView.getContext().getResources().getString(this.mListener.isItemInStock() ? R.string.sf_add_to_cart : R.string.sold_out));
        setCartDetails(cJRGridProduct);
        this.actualPriceTV.setVisibility(cJRGridProduct.isDiscounted() ? 0 : 8);
        this.discountPercTV.setVisibility(cJRGridProduct.isDiscounted() ? 0 : 8);
        ViewUtils.loadImage(getIconUrl(cJRGridProduct), this.iconIV, R.drawable.picasso_default_placeholder);
        this.offerTagTV.setText(getPromoText(cJRGridProduct));
        TextView textView2 = this.offerTagTV;
        textView2.setTextColor(textView2.getContext().getResources().getColor(isSingleRedemptionType(cJRGridProduct) ? R.color.green_text_color : R.color.sf_red));
        this.capacityTV.setText(getCapacity(cJRGridProduct));
        this.actualPriceTV.setText(StringUtils.getRupeesFormat(cJRGridProduct.getActualPrice()));
        this.offerPriceTV.setText(StringUtils.getRupeesFormat(cJRGridProduct.getDiscountedPrice()));
        this.discountPercTV.setText(StringUtils.getDiscountPerc(cJRGridProduct.getDiscountPercent()));
    }
}
