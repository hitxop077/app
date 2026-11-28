package com.paytmbank.walletnew;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class TL9Sj extends OkJT6HP implements MoZI6DVe {
    public v9 njNibPNp;
    public Mck3C6 vo5p9AUA;

    public static TL9Sj lF33E(Mck3C6 mck3C6) {
        TL9Sj tL9Sj = new TL9Sj();
        tL9Sj.vo5p9AUA = mck3C6;
        return tL9Sj;
    }

    @Override // com.paytmbank.walletnew.MoZI6DVe
    public void c() {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v9 v9Var = (v9) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, UpCEL.uam_cvv_help_layout, viewGroup, false);
        this.njNibPNp = v9Var;
        v9Var.f3747a.setAdapter(new GOAYge(getActivity(), getChildFragmentManager(), this.vo5p9AUA, this));
        return this.njNibPNp.getRoot();
    }
}
