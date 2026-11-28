package net.one97.storefront.view.viewholder;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFPermissionFluxActions;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.SfReferralContactWidgetBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFIconsBannerItemAdapter;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.view.fragment.SFTabbed1Fragment;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001CB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001f\u001a\u00020 H\u0014J$\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0014J\f\u0010%\u001a\u00020\u001d*\u00020$H\u0002J\u0011\u0010&\u001a\u0004\u0018\u00010'*\u00020$¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020 H\u0002J\"\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u00100\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u00101\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u00102\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u00104\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u00105\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u00106\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u001a\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u00182\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\u0018\u0010;\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012H\u0002J\u0018\u0010>\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010?\u001a\u00020'H\u0002J\u0018\u0010@\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010?\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020 H\u0016J\b\u0010B\u001a\u00020 H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFReferralContactWidgetVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/client/internal/SFPermissionFluxActions;", "viewBinding", "Lnet/one97/storefront/databinding/SfReferralContactWidgetBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/SfReferralContactWidgetBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/SfReferralContactWidgetBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "spanCount", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lnet/one97/storefront/view/adapter/SFIconsBannerItemAdapter;", "isShimmer", "Landroid/view/View;", "ALPHA_VALUE", "RGB_VALUE", "PERCENTAGE", Ac.RFQ3AA8.GTM_KEY_TAB_NAME, "", "refErrorScreenEnable", "setupVHForHomeRevampV3", "", "configureRv", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "getWidgetTitle", "shimmerShown", "", "(Lnet/one97/storefront/modal/sfcommon/View;)Ljava/lang/Boolean;", "updateV1Design", "applyCurvedBorderedBackground", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "imageView", "Landroid/widget/ImageView;", "bgColor", "updateBG", "fireCta", "fireCustomPulseEvent", "updateAdapter", "startShimmer", "stopShimmer", "updateCTAUi", "updateIconVisibility", "iconView", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "getColorWithAlpha", "baseColor", "alphaPercentage", "setErrorScreen", "isItemsEmptyOrLessThanFour", "setCTAVisibility", "onPermissionGranted", "onPermissionDenied", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFReferralContactWidgetVH extends ClickableRVChildViewHolder implements SFPermissionFluxActions {
    public static final String KEY_ACCESS_BUTTON_TEXT = "access_btn_txt";
    private final int ALPHA_VALUE;
    private final int PERCENTAGE;
    private final int RGB_VALUE;
    private final String TAB_NAME;
    private SFIconsBannerItemAdapter adapter;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private View isShimmer;
    private final RecyclerView recyclerView;
    private final String refErrorScreenEnable;
    private int spanCount;
    private final SfReferralContactWidgetBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReferralContactWidgetVH(SfReferralContactWidgetBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.spanCount = 4;
        RecyclerView accRvThinBanner = viewBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        this.recyclerView = accRvThinBanner;
        this.ALPHA_VALUE = 60;
        this.RGB_VALUE = 255;
        this.PERCENTAGE = 100;
        this.TAB_NAME = SFTabbed1Fragment.TAB_NAME;
        this.refErrorScreenEnable = "refErrorScreenEnable";
        setCustomForeground(viewBinding.ctaView, p497q7.LNd998w.osx7Pl0E(26));
        setupVHForHomeRevampV3();
        new SFFluxManager(this).subscribe();
        configureRv(accRvThinBanner, iGAHandlerListener, customAction);
    }

    private final void applyCurvedBorderedBackground(ConstraintLayout container, ImageView imageView, String bgColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(24.0f);
        gradientDrawable.setColor(ColorStateList.valueOf(resolveColorInVH(SFPalette.BG.VIEW_BG_COLOR, bgColor, R.color.sf_white)));
        container.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(24.0f);
        imageView.setBackground(gradientDrawable2);
    }

    private final void configureRv(RecyclerView recyclerView, IGAHandlerListener gaListener, CustomAction customAction) {
        recyclerView.addItemDecoration(new ItemMarginDecoration(4, ((int) WidgetUtil.INSTANCE.getItemLeftMargin()) / 2));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4, 1, false));
        SFIconsBannerItemAdapter sFIconsBannerItemAdapter = new SFIconsBannerItemAdapter(null, gaListener, customAction);
        this.adapter = sFIconsBannerItemAdapter;
        recyclerView.setAdapter(sFIconsBannerItemAdapter);
        recyclerView.setItemAnimator(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$1(SFReferralContactWidgetVH sFReferralContactWidgetVH, net.one97.storefront.modal.sfcommon.View view) {
        CustomAction customAction = sFReferralContactWidgetVH.customAction;
        SFListener sfListener = customAction != null ? customAction.getSfListener() : null;
        Intrinsics.checkNotNull(sfListener);
        ArrayList<net.one97.storefront.modal.sfcommon.View> subViews = view.getSubViews();
        Intrinsics.checkNotNullExpressionValue(subViews, "getSubViews(...)");
        sfListener.performModelReplaceWithList(view, subViews);
    }

    private final int getColorWithAlpha(int baseColor, int alphaPercentage) {
        return Color.argb((alphaPercentage * this.RGB_VALUE) / this.PERCENTAGE, Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor));
    }

    private final String getWidgetTitle(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        String str;
        Object orDefault = view.getStateMap().getOrDefault(SFConstants.ORIGINAL_DESTINATION_ITEMS, new ArrayList());
        ArrayList arrayList = orDefault instanceof ArrayList ? (ArrayList) orDefault : null;
        if (arrayList != null && (item = (Item) CollectionsKt.getOrNull(arrayList, 0)) != null && (str = item.getmTitle()) != null) {
            return str;
        }
        Header header = view.getHeader();
        String title = header != null ? header.getTitle() : null;
        return title == null ? "" : title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPermissionDenied$lambda$17(SFReferralContactWidgetVH sFReferralContactWidgetVH) {
        sFReferralContactWidgetVH.viewBinding.accessButtonLottie.setVisibility(8);
        Context context = sFReferralContactWidgetVH.getContext();
        if (context != null) {
            sFReferralContactWidgetVH.viewBinding.accessButton.setText(context.getString(R.string.jr_sf_permission_text));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPermissionGranted$lambda$15$lambda$14(SFReferralContactWidgetVH sFReferralContactWidgetVH, int i10) {
        SFListener sfListener;
        CustomAction customAction = sFReferralContactWidgetVH.customAction;
        if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
            return;
        }
        sfListener.notifyModelChanged(i10);
    }

    private final void setCTAVisibility(net.one97.storefront.modal.sfcommon.View view, boolean isItemsEmptyOrLessThanFour) {
        int i10;
        String string;
        View view2 = this.viewBinding.ctaView;
        if (isItemsEmptyOrLessThanFour) {
            i10 = 4;
        } else {
            SFJsonObject propertiesMap = view.getPropertiesMap();
            i10 = (propertiesMap == null || !propertiesMap.containsKey((Object) this.TAB_NAME) || (string = view.getPropertiesMap().getString(this.TAB_NAME)) == null || string.length() == 0) ? 8 : 0;
        }
        view2.setVisibility(i10);
    }

    private final void setErrorScreen(final net.one97.storefront.modal.sfcommon.View view, final boolean isItemsEmptyOrLessThanFour) {
        this.viewBinding.subtitle.setVisibility((!isItemsEmptyOrLessThanFour || TextUtils.isEmpty(view.getSubtitle())) ? 8 : 0);
        if (Intrinsics.areEqual(getStorefrontUIType(), "v1")) {
            float widgetCornerRadius = HomeRevampV3.getWidgetCornerRadius(this.customAction, p497q7.LNd998w.osx7Pl0E(5));
            Drawable background = this.viewBinding.accessButton.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(widgetCornerRadius);
            }
            Drawable background2 = this.viewBinding.accessButton.getBackground();
            GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(resolveColorInVH(SFPalette.BG.CTA_PRIMARY_STRONG, (String) null, R.color.blue));
            }
            Drawable background3 = this.viewBinding.accessButton.getBackground();
            GradientDrawable gradientDrawable3 = background3 instanceof GradientDrawable ? (GradientDrawable) background3 : null;
            if (gradientDrawable3 != null) {
                gradientDrawable3.setStroke(0, resolveColorInVH(SFPalette.BG.CTA_PRIMARY_STRONG, (String) null, R.color.blue));
            }
            TextView textView = this.viewBinding.accessButton;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(8)), this.customAction));
        } else {
            this.viewBinding.accessButton.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple));
            Drawable background4 = this.viewBinding.accessButton.getBackground();
            GradientDrawable gradientDrawable4 = background4 instanceof GradientDrawable ? (GradientDrawable) background4 : null;
            if (gradientDrawable4 != null) {
                gradientDrawable4.setCornerRadius(p497q7.LNd998w.osx7Pl0E(5));
                gradientDrawable4.setStroke(p497q7.LNd998w.osx7Pl0E(1), fc6oya3h.RFQ3AA8.eLbhX59K(this.viewBinding.accessButton.getContext(), R.color.blue));
            }
        }
        this.viewBinding.accessButton.setVisibility(isItemsEmptyOrLessThanFour ? 0 : 8);
        if (!StringUtils.isEmpty(view.getPropertiesMap().getString(KEY_ACCESS_BUTTON_TEXT))) {
            this.viewBinding.accessButton.setText(view.getPropertiesMap().getString(KEY_ACCESS_BUTTON_TEXT));
        }
        setCTAVisibility(view, isItemsEmptyOrLessThanFour);
        if (isItemsEmptyOrLessThanFour) {
            List<Item> items = view.getItems();
            if (items == null || ((Item) CollectionsKt.getOrNull(items, 0)) == null) {
                this.viewBinding.accRvThinBanner.setBackground(null);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), view.getImageUrl(), null, 2, null).gbFHS2(null, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.SFReferralContactWidgetVH$setErrorScreen$2$1
                    @Override // B7.RFQ3AA8
                    public void onError(Exception exception) {
                        Context context3 = this.this$0.getContext();
                        if (context3 != null) {
                            this.this$0.getViewBinding().accRvThinBanner.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context3, R.drawable.transparent_drawable));
                        }
                    }

                    @Override // B7.RFQ3AA8
                    public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                        Object obj = view.getStateMap().get(this.this$0.refErrorScreenEnable);
                        if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                            this.this$0.getViewBinding().accRvThinBanner.setBackground(resource);
                        } else {
                            String str = ClickableRVChildViewHolder.TAG;
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams = this.recyclerView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(0);
                }
                this.recyclerView.getLayoutParams().height = p497q7.LNd998w.osx7Pl0E(111);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(24);
            }
            if (this.spanCount < 4) {
                this.recyclerView.getLayoutParams().width = -2;
            } else {
                this.recyclerView.getLayoutParams().width = -1;
            }
            this.recyclerView.getLayoutParams().height = -2;
            this.viewBinding.accRvThinBanner.setBackground(null);
        }
        this.viewBinding.accessButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.JyjRhy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SFReferralContactWidgetVH.setErrorScreen$lambda$13(this.njNibPNp, view, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setErrorScreen$lambda$13(SFReferralContactWidgetVH sFReferralContactWidgetVH, net.one97.storefront.modal.sfcommon.View view, View view2) {
        sFReferralContactWidgetVH.viewBinding.accessButton.setText("");
        sFReferralContactWidgetVH.viewBinding.accessButtonLottie.setVisibility(0);
        String seourl = view.getSeourl();
        if (seourl != null) {
            Item item = new Item();
            item.setUrl(seourl);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(sFReferralContactWidgetVH.viewBinding.getRoot().getContext(), sFReferralContactWidgetVH.customAction), item);
        }
    }

    private final void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        GridLayoutManager gridLayoutManager;
        List<Item> items = view.getItems();
        List<Item> items2 = view.getItems();
        if (items2 == null || items2.isEmpty() || view.getItems().size() == 1) {
            items = new ArrayList<>();
        }
        List<Item> items3 = view.getItems();
        int size = items3 != null ? items3.size() : 0;
        this.spanCount = 4;
        if (size <= 1) {
            RecyclerView.VI3TfJlk layoutManager = this.recyclerView.getLayoutManager();
            gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.setSpanCount(4);
            }
        } else {
            RecyclerView.VI3TfJlk layoutManager2 = this.recyclerView.getLayoutManager();
            gridLayoutManager = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.setSpanCount(Math.min(4, size));
            }
            this.spanCount = Math.min(4, size);
            items = view.getItems();
        }
        SFIconsBannerItemAdapter sFIconsBannerItemAdapter = this.adapter;
        if (sFIconsBannerItemAdapter != null) {
            sFIconsBannerItemAdapter.setData(view, items, view.getId());
        }
        setGAData(view.getGaData());
    }

    private final void updateBG(net.one97.storefront.modal.sfcommon.View view) {
        if (Intrinsics.areEqual(shimmerShown(view), Boolean.TRUE)) {
            return;
        }
        int i10 = R.color.sf_white;
        String bgColor = (this.viewBinding == null || view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) ? null : view.getmMetaLayout().getBgColor();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        String storefrontUIType = getStorefrontUIType();
        Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
        int defColor = widgetUtil.getDefColor(storefrontUIType);
        Header header = view.getHeader();
        int parsedColor = SFSColorUtils.getParsedColor(header != null ? header.getTitleColor() : null, getContext(), defColor);
        Header header2 = view.getHeader();
        SFSColorUtils.getParsedColor(header2 != null ? header2.getSubtitleColor() : null, getContext(), defColor);
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            this.viewBinding.accLlParent.setBackgroundColor(SFSColorUtils.getParsedColor(bgColor, getContext(), i10));
            this.viewBinding.viewName.setShadowLayer(12.0f, 0.75f, 0.75f, getColorWithAlpha(parsedColor, this.ALPHA_VALUE));
        } else if (StringsKt.equals("v1", getStorefrontUIType(), true)) {
            ConstraintLayout accLlParent = this.viewBinding.accLlParent;
            Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
            SFBaseImageView viewBg = this.viewBinding.viewBg;
            Intrinsics.checkNotNullExpressionValue(viewBg, "viewBg");
            applyCurvedBorderedBackground(accLlParent, viewBg, bgColor);
            this.viewBinding.viewName.setShadowLayer(0.0f, 0.0f, 0.0f, R.color.transparent);
        }
        SFRobotoTextView sFRobotoTextView = this.viewBinding.viewName;
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        Header header3 = view.getHeader();
        setTextColor(sFRobotoTextView, text, header3 != null ? header3.getTitleColor() : null, defColor);
        SFRobotoTextView sFRobotoTextView2 = this.viewBinding.subtitle;
        SFPalette.TEXT text2 = SFPalette.TEXT.VIEW_SUBTITLE_COLOR;
        Header header4 = view.getHeader();
        setTextColor(sFRobotoTextView2, text2, header4 != null ? header4.getSubtitleColor() : null, defColor);
        View view2 = this.viewBinding.dividerTop;
        SFPalette.BORDER border = SFPalette.BORDER.BORDER_TRANSPARENT;
        MetaLayout metaLayout = view.getmMetaLayout();
        String separatorTop = metaLayout != null ? metaLayout.getSeparatorTop() : null;
        int i11 = R.color.transparent;
        view2.setBackgroundColor(resolveColorInVH(border, separatorTop, i11));
        View view3 = this.viewBinding.dividerBottom;
        MetaLayout metaLayout2 = view.getmMetaLayout();
        view3.setBackgroundColor(resolveColorInVH(border, metaLayout2 != null ? metaLayout2.getSeparatorBottom() : null, i11));
        SFRobotoTextView sFRobotoTextView3 = this.viewBinding.ctaLabel;
        SFPalette.TEXT text3 = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
        SFJsonObject viewLayout = view.getViewLayout();
        sFRobotoTextView3.setTextColor(resolveColorInVH(text3, viewLayout != null ? viewLayout.getString("name_text_color") : null, defColor));
        this.viewBinding.accRvThinBanner.setBackground(null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    private final void updateCTAUi(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10;
        String tabName;
        List<Item> items = view.getItems();
        List<Item> list = items;
        boolean z11 = list == null || list.isEmpty() || items.size() < 2;
        HashMap<Object, Object> stateMap = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(this.refErrorScreenEnable, Boolean.valueOf(z11));
        if (z11) {
            Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
            z10 = Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.FALSE);
        }
        setErrorScreen(view, z10);
        if (z11) {
            return;
        }
        this.viewBinding.accessButtonLottie.setVisibility(8);
        if (items == null || items.size() <= 5 || (tabName = view.getProperties().getTabName()) == null || tabName.length() == 0) {
            return;
        }
        View Icon0 = this.viewBinding.Icon0;
        Intrinsics.checkNotNullExpressionValue(Icon0, "Icon0");
        updateIconVisibility(Icon0, (Item) CollectionsKt.getOrNull(items, 4));
        View Icon1 = this.viewBinding.Icon1;
        Intrinsics.checkNotNullExpressionValue(Icon1, "Icon1");
        updateIconVisibility(Icon1, (Item) CollectionsKt.getOrNull(items, 5));
        View Icon2 = this.viewBinding.Icon2;
        Intrinsics.checkNotNullExpressionValue(Icon2, "Icon2");
        updateIconVisibility(Icon2, (Item) CollectionsKt.getOrNull(items, 6));
    }

    private final void updateIconVisibility(View iconView, Item item) {
        if (item == null) {
            iconView.setVisibility(8);
            return;
        }
        iconView.setVisibility(0);
        ShapeableImageView shapeableImageView = (ShapeableImageView) iconView.findViewById(R.id.stackIcon);
        shapeableImageView.setStrokeColor(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(shapeableImageView.getContext(), R.color.transparent)));
        TextView textView = (TextView) iconView.findViewById(R.id.stackTv);
        String str = item.getmImageUrl();
        if (str != null && str.length() != 0) {
            textView.setVisibility(4);
            shapeableImageView.setVisibility(0);
            ImageUtility.loadImageAsync(shapeableImageView, getContext(), item.getmImageUrl(), item.getVerticalName(), null);
            return;
        }
        shapeableImageView.setVisibility(4);
        if (textView != null) {
            textView.setVisibility(0);
        }
        String nameIntial = item.getNameIntial();
        if (nameIntial == null || nameIntial.length() == 0) {
            textView.setBackgroundTintList(ColorStateList.valueOf(SFSColorUtils.getParsedColor(item.getImageBgColor(), getContext(), R.color.color_012A72)));
            return;
        }
        if (textView != null) {
            textView.setText(String.valueOf(item.getNameIntial().charAt(0)));
        }
        String nameIntial2 = item.getNameIntial();
        Intrinsics.checkNotNullExpressionValue(nameIntial2, "getNameIntial(...)");
        Pair pairELbhX59K = Yc.W7Cnq5.eLbhX59K(nameIntial2);
        String str2 = (String) pairELbhX59K.getFirst();
        Context context = getContext();
        int i10 = R.color.color_012A72;
        textView.setBackgroundTintList(ColorStateList.valueOf(SFSColorUtils.getParsedColor(str2, context, i10)));
        textView.setTextColor(ColorStateList.valueOf(SFSColorUtils.getParsedColor((String) pairELbhX59K.getSecond(), getContext(), i10)));
    }

    private final void updateV1Design() {
        if (StringsKt.equals("v1", getStorefrontUIType(), true)) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ConstraintLayout accLlParent = this.viewBinding.accLlParent;
            Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            widgetUtil.setWidgetContainerMargin(accLlParent, homeRevampV3.getLEFT_RIGHT_MARGIN_V3(), homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), homeRevampV3.getLEFT_RIGHT_MARGIN_V3(), homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        if (view.getStateMap().containsKey(SFConstants.CONFIG_RESPONSE_STATUS)) {
            HashMap<Object, Object> stateMap = view.getStateMap();
            SFAsyncDataSourceManager.Status status = SFAsyncDataSourceManager.Status.FAILURE;
            if (stateMap.getOrDefault(SFConstants.CONFIG_RESPONSE_STATUS, status) == status) {
                List<Item> items = view.getItems();
                if (Intrinsics.areEqual(SFConstants.REFERRAL_PERMISSION_ERROR_TAG, (items == null || (item = (Item) CollectionsKt.getOrNull(items, 0)) == null) ? null : item.mTag)) {
                    if (getBindingAdapterPosition() != -1) {
                        this.viewBinding.accessButtonLottie.setVisibility(8);
                        Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.PUGL0nwi
                            @Override // java.lang.Runnable
                            public final void run() {
                                SFReferralContactWidgetVH.doBinding$lambda$1(this.njNibPNp, view);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
        Header header = view.getHeader();
        if (header != null) {
            header.setTitle(getWidgetTitle(view));
        }
        this.viewBinding.setView(view);
        this.viewBinding.setHandle(this);
        updateAdapter(view);
        updateBG(view);
        updateCTAUi(view);
        updateV1Design();
        this.viewBinding.executePendingBindings();
    }

    public final void fireCta(net.one97.storefront.modal.sfcommon.View view) {
        Properties properties;
        Item item;
        SFJsonObject customProperties;
        HashMap<Object, Object> stateMap;
        String recentCta = null;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        String string = (arrayList == null || (item = (Item) CollectionsKt.getOrNull(arrayList, 0)) == null || (customProperties = item.getCustomProperties()) == null) ? null : customProperties.getString("tab_cta_deeplink");
        if (StringUtils.isEmpty(string)) {
            if (view != null && (properties = view.getProperties()) != null) {
                recentCta = properties.getRecentCta();
            }
            string = recentCta;
        }
        if (StringUtils.isEmpty(string)) {
            return;
        }
        Item item2 = new Item();
        item2.setUrl(string);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.viewBinding.getRoot().getContext(), this.customAction), item2);
        Intrinsics.checkNotNull(view);
        fireCustomPulseEvent(view);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final SfReferralContactWidgetBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.client.internal.SFPermissionFluxActions
    public void onPermissionDenied() {
        Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.Uax1Qkb
            @Override // java.lang.Runnable
            public final void run() {
                SFReferralContactWidgetVH.onPermissionDenied$lambda$17(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.storefront.client.internal.SFPermissionFluxActions
    public void onPermissionGranted() {
        net.one97.storefront.modal.sfcommon.View view = this.viewBinding.getView();
        if (view != null) {
            view.setRequireExternalItems(true);
            view.setExternalState(net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.NONE);
            final int bindingAdapterPosition = getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.Pjwub
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFReferralContactWidgetVH.onPermissionGranted$lambda$15$lambda$14(this.njNibPNp, bindingAdapterPosition);
                    }
                });
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        SFRobotoTextView viewName = this.viewBinding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, this.customAction);
        this.viewBinding.viewName.setTextAlignment(5);
        this.viewBinding.subtitle.setTextAlignment(5);
        ViewGroup.LayoutParams layoutParams = this.viewBinding.subtitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(4);
        }
        this.viewBinding.subtitle.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.viewBinding.accRvThinBanner.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(16);
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = p497q7.LNd998w.osx7Pl0E(8);
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = p497q7.LNd998w.osx7Pl0E(8);
        }
        this.viewBinding.accRvThinBanner.setLayoutParams(marginLayoutParams2);
        float widgetCornerRadius = HomeRevampV3.getWidgetCornerRadius(this.customAction, p497q7.LNd998w.osx7Pl0E(5));
        ViewGroup.LayoutParams layoutParams3 = this.viewBinding.accessButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.leftMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.rightMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        this.viewBinding.accessButton.setLayoutParams(marginLayoutParams3);
        TextView textView = this.viewBinding.accessButton;
        SFPalette.TEXT text = SFPalette.TEXT.ACTIVATE_CTA_TEXT_COLOR;
        int i10 = R.color.sf_white;
        textView.setTextColor(resolveColorInVH(text, (String) null, i10));
        ViewGroup.LayoutParams layoutParams4 = this.viewBinding.accessButton.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams5 = layoutParams4 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams4 : null;
        if (layoutParams5 != null) {
            layoutParams5.zPJpxWz = -1;
        }
        if (layoutParams5 != null) {
            layoutParams5.q1ORKN = 0;
        }
        if (layoutParams5 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = p497q7.LNd998w.osx7Pl0E(10);
        }
        ViewGroup.LayoutParams layoutParams6 = this.viewBinding.ctaView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.topMargin = p497q7.LNd998w.osx7Pl0E(16);
        }
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.leftMargin = p497q7.LNd998w.osx7Pl0E(0);
        }
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.rightMargin = p497q7.LNd998w.osx7Pl0E(0);
        }
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.bottomMargin = p497q7.LNd998w.osx7Pl0E(0);
        }
        ViewGroup.LayoutParams layoutParams7 = this.viewBinding.ctaView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams8 = layoutParams7 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            layoutParams8.q1ORKN = 0;
        }
        if (layoutParams8 != null) {
            layoutParams8.egsKh = 1.0f;
        }
        this.viewBinding.ctaView.setLayoutParams(layoutParams8);
        this.viewBinding.dividerBottom.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, widgetCornerRadius, widgetCornerRadius, widgetCornerRadius, widgetCornerRadius});
        gradientDrawable.setColor(ColorStateList.valueOf(resolveColorInVH(SFPalette.BG.REFERRAL_VIEW_BG, (String) null, i10)));
        this.viewBinding.ctaView.setBackground(gradientDrawable);
        this.viewBinding.ctaView.setBackgroundTintList(null);
    }

    public final Boolean shimmerShown(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        SfReferralContactWidgetBinding sfReferralContactWidgetBinding = this.viewBinding;
        if (sfReferralContactWidgetBinding == null || sfReferralContactWidgetBinding.getRoot() == null || !(this.viewBinding.getRoot() instanceof ViewGroup) || !Intrinsics.areEqual(shimmerShown(view), Boolean.TRUE)) {
            return;
        }
        if (this.isShimmer == null) {
            this.isShimmer = LayoutInflater.from(getContext()).inflate(R.layout.sf_referral_contact_shimmer, (ViewGroup) null, false);
        } else {
            View root = this.viewBinding.getRoot();
            Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) root).removeView(this.isShimmer);
        }
        View view2 = this.isShimmer;
        ShimmerFrameLayout shimmerFrameLayout = view2 != null ? (ShimmerFrameLayout) view2.findViewById(R.id.shimmer_parent) : null;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.yxejkub();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(24.0f);
            SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
            int i10 = R.color.sf_white;
            gradientDrawable.setColor(ColorStateList.valueOf(resolveColorInVH(bg2, (String) null, i10)));
            View view3 = this.isShimmer;
            if (view3 != null && (viewFindViewById3 = view3.findViewById(R.id.shimmer_parent)) != null) {
                viewFindViewById3.setBackground(gradientDrawable);
            }
            View view4 = this.isShimmer;
            if (view4 != null && (viewFindViewById2 = view4.findViewById(R.id.shimmer_imageview)) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_FG_COLOR, i10, null, getmCustomAction()), false, 4, null)));
            }
            View view5 = this.isShimmer;
            if (view5 != null && (viewFindViewById = view5.findViewById(R.id.shimmer_parent)) != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_EBF2FB, null, getmCustomAction()), false, 4, null)));
            }
            View root2 = this.viewBinding.getRoot();
            Intrinsics.checkNotNull(root2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) root2).addView(this.isShimmer);
        }
        View view6 = this.isShimmer;
        ViewGroup.LayoutParams layoutParams = view6 != null ? view6.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = p497q7.LNd998w.osx7Pl0E(208);
        }
        View view7 = this.isShimmer;
        if (view7 != null) {
            view7.setLayoutParams(layoutParams);
        }
        View view8 = this.isShimmer;
        View viewFindViewById4 = view8 != null ? view8.findViewById(R.id.shimmer_parent) : null;
        float widgetCornerRadius = HomeRevampV3.getWidgetCornerRadius(this.customAction, p497q7.LNd998w.osx7Pl0E(24));
        Drawable background = viewFindViewById4 != null ? viewFindViewById4.getBackground() : null;
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(widgetCornerRadius);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        SfReferralContactWidgetBinding sfReferralContactWidgetBinding = this.viewBinding;
        if (sfReferralContactWidgetBinding == null || sfReferralContactWidgetBinding.getRoot() == null || !(this.viewBinding.getRoot() instanceof ViewGroup) || (view2 = this.isShimmer) == null) {
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout = view2 != null ? (ShimmerFrameLayout) view2.findViewById(R.id.shimmer_parent) : null;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.mTWLV();
            View root = this.viewBinding.getRoot();
            Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) root).removeView(this.isShimmer);
        }
    }

    private final void fireCustomPulseEvent(net.one97.storefront.modal.sfcommon.View view) {
        String title;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "refer_more_clicked");
        map.put("vertical_name", view.getVerticalName());
        map.put("view_id", view.getId());
        map.put("screenName", view.getGaKey());
        String storefrontId = view.getStorefrontId();
        if (storefrontId != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        Header header = view.getHeader();
        if (header == null || (title = header.getTitle()) == null) {
            title = "";
        }
        map.put("title", title);
        String userId = SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext());
        if (userId != null) {
            map.put(COsHXoE.QRBoTqi, userId);
        }
        if (!StringUtils.isEmpty(view.getAdRequestId())) {
            map.put("request_id", view.getAdRequestId());
        }
        map.put("name", view.getType());
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction)));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
    }
}
