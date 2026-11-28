package net.one97.paytm.phoenix.util;

import android.content.Intent;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FsJiNjAN {
    public static final FsJiNjAN eszJ2B0a = new FsJiNjAN();

    public final void aXYSYCVY(Intent intent, Ni.MY3jR activityRequestResultHandler, int i10, String title) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        Intrinsics.checkNotNullParameter(title, "title");
        if (TextUtils.isEmpty(title)) {
            activityRequestResultHandler.yxejkub(intent, i10, "paytmPickFile");
            return;
        }
        Intent intentCreateChooser = Intent.createChooser(intent, title);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        activityRequestResultHandler.yxejkub(intentCreateChooser, i10, "paytmPickFile");
    }

    public final Intent eszJ2B0a() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        intent.setType(p497q7.SFMiYa.ACCEPT_VALUE);
        return intent;
    }
}
