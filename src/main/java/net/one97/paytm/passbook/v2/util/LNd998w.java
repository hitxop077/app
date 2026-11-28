package net.one97.paytm.passbook.v2.util;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements RFQ3AA8 {
    public final Context eszJ2B0a;

    public LNd998w(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // net.one97.paytm.passbook.v2.util.RFQ3AA8
    public String getString(int i10) {
        String string = this.eszJ2B0a.getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // net.one97.paytm.passbook.v2.util.RFQ3AA8
    public boolean isNetworkAvailable() {
        return p497q7.LNd998w.dhljW(this.eszJ2B0a);
    }
}
