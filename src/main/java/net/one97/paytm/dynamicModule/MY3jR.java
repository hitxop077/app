package net.one97.paytm.dynamicModule;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import net.one97.paytm.R;
import net.one97.paytm.dynamicModule.RFQ3AA8;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR extends W7Cnq5 {
    public static String fdmP9GD = "errorcode";
    public static String pz7TsV = "exception";
    public static String vskcqLTQ = "modulename";
    public static String xINpNt2d = "errortype";
    public TextView gmzPK;
    public TextView njNibPNp;
    public TextView vo5p9AUA;
    public ImageView zYD7SXW6;

    public static MY3jR tGEOvI2(String str, String str2, int i10, String str3) {
        MY3jR mY3jR = new MY3jR();
        Bundle bundle = new Bundle();
        bundle.putString(xINpNt2d, str);
        bundle.putInt(fdmP9GD, i10);
        bundle.putString(vskcqLTQ, str2);
        bundle.putString(pz7TsV, str3);
        mY3jR.setArguments(bundle);
        return mY3jR;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.DdBottomSheetDialogTheme;
    }

    public final /* synthetic */ void lambda$onViewCreated$1(View view) {
        RFQ3AA8.jAM6dcNA().f4bPf(view.getContext(), getArguments().getString(vskcqLTQ), getArguments().getInt(fdmP9GD), getArguments().getString(pz7TsV));
        dismiss();
    }

    public final /* synthetic */ void oBgel(View view) {
        RFQ3AA8.jAM6dcNA().fk0tr(view.getContext());
        dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dynamic_error_layout, viewGroup, false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0149  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.njNibPNp = (TextView) view.findViewById(R.id.action_label);
        this.vo5p9AUA = (TextView) view.findViewById(R.id.tv_info);
        this.gmzPK = (TextView) view.findViewById(R.id.tv_header);
        this.zYD7SXW6 = (ImageView) view.findViewById(R.id.close);
        if (getArguments() != null && getArguments().getString(xINpNt2d) != null && getArguments().getString(xINpNt2d).equalsIgnoreCase(RFQ3AA8.LNd998w.INSUFFICIENT_STORAGE.name())) {
            this.njNibPNp.setText(getString(R.string.error_lbl_storage));
            this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: gd.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RFQ3AA8.jAM6dcNA().z3luKc(view2.getContext());
                }
            });
            this.gmzPK.setText(getString(R.string.dd_no_space_error_lbl));
            this.vo5p9AUA.setText(getString(R.string.dd_no_space_error_desc));
        } else if (getArguments() != null && getArguments().getString(xINpNt2d) != null && getArguments().getString(xINpNt2d).equalsIgnoreCase(RFQ3AA8.LNd998w.OTHER.name())) {
            this.njNibPNp.setText(getString(R.string.error_lbl_feedback));
            this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: gd.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.lambda$onViewCreated$1(view2);
                }
            });
            this.gmzPK.setText(getString(R.string.dd_other_error_lbl));
            this.vo5p9AUA.setText(getString(R.string.dd_other_error_desc));
        } else if (getArguments() == null || getArguments().getString(xINpNt2d) == null) {
            this.njNibPNp.setVisibility(8);
        } else {
            String string = getArguments().getString(xINpNt2d);
            RFQ3AA8.LNd998w lNd998w = RFQ3AA8.LNd998w.MODULE_UNAVAILABLE;
            if (string.equalsIgnoreCase(lNd998w.name()) || getArguments().getString(xINpNt2d).equalsIgnoreCase(lNd998w.name())) {
                this.njNibPNp.setText(getString(R.string.error_lbl_playstore));
                this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: gd.RFQ3AA8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.njNibPNp.oBgel(view2);
                    }
                });
                this.gmzPK.setText(getString(R.string.dd_beta_error_lbl));
                this.vo5p9AUA.setText(getString(R.string.dd_beta_error_message));
            } else {
                this.njNibPNp.setVisibility(8);
            }
        }
        this.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: gd.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.zECWbFJ(view2);
            }
        });
    }

    public final /* synthetic */ void zECWbFJ(View view) {
        dismiss();
    }
}
