package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg implements qxqs40.MY3jR {
    public final View njNibPNp;
    public final View vo5p9AUA;

    public GU39Hcg(View view, View view2) {
        this.njNibPNp = view;
        this.vo5p9AUA = view2;
    }

    public static GU39Hcg aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_channel_divider, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        if (view != null) {
            return new GU39Hcg(view, view);
        }
        throw new NullPointerException("rootView");
    }

    @Override // qxqs40.MY3jR
    public View getRoot() {
        return this.njNibPNp;
    }
}
