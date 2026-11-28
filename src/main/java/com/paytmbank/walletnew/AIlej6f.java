package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AIlej6f {
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: com.paytmbank.walletnew.SFO40
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AIlej6f.eszJ2B0a();
        }
    });

    public static final Context eszJ2B0a() {
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return applicationContext;
    }

    public void aXYSYCVY(GMtmhHQ request, String url, PBNetworkDataModel model, SKLHgO6 errorListener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        if (HPlog.yxejkub(zDWsfFRp())) {
            HTkVBZ3.eszJ2B0a(zDWsfFRp()).aXYSYCVY(request);
        } else {
            errorListener.onErrorResponse(5001, model, new YPDRna(url, request));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eLbhX59K(String url, PBNetworkDataModel model, Void r14, Map map, String str, HQRREN listener, SKLHgO6 errorListener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        aXYSYCVY(new MwFCYRl(url, listener, errorListener, model, (Map) r14, map, str, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, "BaseRepository"), url, model, errorListener);
    }

    public final Context zDWsfFRp() {
        return (Context) this.eszJ2B0a.getValue();
    }
}
