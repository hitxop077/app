package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.android.chat.view.ChatHeadView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final AppCompatImageView ca3iT;
    public final AppCompatImageView dNE3s;
    public final ImageView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ImageView i2VlO;
    public final TextView lw3QOa;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final AppCompatTextView sRtu3PUY;
    public final View vo5p9AUA;
    public final View vskcqLTQ;
    public final ChatHeadView xINpNt2d;
    public final View xnFvJEz;
    public final AppCompatTextView ytgMq;
    public final Barrier zYD7SXW6;
    public final AppCompatImageView zigsCJW;

    public Gyx10a(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, Barrier barrier, ChatHeadView chatHeadView, ImageView imageView, View view2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageView imageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, TextView textView, View view3, TextView textView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = barrier;
        this.xINpNt2d = chatHeadView;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = view2;
        this.pz7TsV = appCompatImageView;
        this.dNE3s = appCompatImageView2;
        this.i2VlO = imageView2;
        this.zigsCJW = appCompatImageView3;
        this.ca3iT = appCompatImageView4;
        this.bBHqyf = textView;
        this.xnFvJEz = view3;
        this.cOkM2 = textView2;
        this.sRtu3PUY = appCompatTextView;
        this.ytgMq = appCompatTextView2;
        this.lw3QOa = textView3;
    }

    public static Gyx10a eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_item_group_channel, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Gyx10a eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = com.paytm.android.chat.JmXmcSi.avatarColumn;
        View viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a3 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = com.paytm.android.chat.JmXmcSi.ctaBarrier;
            Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (barrier != null) {
                i10 = com.paytm.android.chat.JmXmcSi.image_group_channel_list_cover;
                ChatHeadView chatHeadView = (ChatHeadView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (chatHeadView != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.img_item_channel_top;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.item_divider))) != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.iv_file_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = com.paytm.android.chat.JmXmcSi.iv_instrument;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView2 != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.iv_selected_icon;
                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (imageView2 != null) {
                                    i10 = com.paytm.android.chat.JmXmcSi.iv_status_icon;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatImageView3 != null) {
                                        i10 = com.paytm.android.chat.JmXmcSi.iv_verified_tick;
                                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatImageView4 != null) {
                                            i10 = com.paytm.android.chat.JmXmcSi.payCta;
                                            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.textBottomAnchor))) != null) {
                                                i10 = com.paytm.android.chat.JmXmcSi.text_group_channel_list_message;
                                                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView2 != null) {
                                                    i10 = com.paytm.android.chat.JmXmcSi.text_group_channel_list_subtitle;
                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView != null) {
                                                        i10 = com.paytm.android.chat.JmXmcSi.text_group_channel_list_topic;
                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (appCompatTextView2 != null) {
                                                            i10 = com.paytm.android.chat.JmXmcSi.tv_business_tag;
                                                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView3 != null) {
                                                                return new Gyx10a(constraintLayout, viewEszJ2B0a3, constraintLayout, barrier, chatHeadView, imageView, viewEszJ2B0a, appCompatImageView, appCompatImageView2, imageView2, appCompatImageView3, appCompatImageView4, textView, viewEszJ2B0a2, textView2, appCompatTextView, appCompatTextView2, textView3);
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
