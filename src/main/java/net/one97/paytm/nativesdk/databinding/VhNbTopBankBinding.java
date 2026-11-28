package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class VhNbTopBankBinding extends VI3TfJlk {
    public final View emptyName;
    public final FrameLayout flBgView;
    public final ImageView ivAppIcon;
    public final ImageView ivSelected;
    public final RelativeLayout llMainView;
    public final RelativeLayout topBanksContainer;
    public final TextView tvAppName;

    public VhNbTopBankBinding(Object obj, View view, int i10, View view2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView) {
        super(obj, view, i10);
        this.emptyName = view2;
        this.flBgView = frameLayout;
        this.ivAppIcon = imageView;
        this.ivSelected = imageView2;
        this.llMainView = relativeLayout;
        this.topBanksContainer = relativeLayout2;
        this.tvAppName = textView;
    }

    public static VhNbTopBankBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static VhNbTopBankBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static VhNbTopBankBinding bind(View view, Object obj) {
        return (VhNbTopBankBinding) VI3TfJlk.bind(obj, view, R.layout.vh_nb_top_bank);
    }

    @Deprecated
    public static VhNbTopBankBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (VhNbTopBankBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_nb_top_bank, viewGroup, z10, obj);
    }

    public static VhNbTopBankBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static VhNbTopBankBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VhNbTopBankBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.vh_nb_top_bank, null, false, obj);
    }
}
