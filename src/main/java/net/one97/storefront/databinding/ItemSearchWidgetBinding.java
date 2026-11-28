package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFItemVHWithoutRV;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSearchWidgetBinding extends VI3TfJlk {
    public final SFBaseImageView image;
    protected CustomAction mCustomAction;
    protected SFItemVHWithoutRV mHandler;
    protected Integer mPosition;
    protected View mView;
    public final TextView subtitle;
    public final TextView title;

    public ItemSearchWidgetBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.image = sFBaseImageView;
        this.subtitle = textView;
        this.title = textView2;
    }

    public static ItemSearchWidgetBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSearchWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SFItemVHWithoutRV getHandler() {
        return this.mHandler;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemVHWithoutRV sFItemVHWithoutRV);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static ItemSearchWidgetBinding bind(android.view.View view, Object obj) {
        return (ItemSearchWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.item_search_widget);
    }

    @Deprecated
    public static ItemSearchWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSearchWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_search_widget, viewGroup, z10, obj);
    }

    public static ItemSearchWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSearchWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSearchWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_search_widget, null, false, obj);
    }
}
