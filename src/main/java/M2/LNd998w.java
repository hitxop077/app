package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final TextView ca3iT;
    public final RelativeLayout dNE3s;
    public final ImageView fdmP9GD;
    public final LinearLayout gmzPK;
    public final RecyclerView i2VlO;
    public final RelativeLayout njNibPNp;
    public final RecyclerView pz7TsV;
    public final ImageView vo5p9AUA;
    public final Jg4Z0Io9 vskcqLTQ;
    public final LinearLayout xINpNt2d;
    public final View xnFvJEz;
    public final EditText zYD7SXW6;
    public final TextView zigsCJW;

    public LNd998w(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, EditText editText, LinearLayout linearLayout2, ImageView imageView2, Jg4Z0Io9 jg4Z0Io9, RecyclerView recyclerView, RelativeLayout relativeLayout2, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, View view) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = editText;
        this.xINpNt2d = linearLayout2;
        this.fdmP9GD = imageView2;
        this.vskcqLTQ = jg4Z0Io9;
        this.pz7TsV = recyclerView;
        this.dNE3s = relativeLayout2;
        this.i2VlO = recyclerView2;
        this.zigsCJW = textView;
        this.ca3iT = textView2;
        this.bBHqyf = textView3;
        this.xnFvJEz = view;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static LNd998w eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = com.paytm.android.chat.JmXmcSi.btnClearSearch;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.btn_messages_next;
            LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = com.paytm.android.chat.JmXmcSi.friend_search_edit;
                EditText editText = (EditText) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (editText != null) {
                    i10 = com.paytm.android.chat.JmXmcSi.friend_search_lin;
                    LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (linearLayout2 != null) {
                        i10 = com.paytm.android.chat.JmXmcSi.img_friend_search;
                        ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.layoutNoSearchResults))) != null) {
                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a = Jg4Z0Io9.eszJ2B0a(viewEszJ2B0a);
                            i10 = com.paytm.android.chat.JmXmcSi.recycler_group_channel_search_list;
                            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (recyclerView != null) {
                                i10 = com.paytm.android.chat.JmXmcSi.rl_new_message_title;
                                RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (relativeLayout != null) {
                                    i10 = com.paytm.android.chat.JmXmcSi.rv_selected_contacts;
                                    RecyclerView recyclerView2 = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (recyclerView2 != null) {
                                        i10 = com.paytm.android.chat.JmXmcSi.tv_after_the_search;
                                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView != null) {
                                            i10 = com.paytm.android.chat.JmXmcSi.tv_friend_search;
                                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView2 != null) {
                                                i10 = com.paytm.android.chat.JmXmcSi.tv_select_contacts;
                                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView3 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = com.paytm.android.chat.JmXmcSi.view_divider))) != null) {
                                                    return new LNd998w((RelativeLayout) view, imageView, linearLayout, editText, linearLayout2, imageView2, jg4Z0Io9EszJ2B0a, recyclerView, relativeLayout, recyclerView2, textView, textView2, textView3, viewEszJ2B0a2);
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

    public static LNd998w zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_activity_search_send_contacts, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
