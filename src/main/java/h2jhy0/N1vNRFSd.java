package h2jhy0;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.biometric.BiometricViewModel;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends androidx.fragment.app.VVpVRy {
    public ImageView fdmP9GD;
    public BiometricViewModel gmzPK;
    public final Handler njNibPNp = new Handler(Looper.getMainLooper());
    public final Runnable vo5p9AUA = new MY3jR();
    public TextView vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            N1vNRFSd.this.gmzPK.aJzbOa5L(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements RNKsLmd {
        public LNd998w() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            n1vNRFSd.njNibPNp.removeCallbacks(n1vNRFSd.vo5p9AUA);
            N1vNRFSd.this.zECWbFJ(charSequence);
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.this;
            n1vNRFSd2.njNibPNp.postDelayed(n1vNRFSd2.vo5p9AUA, 2000L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.wPmIc();
        }
    }

    /* JADX INFO: renamed from: h2jhy0.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1391N1vNRFSd {
        public static void eszJ2B0a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            n1vNRFSd.njNibPNp.removeCallbacks(n1vNRFSd.vo5p9AUA);
            N1vNRFSd.this.oXxpXY(num.intValue());
            N1vNRFSd.this.oBgel(num.intValue());
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.this;
            n1vNRFSd2.njNibPNp.postDelayed(n1vNRFSd2.vo5p9AUA, 2000L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public static int eszJ2B0a() {
            return HicDZW.colorError;
        }
    }

    private void fNlKEW8() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) new KpPYc30(activity).eszJ2B0a(BiometricViewModel.class);
        this.gmzPK = biometricViewModel;
        biometricViewModel.t6NhO2().observe(this, new RFQ3AA8());
        this.gmzPK.p5ixf7A().observe(this, new LNd998w());
    }

    public static N1vNRFSd lF33E() {
        return new N1vNRFSd();
    }

    public final boolean dxmdhl6(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    public final Drawable k1LND7E1(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = Lx1jI.fingerprint_dialog_fp_icon;
        } else if (i10 == 1 && i11 == 2) {
            i12 = Lx1jI.fingerprint_dialog_error;
        } else if (i10 == 2 && i11 == 1) {
            i12 = Lx1jI.fingerprint_dialog_fp_icon;
        } else {
            if (i10 != 1 || i11 != 3) {
                return null;
            }
            i12 = Lx1jI.fingerprint_dialog_fp_icon;
        }
        return fc6oya3h.RFQ3AA8.osx7Pl0E(context, i12);
    }

    public final int mEx3H(int i10) {
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (context == null || activity == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public void oBgel(int i10) {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.zYD7SXW6 : this.xINpNt2d);
        }
    }

    public void oXxpXY(int i10) {
        int iPYrsb;
        Drawable drawableK1LND7E1;
        if (this.fdmP9GD == null || (drawableK1LND7E1 = k1LND7E1((iPYrsb = this.gmzPK.pYrsb()), i10)) == null) {
            return;
        }
        this.fdmP9GD.setImageDrawable(drawableK1LND7E1);
        if (dxmdhl6(iPYrsb, i10)) {
            C1391N1vNRFSd.eszJ2B0a(drawableK1LND7E1);
        }
        this.gmzPK.ahxwvx7(i10);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.gmzPK.o8XBpFs(true);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fNlKEW8();
        if (Build.VERSION.SDK_INT >= 26) {
            this.zYD7SXW6 = mEx3H(XbU7b.eszJ2B0a());
        } else {
            Context context = getContext();
            this.zYD7SXW6 = context != null ? fc6oya3h.RFQ3AA8.eLbhX59K(context, JQAVH.biometric_error_color) : 0;
        }
        this.xINpNt2d = mEx3H(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(requireContext());
        mY3jR.setTitle(this.gmzPK.zY0gbzI());
        View viewInflate = LayoutInflater.from(mY3jR.getContext()).inflate(VVpVRy.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(Bv3FS.fingerprint_subtitle);
        if (textView != null) {
            CharSequence charSequenceKHUok5hr = this.gmzPK.kHUok5hr();
            if (TextUtils.isEmpty(charSequenceKHUok5hr)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceKHUok5hr);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(Bv3FS.fingerprint_description);
        if (textView2 != null) {
            CharSequence charSequenceHk3cm = this.gmzPK.hk3cm();
            if (TextUtils.isEmpty(charSequenceHk3cm)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceHk3cm);
            }
        }
        this.fdmP9GD = (ImageView) viewInflate.findViewById(Bv3FS.fingerprint_icon);
        this.vskcqLTQ = (TextView) viewInflate.findViewById(Bv3FS.fingerprint_error);
        mY3jR.dUI84(androidx.biometric.AAnYcst.eLbhX59K(this.gmzPK.hdY4U1I()) ? getString(SFMiYa.confirm_device_credential_password) : this.gmzPK.mO2eijT(), new AAnYcst());
        mY3jR.setView(viewInflate);
        androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
        aAnYcstCreate.setCanceledOnTouchOutside(false);
        return aAnYcstCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.njNibPNp.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.gmzPK.ahxwvx7(0);
        this.gmzPK.mnnFu(1);
        this.gmzPK.jcL6PiUV(getString(SFMiYa.fingerprint_dialog_touch_sensor));
    }

    public void wPmIc() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.gmzPK.mnnFu(1);
        this.gmzPK.jcL6PiUV(context.getString(SFMiYa.fingerprint_dialog_touch_sensor));
    }

    public void zECWbFJ(CharSequence charSequence) {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
