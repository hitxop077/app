package C5;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk {
    public p585t5.RFQ3AA8.C2256RFQ3AA8 eszJ2B0a;

    public static final void eLbhX59K(VI3TfJlk vI3TfJlk, Exception it2) {
        int i10;
        Intrinsics.checkNotNullParameter(it2, "it");
        NUIvmoc.eszJ2B0a();
        try {
            i10 = Integer.parseInt(new Regex(":(.)*").replace(StringsKt.replace$default(String.valueOf(it2.getMessage()), "\n", "", false, 4, (Object) null), ""));
        } catch (Exception unused) {
            i10 = 0;
        }
        it2.getMessage();
        p585t5.RFQ3AA8.C2256RFQ3AA8 c2256rfq3aa8 = vI3TfJlk.eszJ2B0a;
        if (c2256rfq3aa8 != null) {
            c2256rfq3aa8.wZvYQ(i10, new Exception("Google Integrity Exception:" + i10));
        }
    }

    public static final Unit eszJ2B0a(VI3TfJlk vI3TfJlk, IntegrityTokenResponse integrityTokenResponse) {
        NUIvmoc.ivfTYNl = System.currentTimeMillis() - NUIvmoc.zDWsfFRp;
        p585t5.RFQ3AA8.C2256RFQ3AA8 c2256rfq3aa8 = vI3TfJlk.eszJ2B0a;
        if (c2256rfq3aa8 != null) {
            String strEszJ2B0a = integrityTokenResponse.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "token(...)");
            c2256rfq3aa8.kOOHmYh(strEszJ2B0a);
        }
        return Unit.INSTANCE;
    }

    public static final void ivfTYNl(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a = null;
    }

    public final void osx7Pl0E(p585t5.RFQ3AA8.C2256RFQ3AA8 integrityListener) {
        Intrinsics.checkNotNullParameter(integrityListener, "integrityListener");
        this.eszJ2B0a = integrityListener;
    }

    public final void zDWsfFRp(Context context, p585t5.W7Cnq5 config, String nonce) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        NUIvmoc.zDWsfFRp = System.currentTimeMillis();
        IntegrityManager integrityManagerCreate = IntegrityManagerFactory.create(context);
        Intrinsics.checkNotNullExpressionValue(integrityManagerCreate, "create(...)");
        Task<IntegrityTokenResponse> taskRequestIntegrityToken = integrityManagerCreate.requestIntegrityToken(config.ivfTYNl() != 0 ? IntegrityTokenRequest.builder().setNonce(nonce).setCloudProjectNumber(config.ivfTYNl()).build() : IntegrityTokenRequest.builder().setNonce(nonce).build());
        Intrinsics.checkNotNullExpressionValue(taskRequestIntegrityToken, "requestIntegrityToken(...)");
        final Function1 function1 = new Function1() { // from class: C5.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.eszJ2B0a(this.njNibPNp, (IntegrityTokenResponse) obj);
            }
        };
        taskRequestIntegrityToken.oZ7qYn(new OnSuccessListener() { // from class: C5.SFMiYa
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                VI3TfJlk.ivfTYNl(function1, obj);
            }
        });
        taskRequestIntegrityToken.ivfTYNl(new OnFailureListener() { // from class: C5.U080F
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                VI3TfJlk.eLbhX59K(this.eszJ2B0a, exc);
            }
        });
    }
}
