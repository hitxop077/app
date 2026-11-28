package bvyou;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends MY3jR {
    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public MY3jR.C0774MY3jR aXYSYCVY(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, input) == 0) {
            return new MY3jR.C0774MY3jR(Boolean.TRUE);
        }
        return null;
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public Boolean eLbhX59K(int i10, Intent intent) {
        if (intent == null || i10 != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z10 = false;
        if (intArrayExtra != null) {
            for (int i11 : intArrayExtra) {
                if (i11 == 0) {
                    z10 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Intent eszJ2B0a(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return GU39Hcg.eszJ2B0a.eszJ2B0a(new String[]{input});
    }
}
