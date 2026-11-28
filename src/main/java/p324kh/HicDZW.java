package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class HicDZW implements MY3jR {
    public final AppCompatTextView fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatEditText zYD7SXW6;

    public HicDZW(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatEditText appCompatEditText, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatEditText;
        this.xINpNt2d = appCompatTextView2;
        this.fdmP9GD = appCompatTextView3;
        this.vskcqLTQ = appCompatTextView4;
    }

    public static HicDZW eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_text_input_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static HicDZW eszJ2B0a(View view) {
        int i10 = U080F.floatingHintTV;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = U080F.iv_calendar;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = U080F.textInputEt;
                AppCompatEditText appCompatEditText = (AppCompatEditText) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatEditText != null) {
                    i10 = U080F.textInputHint;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView2 != null) {
                        i10 = U080F.tv_error;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView3 != null) {
                            i10 = U080F.tv_prefix;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView4 != null) {
                                return new HicDZW((ConstraintLayout) view, appCompatTextView, appCompatImageView, appCompatEditText, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
