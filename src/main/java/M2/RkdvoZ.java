package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.paytm.android.chat.view.CircleProgressBar;
import com.paytm.android.chat.view.RoundCornerImageView;
import p274it.sephiroth.android.library.imagezoom.ImageViewTouch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ implements qxqs40.MY3jR {
    public final TextView ca3iT;
    public final ProgressBar dNE3s;
    public final ImageViewTouch fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final CircleProgressBar vo5p9AUA;
    public final RoundCornerImageView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final Group zYD7SXW6;
    public final TextView zigsCJW;

    public RkdvoZ(ConstraintLayout constraintLayout, CircleProgressBar circleProgressBar, ConstraintLayout constraintLayout2, Group group, ImageView imageView, ImageViewTouch imageViewTouch, RoundCornerImageView roundCornerImageView, ImageView imageView2, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = circleProgressBar;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = group;
        this.xINpNt2d = imageView;
        this.fdmP9GD = imageViewTouch;
        this.vskcqLTQ = roundCornerImageView;
        this.pz7TsV = imageView2;
        this.dNE3s = progressBar;
        this.i2VlO = textView;
        this.zigsCJW = textView2;
        this.ca3iT = textView3;
    }

    public static RkdvoZ eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_row_full_screen_file, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static RkdvoZ eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.circle_progress;
        CircleProgressBar circleProgressBar = (CircleProgressBar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (circleProgressBar != null) {
            i10 = com.paytm.android.chat.JmXmcSi.containerNonDownloaded;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = com.paytm.android.chat.JmXmcSi.groupNonDownloaded;
                Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (group != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.image_group_chat_image_down;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.ivFullScreen;
                        ImageViewTouch imageViewTouch = (ImageViewTouch) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageViewTouch != null) {
                            i10 = com.paytm.android.chat.JmXmcSi.ivThumbnail;
                            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (roundCornerImageView != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.ivThumbnailNoInternet;
                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (imageView2 != null) {
                                    i10 = com.paytm.android.chat.JmXmcSi.pbImage;
                                    ProgressBar progressBar = (ProgressBar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (progressBar != null) {
                                        i10 = com.paytm.android.chat.JmXmcSi.tvDownload;
                                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView != null) {
                                            i10 = com.paytm.android.chat.JmXmcSi.tvFileName;
                                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView2 != null) {
                                                i10 = com.paytm.android.chat.JmXmcSi.tvSharedOn;
                                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView3 != null) {
                                                    return new RkdvoZ((ConstraintLayout) view, circleProgressBar, constraintLayout, group, imageView, imageViewTouch, roundCornerImageView, imageView2, progressBar, textView, textView2, textView3);
                                                }
                                            }
                                        }
                                    }
                                }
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
