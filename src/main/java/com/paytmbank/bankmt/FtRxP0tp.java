package com.paytmbank.bankmt;

import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FtRxP0tp {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public FtRxP0tp(PBCommonNetworkCall.MethodType method, PBCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(null, null, null, null, null, null, null, null, null, false, false, 2047, null);
        this.eszJ2B0a = qq2TyU2J;
        qq2TyU2J.eszJ2B0a(method);
        qq2TyU2J.aXYSYCVY(vertical);
    }

    public final FtRxP0tp aXYSYCVY(PBNetworkDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.eszJ2B0a.eLbhX59K(model);
        return this;
    }

    public final FtRxP0tp eLbhX59K(String requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.eszJ2B0a.zDWsfFRp(requestBody);
        return this;
    }

    public final ZKBAd eszJ2B0a() {
        return ZKBAd.fdmP9GD.eszJ2B0a(this.eszJ2B0a);
    }

    public final FtRxP0tp ivfTYNl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.eszJ2B0a.dUI84(url);
        return this;
    }

    public final FtRxP0tp zDWsfFRp(Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.eszJ2B0a.ivfTYNl(headers);
        return this;
    }
}
