package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RechargeIconMenuView extends RelativeLayout {
    public AAnYcst gmzPK;
    public RelativeLayout njNibPNp;
    public ImageView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onIconMenuClick(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RechargeIconMenuView.this.gmzPK.onIconMenuClick(view);
        }
    }

    public RechargeIconMenuView(Context context) {
        super(context);
        aXYSYCVY(context);
    }

    public final void aXYSYCVY(Context context) {
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.recharge_lyt_icon_menu, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(net.one97.paytm.recharge.VVpVRy.lyt_icon_menu);
        this.njNibPNp = relativeLayout;
        relativeLayout.setClickable(true);
        this.njNibPNp.setOnClickListener(new MY3jR());
        this.vo5p9AUA = (ImageView) findViewById(net.one97.paytm.recharge.VVpVRy.icon_menu);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        this.njNibPNp.setClickable(z10);
    }

    public void setIconMenuViewClickListener(AAnYcst aAnYcst) {
        this.gmzPK = aAnYcst;
    }

    public void setIconMenuVisibility(int i10) {
        this.njNibPNp.setVisibility(i10);
    }

    public void setImageIconFromURL(String str) {
        ExtensionsKt.eLbhX59K(this.vo5p9AUA, str.replace(" ", "%20"));
    }

    public void setImageIconResource(int i10) {
        this.vo5p9AUA.setImageResource(i10);
    }

    public RechargeIconMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aXYSYCVY(context);
    }

    public RechargeIconMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        aXYSYCVY(context);
    }
}
