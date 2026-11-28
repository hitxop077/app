package com.google.android.play.core.review;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements AAnYcst {
    public final Handler aXYSYCVY = new Handler(Looper.getMainLooper());
    public final JQAVH eszJ2B0a;

    public N1vNRFSd(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
    }

    @Override // com.google.android.play.core.review.AAnYcst
    public final Task aXYSYCVY(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo.aXYSYCVY()) {
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.eszJ2B0a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        intent.putExtra("result_receiver", new zzc(this, this.aXYSYCVY, hicDZW));
        activity.startActivity(intent);
        return hicDZW.eszJ2B0a();
    }

    @Override // com.google.android.play.core.review.AAnYcst
    public final Task eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
