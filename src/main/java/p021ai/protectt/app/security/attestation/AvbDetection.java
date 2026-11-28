package p021ai.protectt.app.security.attestation;

import Ac.RFQ3AA8;
import Z9.Ncz6mJ;
import klo.yui.bnm.NativeInteractor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lai/protectt/app/security/attestation/AvbDetection;", "", "()V", AvbDetection.AVB_TAG, "", "check", "", "rule", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "label", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AvbDetection {
    public static final String AVB_TAG = "AVB_TAG";
    public static final AvbDetection INSTANCE = new AvbDetection();

    private AvbDetection() {
    }

    private final String label(Rule rule) {
        int ruleid = rule.getRuleid();
        String title = rule.getTitle();
        if (title == null) {
            title = RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        return "rule=" + ruleid + "(" + title + ")";
    }

    public final void check(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        try {
            String string = StringsKt.trim((CharSequence) NativeInteractor.INSTANCE.avbTamperNative()).toString();
            if (string.length() == 0) {
                return;
            }
            Ncz6mJ.xAepMXB(rule, string);
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, AVB_TAG, label(rule) + " skipped - check error: " + th2, null, 4, null);
        }
    }
}
