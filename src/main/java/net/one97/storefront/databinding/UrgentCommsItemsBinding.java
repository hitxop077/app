package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.UrgentCommsItemVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class UrgentCommsItemsBinding extends VI3TfJlk {
    public final TextView cta1Tv;
    public final TextView cta2Tv;
    public final Guideline glStart;
    public final SFBaseImageView iconIv;
    public final SFBaseImageView ivThreeOption;
    protected UrgentCommsItemVH mHandler;
    protected Item mItem;
    public final TextView nameTv;
    public final TextView titleTv;
    public final ConstraintLayout urgentCommsCl;

    public UrgentCommsItemsBinding(Object obj, View view, int i10, TextView textView, TextView textView2, Guideline guideline, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.cta1Tv = textView;
        this.cta2Tv = textView2;
        this.glStart = guideline;
        this.iconIv = sFBaseImageView;
        this.ivThreeOption = sFBaseImageView2;
        this.nameTv = textView3;
        this.titleTv = textView4;
        this.urgentCommsCl = constraintLayout;
    }

    public static UrgentCommsItemsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UrgentCommsItemsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public UrgentCommsItemVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setHandler(UrgentCommsItemVH urgentCommsItemVH);

    public abstract void setItem(Item item);

    @Deprecated
    public static UrgentCommsItemsBinding bind(View view, Object obj) {
        return (UrgentCommsItemsBinding) VI3TfJlk.bind(obj, view, R.layout.urgent_comms_items);
    }

    @Deprecated
    public static UrgentCommsItemsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UrgentCommsItemsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.urgent_comms_items, viewGroup, z10, obj);
    }

    public static UrgentCommsItemsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UrgentCommsItemsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UrgentCommsItemsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.urgent_comms_items, null, false, obj);
    }
}
