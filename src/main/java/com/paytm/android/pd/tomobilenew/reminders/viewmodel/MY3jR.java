package com.paytm.android.pd.tomobilenew.reminders.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 1758508184;
        }

        public String toString() {
            return "DismissNotificationBanner";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return 2008530299;
        }

        public String toString() {
            return "ToggleSuggestedReminders";
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1140MY3jR implements MY3jR {
        public static final C1140MY3jR eszJ2B0a = new C1140MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C1140MY3jR);
        }

        public int hashCode() {
            return 332045140;
        }

        public String toString() {
            return "CollapseSuggestedReminders";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final int aXYSYCVY;
        public final p674w4.GU39Hcg eszJ2B0a;

        public RFQ3AA8(p674w4.GU39Hcg data, int i10) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final p674w4.GU39Hcg eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "OnRemoveSuggestedReminder(data=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ")";
        }
    }
}
