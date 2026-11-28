package net.one97.paytm.landingpage.widgets;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.one97.paytm.R;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SignInMenuView extends RelativeLayout {
    public AAnYcst gmzPK;
    public RelativeLayout njNibPNp;
    public TextView vo5p9AUA;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface AAnYcst {
        void onSignInMenuClick(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SignInMenuView.this.gmzPK.onSignInMenuClick(view);
        }
    }

    public SignInMenuView(Context context) {
        super(context);
        aXYSYCVY(context);
    }

    public final void aXYSYCVY(Context context) {
        this.njNibPNp = new RelativeLayout(context);
        this.zYD7SXW6 = (int) TypedValue.applyDimension(1, 14.0f, context.getResources().getDisplayMetrics());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        TextView textView = new TextView(context);
        this.vo5p9AUA = textView;
        textView.setTextSize(2, 18.0f);
        setEditText("Sign In");
        this.vo5p9AUA.setTextColor(context.getResources().getColor(R.color.paytm_blue));
        Lx1jI.ahGz5t(context, this.vo5p9AUA, 0);
        this.vo5p9AUA.setGravity(17);
        this.njNibPNp.addView(this.vo5p9AUA, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.njNibPNp, layoutParams);
        this.njNibPNp.setClickable(true);
        eLbhX59K(0, 0, this.zYD7SXW6, 0);
        this.njNibPNp.setOnClickListener(new MY3jR());
    }

    public final void eLbhX59K(int i10, int i11, int i12, int i13) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.vo5p9AUA.getLayoutParams();
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        layoutParams.rightMargin = i12;
        layoutParams.bottomMargin = i13;
    }

    public String getSignInText() {
        return this.vo5p9AUA.getText().toString();
    }

    public int getTextWidth() {
        Rect rect = new Rect();
        String string = this.vo5p9AUA.getText().toString();
        this.vo5p9AUA.getPaint().getTextBounds(string, 0, string.length(), rect);
        return rect.width() + (this.zYD7SXW6 * 2);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        this.njNibPNp.setClickable(z10);
    }

    public void setEditText(String str) {
        if (str == null) {
            this.vo5p9AUA.setVisibility(8);
            return;
        }
        this.vo5p9AUA.setVisibility(0);
        this.njNibPNp.setVisibility(0);
        this.vo5p9AUA.setText(str);
    }

    public void setEditTextBackground(int i10) {
        this.vo5p9AUA.setBackgroundResource(i10);
    }

    public void setEditTextColor(int i10) {
        this.vo5p9AUA.setTextColor(i10);
    }

    public void setMainLayoutPadding(int i10, int i11, int i12, int i13) {
        this.njNibPNp.setPadding(i10, i11, i12, i13);
    }

    public void setMainLayoutParams(int i10, int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.njNibPNp.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.vo5p9AUA.getLayoutParams();
        layoutParams2.addRule(15);
        layoutParams2.addRule(11, -1);
    }

    public void setOnSignInMenuViewClickListener(AAnYcst aAnYcst) {
        this.gmzPK = aAnYcst;
    }

    public void setSignInTextVisibility(int i10) {
        this.njNibPNp.setVisibility(i10);
    }

    public SignInMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aXYSYCVY(context);
    }

    public SignInMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        aXYSYCVY(context);
    }
}
