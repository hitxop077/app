package net.one97.paytm.passbook.utility;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class O5Z56VT6 {
    public static final void aXYSYCVY(p324kh.HicDZW hicDZW, CharSequence label) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        hicDZW.zYD7SXW6.setContentDescription(label);
        hicDZW.vo5p9AUA.setContentDescription(label);
        androidx.core.view.B7egvu.nZaGFW(hicDZW.zYD7SXW6, hicDZW.vo5p9AUA.getId());
    }

    public static final void eszJ2B0a(p324kh.HicDZW hicDZW, String error) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        hicDZW.fdmP9GD.setContentDescription(error);
        hicDZW.fdmP9GD.sendAccessibilityEvent(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
    }
}
