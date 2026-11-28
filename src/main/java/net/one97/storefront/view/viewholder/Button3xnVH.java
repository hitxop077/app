package net.one97.storefront.view.viewholder;

import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.LayoutButton3xnRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.Button3xnAdapter;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/Button3xnVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LayoutButton3xnRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storeFrontUiType", "", "<init>", "(Lnet/one97/storefront/databinding/LayoutButton3xnRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "spanCount", "", "adapter", "Lnet/one97/storefront/view/adapter/Button3xnAdapter;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "setBGColor", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Button3xnVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final Button3xnAdapter adapter;
    private final LayoutButton3xnRvBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final RecyclerView recyclerView;
    private final int spanCount;
    private final String storeFrontUiType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Button3xnVH(LayoutButton3xnRvBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storeFrontUiType) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(storeFrontUiType, "storeFrontUiType");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.storeFrontUiType = storeFrontUiType;
        this.spanCount = 3;
        Button3xnAdapter button3xnAdapter = new Button3xnAdapter(null, iGAHandlerListener, customAction, null, "");
        this.adapter = button3xnAdapter;
        RecyclerView accRvThinBanner = binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        this.recyclerView = accRvThinBanner;
        accRvThinBanner.setLayoutManager(new GridLayoutManager(binding.accClRoot.getContext(), 3));
        accRvThinBanner.addItemDecoration(new ItemMarginDecoration(3, p497q7.LNd998w.osx7Pl0E(12)));
        accRvThinBanner.setHasFixedSize(true);
        accRvThinBanner.setAdapter(button3xnAdapter);
    }

    private final void setBGColor(View view) {
        if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            return;
        }
        this.binding.accClRoot.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), getContext(), WidgetUtil.INSTANCE.getDefaultBGColor()));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (view != null) {
            setBGColor(view);
            this.adapter.setItems(view, view.mItems);
            setGAData(view.getGaData());
            this.binding.setVariable(BR.view, view);
            this.binding.executePendingBindings();
            if (!StringsKt.equals("v2", this.storeFrontUiType, true)) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                LinearLayout headerContainer = this.binding.headerContainer;
                Intrinsics.checkNotNullExpressionValue(headerContainer, "headerContainer");
                widgetUtil.setWidgetContainerPadding(headerContainer, 0.0f, 0.0f, 0.0f, 0.0f);
                RecyclerView accRvThinBanner = this.binding.accRvThinBanner;
                Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
                WidgetUtil.setWidgetContainerPadding$default(widgetUtil, accRvThinBanner, 0.0f, 0.0f, 0.0f, p497q7.LNd998w.osx7Pl0E(8), 14, null);
                ViewGroup.LayoutParams layoutParams = this.binding.headerContainer.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) widgetUtil.getWTopBottomMarginV2();
                this.binding.headerContainer.setLayoutParams(layoutParams2);
                return;
            }
            String headerBgColor = (view.getmMetaLayout() == null || view.getmMetaLayout().getHeaderBgColor() == null || TextUtils.isEmpty(view.getmMetaLayout().getHeaderBgColor())) ? null : view.getmMetaLayout().getHeaderBgColor();
            ViewGroup.LayoutParams layoutParams3 = this.binding.glStart.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
            layoutParams4.eszJ2B0a = (int) widgetUtil2.getWLeftRightMarginV2();
            this.binding.glStart.setLayoutParams(layoutParams4);
            ViewGroup.LayoutParams layoutParams5 = this.binding.glEnd.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            layoutParams6.aXYSYCVY = (int) widgetUtil2.getWLeftRightMarginV2();
            this.binding.glEnd.setLayoutParams(layoutParams6);
            RecyclerView accRvThinBanner2 = this.binding.accRvThinBanner;
            Intrinsics.checkNotNullExpressionValue(accRvThinBanner2, "accRvThinBanner");
            WidgetUtil.setWidgetContainerPadding$default(widgetUtil2, accRvThinBanner2, 0.0f, widgetUtil2.getWTopBottomMarginV2(), 0.0f, widgetUtil2.getWTopBottomMarginV2(), 10, null);
            ViewGroup.LayoutParams layoutParams7 = this.binding.verticalSpaceBetweenTitleAndRv.getLayoutParams();
            layoutParams7.height = (int) widgetUtil2.getWTopBottomMarginV2();
            this.binding.verticalSpaceBetweenTitleAndRv.setLayoutParams(layoutParams7);
            SFRobotoTextView title = this.binding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            widgetUtil2.updateWidgetTitleAsV2(title, true);
            this.binding.title.setTextSize(1, 12.0f);
            this.binding.title.setAllCaps(true);
            this.binding.headerContainer.setBackgroundTintList(ColorStateList.valueOf(SFSColorUtils.getParsedColor(headerBgColor, getContext(), R.color.transparent)));
            ViewGroup.LayoutParams layoutParams8 = this.binding.headerContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
            ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = (int) widgetUtil2.getWTopBottomMarginV2();
            this.binding.headerContainer.setLayoutParams(layoutParams9);
        }
    }
}
