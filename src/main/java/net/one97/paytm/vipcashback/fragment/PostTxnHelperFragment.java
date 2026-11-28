package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class PostTxnHelperFragment extends p562sd.HicDZW implements p411nc.Gyx10a {
    public net.one97.paytm.vipcashback.helper.H8UuVVi njNibPNp = new net.one97.paytm.vipcashback.helper.H8UuVVi();

    @Override // p411nc.Gyx10a
    public void cSo0B() {
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = this.njNibPNp;
        if (h8UuVVi != null) {
            h8UuVVi.bzHsCEa();
            this.njNibPNp = null;
        }
    }

    @Override // p411nc.Gyx10a
    public void hFmLjv(AppCompatActivity appCompatActivity, p411nc.LNd998w lNd998w, String str) {
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = this.njNibPNp;
        if (h8UuVVi == null || str == null) {
            return;
        }
        h8UuVVi.akPTh9t(appCompatActivity);
        this.njNibPNp.fk0tr(appCompatActivity, lNd998w, str);
    }

    @Override // p411nc.Gyx10a
    public void k85yoboL(p411nc.O5Z56VT6 o5z56vt6, p411nc.LNd998w lNd998w) {
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = this.njNibPNp;
        if (h8UuVVi != null) {
            h8UuVVi.jNLC3lHE(o5z56vt6, lNd998w);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (getContext() == null) {
            return null;
        }
        return new View(getContext());
    }

    @Override // p411nc.Gyx10a
    public boolean rpQQ1bZ(int i10, int i11) {
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = this.njNibPNp;
        if (h8UuVVi != null) {
            return h8UuVVi.hOK23P5(i10 <= 0 ? null : Integer.valueOf(i10), i11 > 0 ? Integer.valueOf(i11) : null);
        }
        return false;
    }

    @Override // p411nc.Gyx10a
    public void unpHX(AppCompatActivity appCompatActivity) {
        net.one97.paytm.vipcashback.helper.H8UuVVi h8UuVVi = this.njNibPNp;
        if (h8UuVVi != null) {
            h8UuVVi.akPTh9t(appCompatActivity);
        }
    }
}
