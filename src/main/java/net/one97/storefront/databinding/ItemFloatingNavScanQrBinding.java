package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemFloatingNavScanQrBinding extends VI3TfJlk {
    public final ConstraintLayout heroItem;
    protected FabBaseVH mHandler;
    protected Item mItem;
    protected Integer mPosition;

    public ItemFloatingNavScanQrBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.heroItem = constraintLayout;
    }

    public static ItemFloatingNavScanQrBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFloatingNavScanQrBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public FabBaseVH getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setHandler(FabBaseVH fabBaseVH);

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static ItemFloatingNavScanQrBinding bind(View view, Object obj) {
        return (ItemFloatingNavScanQrBinding) VI3TfJlk.bind(obj, view, R.layout.item_floating_nav_scan_qr);
    }

    @Deprecated
    public static ItemFloatingNavScanQrBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFloatingNavScanQrBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_scan_qr, viewGroup, z10, obj);
    }

    public static ItemFloatingNavScanQrBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFloatingNavScanQrBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFloatingNavScanQrBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_floating_nav_scan_qr, null, false, obj);
    }
}
