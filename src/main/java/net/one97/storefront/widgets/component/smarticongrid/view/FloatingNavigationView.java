package net.one97.storefront.widgets.component.smarticongrid.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;
import n61oxo9k.LksRT6;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.adapter.FloatingNavigationAdapter;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FloatingNavigationView implements IStaticWidget, LifeCycleModelListener {
    private static final String KEY_FLOATING_NAV_HIDE = "hide_on_scroll";
    private static final int MAX_SIZE = 5;
    private static final int POSITION_NOT_FOUND = -1;
    private static final int RADIUS_DP = 50;
    private Activity activity;
    private IGAHandlerListener listener;
    private View mView;
    private android.view.View navView;
    private CustomAction sfCustomAction;
    private boolean isSingleItem = false;
    private int defaultFloatingBGColor = R.color.sf_home_popup_ticker_bg;

    public FloatingNavigationView(FragmentActivity fragmentActivity, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        this.activity = fragmentActivity;
        this.mView = view;
        if (view != null && view.getItems() != null && this.mView.getItems().size() > 5) {
            View view2 = this.mView;
            view2.setItems(view2.getItems().subList(0, 5));
        }
        this.listener = iGAHandlerListener;
        this.sfCustomAction = customAction;
        getNavView();
    }

    public static /* synthetic */ void eszJ2B0a(Item item, AppCompatImageView appCompatImageView, android.view.View view) {
        item.getParentType();
        try {
            appCompatImageView.performClick();
        } catch (Exception e10) {
            LogUtils.e("FloatingNavigationView", "Error performing click on floating nav image", e10);
        }
    }

    private int findAnimationView(String str) {
        View view;
        if (str == null || (view = this.mView) == null) {
            return -1;
        }
        List<Item> items = view.getItems();
        for (int i10 = 0; i10 < items.size(); i10++) {
            if (str.equalsIgnoreCase(items.get(i10).getTag()) || str.equalsIgnoreCase(items.get(i10).getmName())) {
                return i10;
            }
        }
        return -1;
    }

    private int getItemMargin(View view) {
        int size = (view == null || view.getItems() == null) ? 0 : view.getItems().size();
        if (size > 1) {
            if (size == 2 || size == 3) {
                return 6;
            }
            if (size == 4) {
                return 2;
            }
        }
        return 0;
    }

    private void getNavView() {
        int itemMargin;
        int rVPadding;
        LayoutInflater layoutInflater = (LayoutInflater) this.activity.getSystemService("layout_inflater");
        View view = this.mView;
        if (view != null && view.getItems() != null && this.mView.getItems().size() == 1) {
            this.isSingleItem = true;
            this.defaultFloatingBGColor = R.color.sf_home_popup_ticker_bg;
            this.navView = layoutInflater.inflate(R.layout.item_floating_nav_single, (ViewGroup) null);
            final Item item = this.mView.getItems().get(0);
            setDataForSingleItem(this.navView, item, this.mView.getStorefrontUiType());
            final AppCompatImageView appCompatImageView = (AppCompatImageView) this.navView.findViewById(R.id.groupImageView);
            appCompatImageView.setOnClickListener(getClickListenerFloatingNavSingleItem(item));
            this.navView.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view2) {
                    FloatingNavigationView.eszJ2B0a(item, appCompatImageView, view2);
                }
            });
            setGaImpression(this.mView);
            SfAdsManager.INSTANCE.submitItemForSfOmSDK(appCompatImageView, item, this.sfCustomAction);
            return;
        }
        this.isSingleItem = false;
        android.view.View viewInflate = layoutInflater.inflate(R.layout.floating_nav_rv, (ViewGroup) null);
        this.navView = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.nav_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        B7egvu.iQPti(recyclerView, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationView.2
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(android.view.View view2, LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view2, lksRT6);
                lksRT6.k85yoboL("");
            }
        });
        if ("v2".equalsIgnoreCase(this.mView.getStorefrontUiType())) {
            itemMargin = 10;
            rVPadding = 10;
        } else {
            itemMargin = getItemMargin(this.mView);
            rVPadding = getRVPadding(this.mView);
        }
        if (itemMargin > 0) {
            recyclerView.addItemDecoration(new ItemMarginDecoration(p497q7.LNd998w.osx7Pl0E(itemMargin)));
        }
        if (rVPadding > 0) {
            recyclerView.setPadding(p497q7.LNd998w.osx7Pl0E(rVPadding), 0, p497q7.LNd998w.osx7Pl0E(rVPadding), 0);
        }
        Objects.toString(this.sfCustomAction);
        View view2 = this.mView;
        FloatingNavigationAdapter floatingNavigationAdapter = new FloatingNavigationAdapter(view2, this.listener, view2.mItems, this.sfCustomAction, this.navView);
        updateFloatingScannerItem(floatingNavigationAdapter);
        recyclerView.setBackground(getRVDrawable(recyclerView.getContext(), this.mView));
        recyclerView.setAdapter(floatingNavigationAdapter);
    }

    private Drawable getRVDrawable(Context context, View view) {
        int[] gradientColorArray;
        if (view == null) {
            return null;
        }
        int radius = getRadius();
        String str = "";
        String bgColorForNonRV = (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColorForNonRV())) ? "" : view.getmMetaLayout().getBgColorForNonRV();
        if (view.getmMetaLayout() != null && !TextUtils.isEmpty(view.getmMetaLayout().getmBoundaryColor())) {
            str = view.getmMetaLayout().getmBoundaryColor();
        }
        int parsedColor = SFSColorUtils.getParsedColor(bgColorForNonRV, context, this.defaultFloatingBGColor);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        if (widgetUtil.isBgGradientPresent(view) && (gradientColorArray = WidgetUtil.getGradientColorArray(view, context)) != null && gradientColorArray.length >= 2) {
            GradientDrawable gradientDrawable = new GradientDrawable(widgetUtil.getGradientOrientation(view.getmMetaLayout()), gradientColorArray);
            gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(radius));
            if (!TextUtils.isEmpty(str)) {
                gradientDrawable.setStroke(p497q7.LNd998w.osx7Pl0E(1), SFSColorUtils.getParsedColor(str, context, parsedColor));
            }
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(parsedColor);
        gradientDrawable2.setCornerRadius(p497q7.LNd998w.osx7Pl0E(radius));
        if (!TextUtils.isEmpty(str)) {
            gradientDrawable2.setStroke(p497q7.LNd998w.osx7Pl0E(1), SFSColorUtils.getParsedColor(str, context, parsedColor));
        }
        return gradientDrawable2;
    }

    private int getRVPadding(View view) {
        int size = (view == null || view.getItems() == null) ? 0 : view.getItems().size();
        if (size > 1) {
            if (size == 2 || size == 3) {
                return 18;
            }
            if (size == 4 || size == 5) {
                return 8;
            }
        }
        return 0;
    }

    private int getRadius() {
        return 50;
    }

    private boolean isSingleItem() {
        return this.isSingleItem;
    }

    private void setDataForSingleItem(android.view.View view, Item item, String str) {
        ImageView imageView = (ImageView) view.findViewById(R.id.groupImageView);
        android.view.View viewFindViewById = view.findViewById(R.id.dot);
        TextView textView = (TextView) view.findViewById(R.id.tvLabel);
        if (item.getUrlType().equalsIgnoreCase(SFMiYa.URL_TYPE_HOMEPAGE_SCAN)) {
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(27);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(13);
            view.findViewById(R.id.ll_container).setPadding(iOsx7Pl0E, iOsx7Pl0E2, iOsx7Pl0E, iOsx7Pl0E2);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = p497q7.LNd998w.osx7Pl0E(20);
            layoutParams.height = p497q7.LNd998w.osx7Pl0E(20);
            imageView.setLayoutParams(layoutParams);
            textView.setTextSize(1, 20.0f);
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setLineHeight(p497q7.LNd998w.osx7Pl0E(21));
            }
            textView.setMaxWidth(IntCompanionObject.MAX_VALUE);
            textView.setMaxLines(IntCompanionObject.MAX_VALUE);
        } else {
            int iOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(21);
            view.findViewById(R.id.ll_container).setPadding(iOsx7Pl0E3, iOsx7Pl0E3, iOsx7Pl0E3, iOsx7Pl0E3);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.width = p497q7.LNd998w.osx7Pl0E(24);
            layoutParams2.height = p497q7.LNd998w.osx7Pl0E(24);
            imageView.setLayoutParams(layoutParams2);
            textView.setTextSize(1, 14.0f);
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setLineHeight(p497q7.LNd998w.osx7Pl0E(14));
            }
            textView.setMaxWidth((int) textView.getContext().getResources().getDimension(R.dimen.dimen_120dp));
            textView.setMaxLines(1);
        }
        if ("v2".equals(str)) {
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
        } else {
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
        }
        if (item.getmTitle() == null || item.getmTitle().isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(item.getmTitle());
            textView.setVisibility(0);
        }
        if (item.getmImageUrl() != null && !com.paytm.network.MY3jR.eszJ2B0a(item.getmImageUrl())) {
            ImageUtility.getInstance().loadImageWithOutPlaceHolder(imageView, item.getmImageUrl(), false, this.activity, this.mView.getVerticalName(), (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null));
        }
        if (item.isNotificationActive()) {
            viewFindViewById.setVisibility(0);
        } else {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            if (item.getUrlType().equalsIgnoreCase(SFMiYa.URL_TYPE_HOMEPAGE_SCAN)) {
                layoutParams3.setMargins(p497q7.LNd998w.osx7Pl0E(8), 0, 0, 0);
            } else {
                layoutParams3.setMargins(p497q7.LNd998w.osx7Pl0E(6), 0, 0, 0);
            }
            textView.setLayoutParams(layoutParams3);
            viewFindViewById.setVisibility(8);
        }
        this.navView.setBackground(getRVDrawable(textView.getContext(), this.mView));
    }

    private void setGaImpression(View view) {
        Item item = view.mItems.get(0);
        if (this.listener != null) {
            item.setParentPosition(view.getGaData());
            item.setGaData(view.getGaData());
            this.listener.fireImpression(item, 0);
        } else {
            if (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null) {
                return;
            }
            GaHandler.getInstance().fireImpression(item, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDot(RecyclerView recyclerView, int i10) {
        if (!isSingleItem()) {
            Item item = (this.mView.getItems() == null || this.mView.getItems().size() <= i10) ? null : this.mView.getItems().get(i10);
            if (item == null || recyclerView == null || recyclerView.getAdapter() == null) {
                return;
            }
            item.setNotificationActive(true);
            recyclerView.getAdapter().notifyItemChanged(i10);
            return;
        }
        android.view.View viewFindViewById = this.navView.findViewById(R.id.dot);
        if (viewFindViewById != null) {
            TextView textView = (TextView) this.navView.findViewById(R.id.tvLabel);
            viewFindViewById.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, 0, 0);
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void animateView(String str) {
        final int iFindAnimationView = findAnimationView(str);
        if (iFindAnimationView == -1 || isSingleItem()) {
            return;
        }
        final RecyclerView recyclerView = (RecyclerView) this.navView.findViewById(R.id.nav_rv);
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindAnimationView);
        if (gMtmhHQFindViewHolderForAdapterPosition instanceof FabBaseVH) {
            ((FabBaseVH) gMtmhHQFindViewHolderForAdapterPosition).playAnimation(new Animation.AnimationListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    FloatingNavigationView.this.showDot(recyclerView, iFindAnimationView);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        this.navView.setVisibility(8);
    }

    public android.view.View.OnClickListener getClickListenerFloatingNavSingleItem(final Item item) {
        return new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationView.1
            @Override // android.view.View.OnClickListener
            public void onClick(android.view.View view) {
                item.getParentType();
                if (FloatingNavigationView.this.mView == null || FloatingNavigationView.this.mView.getItems() == null || FloatingNavigationView.this.mView.getItems().size() < 1) {
                    return;
                }
                DeeplLinkHandler.INSTANCE.handleDeepLink(FloatingNavigationView.this.mView.getItems().get(0), 0, FloatingNavigationView.this.listener, FloatingNavigationView.this.mView.getGaData(), CustomActionHelper.INSTANCE.getHostActivity(FloatingNavigationView.this.activity, null));
            }
        };
    }

    @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
    public RkdvoZ getLifeCycleOwner() {
        return (RkdvoZ) this.activity;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public android.view.View getView() {
        return this.navView;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public Point getViewPoint(String str) {
        int iFindAnimationView = findAnimationView(str);
        if (iFindAnimationView != -1) {
            if (isSingleItem()) {
                getViewPoint(this.navView);
            } else {
                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = ((RecyclerView) this.navView.findViewById(R.id.nav_rv)).findViewHolderForAdapterPosition(iFindAnimationView);
                if (gMtmhHQFindViewHolderForAdapterPosition instanceof FabBaseVH) {
                    return getViewPoint(((FabBaseVH) gMtmhHQFindViewHolderForAdapterPosition).getImageView());
                }
            }
        }
        return new Point(-1, -1);
    }

    public boolean isScrollingEnabled() {
        View view = this.mView;
        return (view == null || view.getProperties() == null || !KEY_FLOATING_NAV_HIDE.equalsIgnoreCase(this.mView.getProperties().getPosition())) ? false : true;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void setLabelVisibility(boolean z10) {
        TextView textView;
        if (!isSingleItem() || (textView = (TextView) this.navView.findViewById(R.id.tvLabel)) == null) {
            return;
        }
        if (z10) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> map) {
        this.navView.setVisibility(8);
    }

    public void updateFloatingScannerItem(FloatingNavigationAdapter floatingNavigationAdapter) {
        View view;
        if ("v2".equalsIgnoreCase(this.mView.getStorefrontUiType())) {
            this.defaultFloatingBGColor = R.color.white;
            ((ConstraintLayout) this.navView.findViewById(R.id.floatingNavContainer)).setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.activity, R.drawable.sf_floatingnav_v2_bg));
        }
        int iCeil = (int) Math.ceil(this.mView.mItems.size() / 2);
        ImageView imageView = (ImageView) this.navView.findViewById(R.id.f4077cb);
        String labelBgColor = "#012A72";
        String borderColor = "#0FC3DB";
        boolean z10 = false;
        for (int i10 = 0; i10 < this.mView.getItems().size(); i10++) {
            if (i10 == iCeil && this.mView.getItems().get(i10).getUrlType().equalsIgnoreCase(SFMiYa.URL_TYPE_HOMEPAGE_SCAN)) {
                Item.LayoutData layout = this.mView.getItems().get(i10).getLayout();
                if (layout != null) {
                    if (!TextUtils.isEmpty(layout.getBorderColor())) {
                        borderColor = layout.getBorderColor();
                    }
                    if (!TextUtils.isEmpty(layout.getLabelBgColor())) {
                        labelBgColor = layout.getLabelBgColor();
                    }
                }
                String str = labelBgColor;
                String str2 = borderColor;
                CustomAction customAction = this.sfCustomAction;
                ImageUtility.getInstance().loadImageWithOutCornerRadius(imageView, this.mView.getItems().get(i10).getmImageUrl(), false, this.activity, this.mView.getVerticalName(), epklhjf.MY3jR.aXYSYCVY(this.activity, R.drawable.sf_scan_qr), null, (customAction == null || customAction.getIsfContainerDataProvider() == null || this.sfCustomAction.getIsfContainerDataProvider().getMetaDetails() == null) ? null : this.sfCustomAction.getIsfContainerDataProvider().getMetaDetails());
                if (floatingNavigationAdapter != null) {
                    floatingNavigationAdapter.setScanImageView(imageView);
                }
                z10 = true;
                labelBgColor = str;
                borderColor = str2;
            }
        }
        if (!z10 || !"v2".equalsIgnoreCase(this.mView.getStorefrontUiType()) || (view = this.mView) == null || view.getItems() == null || (this.mView.getItems().size() != 3 && this.mView.getItems().size() != 5)) {
            this.navView.findViewById(R.id.floating_qr).setVisibility(8);
            return;
        }
        android.view.View view2 = this.navView;
        int i11 = R.id.floating_qr;
        view2.findViewById(i11).setVisibility(0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        Activity activity = this.activity;
        gradientDrawable.setColor(SFSColorUtils.getParsedColor(labelBgColor, activity, activity.getResources().getColor(R.color.color_012A72)));
        Activity activity2 = this.activity;
        gradientDrawable.setStroke(2, SFSColorUtils.getParsedColor(borderColor, activity2, activity2.getResources().getColor(R.color.color_0FC3DB)));
        this.navView.findViewById(i11).setBackground(gradientDrawable);
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void updateWidget(IStaticWidget iStaticWidget) {
        if (iStaticWidget instanceof FloatingNavigationView) {
            FloatingNavigationView floatingNavigationView = (FloatingNavigationView) iStaticWidget;
            this.mView = floatingNavigationView.mView;
            if (isSingleItem() != floatingNavigationView.isSingleItem()) {
                ViewGroup viewGroup = (ViewGroup) getView().getParent();
                if (viewGroup == null) {
                    getNavView();
                    return;
                }
                int iIndexOfChild = viewGroup.indexOfChild(getView());
                getNavView();
                viewGroup.addView(getView());
                viewGroup.removeViewAt(iIndexOfChild);
                return;
            }
            if (isSingleItem()) {
                setDataForSingleItem(getView(), this.mView.getItems().get(0), this.mView.getStorefrontUiType());
                return;
            }
            RecyclerView recyclerView = (RecyclerView) this.navView.findViewById(R.id.nav_rv);
            if (recyclerView.getAdapter() instanceof FloatingNavigationAdapter) {
                FloatingNavigationAdapter floatingNavigationAdapter = (FloatingNavigationAdapter) recyclerView.getAdapter();
                View view = this.mView;
                floatingNavigationAdapter.updateItems(view, view.mItems);
            }
            recyclerView.setBackground(getRVDrawable(recyclerView.getContext(), this.mView));
            updateFloatingScannerItem(null);
        }
    }

    private Point getViewPoint(android.view.View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
