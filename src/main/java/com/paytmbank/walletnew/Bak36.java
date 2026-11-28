package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Bak36 extends OkJT6HP {
    public TextView gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;
    public AAnYcst xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onDismiss();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnShowListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            BottomSheetBehavior.from((FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet)).setState(3);
        }
    }

    public Bak36() {
    }

    public final /* synthetic */ void a(View view) {
        dismissAllowingStateLoss();
    }

    public final /* synthetic */ void dxmdhl6(DialogInterface dialogInterface) {
        this.xINpNt2d.onDismiss();
    }

    public final /* synthetic */ void lF33E(DialogInterface dialogInterface) {
        this.xINpNt2d.onDismiss();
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

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AAnYcst aAnYcst = this.xINpNt2d;
        if (aAnYcst != null) {
            aAnYcst.onDismiss();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        super.setupDialog(dialog, i10);
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_pass_dialog_statement_successfully_sent, null);
        dialog.setContentView(viewInflate);
        try {
            ((View) viewInflate.getParent()).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception unused) {
        }
        this.gmzPK = (TextView) viewInflate.findViewById(IN53Wicu.msgTV);
        this.zYD7SXW6 = (TextView) viewInflate.findViewById(IN53Wicu.emailIdTv);
        dialog.findViewById(IN53Wicu.doneBtn).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.KcKm49m4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.a(view);
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.paytmbank.walletnew.RiUoU
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.njNibPNp.lF33E(dialogInterface);
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.paytmbank.walletnew.CpsASjgt
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.njNibPNp.dxmdhl6(dialogInterface);
            }
        });
        String str = this.njNibPNp;
        if (str != null) {
            this.gmzPK.setText(str);
        }
        if (this.zYD7SXW6 == null || TextUtils.isEmpty(this.vo5p9AUA)) {
            return;
        }
        this.zYD7SXW6.setText(getString(KOcix7AQ.wallet_passbook_pass_to) + " " + wPmIc(this.vo5p9AUA));
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String str) {
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            uvR31TdRtsRj.ivfTYNl(this, str);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final String wPmIc(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        boolean z10 = false;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '@') {
                z10 = true;
            }
            sb2.append((i10 <= 1 || z10) ? Character.valueOf(cCharAt) : "x");
            i10++;
        }
        return sb2.toString();
    }

    public Bak36(String str, String str2, AAnYcst aAnYcst) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.xINpNt2d = aAnYcst;
    }
}
