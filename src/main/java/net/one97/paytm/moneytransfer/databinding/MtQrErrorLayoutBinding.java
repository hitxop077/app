package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import net.one97.paytm.pluginupi.common.widget.UpiPluginRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MtQrErrorLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final UpiPluginRoboTextView errorLedgerText1;
    public final UpiPluginRoboTextView errorLedgerText2;
    public final ImageView imgError;
    public final RelativeLayout lytError;

    public MtQrErrorLayoutBinding(Object obj, View view, int i10, UpiPluginRoboTextView upiPluginRoboTextView, UpiPluginRoboTextView upiPluginRoboTextView2, ImageView imageView, RelativeLayout relativeLayout) {
        super(obj, view, i10);
        this.errorLedgerText1 = upiPluginRoboTextView;
        this.errorLedgerText2 = upiPluginRoboTextView2;
        this.imgError = imageView;
        this.lytError = relativeLayout;
    }

    public static MtQrErrorLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MtQrErrorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MtQrErrorLayoutBinding bind(View view, Object obj) {
        return (MtQrErrorLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.mt_qr_error_layout);
    }

    @Deprecated
    public static MtQrErrorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MtQrErrorLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_qr_error_layout, viewGroup, z10, obj);
    }

    public static MtQrErrorLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MtQrErrorLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MtQrErrorLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.mt_qr_error_layout, null, false, obj);
    }
}
