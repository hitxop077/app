package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.utils.PopupUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfCustomDialogBinding extends VI3TfJlk {
    protected PopupUtils.DialogDataModel mDialogDataModel;
    public final TextView txvCancel;
    public final TextView txvContent;
    public final TextView txvOk;
    public final TextView txvTitle;

    public SfCustomDialogBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.txvCancel = textView;
        this.txvContent = textView2;
        this.txvOk = textView3;
        this.txvTitle = textView4;
    }

    public static SfCustomDialogBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfCustomDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public PopupUtils.DialogDataModel getDialogDataModel() {
        return this.mDialogDataModel;
    }

    public abstract void setDialogDataModel(PopupUtils.DialogDataModel dialogDataModel);

    @Deprecated
    public static SfCustomDialogBinding bind(View view, Object obj) {
        return (SfCustomDialogBinding) VI3TfJlk.bind(obj, view, R.layout.sf_custom_dialog);
    }

    @Deprecated
    public static SfCustomDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfCustomDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_custom_dialog, viewGroup, z10, obj);
    }

    public static SfCustomDialogBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfCustomDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfCustomDialogBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_custom_dialog, null, false, obj);
    }
}
