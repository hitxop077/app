package net.one97.paytm.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class VI3TfJlk {
    public final Context aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final LayoutInflater eszJ2B0a;
    public int ivfTYNl;
    public ArrayList oZ7qYn;
    public int osx7Pl0E = 8;
    public IJRDataModel q1ORKN;
    public int qLLw0g;
    public LinearLayout rjljd6i;
    public String uTIfLNK0;
    public int uYRSwDm;
    public int zDWsfFRp;
    public AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void nCkWf(int i10, int i11, IJRDataModel iJRDataModel);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ int njNibPNp;

        public MY3jR(int i10) {
            this.njNibPNp = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VI3TfJlk.this.zPJpxWz.nCkWf(this.njNibPNp, VI3TfJlk.this.qLLw0g, VI3TfJlk.this.q1ORKN);
        }
    }

    public VI3TfJlk(Context context, AAnYcst aAnYcst, ArrayList arrayList, LinearLayout linearLayout, int i10, int i11, IJRDataModel iJRDataModel, String str) {
        this.oZ7qYn = arrayList;
        this.qLLw0g = i11;
        this.aXYSYCVY = context;
        this.rjljd6i = linearLayout;
        this.eszJ2B0a = LayoutInflater.from(context);
        this.zPJpxWz = aAnYcst;
        int iF4bPf = p497q7.LNd998w.f4bPf(context);
        this.zDWsfFRp = iF4bPf;
        this.eLbhX59K = iF4bPf / 2;
        this.dUI84 = (int) (((double) iF4bPf) * 0.5d);
        this.ivfTYNl = i10;
        this.q1ORKN = iJRDataModel;
        this.uTIfLNK0 = str;
        zDWsfFRp(this.rjljd6i);
    }

    public final Button ivfTYNl(String str, int i10) {
        Button button = new Button(this.aXYSYCVY);
        button.setText(str);
        button.setTag(str);
        button.setTextColor(this.aXYSYCVY.getResources().getColor(R.color.paytm_blue));
        button.setTextSize(2, 13.0f);
        int i11 = this.osx7Pl0E;
        button.setPadding(i11, 0, i11, 0);
        button.setTransformationMethod(null);
        button.setOnClickListener(new MY3jR(i10));
        p497q7.Lx1jI.ahGz5t(this.aXYSYCVY, button, 0);
        return button;
    }

    public int osx7Pl0E(TextView textView, String str) {
        Rect rect = new Rect();
        textView.getPaint().getTextBounds(str, 0, str.length(), rect);
        int iWidth = rect.width();
        int i10 = this.ivfTYNl;
        return iWidth > i10 ? i10 : iWidth + ((int) (((double) this.osx7Pl0E) * 2.5d)) + (this.dUI84 * 2);
    }

    public void zDWsfFRp(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.aXYSYCVY);
        linearLayout2.setOrientation(0);
        int i10 = 0;
        for (int i11 = 0; i11 < this.oZ7qYn.size(); i11++) {
            String str = (String) this.oZ7qYn.get(i11);
            Button buttonIvfTYNl = ivfTYNl(str, i11);
            int iOsx7Pl0E = osx7Pl0E(buttonIvfTYNl, str);
            LinearLayout linearLayout3 = new LinearLayout(this.aXYSYCVY);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            linearLayout3.setPadding(0, 0, this.dUI84, 0);
            linearLayout3.addView(buttonIvfTYNl, layoutParams);
            buttonIvfTYNl.getLayoutParams().width = iOsx7Pl0E;
            if (str.equalsIgnoreCase(this.uTIfLNK0)) {
                buttonIvfTYNl.setBackgroundResource(0);
                buttonIvfTYNl.setCompoundDrawablesWithIntrinsicBounds(R.drawable.invoice_icon, 0, 0, 0);
            } else {
                buttonIvfTYNl.setBackgroundResource(R.drawable.bg_btn_transaction);
            }
            this.uYRSwDm = (int) ((this.aXYSYCVY.getResources().getDisplayMetrics().density * 35.0f) + 0.5f);
            buttonIvfTYNl.getLayoutParams().height = this.uYRSwDm;
            i10 += iOsx7Pl0E;
            if (i10 >= this.ivfTYNl) {
                if (linearLayout2.getChildCount() > 0) {
                    linearLayout.addView(linearLayout2);
                    linearLayout2 = new LinearLayout(this.aXYSYCVY);
                    linearLayout2.setOrientation(0);
                }
                linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
                int i12 = this.ivfTYNl;
                if (iOsx7Pl0E < i12) {
                    i10 = iOsx7Pl0E;
                } else {
                    buttonIvfTYNl.getLayoutParams().width = i12 - (this.eLbhX59K * 2);
                    linearLayout.addView(linearLayout2);
                    linearLayout2 = new LinearLayout(this.aXYSYCVY);
                    linearLayout2.setOrientation(0);
                    i10 = 0;
                }
            } else {
                linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
            }
        }
        if (linearLayout2.getChildCount() > 0) {
            linearLayout.addView(linearLayout2);
        }
    }
}
