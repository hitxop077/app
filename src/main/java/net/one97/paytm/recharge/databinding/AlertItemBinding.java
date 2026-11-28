package net.one97.paytm.recharge.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.model.utility.CJRRichMessage;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AlertItemBinding extends VI3TfJlk {
    public final TextView desc;
    public final ImageView infoImage;
    protected CJRRichMessage mItem;
    public final ConstraintLayout parent;
    public final TextView subHeading;

    public AlertItemBinding(Object obj, View view, int i10, TextView textView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView2) {
        super(obj, view, i10);
        this.desc = textView;
        this.infoImage = imageView;
        this.parent = constraintLayout;
        this.subHeading = textView2;
    }

    public static AlertItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static AlertItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CJRRichMessage getItem() {
        return this.mItem;
    }

    public abstract void setItem(CJRRichMessage cJRRichMessage);

    @Deprecated
    public static AlertItemBinding bind(View view, Object obj) {
        return (AlertItemBinding) VI3TfJlk.bind(obj, view, SFMiYa.alert_item);
    }

    @Deprecated
    public static AlertItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AlertItemBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.alert_item, viewGroup, z10, obj);
    }

    public static AlertItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static AlertItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AlertItemBinding) VI3TfJlk.inflateInternal(layoutInflater, SFMiYa.alert_item, null, false, obj);
    }
}
