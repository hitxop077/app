package net.one97.paytm.passbook.common.compose;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GU39Hcg {
    public static final Unit dUI84(String str, androidx.compose.runtime.FjjWA4N fjjWA4N, Context context) {
        qLLw0g(fjjWA4N, true);
        if (str != null) {
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(context, str, null);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void ivfTYNl(java.lang.String r41, java.lang.String r42, androidx.compose.ui.JQAVH r43, androidx.compose.runtime.SFMiYa r44, int r45, int r46) {
        /*
            Method dump skipped, instruction units count: 870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.common.compose.GU39Hcg.ivfTYNl(java.lang.String, java.lang.String, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int, int):void");
    }

    public static final Unit oZ7qYn(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final boolean osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final boolean q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.text.QLaNltKD layoutResult) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        uTIfLNK0(fjjWA4N, layoutResult.rjljd6i());
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit zPJpxWz(String str, String str2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(str, str2, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
