package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class EditView extends RelativeLayout {
    public AAnYcst gmzPK;
    public RelativeLayout njNibPNp;
    public TextView vo5p9AUA;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface AAnYcst {
        void onEditViewClick(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditView.this.gmzPK.onEditViewClick(view);
        }
    }

    public EditView(Context context) {
        super(context);
        aXYSYCVY(context);
    }

    public final void aXYSYCVY(Context context) {
        this.njNibPNp = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        this.njNibPNp.setBackgroundColor(-12303292);
        TextView textView = new TextView(context);
        this.vo5p9AUA = textView;
        textView.setTextSize(2, 15.0f);
        setEditText("Edit");
        this.vo5p9AUA.setTextColor(getResources().getColor(net.one97.paytm.common.widgets.U080F.paytm_blue));
        p497q7.Lx1jI.ahGz5t(context, this.vo5p9AUA, 0);
        this.vo5p9AUA.setGravity(17);
        this.njNibPNp.addView(this.vo5p9AUA, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.njNibPNp, layoutParams);
        this.njNibPNp.setClickable(true);
        this.njNibPNp.setOnClickListener(new MY3jR());
    }

    public String getEditText() {
        return this.vo5p9AUA.getText().toString();
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        if (this.zYD7SXW6) {
            return;
        }
        this.njNibPNp.setClickable(z10);
    }

    public void setEditText(String str) {
        if (str == null) {
            this.vo5p9AUA.setVisibility(8);
        } else {
            this.vo5p9AUA.setVisibility(0);
            this.vo5p9AUA.setText(str);
        }
    }

    public void setEditTextBackground(int i10) {
        this.vo5p9AUA.setBackgroundResource(i10);
    }

    public void setEditTextColor(int i10) {
        this.vo5p9AUA.setTextColor(i10);
    }

    public void setEditTextMargin(int i10, int i11, int i12, int i13) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.vo5p9AUA.getLayoutParams();
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        layoutParams.rightMargin = i12;
        layoutParams.bottomMargin = i13;
    }

    public void setEditTextVisibility(int i10) {
        this.vo5p9AUA.setVisibility(i10);
    }

    public void setMainLayoutBackground(int i10) {
        this.njNibPNp.setBackgroundResource(i10);
    }

    public void setMainLayoutPadding(int i10, int i11, int i12, int i13) {
        this.njNibPNp.setPadding(i10, i11, i12, i13);
    }

    public void setMainLayoutParams(int i10, int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.njNibPNp.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
        ((RelativeLayout.LayoutParams) this.vo5p9AUA.getLayoutParams()).addRule(13);
    }

    public void setOnEditViewClickListener(AAnYcst aAnYcst) {
        this.gmzPK = aAnYcst;
    }

    public void setTextSize(float f10) {
        this.vo5p9AUA.setTextSize(f10);
    }

    public EditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aXYSYCVY(context);
    }

    public EditView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        aXYSYCVY(context);
    }
}
