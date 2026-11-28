package net.one97.storefront.cashback.offers;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.utility.RoboTextView;
import com.paytm.utility.imagelib.VVpVRy;
import fc6oya3h.RFQ3AA8;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kvnq9ju.N1vNRFSd;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.GenericOffersListItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.ViewAllClickListener;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002J\u0016\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020&J\b\u00107\u001a\u00020/H\u0002J \u00108\u001a\u00020/2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<H\u0002J\b\u0010>\u001a\u0004\u0018\u00010?J\u0012\u0010@\u001a\u0004\u0018\u00010?2\b\u0010A\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020FJ\b\u0010G\u001a\u00020&H\u0002J\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020&H\u0002J\n\u0010K\u001a\u0004\u0018\u00010LH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u0006M"}, d2 = {"Lnet/one97/storefront/cashback/offers/GenericOfferItemViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/GenericOffersListItemBinding;", "gaHandler", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "viewAllClickListener", "Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "bgColor", "", "<init>", "(Lnet/one97/storefront/databinding/GenericOffersListItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/ViewAllClickListener;Ljava/lang/String;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/GenericOffersListItemBinding;", "getGaHandler", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewAllClickListener", "()Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "getBgColor", "()Ljava/lang/String;", "COLOR_WHITE", "COLOR_DARK_STR", "DAYS_7", "", "HOUR_24", "activeItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "getActiveItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setActiveItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "parentV2HeightInPx", "", "getParentV2HeightInPx", "()I", "setParentV2HeightInPx", "(I)V", "overlayV2HeightInPx", "getOverlayV2HeightInPx", "setOverlayV2HeightInPx", "setTopMargin", "", SFConstants.VIEW, "Landroid/view/View;", "value", "", "bindData", TooltipItemAddressModel.TYPE_ITEM, "position", "updateColorUI", "updateBgDrawable", "overlayView", "Landroid/widget/RelativeLayout;", "offerTitle", "Landroid/widget/TextView;", "offerSubTitle", "getTodaysDate", "Ljava/util/Date;", "getValidDate", "dt", "getRoundedBorderedBitmap", "Landroid/graphics/Bitmap;", "bitmap", "context", "Landroid/content/Context;", "iconOutlineColor", "getRectangularShape", "Landroid/graphics/drawable/GradientDrawable;", "backgroundColor", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericOfferItemViewHolder extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final String COLOR_DARK_STR;
    private final String COLOR_WHITE;
    private final long DAYS_7;
    private final long HOUR_24;
    private Item activeItem;
    private final String bgColor;
    private CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private int overlayV2HeightInPx;
    private int parentV2HeightInPx;
    private final ViewAllClickListener viewAllClickListener;
    private final GenericOffersListItemBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericOfferItemViewHolder(GenericOffersListItemBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewAllClickListener viewAllClickListener, String bgColor) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.viewBinding = viewBinding;
        this.gaHandler = iGAHandlerListener;
        this.customAction = customAction;
        this.viewAllClickListener = viewAllClickListener;
        this.bgColor = bgColor;
        this.COLOR_WHITE = "#FFFFFF";
        this.COLOR_DARK_STR = "#202020";
        this.DAYS_7 = 7L;
        this.HOUR_24 = 24L;
        this.parentV2HeightInPx = LNd998w.osx7Pl0E(188);
        this.overlayV2HeightInPx = LNd998w.osx7Pl0E(179);
        if (StringsKt.equals(getStorefrontUIType(), "v2", true)) {
            ViewGroup.LayoutParams layoutParams = viewBinding.clParent.getLayoutParams();
            layoutParams.height = this.parentV2HeightInPx;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) widgetUtil.getWLeftRightMarginV2();
            viewBinding.clParent.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = viewBinding.overlayView.getLayoutParams();
            layoutParams2.height = this.overlayV2HeightInPx;
            viewBinding.overlayView.setLayoutParams(layoutParams2);
            SFBaseImageView offerLogo = viewBinding.offerLogo;
            Intrinsics.checkNotNullExpressionValue(offerLogo, "offerLogo");
            setTopMargin(offerLogo, widgetUtil.getResources().getDimension(R.dimen.dimen_17dp));
            RoboTextView offerTitle = viewBinding.offerTitle;
            Intrinsics.checkNotNullExpressionValue(offerTitle, "offerTitle");
            setTopMargin(offerTitle, widgetUtil.getResources().getDimension(R.dimen.dimen_16dp));
            viewBinding.offerTitle.setTextSize(1, widgetUtil.getTitleSizeV2());
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            RoboTextView offerTitle2 = viewBinding.offerTitle;
            Intrinsics.checkNotNullExpressionValue(offerTitle2, "offerTitle");
            companion.setCustomFont(offerTitle2, getContext(), SFConstants.INTER_SEMIBOLD);
            CommonViewBindings.setTitleTextTheme(viewBinding.offerTitle, this.customAction);
            CommonViewBindings.setTitleTextTheme(viewBinding.offerViewAll, this.customAction);
            CommonViewBindings.setSubtitleTextTheme(viewBinding.offerTitle2, this.customAction);
            CommonViewBindings.setSubtitleTextTheme(viewBinding.offerSubTitle, this.customAction);
            RoboTextView offerTitle3 = viewBinding.offerTitle2;
            Intrinsics.checkNotNullExpressionValue(offerTitle3, "offerTitle2");
            companion.setCustomFont(offerTitle3, getContext(), SFConstants.INTER_REGULAR);
            RoboTextView offerSubTitle = viewBinding.offerSubTitle;
            Intrinsics.checkNotNullExpressionValue(offerSubTitle, "offerSubTitle");
            companion.setCustomFont(offerSubTitle, getContext(), SFConstants.INTER_MEDIUM);
            RoboTextView offerViewAll = viewBinding.offerViewAll;
            Intrinsics.checkNotNullExpressionValue(offerViewAll, "offerViewAll");
            companion.setCustomFont(offerViewAll, getContext(), SFConstants.INTER_SEMIBOLD);
        }
        View view = this.itemView;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.cashback.offers.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GenericOfferItemViewHolder._init_$lambda$2(this.njNibPNp, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(GenericOfferItemViewHolder genericOfferItemViewHolder, View view) {
        Item item = genericOfferItemViewHolder.activeItem;
        if (item != null) {
            DeeplLinkHandler.Companion.handleDeepLink$default(DeeplLinkHandler.INSTANCE, item, genericOfferItemViewHolder.getAdapterPosition(), genericOfferItemViewHolder.gaHandler, null, null, null, 32, null);
            if (item.getmName() == null || !item.getmName().equals(genericOfferItemViewHolder.viewBinding.getRoot().getContext().getString(R.string.view_all))) {
                SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(genericOfferItemViewHolder.viewBinding.getRoot().getContext(), genericOfferItemViewHolder.customAction), genericOfferItemViewHolder.activeItem);
                return;
            }
            ViewAllClickListener viewAllClickListener = genericOfferItemViewHolder.viewAllClickListener;
            if (viewAllClickListener != null) {
                viewAllClickListener.onClick(true);
            }
        }
    }

    private final GradientDrawable getRectangularShape(int backgroundColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(backgroundColor);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 25.0f, 25.0f, 25.0f, 25.0f});
        return gradientDrawable;
    }

    private final int iconOutlineColor() {
        Item.LayoutData layout;
        String iconOutlineColor;
        Integer parsedColor;
        Item item = this.activeItem;
        return (item == null || (layout = item.getLayout()) == null || (iconOutlineColor = layout.getIconOutlineColor()) == null || (parsedColor = ExtensionUtils.INSTANCE.toParsedColor(iconOutlineColor)) == null) ? RFQ3AA8.eLbhX59K(getContext(), R.color.color_e8edf3) : parsedColor.intValue();
    }

    private final void setTopMargin(View view, float value) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) value;
        view.setLayoutParams(layoutParams2);
    }

    private final void updateBgDrawable(RelativeLayout overlayView, TextView offerTitle, TextView offerSubTitle) {
        try {
            CommonViewBindings.setTitleTextTheme(offerTitle, this.customAction);
            CommonViewBindings.setSubtitleTextTheme(offerSubTitle, this.customAction);
            if (!StringsKt.equals(this.bgColor, this.COLOR_WHITE, true) && !StringsKt.equals(this.bgColor, this.COLOR_DARK_STR, true)) {
                Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.sfs_deal_list_item_bg);
                if (drawableAXYSYCVY instanceof GradientDrawable) {
                    ((GradientDrawable) drawableAXYSYCVY).setColor(Color.parseColor(this.bgColor));
                }
                overlayView.setBackground(drawableAXYSYCVY);
                Context context = offerTitle.getContext();
                int i10 = R.color.sf_new_white;
                offerTitle.setTextColor(RFQ3AA8.eLbhX59K(context, i10));
                offerSubTitle.setTextColor(RFQ3AA8.eLbhX59K(offerTitle.getContext(), i10));
                return;
            }
            Drawable drawableAXYSYCVY2 = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.sfs_deal_list_item_overlay);
            if (drawableAXYSYCVY2 instanceof GradientDrawable) {
                ((GradientDrawable) drawableAXYSYCVY2).setColor(Color.parseColor(this.bgColor));
                ((GradientDrawable) drawableAXYSYCVY2).setStroke((int) Utils.dp2px(1.0f), RFQ3AA8.eLbhX59K(getContext(), R.color.color_e8edf3));
            }
            overlayView.setBackground(drawableAXYSYCVY2);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private final void updateColorUI() {
        Item.LayoutData layout;
        ExtensionUtils.Companion companion;
        Integer parsedColor;
        String str;
        Integer parsedColor2;
        Integer parsedColor3;
        Item item = this.activeItem;
        if (item == null || (layout = item.getLayout()) == null) {
            return;
        }
        String titleTextColor = layout.getTitleTextColor();
        if (titleTextColor != null && (parsedColor3 = ExtensionUtils.INSTANCE.toParsedColor(titleTextColor)) != null) {
            int iIntValue = parsedColor3.intValue();
            this.viewBinding.offerTitle.setTextColor(iIntValue);
            this.viewBinding.offerViewAll.setTextColor(iIntValue);
        }
        String nameTextColor = layout.getNameTextColor();
        if (nameTextColor != null && (parsedColor2 = ExtensionUtils.INSTANCE.toParsedColor(nameTextColor)) != null) {
            this.viewBinding.offerSubTitle.setTextColor(parsedColor2.intValue());
        }
        String bgColor = layout.getBgColor();
        if (bgColor != null && (parsedColor = (companion = ExtensionUtils.INSTANCE).toParsedColor(bgColor)) != null) {
            int iIntValue2 = parsedColor.intValue();
            Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sfs_deal_list_item_overlay);
            if (drawableOsx7Pl0E instanceof GradientDrawable) {
                String borderColor = layout.getBorderColor();
                Integer parsedColor4 = borderColor != null ? companion.toParsedColor(borderColor) : null;
                if (parsedColor4 != null) {
                    ((GradientDrawable) drawableOsx7Pl0E).setStroke((int) Utils.dp2px(1.0f), parsedColor4.intValue());
                } else {
                    ((GradientDrawable) drawableOsx7Pl0E).setStroke(0, 0);
                }
                GradientDrawable gradientDrawable = (GradientDrawable) drawableOsx7Pl0E;
                gradientDrawable.setColor(iIntValue2);
                Item item2 = this.activeItem;
                if (item2 != null && (str = item2.getmName()) != null && str.equals(this.viewBinding.getRoot().getContext().getString(R.string.view_all))) {
                    gradientDrawable.setColor(-1);
                }
                this.viewBinding.overlayView.setBackground(drawableOsx7Pl0E);
            }
        }
        String borderColor2 = layout.getBorderColor();
        Integer parsedColor5 = borderColor2 != null ? ExtensionUtils.INSTANCE.toParsedColor(borderColor2) : null;
        if (parsedColor5 != null) {
            this.viewBinding.offerSubTitle.setBackground(getRectangularShape(parsedColor5.intValue()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01d7  */
    public final void bindData(Item item, int position) {
        String strReplace$default;
        String strReplace$default2;
        Date todaysDate;
        Item.LayoutData layout;
        String bgColor;
        ExtensionUtils.Companion companion;
        Integer parsedColor;
        Item.LayoutData layout2;
        Unit unit;
        Integer parsedColor2;
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, Object> gAData = getGAData();
        if (gAData == null) {
            gAData = item.getGaData();
        }
        setGAData(gAData);
        final GenericOffersListItemBinding genericOffersListItemBinding = this.viewBinding;
        genericOffersListItemBinding.offerViewAll.setVisibility(8);
        genericOffersListItemBinding.offerTitle.setVisibility(0);
        genericOffersListItemBinding.offerSubTitle.setVisibility(0);
        this.activeItem = item;
        RoboTextView roboTextView = genericOffersListItemBinding.offerTitle;
        String str = item.getmTitle();
        if (str == null || (strReplace$default = StringsKt.replace$default(str, SDKConstants.Amount_KEY, "", false, 4, (Object) null)) == null) {
            strReplace$default = null;
        } else if (strReplace$default.length() > 0) {
            char upperCase = Character.toUpperCase(strReplace$default.charAt(0));
            String strSubstring = strReplace$default.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strReplace$default = upperCase + strSubstring;
        }
        roboTextView.setText(strReplace$default);
        RoboTextView roboTextView2 = genericOffersListItemBinding.offerViewAll;
        String str2 = item.getmTitle();
        if (str2 == null || (strReplace$default2 = StringsKt.replace$default(str2, SDKConstants.Amount_KEY, "", false, 4, (Object) null)) == null) {
            strReplace$default2 = null;
        } else if (strReplace$default2.length() > 0) {
            char upperCase2 = Character.toUpperCase(strReplace$default2.charAt(0));
            String strSubstring2 = strReplace$default2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strReplace$default2 = upperCase2 + strSubstring2;
        }
        roboTextView2.setText(strReplace$default2);
        RoboTextView roboTextView3 = genericOffersListItemBinding.offerSubTitle;
        String str3 = item.getmName();
        roboTextView3.setText(str3 != null ? StringsKt.replace$default(str3, SDKConstants.Amount_KEY, "", false, 4, (Object) null) : null);
        String itemSubtitle = item.getItemSubtitle();
        if (itemSubtitle == null || itemSubtitle.length() == 0) {
            genericOffersListItemBinding.offerTitle.setMaxLines(2);
            if (genericOffersListItemBinding.offerTitle.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams = genericOffersListItemBinding.offerTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) getContext().getResources().getDimension(R.dimen.dimen_12dp);
                genericOffersListItemBinding.offerTitle.setLayoutParams(layoutParams2);
            }
            genericOffersListItemBinding.offerTitle2.setVisibility(8);
        } else {
            genericOffersListItemBinding.offerTitle.setMaxLines(1);
            genericOffersListItemBinding.offerTitle2.setVisibility(0);
            RoboTextView roboTextView4 = genericOffersListItemBinding.offerTitle2;
            String itemSubtitle2 = item.getItemSubtitle();
            Intrinsics.checkNotNull(itemSubtitle2);
            roboTextView4.setText(itemSubtitle2);
            if (genericOffersListItemBinding.offerTitle.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = genericOffersListItemBinding.offerTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 0;
                genericOffersListItemBinding.offerTitle.setLayoutParams(layoutParams4);
            }
        }
        RelativeLayout overlayView = genericOffersListItemBinding.overlayView;
        Intrinsics.checkNotNullExpressionValue(overlayView, "overlayView");
        RoboTextView offerTitle = genericOffersListItemBinding.offerTitle;
        Intrinsics.checkNotNullExpressionValue(offerTitle, "offerTitle");
        RoboTextView offerSubTitle = genericOffersListItemBinding.offerSubTitle;
        Intrinsics.checkNotNullExpressionValue(offerSubTitle, "offerSubTitle");
        updateBgDrawable(overlayView, offerTitle, offerSubTitle);
        updateColorUI();
        genericOffersListItemBinding.timerImageView.setVisibility(8);
        genericOffersListItemBinding.expiringSoonImageView.setVisibility(8);
        genericOffersListItemBinding.offerLogo.setVisibility(0);
        genericOffersListItemBinding.offerLogoViewAll.setVisibility(8);
        String str4 = item.getmName();
        if (str4 == null || str4.length() == 0 || !StringsKt.equals$default(item.getmName(), this.viewBinding.getRoot().getContext().getString(R.string.view_all), false, 2, null)) {
            item.setEventLabelGA(item.getmId());
            item.setEventLabel2GA(item.getParentTitle());
            handleGAImpression(item, position);
            B7.RFQ3AA8 rfq3aa8 = new B7.RFQ3AA8() { // from class: net.one97.storefront.cashback.offers.GenericOfferItemViewHolder$bindData$1$listener$1
                @Override // B7.RFQ3AA8
                public void onSuccess(Bitmap resource, B7.LNd998w dataSource) {
                    if (resource != null) {
                        GenericOffersListItemBinding genericOffersListItemBinding2 = genericOffersListItemBinding;
                        GenericOfferItemViewHolder genericOfferItemViewHolder = this;
                        SFBaseImageView sFBaseImageView = genericOffersListItemBinding2.offerLogo;
                        Resources resources = sFBaseImageView.getResources();
                        Context context = genericOffersListItemBinding2.offerLogo.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        kvnq9ju.LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a(resources, genericOfferItemViewHolder.getRoundedBorderedBitmap(resource, context));
                        lNd998wEszJ2B0a.ivfTYNl(true);
                        sFBaseImageView.setImageDrawable(lNd998wEszJ2B0a);
                    }
                }

                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                }
            };
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = genericOffersListItemBinding.offerLogo.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), item.getIconUrl(), null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(null, rfq3aa8);
            Date validDate = getValidDate(item.getValidUpto());
            if (validDate == null || (todaysDate = getTodaysDate()) == null) {
                return;
            }
            long time = validDate.getTime() - todaysDate.getTime();
            if (time >= 0 && time <= TimeUnit.HOURS.toMillis(this.HOUR_24)) {
                genericOffersListItemBinding.expiringSoonImageView.setVisibility(0);
                genericOffersListItemBinding.timerImageView.setVisibility(8);
                return;
            } else {
                if (time < 0 || time > TimeUnit.DAYS.toMillis(this.DAYS_7)) {
                    return;
                }
                genericOffersListItemBinding.expiringSoonImageView.setVisibility(8);
                genericOffersListItemBinding.timerImageView.setVisibility(0);
                return;
            }
        }
        handleGAImpression(item, position);
        genericOffersListItemBinding.offerLogo.setVisibility(4);
        genericOffersListItemBinding.offerLogoViewAll.setVisibility(0);
        genericOffersListItemBinding.offerSubTitle.setVisibility(4);
        genericOffersListItemBinding.offerTitle.setVisibility(4);
        genericOffersListItemBinding.offerViewAll.setVisibility(0);
        Item item2 = this.activeItem;
        if (item2 == null || (layout2 = item2.getLayout()) == null) {
            CommonViewBindings.setTitleTextTheme(genericOffersListItemBinding.offerViewAll, this.customAction);
        } else {
            String titleTextColor = layout2.getTitleTextColor();
            if (titleTextColor == null || (parsedColor2 = ExtensionUtils.INSTANCE.toParsedColor(titleTextColor)) == null) {
                unit = null;
            } else {
                this.viewBinding.offerViewAll.setTextColor(parsedColor2.intValue());
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                CommonViewBindings.setTitleTextTheme(genericOffersListItemBinding.offerViewAll, this.customAction);
            }
        }
        Item item3 = this.activeItem;
        if (item3 == null || (layout = item3.getLayout()) == null || (bgColor = layout.getBgColor()) == null || (parsedColor = (companion = ExtensionUtils.INSTANCE).toParsedColor(bgColor)) == null) {
            return;
        }
        int iIntValue = parsedColor.intValue();
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.deal_view_all_circular);
        Intrinsics.checkNotNull(drawableAXYSYCVY, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) drawableAXYSYCVY;
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.gradientDrawble);
        Intrinsics.checkNotNull(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iIntValue);
            String iconOutlineColor = layout.getIconOutlineColor();
            Integer parsedColor3 = iconOutlineColor != null ? companion.toParsedColor(iconOutlineColor) : null;
            if (parsedColor3 != null) {
                gradientDrawable.setStroke((int) Utils.dp2px(1.0f), parsedColor3.intValue());
            }
        }
        this.viewBinding.offerLogoViewAll.setBackground(layerDrawable);
    }

    public final Item getActiveItem() {
        return this.activeItem;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        GenericOffersListItemBinding genericOffersListItemBinding = this.viewBinding;
        if (genericOffersListItemBinding != null) {
            return genericOffersListItemBinding.offerLogo;
        }
        return null;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaHandler() {
        return this.gaHandler;
    }

    public final int getOverlayV2HeightInPx() {
        return this.overlayV2HeightInPx;
    }

    public final int getParentV2HeightInPx() {
        return this.parentV2HeightInPx;
    }

    public final Bitmap getRoundedBorderedBitmap(Bitmap bitmap, Context context) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = height / 2;
        int i11 = width / 2;
        int iMin = Math.min(i10, i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width + 8, height + 8, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setStyle(Paint.Style.FILL);
        float f10 = i11 + 4;
        float f11 = i10 + 4;
        float f12 = iMin;
        canvas.drawCircle(f10, f11, f12, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 4.0f, 4.0f, paint);
        paint.setXfermode(null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(iconOutlineColor());
        paint.setStrokeWidth(context.getResources().getDimension(R.dimen.dimen_2dp));
        canvas.drawCircle(f10, f11, f12, paint);
        return bitmapCreateBitmap;
    }

    public final Date getTodaysDate() {
        return Calendar.getInstance().getTime();
    }

    public final Date getValidDate(String dt2) {
        if (dt2 == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").parse(dt2);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    public final ViewAllClickListener getViewAllClickListener() {
        return this.viewAllClickListener;
    }

    public final GenericOffersListItemBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void setActiveItem(Item item) {
        this.activeItem = item;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setOverlayV2HeightInPx(int i10) {
        this.overlayV2HeightInPx = i10;
    }

    public final void setParentV2HeightInPx(int i10) {
        this.parentV2HeightInPx = i10;
    }
}
