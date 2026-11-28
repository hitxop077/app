package com.paytm.android.chat.viewmodels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1047AAnYcst implements AAnYcst {
        public static final C1047AAnYcst eszJ2B0a = new C1047AAnYcst();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eszJ2B0a;

        public RFQ3AA8(boolean z10, boolean z11) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ RFQ3AA8(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final com.paytm.android.chat.utils.UjGBKKw aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String message, com.paytm.android.chat.utils.UjGBKKw snackBarVariant) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
            this.eszJ2B0a = message;
            this.aXYSYCVY = snackBarVariant;
        }

        public final com.paytm.android.chat.utils.UjGBKKw aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? com.paytm.android.chat.utils.UjGBKKw.ERROR : ujGBKKw);
        }
    }
}
