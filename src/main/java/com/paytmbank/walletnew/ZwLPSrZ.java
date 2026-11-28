package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZwLPSrZ extends OkJT6HP {
    public int fdmP9GD;
    public N1vNRFSd gmzPK;
    public RadioGroup njNibPNp;
    public BottomSheetBehavior.W7Cnq5 pz7TsV = new AAnYcst();
    public ImageView vo5p9AUA;
    public TextView vskcqLTQ;
    public ArrayList xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public final /* synthetic */ RadioButton njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public LNd998w(RadioButton radioButton, int i10) {
            this.njNibPNp = radioButton;
            this.vo5p9AUA = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZwLPSrZ.this.njNibPNp.clearCheck();
            this.njNibPNp.setChecked(true);
            N1vNRFSd n1vNRFSd = ZwLPSrZ.this.gmzPK;
            if (n1vNRFSd != null) {
                n1vNRFSd.a(this.vo5p9AUA);
            }
            ZwLPSrZ.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnShowListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior.from(frameLayout).setState(3);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void a(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZwLPSrZ.this.dismiss();
        }
    }

    public ZwLPSrZ() {
    }

    public final void a(View view) {
        ArrayList arrayList = this.xINpNt2d;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
        for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
            String str = (String) this.xINpNt2d.get(i10);
            RadioButton radioButton = (RadioButton) layoutInflaterFrom.inflate(UpCEL.wallet_pass_options_layout, (ViewGroup) null);
            this.njNibPNp.addView(radioButton);
            radioButton.setText(str);
            lF33E(radioButton, str);
            radioButton.setOnClickListener(new LNd998w(radioButton, i10));
        }
    }

    public final String dxmdhl6(String str) {
        if (str == null || getContext() == null) {
            return "";
        }
        switch (str) {
            case "Received":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_received_action);
            case "All":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_all_action);
            case "Paid":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_paid_action);
            case "Added":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_added_action);
            case "On Hold":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_on_hold_action);
            default:
                return "";
        }
    }

    public final void lF33E(RadioButton radioButton, String str) {
        UyXz6Ev.eszJ2B0a(radioButton, oXxpXY(str), dxmdhl6(str));
    }

    public final String oXxpXY(String str) {
        if (str == null || getContext() == null) {
            return "";
        }
        switch (str) {
            case "Received":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_received_description);
            case "All":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_all_description);
            case "Paid":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_paid_description);
            case "Added":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_added_description);
            case "On Hold":
                return getString(KOcix7AQ.pb_wallet_passbook_accessibility_tab_option_on_hold_description);
            default:
                return str;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        bottomSheetDialog.setOnShowListener(new MY3jR());
        return bottomSheetDialog;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        super.setupDialog(dialog, i10);
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_pass_options_wallet_dialog, null);
        dialog.setContentView(viewInflate);
        this.vo5p9AUA = (ImageView) dialog.findViewById(IN53Wicu.iv_close);
        this.vskcqLTQ = (TextView) dialog.findViewById(IN53Wicu.title_tv);
        if (!p497q7.IJQvNt.aXYSYCVY(this.zYD7SXW6)) {
            this.vskcqLTQ.setText(this.zYD7SXW6);
        }
        this.njNibPNp = (RadioGroup) dialog.findViewById(IN53Wicu.radioGropFilter);
        this.vo5p9AUA.setColorFilter(GOEop.wallet_black_300);
        this.vo5p9AUA.setOnClickListener(new RFQ3AA8());
        try {
            ((View) viewInflate.getParent()).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception unused) {
        }
        a(viewInflate);
        this.njNibPNp.clearCheck();
        RadioButton radioButton = (RadioButton) this.njNibPNp.getChildAt(this.fdmP9GD);
        if (radioButton != null) {
            radioButton.setChecked(true);
            radioButton.setTypeface(null, 1);
        }
    }

    public void wPmIc(N1vNRFSd n1vNRFSd) {
        this.gmzPK = n1vNRFSd;
    }

    public ZwLPSrZ(String str, ArrayList arrayList, int i10) {
        this.zYD7SXW6 = str;
        this.xINpNt2d = arrayList;
        this.fdmP9GD = i10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        public AAnYcst() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            if (i10 == 5) {
                ZwLPSrZ.this.dismiss();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
        }
    }
}
