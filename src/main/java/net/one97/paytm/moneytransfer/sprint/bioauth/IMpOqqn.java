package net.one97.paytm.moneytransfer.sprint.bioauth;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class IMpOqqn {
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p168ff.MY3jR.values().length];
            try {
                iArr[p168ff.MY3jR.DARK_PATTERN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p168ff.MY3jR.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p168ff.MY3jR.CHECK_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final int aXYSYCVY(p168ff.MY3jR sheetVariant, boolean z10) {
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        int i10 = MY3jR.eszJ2B0a[sheetVariant.ordinal()];
        if (i10 == 1) {
            return z10 ? net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_dark_title_no_pin : net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_dark_title;
        }
        if (i10 == 2) {
            return z10 ? net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_inline_title_prefix_no_pin : net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_inline_title_prefix;
        }
        if (i10 == 3) {
            return z10 ? net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_check_balance_title_no_pin : net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_check_balance_title;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String eszJ2B0a(p168ff.MY3jR sheetVariant) {
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        int i10 = MY3jR.eszJ2B0a[sheetVariant.ordinal()];
        if (i10 == 1) {
            return "bioauth_title_dark";
        }
        if (i10 == 2) {
            return "bioauth_title_inline";
        }
        if (i10 == 3) {
            return "bioauth_title_passbook";
        }
        throw new NoWhenBranchMatchedException();
    }
}
