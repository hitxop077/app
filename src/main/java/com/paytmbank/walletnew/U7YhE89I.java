package com.paytmbank.walletnew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class U7YhE89I extends W8ZYB {
    public MoZI6DVe gmzPK;
    public HhNhs njNibPNp;
    public t9 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            U7YhE89I.this.gmzPK.c();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            U7YhE89I.this.gmzPK.c();
        }
    }

    public static U7YhE89I ekiPo(HhNhs hhNhs, MoZI6DVe moZI6DVe) {
        U7YhE89I u7YhE89I = new U7YhE89I();
        u7YhE89I.njNibPNp = hhNhs;
        u7YhE89I.gmzPK = moZI6DVe;
        return u7YhE89I;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        t9 t9Var = (t9) androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), UpCEL.uam_cvv_help_card_layout, null, false);
        this.vo5p9AUA = t9Var;
        t9Var.a(new Q2(this.njNibPNp.eLbhX59K(), this.njNibPNp.aXYSYCVY(), this.njNibPNp.eszJ2B0a()));
        if (this.njNibPNp.eszJ2B0a().booleanValue()) {
            this.vo5p9AUA.f3725c.setImageDrawable(getResources().getDrawable(VxC6IxVA.cvv_help_amex_addmoney));
        } else {
            this.vo5p9AUA.f3725c.setImageDrawable(getResources().getDrawable(VxC6IxVA.uam_cvv_help));
        }
        this.vo5p9AUA.f3723a.setOnClickListener(new MY3jR());
        this.vo5p9AUA.f3724b.setOnClickListener(new AAnYcst());
        return this.vo5p9AUA.getRoot();
    }
}
