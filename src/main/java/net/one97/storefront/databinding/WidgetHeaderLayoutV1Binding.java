package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class WidgetHeaderLayoutV1Binding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final TextView clearText;
    public final Guideline glStart;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final TextView titleText;
    public final SFBaseImageView viewTabImage;

    public WidgetHeaderLayoutV1Binding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, TextView textView, Guideline guideline, TextView textView2, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.clearText = textView;
        this.glStart = guideline;
        this.titleText = textView2;
        this.viewTabImage = sFBaseImageView;
    }

    public static WidgetHeaderLayoutV1Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WidgetHeaderLayoutV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static WidgetHeaderLayoutV1Binding bind(android.view.View view, Object obj) {
        return (WidgetHeaderLayoutV1Binding) VI3TfJlk.bind(obj, view, R.layout.widget_header_layout_v1);
    }

    @Deprecated
    public static WidgetHeaderLayoutV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WidgetHeaderLayoutV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.widget_header_layout_v1, viewGroup, z10, obj);
    }

    public static WidgetHeaderLayoutV1Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WidgetHeaderLayoutV1Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WidgetHeaderLayoutV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.widget_header_layout_v1, null, false, obj);
    }
}
