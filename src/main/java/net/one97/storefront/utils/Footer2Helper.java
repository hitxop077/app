package net.one97.storefront.utils;

import android.content.Context;
import android.view.ViewStub;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartIconTickerComposeManager;
import net.one97.storefront.widgets.callback.CustomAction;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015JJ\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020#JR\u0010$\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020#J:\u0010&\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/storefront/utils/Footer2Helper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "findSubViewByType", "Lnet/one97/storefront/modal/sfcommon/View;", "parentView", "type", "inflateFooter2Stub", "Landroidx/compose/ui/platform/ComposeView;", "viewStub", "Landroid/view/ViewStub;", "setupFooter2Content", "", "composeView", "baseVh", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "tickerSubView", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "updateFooter2Constraint4xn", "footer2View", "parent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "rv1Visible", "", "rv1View", "Landroid/view/View;", "rv2Visible", "rv2View", "fallbackAnchorId", "", "updateFooter2ConstraintCarousel", "glBottomId", "restoreCarouselPrimaryFooterBottomToGlBottom", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Footer2Helper {
    public static final int $stable = 0;
    public static final Footer2Helper INSTANCE = new Footer2Helper();
    private static final String TAG = "Footer2Helper";

    private Footer2Helper() {
    }

    public final View findSubViewByType(View parentView, String type) {
        ArrayList<View> subViews;
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = null;
        if (parentView == null || (subViews = parentView.getSubViews()) == null) {
            return null;
        }
        for (Object obj2 : subViews) {
            if (Intrinsics.areEqual(type, ((View) obj2).getType())) {
                obj = obj2;
                break;
            }
        }
        return (View) obj;
    }

    public final ComposeView inflateFooter2Stub(ViewStub viewStub) {
        if (viewStub == null) {
            return null;
        }
        try {
            viewStub.setLayoutResource(R.layout.footer_compose_view);
            android.view.View viewInflate = viewStub.inflate();
            ComposeView composeView = viewInflate instanceof ComposeView ? (ComposeView) viewInflate : null;
            if (composeView != null) {
                composeView.setId(R.id.footer2_compose_view);
            }
            return composeView;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void restoreCarouselPrimaryFooterBottomToGlBottom(ConstraintLayout parent, int glBottomId, boolean rv1Visible, android.view.View rv1View, boolean rv2Visible, android.view.View rv2View) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(parent);
        if (rv2Visible && rv2View != null) {
            rfq3aa8.oyaOvpOs(rv2View.getId(), 4, glBottomId, 4, 0);
        } else if (rv1Visible && rv1View != null) {
            rfq3aa8.oyaOvpOs(rv1View.getId(), 4, glBottomId, 4, 0);
        }
        rfq3aa8.rjljd6i(parent);
    }

    public final void setupFooter2Content(ComposeView composeView, ClickableRVChildViewHolder baseVh, View tickerSubView, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(baseVh, "baseVh");
        Intrinsics.checkNotNullParameter(tickerSubView, "tickerSubView");
        composeView.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(tickerSubView.getItems());
        new SmartIconTickerComposeManager(baseVh, tickerSubView, arrayList).setupComposeView(composeView, customAction);
    }

    public final void updateFooter2Constraint4xn(ComposeView footer2View, ConstraintLayout parent, Context context, boolean rv1Visible, android.view.View rv1View, boolean rv2Visible, android.view.View rv2View, int fallbackAnchorId) {
        Intrinsics.checkNotNullParameter(footer2View, "footer2View");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        int id2 = footer2View.getId();
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(parent);
        if (rv2Visible && rv2View != null) {
            fallbackAnchorId = rv2View.getId();
        } else if (rv1Visible && rv1View != null) {
            fallbackAnchorId = rv1View.getId();
        }
        int i10 = fallbackAnchorId;
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(16.0f, context);
        rfq3aa8.uYRSwDm(id2, 3);
        rfq3aa8.uYRSwDm(id2, 4);
        rfq3aa8.oyaOvpOs(id2, 3, i10, 4, iConvertDpToPixel);
        rfq3aa8.oyaOvpOs(id2, 4, 0, 4, 0);
        rfq3aa8.rjljd6i(parent);
    }

    public final void updateFooter2ConstraintCarousel(ComposeView footer2View, ConstraintLayout parent, Context context, boolean rv1Visible, android.view.View rv1View, boolean rv2Visible, android.view.View rv2View, int fallbackAnchorId, int glBottomId) {
        Intrinsics.checkNotNullParameter(footer2View, "footer2View");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        int id2 = footer2View.getId();
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(parent);
        if (rv2Visible && rv2View != null) {
            rfq3aa8.uYRSwDm(rv2View.getId(), 4);
            fallbackAnchorId = rv2View.getId();
        } else if (rv1Visible && rv1View != null) {
            rfq3aa8.uYRSwDm(rv1View.getId(), 4);
            fallbackAnchorId = rv1View.getId();
        }
        int i10 = fallbackAnchorId;
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(16.0f, context);
        rfq3aa8.uYRSwDm(id2, 3);
        rfq3aa8.uYRSwDm(id2, 4);
        rfq3aa8.oyaOvpOs(id2, 3, i10, 4, iConvertDpToPixel);
        rfq3aa8.rtsRj(id2, 4, glBottomId, 4);
        rfq3aa8.rjljd6i(parent);
    }
}
