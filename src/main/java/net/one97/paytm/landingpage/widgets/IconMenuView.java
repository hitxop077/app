package net.one97.paytm.landingpage.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.imagelib.VVpVRy;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class IconMenuView extends RelativeLayout {
    public AAnYcst gmzPK;
    public RelativeLayout njNibPNp;
    public ImageView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface AAnYcst {
        void onIconMenuClick(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IconMenuView.this.gmzPK.onIconMenuClick(view);
        }
    }

    public IconMenuView(Context context) {
        super(context);
        aXYSYCVY(context);
    }

    public final void aXYSYCVY(Context context) {
        LayoutInflater.from(context).inflate(R.layout.lyt_icon_menu, (ViewGroup) this, true);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lyt_icon_menu);
        this.njNibPNp = relativeLayout;
        relativeLayout.setClickable(true);
        this.njNibPNp.setOnClickListener(new MY3jR());
        ImageView imageView = (ImageView) findViewById(R.id.icon_menu);
        this.vo5p9AUA = imageView;
        imageView.setImageResource(R.drawable.wallet_deals_icon);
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
        VVpVRy.zPJpxWz(getContext()).pIeOLUO0(str.replace(" ", "%20")).cSo0B(CJRCommonNetworkCall.VerticalId.HOME.name()).oFBLnx7(this.vo5p9AUA);
    }

    public void setImageIconResource(int i10) {
        this.vo5p9AUA.setImageResource(i10);
    }

    public IconMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aXYSYCVY(context);
    }

    public IconMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        aXYSYCVY(context);
    }
}
