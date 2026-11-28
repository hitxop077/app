package net.one97.storefront.view.viewholder;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.SfReferralContactItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u001a\u0010\u001d\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lnet/one97/storefront/view/viewholder/SFIconBannerItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/SfReferralContactItemBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/SfReferralContactItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/SfReferralContactItemBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "defColor", "", "getDefColor", "()I", "defColor$delegate", "Lkotlin/Lazy;", "updateCommonV2AndDarkTextMargin", "", "bindItem", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "loadImage", "handleDeepLink", "setRemindText", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFIconBannerItemVH extends SFItemRVViewHolder {
    private static final String REFER_TEXT = "refer_txt";
    private static final String REMIND_TEXT = "remind_txt";
    private final CustomAction customAction;

    /* JADX INFO: renamed from: defColor$delegate, reason: from kotlin metadata */
    private final Lazy defColor;
    private final IGAHandlerListener gaListener;
    private final SfReferralContactItemBinding viewBinding;
    public static final int $stable = 8;
    private static final String REMIND_BG_COLOR = "#00B8F5";
    private static final String IS_REMIND = "isRemind";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFIconBannerItemVH(SfReferralContactItemBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.defColor = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.DfHk7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SFIconBannerItemVH.defColor_delegate$lambda$0(this.njNibPNp));
            }
        });
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            updateCommonV2AndDarkTextMargin();
        } else {
            setCustomForeground(viewBinding.ivImage, p497q7.LNd998w.osx7Pl0E(8));
            setCustomForeground(viewBinding.tvUserInital, p497q7.LNd998w.osx7Pl0E(8));
            setCustomForeground(viewBinding.ctaTv, p497q7.LNd998w.osx7Pl0E(25));
        }
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(32);
        viewBinding.ivImage.getLayoutParams().width = iOsx7Pl0E;
        viewBinding.ivImage.getLayoutParams().height = iOsx7Pl0E;
        viewBinding.tvUserInital.getLayoutParams().width = iOsx7Pl0E;
        viewBinding.tvUserInital.getLayoutParams().height = iOsx7Pl0E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int defColor_delegate$lambda$0(SFIconBannerItemVH sFIconBannerItemVH) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        String storefrontUIType = sFIconBannerItemVH.getStorefrontUIType();
        Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
        return widgetUtil.getDefColor(storefrontUIType);
    }

    private final int getDefColor() {
        return ((Number) this.defColor.getValue()).intValue();
    }

    private final void loadImage(Item item) {
        if (item != null) {
            try {
                try {
                    new URI(item.getmImageUrl());
                    ContentResolver contentResolver = getContext().getContentResolver();
                    String str = item.getmImageUrl();
                    Intrinsics.checkNotNullExpressionValue(str, "getmImageUrl(...)");
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, Uri.parse(str));
                    Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                    this.viewBinding.ivImage.setImageBitmap(ImageUtility.getBitmapClippedCircle(bitmap));
                } catch (Exception unused) {
                    new URL(item.getmImageUrl());
                    ClickableRVChildViewHolder.loadImageAsync(this.viewBinding.ivImage, getContext(), item, item.getVerticalName());
                }
            } catch (Exception e10) {
                LogUtils.e("SFIconBannerItemVH", "Exception -> " + e10);
            }
        }
    }

    private final void updateCommonV2AndDarkTextMargin() {
        SFRobotoTextView tvName = this.viewBinding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ViewGroup.LayoutParams layoutParams = tvName.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) this.viewBinding.tvName.getContext().getResources().getDimension(R.dimen.dimen_4dp);
        tvName.setLayoutParams(layoutParams2);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item item, int position) {
        super.bindItem(item, position);
        setRemindText(item);
        setTextColor(this.viewBinding.tvName, SFPalette.TEXT.ITEM_TITLE_COLOR, item != null ? item.getSubTitleColor() : null, getDefColor());
        loadImage(item);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final SfReferralContactItemBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleDeepLink(Item item, int position) {
        HashMap<Object, Object> stateMap;
        if (item != null && (stateMap = item.getStateMap()) != null) {
            stateMap.put(IS_REMIND, Boolean.TRUE);
        }
        setRemindText(item);
        super.handleDeepLink(item, position);
    }

    public final void setRemindText(Item item) {
        String string;
        SFJsonObject viewPropertiesMap;
        String string2;
        HashMap<Object, Object> stateMap;
        SFRobotoTextView ctaTv = this.viewBinding.ctaTv;
        Intrinsics.checkNotNullExpressionValue(ctaTv, "ctaTv");
        SFPalette.BG bg2 = SFPalette.BG.REFERRAL_ITEM_BG;
        int i10 = R.color.color_00B8F5;
        SFPaletteUtility.setSfBgColor(ctaTv, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction));
        Drawable background = this.viewBinding.ctaTv.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(p497q7.LNd998w.osx7Pl0E(1), resolveColorInVH(SFPalette.BORDER.REFERRAL_ITEM_BORDER, (String) null, R.color.transparent));
        }
        setTextColor(this.viewBinding.ctaTv, SFPalette.TEXT.REFERRAL_ITEM_TEXT_COLOR, null, i10);
        if (StringsKt.equals("v1", getStorefrontUIType(), true)) {
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
            this.viewBinding.ctaTv.setPadding(iOsx7Pl0E, iOsx7Pl0E2, iOsx7Pl0E, iOsx7Pl0E2);
        }
        if ((item == null || (stateMap = item.getStateMap()) == null) ? false : Intrinsics.areEqual(stateMap.get(IS_REMIND), Boolean.TRUE)) {
            SFRobotoTextView sFRobotoTextView = this.viewBinding.ctaTv;
            SFJsonObject viewPropertiesMap2 = item.getViewPropertiesMap();
            if (viewPropertiesMap2 == null || (string2 = viewPropertiesMap2.getString(REMIND_TEXT)) == null) {
                string2 = sFRobotoTextView.getContext().getString(R.string.jr_sf_remind);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            sFRobotoTextView.setText(string2);
            this.viewBinding.ivReferred.setVisibility(0);
            return;
        }
        SFRobotoTextView sFRobotoTextView2 = this.viewBinding.ctaTv;
        if (item == null || (viewPropertiesMap = item.getViewPropertiesMap()) == null || (string = viewPropertiesMap.getString(REFER_TEXT)) == null) {
            string = sFRobotoTextView2.getContext().getString(R.string.jr_sf_refer);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        sFRobotoTextView2.setText(string);
        this.viewBinding.ivReferred.setVisibility(4);
    }
}
