package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
class SafeProgressDialog extends ProgressDialog {
    private Activity mParentActivity;

    public SafeProgressDialog(Context context) {
        super(context);
        if (context instanceof Activity) {
            this.mParentActivity = (Activity) context;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity activity = this.mParentActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        super.dismiss();
    }
}
