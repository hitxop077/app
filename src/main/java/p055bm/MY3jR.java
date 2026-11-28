package p055bm;

import Il.AAnYcst;
import Ml.JQAVH;
import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.common.utils.BgOcqi;
import net.one97.paytm.recharge.common.utils.QChIE25g;
import net.one97.paytm.recharge.common.utils.UvR31Td;
import net.one97.paytm.recharge.common.utils.ZnYtB8l;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRInstantOperator;
import p451om.LNd998w;
import p497q7.Bv3FS;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends AAnYcst implements RFQ3AA8 {
    public static final C0769MY3jR xINpNt2d = new C0769MY3jR(null);

    /* JADX INFO: renamed from: bm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0769MY3jR extends ZnYtB8l {

        /* JADX INFO: renamed from: bm.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0770MY3jR extends FunctionReferenceImpl implements Function1 {
            public static final C0770MY3jR INSTANCE = new C0770MY3jR();

            public C0770MY3jR() {
                super(1, MY3jR.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MY3jR invoke(Context p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                return new MY3jR(p10);
            }
        }

        public /* synthetic */ C0769MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0769MY3jR() {
            super(C0770MY3jR.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // p055bm.RFQ3AA8
    public void aXYSYCVY(String tag, JQAVH responseListener, String mobileNumber, Object obj) {
        LNd998w lNd998wRjljd6i;
        LNd998w lNd998wRjljd6i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        BgOcqi.eszJ2B0a.eszJ2B0a(tag, obj);
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        String strZDWsfFRp = gTMLoader.zDWsfFRp();
        if (!URLUtil.isValidUrl(strZDWsfFRp)) {
            if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
                lNd998wRjljd6i.q1ORKN("INVALID_URL");
            }
            responseListener.pz7TsV(tag, 0, null, new QChIE25g(), obj);
            return;
        }
        if (Lx1jI.eGN7m5(osx7Pl0E())) {
            Nl.LNd998w.zDWsfFRp(osx7Pl0E()).eszJ2B0a(new Nl.AAnYcst(tag, Uri.parse(strZDWsfFRp).buildUpon().appendQueryParameter("client", "androidapp").appendQueryParameter("version", Bv3FS.qLLw0g(osx7Pl0E())).appendQueryParameter("number", mobileNumber).build().toString(), responseListener, new CJRInstantOperator(), null, obj, gTMLoader.gOqrBax(), 0));
            return;
        }
        if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i2 = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
            lNd998wRjljd6i2.q1ORKN("NO_CONNECTION");
        }
        responseListener.pz7TsV(tag, 0, null, new UvR31Td(false, 1, null), obj);
    }
}
