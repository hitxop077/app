package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.oauth.view.ProgressViewButton;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b implements MY3jR {
    public final AppCompatTextView fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final ScrollView njNibPNp;
    public final ProgressViewButton vo5p9AUA;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatTextView zYD7SXW6;

    public XbU7b(ScrollView scrollView, ProgressViewButton progressViewButton, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.njNibPNp = scrollView;
        this.vo5p9AUA = progressViewButton;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = appCompatTextView2;
        this.xINpNt2d = appCompatTextView3;
        this.fdmP9GD = appCompatTextView4;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.fragment_permission_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = W7Cnq5.btnGrantPermissions;
        ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
        if (progressViewButton != null) {
            i10 = W7Cnq5.tv_cancel;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = W7Cnq5.tv_description;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    i10 = W7Cnq5.tv_description1;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView3 != null) {
                        i10 = W7Cnq5.tv_header;
                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView4 != null) {
                            return new XbU7b((ScrollView) view, progressViewButton, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.njNibPNp;
    }
}
