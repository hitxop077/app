package net.one97.paytm.landingpage.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.one97.paytm.R;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CartMenuView extends RelativeLayout {
    public boolean fdmP9GD;
    public TextView gmzPK;
    public RelativeLayout njNibPNp;
    public ImageView vo5p9AUA;
    public Context vskcqLTQ;
    public AAnYcst xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface AAnYcst {
        void setCartMenuViewClick(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CartMenuView.this.xINpNt2d.setCartMenuViewClick(view);
        }
    }

    public CartMenuView(Context context) {
        super(context);
        this.vskcqLTQ = context;
        aXYSYCVY(context);
    }

    public final void aXYSYCVY(Context context) {
        LayoutInflater.from(context).inflate(R.layout.cart_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.icon_cart);
        this.vo5p9AUA = imageView;
        imageView.setBackgroundResource(R.drawable.ic_cart_dark_smiley);
        this.fdmP9GD = true;
        this.gmzPK = (TextView) findViewById(R.id.txt_number_of_items_in_cart);
        this.zYD7SXW6 = (TextView) findViewById(R.id.txt_number_of_items_in_cart_decoy);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.container_cart_icon);
        this.njNibPNp = relativeLayout;
        relativeLayout.setClickable(true);
        this.njNibPNp.setBackgroundColor(0);
        this.njNibPNp.setOnClickListener(new MY3jR());
    }

    public String getMainLayoutTag() {
        return (String) this.njNibPNp.getTag();
    }

    public void setCartMenuText(String str, int i10) {
        if (str == null || str.trim().length() <= 0) {
            setCartMenuTextVisibility(8);
            return;
        }
        setCartMenuTextVisibility(0);
        this.gmzPK.setText(str);
        this.zYD7SXW6.setText(str);
        int i11 = i10 / 4;
        setCartMenuTextMargin(0, i11, i11, 0);
    }

    public void setCartMenuTextBackground(int i10) {
        this.gmzPK.setBackgroundResource(i10);
    }

    public void setCartMenuTextColor(int i10) {
        this.gmzPK.setTextColor(i10);
    }

    public void setCartMenuTextMargin(int i10, int i11, int i12, int i13) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.gmzPK.getLayoutParams();
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        layoutParams.rightMargin = i12;
        layoutParams.bottomMargin = i13;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.zYD7SXW6.getLayoutParams();
        layoutParams2.leftMargin = i10;
        layoutParams2.topMargin = i11;
        layoutParams2.rightMargin = i12;
        layoutParams2.bottomMargin = i13;
    }

    public void setCartMenuTextVisibility(int i10) {
        this.gmzPK.setVisibility(i10);
        this.zYD7SXW6.setVisibility(i10);
        if (CPitRVD.eszJ2B0a(this.vskcqLTQ.getApplicationContext()).rJCQt16("cart_item_qty", 0, false) > 0) {
            this.gmzPK.setVisibility(0);
            this.zYD7SXW6.setVisibility(0);
        } else {
            this.gmzPK.setVisibility(8);
            this.zYD7SXW6.setVisibility(8);
        }
        ImageView imageView = this.vo5p9AUA;
        if (imageView != null) {
            if (i10 == 0) {
                if (this.fdmP9GD) {
                    imageView.setBackgroundResource(R.drawable.ic_cart_dark_smiley);
                    return;
                } else {
                    imageView.setBackgroundResource(R.drawable.ic_cart_white_smiley);
                    return;
                }
            }
            if (this.fdmP9GD) {
                imageView.setBackgroundResource(R.drawable.ic_cart_dark_smiley);
            } else {
                imageView.setBackgroundResource(R.drawable.mybag_icon);
            }
        }
    }

    public void setDarkThemeforCartIcon() {
        this.fdmP9GD = true;
        TextView textView = this.gmzPK;
        if (textView == null || textView.getVisibility() != 0) {
            this.vo5p9AUA.setBackgroundResource(R.drawable.ic_cart_dark);
        } else {
            this.vo5p9AUA.setBackgroundResource(R.drawable.ic_cart_dark_smiley);
        }
    }

    public void setImageBackground(int i10) {
        this.vo5p9AUA.setBackgroundResource(i10);
    }

    public void setMainLayoutBackground(int i10) {
        this.njNibPNp.setBackgroundResource(i10);
    }

    public void setMainLayoutParams() {
        ((RelativeLayout.LayoutParams) this.gmzPK.getLayoutParams()).addRule(11);
        ((RelativeLayout.LayoutParams) this.zYD7SXW6.getLayoutParams()).addRule(11);
        ((RelativeLayout.LayoutParams) this.vo5p9AUA.getLayoutParams()).addRule(15);
    }

    public void setMainLayoutTag(String str) {
        this.njNibPNp.setTag(str);
    }

    public void setOnCartMenuClickListener(AAnYcst aAnYcst) {
        this.xINpNt2d = aAnYcst;
    }

    public void setWhiteBagIcon() {
        this.fdmP9GD = false;
        TextView textView = this.gmzPK;
        if (textView == null || textView.getVisibility() != 0) {
            this.vo5p9AUA.setBackgroundResource(R.drawable.mybag_icon);
        } else {
            this.vo5p9AUA.setBackgroundResource(R.drawable.ic_cart_white_smiley);
        }
    }

    public void setWhiteThemeforCartIcon() {
        this.vo5p9AUA.setBackgroundResource(R.drawable.ic_cart_white_smiley);
    }

    public CartMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vskcqLTQ = context;
        aXYSYCVY(context);
    }

    public CartMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vskcqLTQ = context;
        aXYSYCVY(context);
    }
}
