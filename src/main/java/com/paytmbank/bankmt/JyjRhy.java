package com.paytmbank.bankmt;

import android.text.TextUtils;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JyjRhy extends TYys0Y {
    public static final MY3jR eTQUrp = new MY3jR(null);
    public static final String nyeBEo;
    public String eImdmIyv = "OTHERS";
    public boolean mK94T;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        String simpleName = JyjRhy.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        nyeBEo = simpleName;
    }

    public JyjRhy(PBCommonNetworkCall.VerticalId verticalId) {
        if (verticalId != null) {
            this.qLLw0g = verticalId;
        }
    }

    public final void c1pvtY(boolean z10) {
        this.mK94T = z10;
    }

    public final void eImdmIyv(String mMode) {
        Intrinsics.checkNotNullParameter(mMode, "mMode");
        if (TextUtils.isEmpty(mMode)) {
            return;
        }
        this.eImdmIyv = mMode;
    }
}
