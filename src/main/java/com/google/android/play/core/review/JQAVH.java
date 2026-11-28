package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import b8fb4bsn.AXWzg4r;
import b8fb4bsn.XR9Xco;
import com.google.android.gms.tasks.Task;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH {
    public static final b8fb4bsn.HicDZW eLbhX59K = new b8fb4bsn.HicDZW("ReviewService");
    public final String aXYSYCVY;
    public AXWzg4r eszJ2B0a;

    public JQAVH(Context context) {
        this.aXYSYCVY = context.getPackageName();
        if (XR9Xco.eszJ2B0a(context)) {
            this.eszJ2B0a = new AXWzg4r(context, eLbhX59K, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage(SFConstants.COM_ANDROID_VENDING), XbU7b.eszJ2B0a, null, null);
        }
    }

    public final Task eszJ2B0a() {
        b8fb4bsn.HicDZW hicDZW = eLbhX59K;
        hicDZW.zDWsfFRp("requestInAppReview (%s)", this.aXYSYCVY);
        if (this.eszJ2B0a == null) {
            hicDZW.aXYSYCVY("Play Store app is either not installed or not the official version", new Object[0]);
            return a4dh7ol.Lx1jI.ivfTYNl(new MY3jR(-1));
        }
        a4dh7ol.HicDZW hicDZW2 = new a4dh7ol.HicDZW();
        this.eszJ2B0a.mTWLV(new W7Cnq5(this, hicDZW2, hicDZW2), hicDZW2);
        return hicDZW2.eszJ2B0a();
    }
}
