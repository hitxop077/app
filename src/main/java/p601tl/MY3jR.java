package p601tl;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.one97.paytm.R;
import p562sd.W7Cnq5;
import p570sl.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends W7Cnq5 implements View.OnClickListener {
    public String fdmP9GD;
    public String gmzPK;
    public View njNibPNp;
    public AAnYcst vo5p9AUA;
    public int xINpNt2d;
    public Context zYD7SXW6;

    public static MY3jR lF33E(AAnYcst aAnYcst, String str, int i10) {
        MY3jR mY3jR = new MY3jR();
        mY3jR.vo5p9AUA = aAnYcst;
        mY3jR.gmzPK = str;
        mY3jR.xINpNt2d = i10;
        return mY3jR;
    }

    public static MY3jR wPmIc(AAnYcst aAnYcst, String str, String str2, int i10) {
        MY3jR mY3jR = new MY3jR();
        mY3jR.vo5p9AUA = aAnYcst;
        mY3jR.gmzPK = str;
        mY3jR.xINpNt2d = i10;
        mY3jR.fdmP9GD = str2;
        return mY3jR;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.zYD7SXW6 = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.recent_delete_btn) {
            if (id2 == R.id.recent_cancel_btn) {
                dismiss();
                return;
            }
            return;
        }
        int i10 = this.xINpNt2d;
        if (i10 == 1) {
            dismiss();
            this.vo5p9AUA.eszJ2B0a(1);
        } else if (i10 == 2) {
            dismiss();
            this.vo5p9AUA.eszJ2B0a(5);
        } else if (i10 == 3) {
            dismiss();
            this.vo5p9AUA.eszJ2B0a(5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.confirm_delete_bottom_sheet, (ViewGroup) null);
        this.njNibPNp = viewInflate;
        viewInflate.findViewById(R.id.recent_delete_btn).setOnClickListener(this);
        this.njNibPNp.findViewById(R.id.recent_cancel_btn).setOnClickListener(this);
        int i10 = this.xINpNt2d;
        if (i10 == 1) {
            ((TextView) this.njNibPNp.findViewById(R.id.delete_message)).setText(Html.fromHtml(this.zYD7SXW6.getString(R.string.confirm_delete_msg, this.fdmP9GD, this.gmzPK)));
            ((TextView) this.njNibPNp.findViewById(R.id.txt_header)).setText(Html.fromHtml(this.zYD7SXW6.getString(R.string.qp_delete_heading)));
        } else if (i10 == 2) {
            ((TextView) this.njNibPNp.findViewById(R.id.delete_message)).setText(this.zYD7SXW6.getString(R.string.qp_mark_as_paid_body));
            ((TextView) this.njNibPNp.findViewById(R.id.txt_header)).setText(this.zYD7SXW6.getString(R.string.qp_mark_as_paid_heading));
        } else if (i10 == 3) {
            ((TextView) this.njNibPNp.findViewById(R.id.delete_message)).setText(this.zYD7SXW6.getString(R.string.qp_unmark_as_paid_body));
            ((TextView) this.njNibPNp.findViewById(R.id.txt_header)).setText(this.zYD7SXW6.getString(R.string.qp_unmark_as_paid_heading));
        }
        return this.njNibPNp;
    }
}
