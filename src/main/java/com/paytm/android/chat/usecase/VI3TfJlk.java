package com.paytm.android.chat.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VI3TfJlk {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends VI3TfJlk {
        public final MTSDKReceiverDetail aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String source, MTSDKReceiverDetail receiver) {
            super(source, null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            this.aXYSYCVY = receiver;
        }

        public final MTSDKReceiverDetail aXYSYCVY() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final EnumC1014MY3jR zDWsfFRp;

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC1014MY3jR {
            TIMEOUT,
            OTHER;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<EnumC1014MY3jR> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String source, String str, String errorType, EnumC1014MY3jR errorCause) {
            super(source, null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(errorCause, "errorCause");
            this.aXYSYCVY = str;
            this.eLbhX59K = errorType;
            this.zDWsfFRp = errorCause;
        }

        public final EnumC1014MY3jR aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends VI3TfJlk {
        public final boolean aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String source, boolean z10) {
            super(source, null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }
    }

    public /* synthetic */ VI3TfJlk(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public VI3TfJlk(String str) {
        this.eszJ2B0a = str;
    }
}
