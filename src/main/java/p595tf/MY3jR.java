package p595tf;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: tf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2263MY3jR implements RFQ3AA8 {
        public final /* synthetic */ Function1 eszJ2B0a;

        public C2263MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            this.eszJ2B0a.invoke(drawable);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.invoke(null);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void eszJ2B0a(boolean z10, String url, Function1 onResult) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!z10 || StringsKt.isBlank(url)) {
            onResult.invoke(null);
            return;
        }
        try {
            VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a), url, null, 2, null), "TPAP_MONEYTRANSFER", null, 2, null).gbFHS2(null, new C2263MY3jR(onResult));
        } catch (Exception unused) {
            onResult.invoke(null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
