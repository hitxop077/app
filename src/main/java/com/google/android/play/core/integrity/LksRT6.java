package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends com.google.android.play.integrity.internal.CWlPQz9u {
    public final com.google.android.play.integrity.internal.XbU7b fdmP9GD;
    public final AjKBk gmzPK;
    public final com.google.android.play.integrity.internal.FsJiNjAN njNibPNp = new com.google.android.play.integrity.internal.FsJiNjAN("RequestDialogCallbackImpl");
    public final String vo5p9AUA;
    public final Activity xINpNt2d;
    public final a4dh7ol.HicDZW zYD7SXW6;

    public LksRT6(Context context, AjKBk ajKBk, Activity activity, a4dh7ol.HicDZW hicDZW, com.google.android.play.integrity.internal.XbU7b xbU7b) {
        this.vo5p9AUA = context.getPackageName();
        this.gmzPK = ajKBk;
        this.zYD7SXW6 = hicDZW;
        this.xINpNt2d = activity;
        this.fdmP9GD = xbU7b;
    }

    @Override // com.google.android.play.integrity.internal.BgOcqi
    public final void dUI84(Bundle bundle) {
        com.google.android.play.integrity.internal.XbU7b xbU7b = this.fdmP9GD;
        a4dh7ol.HicDZW hicDZW = this.zYD7SXW6;
        xbU7b.bsO5Vo(hicDZW);
        String str = this.vo5p9AUA;
        com.google.android.play.integrity.internal.FsJiNjAN fsJiNjAN = this.njNibPNp;
        fsJiNjAN.zDWsfFRp("onRequestDialog(%s)", str);
        ApiException apiExceptionEszJ2B0a = this.gmzPK.eszJ2B0a(bundle);
        if (apiExceptionEszJ2B0a != null) {
            hicDZW.zDWsfFRp(apiExceptionEszJ2B0a);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            fsJiNjAN.aXYSYCVY("onRequestDialog(%s): got null dialog intent", str);
            hicDZW.ivfTYNl(0);
            return;
        }
        Activity activity = this.xINpNt2d;
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new aw(this, xbU7b.eLbhX59K()));
        fsJiNjAN.eszJ2B0a("Starting dialog intent...", new Object[0]);
        activity.startActivityForResult(intent, 0);
    }
}
