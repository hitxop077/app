package p394mp;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RkdvoZ implements MY3jR {
    public final ImageView gmzPK;
    public final RelativeLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final RelativeLayout xINpNt2d;
    public final EditText zYD7SXW6;

    public RkdvoZ(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, EditText editText, RelativeLayout relativeLayout2) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = imageView2;
        this.zYD7SXW6 = editText;
        this.xINpNt2d = relativeLayout2;
    }

    public static RkdvoZ eszJ2B0a(View view) {
        int i10 = N1vNRFSd.ivSearchClearIcon;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.ivSearchIcon;
            ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = N1vNRFSd.lapSearchBox;
                EditText editText = (EditText) AAnYcst.eszJ2B0a(view, i10);
                if (editText != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new RkdvoZ(relativeLayout, imageView, imageView2, editText, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
