package Hl;

import android.content.Context;
import android.os.AsyncTask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.common.utils.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements Hl.MY3jR {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final Context njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZnYtB8l {

        /* JADX INFO: renamed from: Hl.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0073MY3jR extends FunctionReferenceImpl implements Function1 {
            public static final C0073MY3jR INSTANCE = new C0073MY3jR();

            public C0073MY3jR() {
                super(1, RFQ3AA8.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final RFQ3AA8 invoke(Context p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                return new RFQ3AA8(p10);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
            super(C0073MY3jR.INSTANCE);
        }
    }

    public RFQ3AA8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: Hl.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.aXYSYCVY(this.njNibPNp);
            }
        });
    }

    public static final void aXYSYCVY(RFQ3AA8 rfq3aa8) {
        El.MY3jR.eszJ2B0a.eszJ2B0a(rfq3aa8.njNibPNp);
    }

    @Override // Hl.MY3jR
    public boolean osx7Pl0E() {
        String string;
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = this.njNibPNp.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo("sso_token=", "", true);
        return (strBsO5Vo == null || (string = StringsKt.trim((CharSequence) strBsO5Vo).toString()) == null || string.length() <= 0) ? false : true;
    }
}
