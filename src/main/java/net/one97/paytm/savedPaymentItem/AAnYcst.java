package net.one97.paytm.savedPaymentItem;

import android.view.View;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends net.one97.paytm.savedPaymentItem.MY3jR implements View.OnClickListener {
    public MY3jR gmzPK;
    public p778zm.AAnYcst vo5p9AUA;
    public RelativeLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(p778zm.AAnYcst aAnYcst);
    }

    public AAnYcst(p778zm.AAnYcst mSavedCard, MY3jR iDisableDeleteSavedCard) {
        Intrinsics.checkNotNullParameter(mSavedCard, "mSavedCard");
        Intrinsics.checkNotNullParameter(iDisableDeleteSavedCard, "iDisableDeleteSavedCard");
        this.vo5p9AUA = mSavedCard;
        this.gmzPK = iDisableDeleteSavedCard;
    }

    @Override // net.one97.paytm.savedPaymentItem.MY3jR
    public int getLayoutId() {
        return R.layout.delete_disable_option_bs_dialog;
    }

    @Override // net.one97.paytm.savedPaymentItem.MY3jR
    public void initView() {
        wPmIc((RelativeLayout) getMView().findViewById(R.id.rl_delete));
        lF33E().setOnClickListener(this);
    }

    public final RelativeLayout lF33E() {
        RelativeLayout relativeLayout = this.zYD7SXW6;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rlDeleteView");
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null || view.getId() != R.id.rl_delete) {
            return;
        }
        dismiss();
        this.gmzPK.eszJ2B0a(this.vo5p9AUA);
    }

    public final void wPmIc(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.zYD7SXW6 = relativeLayout;
    }
}
