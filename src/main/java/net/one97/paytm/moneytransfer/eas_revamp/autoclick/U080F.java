package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class U080F {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F {
        public static final AAnYcst aXYSYCVY = new AAnYcst();

        public AAnYcst() {
            super("instrument_level_error", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -1295697841;
        }

        public String toString() {
            return "InstrumentLevelError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends U080F {
        public static final LNd998w aXYSYCVY = new LNd998w();

        public LNd998w() {
            super("instrument_excluded", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return 1135285744;
        }

        public String toString() {
            return "SelectedInstrumentExcluded";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public static final MY3jR aXYSYCVY = new MY3jR();

        public MY3jR() {
            super("feature_disabled", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return 255928558;
        }

        public String toString() {
            return "FeatureDisabled";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends U080F {
        public static final N1vNRFSd aXYSYCVY = new N1vNRFSd();

        public N1vNRFSd() {
            super("selected_instrument_not_happy_case", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return -2063303229;
        }

        public String toString() {
            return "SelectedInstrumentNotHappyCase";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends U080F {
        public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

        public RFQ3AA8() {
            super("not_intent_flow", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -1041537671;
        }

        public String toString() {
            return "NotIntentFlow";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends U080F {
        public static final XbU7b aXYSYCVY = new XbU7b();

        public XbU7b() {
            super("single_bank_rule_not_met", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof XbU7b);
        }

        public int hashCode() {
            return -1138519539;
        }

        public String toString() {
            return "SingleBankRuleNotMet";
        }
    }

    public /* synthetic */ U080F(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public U080F(String str) {
        this.eszJ2B0a = str;
    }
}
