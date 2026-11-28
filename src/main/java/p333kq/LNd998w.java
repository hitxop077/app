package p333kq;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;
import net.one97.paytm.utils.OhhnIqrf;
import p562sd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LNd998w extends GU39Hcg {
    public ImageView fdmP9GD;
    public RoboTextView gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;
    public int vskcqLTQ;
    public View.OnClickListener xINpNt2d;
    public Button zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LNd998w.this.getDialog().dismiss();
        }
    }

    public LNd998w() {
        this.vskcqLTQ = -1;
    }

    public final void fNlKEW8(View view) {
        this.fdmP9GD = (ImageView) view.findViewById(R.id.title_dialog_iv);
        this.gmzPK = (RoboTextView) view.findViewById(R.id.txt3);
        this.zYD7SXW6 = (Button) view.findViewById(R.id.btn_send_to_bank);
        this.gmzPK.setText(this.njNibPNp);
        int i10 = this.vskcqLTQ;
        if (i10 > 0) {
            this.fdmP9GD.setImageResource(i10);
        }
        if (!TextUtils.isEmpty(this.vo5p9AUA)) {
            this.zYD7SXW6.setText(this.vo5p9AUA);
        }
        View.OnClickListener onClickListener = this.xINpNt2d;
        if (onClickListener != null) {
            this.zYD7SXW6.setOnClickListener(onClickListener);
        } else {
            this.zYD7SXW6.setOnClickListener(new MY3jR());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.alert_dialog_send_to_bank_success, viewGroup);
        getDialog().getWindow().getAttributes().windowAnimations = R.style.CustomPincodeDialogAnimation;
        getDialog().getWindow().requestFeature(1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        fNlKEW8(viewInflate);
        return viewInflate;
    }

    public LNd998w(String str, String str2, int i10, View.OnClickListener onClickListener) {
        this.njNibPNp = str;
        this.vskcqLTQ = i10;
        this.vo5p9AUA = str2;
        this.xINpNt2d = onClickListener;
        OhhnIqrf.eszJ2B0a(LNd998w.class, "consructor");
    }
}
