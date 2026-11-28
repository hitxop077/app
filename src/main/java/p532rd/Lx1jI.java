package p532rd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n61oxo9k.LksRT6;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.landingpage.databinding.SecurityShieldLayoutBinding;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.JQAVH;
import p229he.LNd998w;
import p229he.XbU7b;
import p502qd.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI extends RecyclerView.GMtmhHQ implements IToolTipViewHolder {
    public final CustomAction gmzPK;
    public final SecurityShieldLayoutBinding njNibPNp;
    public LeftFlyoutViewModel vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (N1vNRFSd.eszJ2B0a.ivfTYNl()) {
                info.u4hrVG5i(false);
                info.r5PETn(false);
                info.ajI4U(LksRT6.MY3jR.rjljd6i);
            } else {
                info.aXYSYCVY(LksRT6.MY3jR.rjljd6i);
                info.u4hrVG5i(false);
                info.r5PETn(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(SecurityShieldLayoutBinding binding, LeftFlyoutViewModel viewModel, CustomAction customAction) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = binding;
        this.vo5p9AUA = viewModel;
        this.gmzPK = customAction;
        binding.setViewModel(viewModel);
        binding.setCustomAction(customAction);
        CommonViewBindings.setTitleTextTheme(binding.tvSecurityShieldTitle, customAction);
        CommonTextBindings.setCtaTextTheme(binding.switchSecurityShield, customAction);
        CommonViewBindings.setSubtitleTextTheme(binding.tvSecurityShieldSubtitle, customAction);
        if (StringsKt.equals("v2", SFUtils.getStorefrontUIType(customAction), true)) {
            bsO5Vo();
        }
    }

    public final void bsO5Vo() {
        this.njNibPNp.accIvBgSecurityShield.setBackground(null);
        ViewGroup.LayoutParams layoutParams = this.njNibPNp.accIvBgSecurityShield.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        this.njNibPNp.divider1.setVisibility(0);
        this.njNibPNp.divider2.setVisibility(0);
        AppCompatImageView ivSecurityShieldBadge = this.njNibPNp.ivSecurityShieldBadge;
        Intrinsics.checkNotNullExpressionValue(ivSecurityShieldBadge, "ivSecurityShieldBadge");
        ViewGroup.LayoutParams layoutParams2 = ivSecurityShieldBadge.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart(ViewUtils.convertDpToPixel(12.0f, this.njNibPNp.ivSecurityShieldBadge.getContext()));
        TextView tvSecurityShieldTitle = this.njNibPNp.tvSecurityShieldTitle;
        Intrinsics.checkNotNullExpressionValue(tvSecurityShieldTitle, "tvSecurityShieldTitle");
        ViewGroup.LayoutParams layoutParams3 = tvSecurityShieldTitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams.topMargin = ViewUtils.convertDpToPixel(15.0f, this.njNibPNp.tvSecurityShieldTitle.getContext());
        marginLayoutParams.setMarginStart(ViewUtils.convertDpToPixel(8.0f, this.njNibPNp.tvSecurityShieldTitle.getContext()));
        TextView tvSecurityShieldSubtitle = this.njNibPNp.tvSecurityShieldSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSecurityShieldSubtitle, "tvSecurityShieldSubtitle");
        ViewGroup.LayoutParams layoutParams4 = tvSecurityShieldSubtitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams2.bottomMargin = ViewUtils.convertDpToPixel(15.0f, this.njNibPNp.tvSecurityShieldSubtitle.getContext());
        marginLayoutParams2.topMargin = ViewUtils.convertDpToPixel(4.0f, this.njNibPNp.tvSecurityShieldSubtitle.getContext());
        TextView switchSecurityShield = this.njNibPNp.switchSecurityShield;
        Intrinsics.checkNotNullExpressionValue(switchSecurityShield, "switchSecurityShield");
        ViewGroup.LayoutParams layoutParams5 = switchSecurityShield.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams5).setMarginEnd(ViewUtils.convertDpToPixel(12.0f, this.njNibPNp.tvSecurityShieldSubtitle.getContext()));
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView tvSecurityShieldTitle2 = this.njNibPNp.tvSecurityShieldTitle;
        Intrinsics.checkNotNullExpressionValue(tvSecurityShieldTitle2, "tvSecurityShieldTitle");
        companion.setCustomFont(tvSecurityShieldTitle2, this.njNibPNp.tvSecurityShieldTitle.getContext(), SFConstants.INTER_SEMIBOLD);
        TextView tvSecurityShieldSubtitle2 = this.njNibPNp.tvSecurityShieldSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSecurityShieldSubtitle2, "tvSecurityShieldSubtitle");
        companion.setCustomFont(tvSecurityShieldSubtitle2, this.njNibPNp.tvSecurityShieldSubtitle.getContext(), SFConstants.INTER_REGULAR);
        this.njNibPNp.tvSecurityShieldSubtitle.setTextSize(1, 12.0f);
        TextView switchSecurityShield2 = this.njNibPNp.switchSecurityShield;
        Intrinsics.checkNotNullExpressionValue(switchSecurityShield2, "switchSecurityShield");
        companion.setCustomFont(switchSecurityShield2, this.njNibPNp.switchSecurityShield.getContext(), SFConstants.INTER_SEMIBOLD);
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return null;
    }

    public final void n84TFkA9(Lx1jI holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SecurityShieldLayoutBinding securityShieldLayoutBinding = this.njNibPNp;
        B7egvu.iQPti(securityShieldLayoutBinding.switchSecurityShield, new MY3jR());
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.eszJ2B0a;
        if (mY3jR.ivfTYNl()) {
            securityShieldLayoutBinding.tvSecurityShieldSubtitle.setText(securityShieldLayoutBinding.getRoot().getContext().getString(JQAVH.paytm_security_shield_on_subtitle));
            TextView textView = securityShieldLayoutBinding.switchSecurityShield;
            Context context = securityShieldLayoutBinding.getRoot().getContext();
            int i10 = JQAVH.securityShieldActivated;
            textView.setText(context.getString(i10));
            textView.setGravity(16);
            textView.setTextColor(RFQ3AA8.eLbhX59K(securityShieldLayoutBinding.getRoot().getContext(), LNd998w.home_color_21C179));
            textView.setBackground(null);
            textView.setForeground(null);
            Intrinsics.checkNotNull(textView);
            p544rp.MY3jR.aXYSYCVY(textView, XbU7b.success_themed);
            textView.setCompoundDrawablePadding(p497q7.LNd998w.osx7Pl0E(5));
            textView.setClickable(false);
            textView.setFocusable(false);
            textView.setContentDescription(securityShieldLayoutBinding.getRoot().getContext().getString(i10));
        } else {
            securityShieldLayoutBinding.tvSecurityShieldSubtitle.setText(securityShieldLayoutBinding.getRoot().getContext().getString(JQAVH.paytm_security_shield_off_subtitle));
            TextView textView2 = securityShieldLayoutBinding.switchSecurityShield;
            Context context2 = securityShieldLayoutBinding.getRoot().getContext();
            int i11 = JQAVH.securityShieldActivate;
            textView2.setText(context2.getString(i11));
            textView2.setContentDescription(securityShieldLayoutBinding.getRoot().getContext().getString(i11) + " " + securityShieldLayoutBinding.getRoot().getContext().getString(JQAVH.home_button_desc));
            textView2.setGravity(16);
            textView2.setTextColor(RFQ3AA8.eLbhX59K(securityShieldLayoutBinding.getRoot().getContext(), LNd998w.color_00B8F5));
            textView2.setBackground(RFQ3AA8.osx7Pl0E(securityShieldLayoutBinding.getRoot().getContext(), XbU7b.sf_blue_round_border_btn));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setClickable(true);
            textView2.setFocusable(true);
        }
        p442od.MY3jR.eszJ2B0a.zDWsfFRp(mY3jR.ivfTYNl());
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.njNibPNp.getRoot();
    }
}
