package net.one97.paytm.passbook.utility;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Q5YIo {
    public static final Q5YIo eszJ2B0a = new Q5YIo();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        No_Rule_Justified,
        Failed_DB_Removal;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    public final void eszJ2B0a(MY3jR loggingParams) {
        Intrinsics.checkNotNullParameter(loggingParams, "loggingParams");
        if (GTMLoader.eszJ2B0a.mnnFu()) {
            net.one97.paytm.passbook.MY3jR.C1718MY3jR.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), loggingParams.dUI84(), loggingParams.aXYSYCVY(), loggingParams.eLbhX59K(), loggingParams.zDWsfFRp(), loggingParams.ivfTYNl(), loggingParams.osx7Pl0E(), loggingParams.eszJ2B0a(), null, 128, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public String dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public String osx7Pl0E;
        public String zDWsfFRp;

        public MY3jR(String flowName, String customMessage, String customMessage1, String customMessage2, String additionalMessage, String customMessage3, String customMessage4) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(customMessage, "customMessage");
            Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
            Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
            Intrinsics.checkNotNullParameter(additionalMessage, "additionalMessage");
            Intrinsics.checkNotNullParameter(customMessage3, "customMessage3");
            Intrinsics.checkNotNullParameter(customMessage4, "customMessage4");
            this.eszJ2B0a = flowName;
            this.aXYSYCVY = customMessage;
            this.eLbhX59K = customMessage1;
            this.zDWsfFRp = customMessage2;
            this.ivfTYNl = additionalMessage;
            this.osx7Pl0E = customMessage3;
            this.dUI84 = customMessage4;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String dUI84() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84);
        }

        public final String eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode();
        }

        public final String ivfTYNl() {
            return this.osx7Pl0E;
        }

        public final String osx7Pl0E() {
            return this.dUI84;
        }

        public String toString() {
            return "UTHLoggingParams(flowName=" + this.eszJ2B0a + ", customMessage=" + this.aXYSYCVY + ", customMessage1=" + this.eLbhX59K + ", customMessage2=" + this.zDWsfFRp + ", additionalMessage=" + this.ivfTYNl + ", customMessage3=" + this.osx7Pl0E + ", customMessage4=" + this.dUI84 + ")";
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? "" : str7);
        }
    }
}
