package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JmXmcSi implements qxqs40.MY3jR {
    public final CheckBox gmzPK;
    public final FrameLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView zYD7SXW6;

    public JmXmcSi(FrameLayout frameLayout, ImageView imageView, CheckBox checkBox, TextView textView) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = checkBox;
        this.zYD7SXW6 = textView;
    }

    public static JmXmcSi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_item_send_more_number_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.img_phone_icon;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.rb_item_send_selected;
            CheckBox checkBox = (CheckBox) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (checkBox != null) {
                i10 = com.paytm.android.chat.JmXmcSi.tv_item_send_phone;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    return new JmXmcSi((FrameLayout) view, imageView, checkBox, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
