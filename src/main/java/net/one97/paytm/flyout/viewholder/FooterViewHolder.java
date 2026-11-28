package net.one97.paytm.flyout.viewholder;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.flyout.viewholder.FooterViewHolder;
import net.one97.paytm.landingpage.databinding.LeftNaviFooterLayoutBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.JQAVH;
import p229he.LNd998w;
import p497q7.Lx1jI;
import p740yc.RFQ3AA8;
import wavr5b6k.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FooterViewHolder extends RecyclerView.GMtmhHQ {
    public final LeftNaviFooterLayoutBinding njNibPNp;
    public final CustomAction vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p390ml.MY3jR {
        public final /* synthetic */ View aXYSYCVY;

        public MY3jR(View view) {
            this.aXYSYCVY = view;
        }

        @Override // p390ml.MY3jR
        public void eszJ2B0a(String str) {
            Item item = new Item();
            item.setUrl(str);
            RecyclerView.GU39Hcg bindingAdapter = FooterViewHolder.this.getBindingAdapter();
            Intrinsics.checkNotNull(bindingAdapter, "null cannot be cast to non-null type net.one97.paytm.flyout.adapter.LeftFlyoutChildAdapter");
            IGAHandlerListener gaListener = ((p412nd.MY3jR) bindingAdapter).getGaListener();
            if (gaListener != null) {
                gaListener.fireClickForCustomWidget(this.aXYSYCVY, 0);
            }
            SFArtifact.getInstance().getCommunicationListener().handleDeeplinkUrl(FooterViewHolder.this.njNibPNp.getRoot().getContext(), item);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterViewHolder(LeftNaviFooterLayoutBinding binding, CustomAction customAction) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.njNibPNp = binding;
        this.vo5p9AUA = customAction;
        String string = RFQ3AA8.eLbhX59K().rJCQt16() ? binding.getRoot().getContext().getString(JQAVH.home_footer_version_debug, Lx1jI.aNB31q(binding.getRoot().getContext()), RFQ3AA8.eLbhX59K().getVersionCode()) : binding.getRoot().getContext().getString(JQAVH.home_footer_version, Lx1jI.aNB31q(binding.getRoot().getContext()));
        Intrinsics.checkNotNull(string);
        TextView appVersion = binding.appVersion;
        Intrinsics.checkNotNullExpressionValue(appVersion, "appVersion");
        appVersion.setText(string);
        appVersion.setContentDescription(binding.getRoot().getContext().getString(JQAVH.home_version_desc) + StringsKt.trim(string, 'v'));
        TextView itemText = binding.itemText;
        Intrinsics.checkNotNullExpressionValue(itemText, "itemText");
        ROakya rOakya = ROakya.TEXT_NEUTRAL_MEDIUM;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = ROakya.resolveColor$default(rOakya, context, LNd998w.color_7E7E7E, null, 4, null);
        appVersion.setTextColor(iResolveColor$default);
        itemText.setTextColor(iResolveColor$default);
    }

    public static final void eTQUrp(FooterViewHolder footerViewHolder) {
        int measuredWidth = footerViewHolder.njNibPNp.ivFooterMiddle.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = footerViewHolder.njNibPNp.ivFooterMiddle.getLayoutParams();
        layoutParams.height = (int) (((double) measuredWidth) / 18.8d);
        footerViewHolder.njNibPNp.ivFooterMiddle.setLayoutParams(layoutParams);
    }

    public static final void mK94T(FooterViewHolder footerViewHolder, View view) {
        String string;
        int measuredWidth = footerViewHolder.njNibPNp.ivFooterTop.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = footerViewHolder.njNibPNp.ivFooterTop.getLayoutParams();
        List<Item> items = view.getItems();
        Item item = items != null ? (Item) CollectionsKt.getOrNull(items, 0) : null;
        double d10 = 2.06d;
        if (item != null) {
            try {
                SFJsonObject customProperties = item.getCustomProperties();
                if (customProperties != null && (string = customProperties.getString("top_image_ratio")) != null) {
                    d10 = Double.parseDouble(string);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        layoutParams.height = (int) (((double) measuredWidth) / d10);
        footerViewHolder.njNibPNp.ivFooterTop.setLayoutParams(layoutParams);
    }

    public static final void nyeBEo(FooterViewHolder footerViewHolder) {
        int measuredWidth = footerViewHolder.njNibPNp.ivFooterBottom.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = footerViewHolder.njNibPNp.ivFooterBottom.getLayoutParams();
        layoutParams.height = (int) (((double) measuredWidth) / 2.72d);
        footerViewHolder.njNibPNp.ivFooterBottom.setLayoutParams(layoutParams);
    }

    public final void eImdmIyv(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Item item = (Item) CollectionsKt.firstOrNull((List) items);
        this.njNibPNp.setItem(item);
        this.njNibPNp.setCustomAction(this.vo5p9AUA);
        this.njNibPNp.executePendingBindings();
        if (StringsKt.equals$default(item != null ? item.getTag() : null, "footer_dummy_item", false, 2, null)) {
            this.njNibPNp.itemText.setVisibility(8);
            return;
        }
        TextView itemText = this.njNibPNp.itemText;
        Intrinsics.checkNotNullExpressionValue(itemText, "itemText");
        String string = this.njNibPNp.getRoot().getContext().getString(JQAVH.home_policy_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Spanned spannedEszJ2B0a = AAnYcst.eszJ2B0a(string, 63);
        Intrinsics.checkNotNull(spannedEszJ2B0a, "null cannot be cast to non-null type android.text.Spannable");
        Spannable spannable = (Spannable) spannedEszJ2B0a;
        Iterator it2 = ArrayIteratorKt.iterator(spannable.getSpans(0, spannable.length(), URLSpan.class));
        while (it2.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it2.next();
            spannable.setSpan(new UnderlineSpan() { // from class: net.one97.paytm.flyout.viewholder.FooterViewHolder$onBindFooter$1
                @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint tp2) {
                    Intrinsics.checkNotNullParameter(tp2, "tp");
                    tp2.setUnderlineText(false);
                    tp2.setTypeface(Typeface.create(SFConstants.INTER_REGULAR, 1));
                }
            }, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
        }
        itemText.setText(spannable);
        itemText.setLinkTextColor(itemText.getContext().getColor(LNd998w.color_1576DB));
        itemText.setHighlightColor(0);
        itemText.setMovementMethod(new MY3jR(view));
        List<Item> items2 = view.getItems();
        if (items2 != null && (!items2.isEmpty())) {
            RecyclerView.GU39Hcg bindingAdapter = getBindingAdapter();
            Intrinsics.checkNotNull(bindingAdapter, "null cannot be cast to non-null type net.one97.paytm.flyout.adapter.LeftFlyoutChildAdapter");
            IGAHandlerListener gaListener = ((p412nd.MY3jR) bindingAdapter).getGaListener();
            if (gaListener != null) {
                gaListener.fireImpressionForCustomWidget(view, 0);
            }
        }
        itemText.setVisibility(0);
        this.njNibPNp.ivFooterTop.post(new Runnable() { // from class: rd.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                FooterViewHolder.mK94T(this.njNibPNp, view);
            }
        });
        this.njNibPNp.ivFooterMiddle.post(new Runnable() { // from class: rd.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                FooterViewHolder.eTQUrp(this.njNibPNp);
            }
        });
        this.njNibPNp.ivFooterBottom.post(new Runnable() { // from class: rd.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                FooterViewHolder.nyeBEo(this.njNibPNp);
            }
        });
        LeftNaviFooterLayoutBinding leftNaviFooterLayoutBinding = this.njNibPNp;
        LinearLayout linearLayout = leftNaviFooterLayoutBinding.accFlyoutFooter;
        ROakya rOakya = ROakya.TRANSPARENT;
        Context context = leftNaviFooterLayoutBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i10 = LNd998w.transparent_bg;
        MetaLayout metaLayout = view.getmMetaLayout();
        linearLayout.setBackgroundColor(rOakya.resolveColor(context, i10, metaLayout != null ? metaLayout.getBgColor() : null));
    }
}
