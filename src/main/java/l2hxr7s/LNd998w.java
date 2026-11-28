package l2hxr7s;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements HicDZW {
    public final Context zDWsfFRp;

    public LNd998w(Context context) {
        this.zDWsfFRp = context;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && Intrinsics.areEqual(this.zDWsfFRp, ((LNd998w) obj).zDWsfFRp);
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode();
    }

    @Override // l2hxr7s.HicDZW
    public Object zDWsfFRp(Continuation continuation) {
        DisplayMetrics displayMetrics = this.zDWsfFRp.getResources().getDisplayMetrics();
        RFQ3AA8.MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new GU39Hcg(mY3jREszJ2B0a, mY3jREszJ2B0a);
    }
}
