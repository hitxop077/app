package net.one97.storefront.view.viewholder;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.CbParentClaimOffersBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.adapter.CBOfferItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u0012\u0010$\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002J\u0014\u0010%\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0012\u0010&\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0012\u0010'\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010(\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J$\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u00192\b\u0010#\u001a\u0004\u0018\u00010\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lnet/one97/storefront/view/viewholder/CBOfferCardCarouselVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "type", "", "binding", "Lnet/one97/storefront/databinding/CbParentClaimOffersBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(ILnet/one97/storefront/databinding/CbParentClaimOffersBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getType", "()I", "getBinding", "()Lnet/one97/storefront/databinding/CbParentClaimOffersBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "adapter", "Lnet/one97/storefront/view/adapter/CBOfferItemAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "VERTICAL_PROPERTIES", "", "DATATYPE", "redemptionAmount", "summaryItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "setSubtitle", "subtitle", "setRedemptionAmountTV", "getRedemptionAmount", "settingViewAllLeftAlignedText", "handleHeaderClick", "setListAdapterData", "setVisibilityToViews", "visibility", "title", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CBOfferCardCarouselVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final String DATATYPE;
    private final String VERTICAL_PROPERTIES;
    private CBOfferItemAdapter adapter;
    private final CbParentClaimOffersBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private LinearLayoutManager layoutManager;
    private String redemptionAmount;
    private Item summaryItem;
    private final int type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CBOfferCardCarouselVH(int i10, CbParentClaimOffersBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.type = i10;
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.VERTICAL_PROPERTIES = "vertical_properties";
        this.DATATYPE = "datatype";
        if (binding != null) {
            binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, customAction);
        }
        binding.rvClaimOffer.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(binding.rvClaimOffer.getContext(), 0, false);
        this.layoutManager = linearLayoutManager;
        binding.rvClaimOffer.setLayoutManager(linearLayoutManager);
        CBOfferItemAdapter cBOfferItemAdapter = new CBOfferItemAdapter(i10, null, iGAHandlerListener, customAction);
        this.adapter = cBOfferItemAdapter;
        binding.rvClaimOffer.setAdapter(cBOfferItemAdapter);
        binding.rvClaimOffer.setItemAnimator(null);
    }

    private final String getRedemptionAmount(View view) {
        List<Item> list;
        List<Item> list2 = view != null ? view.getmViewItems() : null;
        if (list2 == null || list2.isEmpty() || view == null || (list = view.getmViewItems()) == null) {
            return null;
        }
        String strHandleCommas = null;
        for (Item item : list) {
            try {
                SFJsonObject propertiesMap = view.getPropertiesMap();
                Object obj = propertiesMap != null ? propertiesMap.get((Object) this.VERTICAL_PROPERTIES) : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<kotlin.String, kotlin.Any>");
                if (Intrinsics.areEqual(item.getmGaCategory(), ((LinkedTreeMap) obj).get(this.DATATYPE))) {
                    this.summaryItem = item;
                }
            } catch (Exception unused) {
            }
            Item item2 = this.summaryItem;
            if (item2 != null) {
                strHandleCommas = SFUtils.INSTANCE.handleCommas(item2 != null ? item2.getmTitle() : null);
            }
        }
        return strHandleCommas;
    }

    private final void setListAdapterData(View view) {
        List<Item> arrayList;
        CBOfferItemAdapter cBOfferItemAdapter = this.adapter;
        if (cBOfferItemAdapter != null) {
            if (view == null || (arrayList = view.getItems()) == null) {
                arrayList = new ArrayList<>();
            }
            cBOfferItemAdapter.setData(view, arrayList, view != null ? view.getId() : null);
        }
    }

    private final void setRedemptionAmountTV(String redemptionAmount) {
        if (redemptionAmount == null || redemptionAmount.length() == 0 || Intrinsics.areEqual(redemptionAmount, "0")) {
            this.binding.tvVoucherValue.setVisibility(8);
        } else {
            this.binding.tvVoucherValue.setText(redemptionAmount);
        }
    }

    private final void setSubtitle(String subtitle) {
        this.binding.tvSavedOffers.setText(subtitle);
    }

    private final void setVisibilityToViews(int visibility, String title, String subtitle) {
        if (title != null && title.length() != 0 && this.binding.tvClaim.getVisibility() != visibility) {
            this.binding.tvClaim.setVisibility(visibility);
        }
        String str = this.redemptionAmount;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.redemptionAmount, "0") && this.binding.tvVoucherValue.getVisibility() != visibility) {
            this.binding.tvVoucherValue.setVisibility(visibility);
        }
        if (subtitle == null || subtitle.length() == 0 || this.binding.tvSavedOffers.getVisibility() == visibility) {
            return;
        }
        this.binding.tvSavedOffers.setVisibility(visibility);
    }

    private final void settingViewAllLeftAlignedText(final View view) {
        String label;
        Item item;
        String mUrl;
        ViewTab viewTab;
        ViewTab viewTab2;
        ViewTab viewTab3;
        TextView textView = this.binding.viewAllCta;
        final String str = "";
        if (view == null || (viewTab3 = view.getViewTab()) == null || (label = viewTab3.getLabel()) == null) {
            label = "";
        }
        textView.setText(label);
        String url = (view == null || (viewTab2 = view.getViewTab()) == null) ? null : viewTab2.getUrl();
        if (url == null || url.length() == 0 ? !((item = this.summaryItem) == null || (mUrl = item.getMUrl()) == null) : !(view == null || (viewTab = view.getViewTab()) == null || (mUrl = viewTab.getUrl()) == null)) {
            str = mUrl;
        }
        this.binding.viewAllCta.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                CBOfferCardCarouselVH.settingViewAllLeftAlignedText$lambda$2(str, view, this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void settingViewAllLeftAlignedText$lambda$2(String str, View view, CBOfferCardCarouselVH cBOfferCardCarouselVH, android.view.View view2) {
        String label;
        String verticalName;
        String gaKey;
        String type;
        ViewTab viewTab;
        if (str.length() > 0) {
            Item item = new Item();
            item.setUrlType(view != null ? view.getUrlType() : null);
            item.setmUrl(str);
            if (view == null || (viewTab = view.getViewTab()) == null || (label = viewTab.getLabel()) == null) {
                label = "";
            }
            item.setmName(label);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(cBOfferCardCarouselVH.binding.getRoot().getContext(), cBOfferCardCarouselVH.customAction), item);
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(cBOfferCardCarouselVH.binding.getRoot().getContext(), (view == null || (type = view.getType()) == null) ? "" : type, GAUtil.EVENT_ACTION_VIEW_TAB_CLICKED, null, null, (view == null || (gaKey = view.getGaKey()) == null) ? "" : gaKey, (view == null || (verticalName = view.getVerticalName()) == null) ? "" : verticalName);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        String subtitle;
        super.doBinding(view);
        this.binding.setView(view);
        this.binding.setHandler(this);
        setListAdapterData(view);
        setGAData(view != null ? view.getGaData() : null);
        this.binding.executePendingBindings();
        String redemptionAmount = getRedemptionAmount(view);
        this.redemptionAmount = redemptionAmount;
        setRedemptionAmountTV(redemptionAmount);
        settingViewAllLeftAlignedText(view);
        if (Intrinsics.areEqual(this.redemptionAmount, "1")) {
            if (this.type == ViewHolderFactory.parseViewType(ViewHolderFactory.CASHBACK_CARD_CAROUSEL)) {
                String string = this.binding.getRoot().getContext().getString(R.string.cb_cashback_point);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                setSubtitle(string);
            } else if (this.type == ViewHolderFactory.parseViewType(ViewHolderFactory.OFFER_CARD_CAROUSEL)) {
                String string2 = this.binding.getRoot().getContext().getString(R.string.cb_saved_offer);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                setSubtitle(string2);
            }
        } else if (view != null && (subtitle = view.getSubtitle()) != null) {
            setSubtitle(subtitle);
        }
        setVisibilityToViews(0, view != null ? view.getTitle() : null, view != null ? view.getSubtitle() : null);
    }

    public final CbParentClaimOffersBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final int getType() {
        return this.type;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleHeaderClick(View view) {
        Header header;
        String url = (view == null || (header = view.getHeader()) == null) ? null : header.getUrl();
        if (url != null && url.length() != 0) {
            super.handleHeaderClick(view);
            return;
        }
        CharSequence text = this.binding.viewAllCta.getText();
        if (text == null || text.length() == 0) {
            return;
        }
        this.binding.viewAllCta.performClick();
    }
}
