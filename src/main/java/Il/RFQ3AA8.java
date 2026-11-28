package Il;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.common.utils.ZnYtB8l;
import net.one97.paytm.recharge.di.helper.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends Il.MY3jR {
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public final String gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZnYtB8l {

        /* JADX INFO: renamed from: Il.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0085MY3jR extends FunctionReferenceImpl implements Function1 {
            public static final C0085MY3jR INSTANCE = new C0085MY3jR();

            public C0085MY3jR() {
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
            super(C0085MY3jR.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        String strJAM6dcNA = GTMLoader.eszJ2B0a.jAM6dcNA();
        this.gmzPK = strJAM6dcNA == null ? "" : strJAM6dcNA;
    }
}
