package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class TransferToBankAccEmptyItemViewBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView emptyImageView;

    public TransferToBankAccEmptyItemViewBinding(Object obj, View view, int i10, ImageView imageView) {
        super(obj, view, i10);
        this.emptyImageView = imageView;
    }

    public static TransferToBankAccEmptyItemViewBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TransferToBankAccEmptyItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static TransferToBankAccEmptyItemViewBinding bind(View view, Object obj) {
        return (TransferToBankAccEmptyItemViewBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.transfer_to_bank_acc_empty_item_view);
    }

    @Deprecated
    public static TransferToBankAccEmptyItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TransferToBankAccEmptyItemViewBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.transfer_to_bank_acc_empty_item_view, viewGroup, z10, obj);
    }

    public static TransferToBankAccEmptyItemViewBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TransferToBankAccEmptyItemViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TransferToBankAccEmptyItemViewBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.transfer_to_bank_acc_empty_item_view, null, false, obj);
    }
}
