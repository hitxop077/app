package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytComboTableReminderBinding extends VI3TfJlk {
    public final RelativeLayout comboTableReminderParent;
    public final SFBaseImageView imageView;
    protected CustomAction mCustomAction;
    protected ComboTableVH mHandler;
    protected Item mItem;
    protected Integer mPosition;
    public final TextView reminderSubtitle;
    public final SFBaseImageView reminderTick;
    public final TextView reminderTitle;

    public LytComboTableReminderBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, SFBaseImageView sFBaseImageView, TextView textView, SFBaseImageView sFBaseImageView2, TextView textView2) {
        super(obj, view, i10);
        this.comboTableReminderParent = relativeLayout;
        this.imageView = sFBaseImageView;
        this.reminderSubtitle = textView;
        this.reminderTick = sFBaseImageView2;
        this.reminderTitle = textView2;
    }

    public static LytComboTableReminderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytComboTableReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ComboTableVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ComboTableVH comboTableVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static LytComboTableReminderBinding bind(View view, Object obj) {
        return (LytComboTableReminderBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_combo_table_reminder);
    }

    @Deprecated
    public static LytComboTableReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytComboTableReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_reminder, viewGroup, z10, obj);
    }

    public static LytComboTableReminderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytComboTableReminderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytComboTableReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_combo_table_reminder, null, false, obj);
    }
}
