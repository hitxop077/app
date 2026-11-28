package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.view.ChatHeadView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final ChatHeadView gmzPK;
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;
    public final TextView xINpNt2d;
    public final RecyclerView zYD7SXW6;

    public AXWzg4r(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ChatHeadView chatHeadView, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
        this.gmzPK = chatHeadView;
        this.zYD7SXW6 = recyclerView;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
    }

    public static AXWzg4r eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_item_send_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AXWzg4r eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.cl_pic_bg;
        RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.img_item_send_invite;
            ChatHeadView chatHeadView = (ChatHeadView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (chatHeadView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.rv_item_send_contacts;
                RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.tv_item_add_contacts;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.tv_item_send_name;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            return new AXWzg4r((RelativeLayout) view, relativeLayout, chatHeadView, recyclerView, textView, textView2);
                        }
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
