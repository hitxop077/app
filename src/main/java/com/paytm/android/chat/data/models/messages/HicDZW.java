package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final String aXYSYCVY;
        public final W7Cnq5 eszJ2B0a;

        public AAnYcst(W7Cnq5 message, String uniqueId) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            this.eszJ2B0a = message;
            this.aXYSYCVY = uniqueId;
        }

        public static /* synthetic */ AAnYcst eLbhX59K(AAnYcst aAnYcst, W7Cnq5 w7Cnq5, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                w7Cnq5 = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                str = aAnYcst.aXYSYCVY;
            }
            return aAnYcst.eszJ2B0a(w7Cnq5, str);
        }

        @Override // com.paytm.android.chat.data.models.messages.HicDZW
        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final AAnYcst eszJ2B0a(W7Cnq5 message, String uniqueId) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            return new AAnYcst(message, uniqueId);
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "MessageItem(message=" + this.eszJ2B0a + ", uniqueId=" + this.aXYSYCVY + ")";
        }

        public final W7Cnq5 zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String date, String uniqueId) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            this.eszJ2B0a = date;
            this.aXYSYCVY = uniqueId;
        }

        @Override // com.paytm.android.chat.data.models.messages.HicDZW
        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "DateItem(date=" + this.eszJ2B0a + ", uniqueId=" + this.aXYSYCVY + ")";
        }
    }

    String aXYSYCVY();
}
