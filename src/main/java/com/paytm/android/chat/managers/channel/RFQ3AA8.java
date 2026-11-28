package com.paytm.android.chat.managers.channel;

import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public final Throwable eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Throwable exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "exc");
            this.eszJ2B0a = exc;
        }

        public final Throwable eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final MobileNumberChatPayeeUser eLbhX59K;
        public final U080F eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(U080F channel, boolean z10, MobileNumberChatPayeeUser mobileNumberChatPayeeUser) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.eszJ2B0a = channel;
            this.aXYSYCVY = z10;
            this.eLbhX59K = mobileNumberChatPayeeUser;
        }

        public final MobileNumberChatPayeeUser aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
