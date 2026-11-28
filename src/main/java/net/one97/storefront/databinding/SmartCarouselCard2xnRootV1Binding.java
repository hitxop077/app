package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SmartCarouselCard2xnRootV1Binding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final ComposeView smartCarouselCard2xnComposeView;

    public SmartCarouselCard2xnRootV1Binding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, ComposeView composeView) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.smartCarouselCard2xnComposeView = composeView;
    }

    public static SmartCarouselCard2xnRootV1Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SmartCarouselCard2xnRootV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static SmartCarouselCard2xnRootV1Binding bind(android.view.View view, Object obj) {
        return (SmartCarouselCard2xnRootV1Binding) VI3TfJlk.bind(obj, view, R.layout.smart_carousel_card_2xn_root_v1);
    }

    @Deprecated
    public static SmartCarouselCard2xnRootV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SmartCarouselCard2xnRootV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_carousel_card_2xn_root_v1, viewGroup, z10, obj);
    }

    public static SmartCarouselCard2xnRootV1Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SmartCarouselCard2xnRootV1Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SmartCarouselCard2xnRootV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_carousel_card_2xn_root_v1, null, false, obj);
    }
}
