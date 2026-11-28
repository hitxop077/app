package p468p8;

import android.view.View;
import com.paytmbank.networkmodule.activity.PBCommonNetworkDialogActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements View.OnClickListener {
    public final /* synthetic */ PBCommonNetworkDialogActivity njNibPNp;

    public MY3jR(PBCommonNetworkDialogActivity pBCommonNetworkDialogActivity) {
        this.njNibPNp = pBCommonNetworkDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PBCommonNetworkDialogActivity pBCommonNetworkDialogActivity = this.njNibPNp;
        boolean z10 = pBCommonNetworkDialogActivity.ca3iT;
        if (z10 && z10) {
            pBCommonNetworkDialogActivity.eszJ2B0a();
        }
        this.njNibPNp.finish();
    }
}
