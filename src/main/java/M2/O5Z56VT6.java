package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytm.android.chat.view.ChatHeadView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 implements qxqs40.MY3jR {
    public final ChatHeadView gmzPK;
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;
    public final TextView xINpNt2d;
    public final ImageView zYD7SXW6;

    public O5Z56VT6(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ChatHeadView chatHeadView, ImageView imageView, TextView textView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
        this.gmzPK = chatHeadView;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView;
    }

    public static O5Z56VT6 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_item_select_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static O5Z56VT6 eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.cl_pic_bg;
        RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.img_item_black_message_invite;
            ChatHeadView chatHeadView = (ChatHeadView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (chatHeadView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.img_selected;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.tv_item_black_message_name;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        return new O5Z56VT6((RelativeLayout) view, relativeLayout, chatHeadView, imageView, textView);
                    }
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
