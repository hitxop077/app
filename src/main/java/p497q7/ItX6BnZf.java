package p497q7;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class ItX6BnZf extends RFQ3AA8 {
    public View.OnClickListener gmzPK;
    public RoboTextView njNibPNp;
    public RoboTextView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ItX6BnZf.this.gmzPK != null) {
                ItX6BnZf.this.gmzPK.onClick(view);
            }
            ItX6BnZf.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ItX6BnZf.this.dismiss();
        }
    }

    public final void dxmdhl6() {
        if (getArguments() != null) {
            if (getArguments().containsKey("error_title")) {
                this.njNibPNp.setText(getArguments().getString("error_title"));
            } else {
                this.njNibPNp.setVisibility(8);
            }
            if (getArguments().containsKey("error_desc")) {
                this.vo5p9AUA.setText(getArguments().getString("error_desc"));
            } else {
                this.vo5p9AUA.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, TPlO3.CustomBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(B7egvu.bottom_sheet, viewGroup, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(DrXCNOo9.img_dismiss);
        if (imageView != null) {
            imageView.setOnClickListener(new MY3jR());
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(DrXCNOo9.ll_container);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        View viewInflate2 = layoutInflater.inflate(B7egvu.generic_bottom_sheet_alert, (ViewGroup) null);
        this.njNibPNp = (RoboTextView) viewInflate2.findViewById(DrXCNOo9.error_title);
        this.vo5p9AUA = (RoboTextView) viewInflate2.findViewById(DrXCNOo9.error_description);
        viewInflate2.findViewById(DrXCNOo9.ok_button_text).setOnClickListener(new AAnYcst());
        dxmdhl6();
        linearLayout.addView(viewInflate2, layoutParams);
        return viewInflate;
    }

    public void wPmIc(View.OnClickListener onClickListener) {
        this.gmzPK = onClickListener;
    }
}
