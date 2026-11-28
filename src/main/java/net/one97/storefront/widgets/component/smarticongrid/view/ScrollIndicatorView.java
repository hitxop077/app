package net.one97.storefront.widgets.component.smarticongrid.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.databinding.LytScrollIndicatorBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ImageStateCallback;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0012\u001a\u00020\u00132&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\f\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/ScrollIndicatorView;", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "scrollBinding", "Lnet/one97/storefront/databinding/LytScrollIndicatorBinding;", "showWidget", "", "queryMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "setOnDismissListener", "dismissListener", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "dismissWidget", "Landroid/view/View;", "getViewPoint", "Landroid/graphics/Point;", "itemKey", "animateView", "setLabelVisibility", "flag", "", "updateWidget", SFMiYa.CST_WIDGET, "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollIndicatorView implements IStaticWidget {
    public static final int $stable = 8;
    private final FragmentActivity activity;
    private final IGAHandlerListener gaListener;
    private LytScrollIndicatorBinding scrollBinding;
    private final View view;

    public ScrollIndicatorView(FragmentActivity fragmentActivity, View view, IGAHandlerListener iGAHandlerListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.activity = fragmentActivity;
        this.view = view;
        this.gaListener = iGAHandlerListener;
        this.scrollBinding = fragmentActivity != null ? (LytScrollIndicatorBinding) androidx.databinding.W7Cnq5.oZ7qYn(fragmentActivity.getLayoutInflater(), R.layout.lyt_scroll_indicator, null, false) : null;
        showWidget(null);
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void animateView(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        SFBaseImageView sFBaseImageView;
        LytScrollIndicatorBinding lytScrollIndicatorBinding = this.scrollBinding;
        if (lytScrollIndicatorBinding == null || (sFBaseImageView = lytScrollIndicatorBinding.scrollIndicator) == null) {
            return;
        }
        sFBaseImageView.setVisibility(8);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final View getView() {
        return this.view;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public Point getViewPoint(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        return new Point(0, 0);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        final SFBaseImageView sFBaseImageView;
        List<Item> items;
        IGAHandlerListener iGAHandlerListener;
        List<Item> items2;
        LytScrollIndicatorBinding lytScrollIndicatorBinding = this.scrollBinding;
        if (lytScrollIndicatorBinding == null || (sFBaseImageView = lytScrollIndicatorBinding.scrollIndicator) == null) {
            return;
        }
        sFBaseImageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                ScrollIndicatorView.showWidget$lambda$2$lambda$1(view);
            }
        });
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(sFBaseImageView.getContext(), R.drawable.chevron_down_round_fill);
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(sFBaseImageView.getContext(), R.color.color_21C179);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E.setColorFilter(iELbhX59K, PorterDuff.Mode.SRC_IN);
        }
        Item item = null;
        Object orDefault = this.view.getItems().get(0).getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
        ImageUtility imageUtility = ImageUtility.getInstance();
        String str = this.view.getItems().get(0).getmImageUrl();
        Context context = sFBaseImageView.getContext();
        String verticalName = this.view.getVerticalName();
        final Item item2 = this.view.getItems().get(0);
        final String str2 = this.view.getItems().get(0).getmImageUrl();
        final CJRCommonNetworkCall.VerticalId networkVerticalID = this.view.getItems().get(0).getNetworkVerticalID();
        imageUtility.loadImageWithPlaceHolder(sFBaseImageView, str, 0, false, context, verticalName, drawableOsx7Pl0E, new ImageStateCallback<Drawable>(this, item2, str2, networkVerticalID) { // from class: net.one97.storefront.widgets.component.smarticongrid.view.ScrollIndicatorView$showWidget$1$2
            final /* synthetic */ ScrollIndicatorView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(item2, str2, networkVerticalID);
                Intrinsics.checkNotNull(item2);
            }

            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onError(Exception e10) {
                getImageUrl();
                super.onError(e10);
            }

            @Override // net.one97.storefront.utils.ImageStateCallback, net.one97.storefront.utils.PulseImageCallback, B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w imageDataSource) {
                SFBaseImageView sFBaseImageView2 = this.$this_apply;
                sFBaseImageView2.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(sFBaseImageView2.getContext(), R.drawable.circle_transparent));
                Drawable background = this.$this_apply.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    MetaLayout metaLayout = this.this$0.getView().getmMetaLayout();
                    gradientDrawable.setColor(SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, this.$this_apply.getContext(), R.color.sf_transparent));
                }
                super.onSuccess(drawable, imageDataSource);
                getImageUrl();
            }
        }, metaDetails);
        View view = this.view;
        if (view == null || (items = view.getItems()) == null || !(!items.isEmpty()) || (iGAHandlerListener = this.gaListener) == null) {
            return;
        }
        View view2 = this.view;
        if (view2 != null && (items2 = view2.getItems()) != null) {
            item = items2.get(0);
        }
        iGAHandlerListener.fireImpression(item, 0);
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void updateWidget(IStaticWidget widget) {
        showWidget(null);
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public android.view.View getView() {
        LytScrollIndicatorBinding lytScrollIndicatorBinding = this.scrollBinding;
        android.view.View root = lytScrollIndicatorBinding != null ? lytScrollIndicatorBinding.getRoot() : null;
        Intrinsics.checkNotNull(root);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWidget$lambda$2$lambda$1(android.view.View view) {
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void setLabelVisibility(boolean flag) {
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
