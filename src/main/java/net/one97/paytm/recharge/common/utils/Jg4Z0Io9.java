package net.one97.paytm.recharge.common.utils;

import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity;
import net.one97.paytm.widget.EditView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Jg4Z0Io9 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public CJRRechargeBaseActivity eszJ2B0a;
    public RechargeIconMenuView ivfTYNl;
    public EditView zDWsfFRp;

    public void aXYSYCVY(CJRRechargeBaseActivity cJRRechargeBaseActivity, EditView editView) {
        this.eszJ2B0a = cJRRechargeBaseActivity;
        this.zDWsfFRp = editView;
        int iYRR2N = p497q7.Lx1jI.yRR2N(cJRRechargeBaseActivity);
        this.aXYSYCVY = iYRR2N;
        this.eLbhX59K = iYRR2N / 2;
        editView.setMainLayoutBackground(0);
        editView.setEditTextVisibility(0);
        ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = this.aXYSYCVY;
        CJRRechargeBaseActivity cJRRechargeBaseActivity2 = this.eszJ2B0a;
        editView.setMainLayoutParams(this.aXYSYCVY, (cJRRechargeBaseActivity2 == null || cJRRechargeBaseActivity2.getSupportActionBar() == null) ? 0 : this.eszJ2B0a.getSupportActionBar().qLLw0g());
        int i10 = this.aXYSYCVY;
        editView.setEditTextMargin(0, i10 / 8, i10 / 8, 0);
        editView.setOnEditViewClickListener(this.eszJ2B0a);
    }

    public void eLbhX59K(String str) {
        RechargeIconMenuView rechargeIconMenuView;
        CJRRechargeBaseActivity cJRRechargeBaseActivity = this.eszJ2B0a;
        if (cJRRechargeBaseActivity == null || cJRRechargeBaseActivity.isFinishing() || (rechargeIconMenuView = this.ivfTYNl) == null) {
            return;
        }
        rechargeIconMenuView.setIconMenuVisibility(0);
        this.ivfTYNl.setImageIconFromURL(str);
    }

    public void eszJ2B0a(CJRRechargeBaseActivity cJRRechargeBaseActivity, RechargeIconMenuView rechargeIconMenuView) {
        this.ivfTYNl = rechargeIconMenuView;
        p497q7.Lx1jI.yRR2N(this.eszJ2B0a);
        rechargeIconMenuView.setLayoutParams(new ActionBar.LayoutParams(p497q7.Lx1jI.bsO5Vo(65), p497q7.Lx1jI.bsO5Vo(16)));
        RechargeIconMenuView rechargeIconMenuView2 = this.ivfTYNl;
        if (rechargeIconMenuView2 != null) {
            rechargeIconMenuView2.setIconMenuVisibility(8);
            this.ivfTYNl.setIconMenuViewClickListener(this.eszJ2B0a);
        }
    }

    public void ivfTYNl(int i10) {
        EditView editView = this.zDWsfFRp;
        if (editView != null) {
            editView.setEditTextVisibility(i10);
        }
    }

    public void zDWsfFRp(int i10) {
        RechargeIconMenuView rechargeIconMenuView = this.ivfTYNl;
        if (rechargeIconMenuView != null) {
            rechargeIconMenuView.setIconMenuVisibility(i10);
        }
    }
}
