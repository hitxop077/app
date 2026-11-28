package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemComboReminderChildBinding extends VI3TfJlk {
    public final ConstraintLayout clFirst;
    public final SFBaseImageView imageViewEnd;
    public final SFBaseImageView imageViewTop;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem;
    protected Integer mPosition;
    protected View mView;
    public final TextView textViewSingleLine;
    public final TextView textViewSubTitle;
    public final TextView textViewTwoLines;

    public ItemComboReminderChildBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.clFirst = constraintLayout;
        this.imageViewEnd = sFBaseImageView;
        this.imageViewTop = sFBaseImageView2;
        this.textViewSingleLine = textView;
        this.textViewSubTitle = textView2;
        this.textViewTwoLines = textView3;
    }

    public static ItemComboReminderChildBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemComboReminderChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    public abstract void setView(View view);

    @Deprecated
    public static ItemComboReminderChildBinding bind(android.view.View view, Object obj) {
        return (ItemComboReminderChildBinding) VI3TfJlk.bind(obj, view, R.layout.item_combo_reminder_child);
    }

    @Deprecated
    public static ItemComboReminderChildBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemComboReminderChildBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_combo_reminder_child, viewGroup, z10, obj);
    }

    public static ItemComboReminderChildBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemComboReminderChildBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemComboReminderChildBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_combo_reminder_child, null, false, obj);
    }
}
