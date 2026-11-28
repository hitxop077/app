package p138ef;

import Vn.ZbNvtLI;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import p168ff.MY3jR;
import p199gf.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd implements XbU7b {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final MY3jR zDWsfFRp;

    public N1vNRFSd(Context context, String category, String verticalId, MY3jR sheetVariant, String variantTag, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        Intrinsics.checkNotNullParameter(variantTag, "variantTag");
        this.eszJ2B0a = context;
        this.aXYSYCVY = category;
        this.eLbhX59K = verticalId;
        this.zDWsfFRp = sheetVariant;
        this.ivfTYNl = variantTag;
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
    }

    public static /* synthetic */ void q1ORKN(N1vNRFSd n1vNRFSd, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        n1vNRFSd.qLLw0g(str, str2, str3, str4, str5, str6);
    }

    @Override // p138ef.XbU7b
    public void aXYSYCVY(String str, NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        analyticsState.wtGiK9b(true);
        q1ORKN(this, "BioAuth bottomsheet dismissed", ZbNvtLI.eszJ2B0a.pgvA2PRh(), "tpap_bioauth_activation_bottomsheet", this.osx7Pl0E, str, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void dUI84(String str) {
        q1ORKN(this, "BioAuth activation success", ZbNvtLI.eszJ2B0a.mMVNn(), "tpap_bioauth_activation_success", this.osx7Pl0E, str, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void eLbhX59K() {
        q1ORKN(this, "BioAuth activate CTA clicked", ZbNvtLI.eszJ2B0a.gKMtu(), "tpap_bioauth_activation_bottomsheet", this.osx7Pl0E, null, null, 48, null);
    }

    @Override // p138ef.XbU7b
    public void eszJ2B0a(NUIvmoc analyticsState) {
        String str;
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        if (analyticsState.aXYSYCVY() || analyticsState.rjljd6i() || (str = this.osx7Pl0E) == null || StringsKt.isBlank(str)) {
            return;
        }
        analyticsState.sgXstV(true);
        q1ORKN(this, "BioAuth info bottomsheet impression", ZbNvtLI.eszJ2B0a.vod7XQu(), "tpap_bioauth_product_detail_bottomsheet", this.osx7Pl0E, null, null, 48, null);
    }

    @Override // p138ef.XbU7b
    public void ivfTYNl(NUIvmoc analyticsState) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        analyticsState.wtGiK9b(true);
        q1ORKN(this, "BioAuth common library cancelled", ZbNvtLI.eszJ2B0a.bU6Itg(), "tpap_bioauth_activation_bottomsheet", this.osx7Pl0E, this.ivfTYNl, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void oZ7qYn() {
        q1ORKN(this, "BioAuth continue with UPI PIN clicked", ZbNvtLI.eszJ2B0a.aWpVMptR(), "tpap_bioauth_activation_bottomsheet", this.osx7Pl0E, this.dUI84, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void osx7Pl0E(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        q1ORKN(this, "BioAuth error back to home clicked", ZbNvtLI.eszJ2B0a.c6hwpH(), "tpap_bioauth_activation_error", errorCode, this.osx7Pl0E, null, 32, null);
    }

    public final void qLLw0g(String str, String str2, String str3, String str4, String str5, String str6) {
        AnalyticsEventBuilder analyticsEventBuilderValue = new AnalyticsEventBuilder(str).action(str2).category(this.aXYSYCVY).screenName(str3).verticalId(this.eLbhX59K).label(1, this.ivfTYNl).value(this.ivfTYNl);
        if (str4 != null) {
            analyticsEventBuilderValue.label(2, str4);
        }
        if (str5 != null) {
            analyticsEventBuilderValue.label(3, str5);
        }
        if (str6 != null) {
            analyticsEventBuilderValue.label(4, str6);
        }
        analyticsEventBuilderValue.logMoneyTransferEvent(this.eszJ2B0a);
    }

    @Override // p138ef.XbU7b
    public void rjljd6i() {
        q1ORKN(this, "BioAuth common library opened", ZbNvtLI.eszJ2B0a.ngrMjD(), "tpap_bioauth_activation_bottomsheet", this.osx7Pl0E, this.ivfTYNl, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void zDWsfFRp(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        q1ORKN(this, "BioAuth error try again clicked", ZbNvtLI.eszJ2B0a.aZBFIJk(), "tpap_bioauth_activation_error", errorCode, this.osx7Pl0E, null, 32, null);
    }

    @Override // p138ef.XbU7b
    public void zPJpxWz(String errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        qLLw0g("BioAuth activation failure", ZbNvtLI.eszJ2B0a.iexOGLAG(), "tpap_bioauth_activation_error", errorCode, str, this.osx7Pl0E);
    }
}
