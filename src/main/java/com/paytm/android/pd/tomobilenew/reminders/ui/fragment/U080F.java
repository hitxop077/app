package com.paytm.android.pd.tomobilenew.reminders.ui.fragment;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements U080F {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -1795785200;
        }

        public String toString() {
            return "OnBackPressed";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements U080F {
        public final int aXYSYCVY;
        public final p674w4.GU39Hcg eszJ2B0a;

        public GU39Hcg(p674w4.GU39Hcg data, int i10) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && this.aXYSYCVY == gU39Hcg.aXYSYCVY;
        }

        public final p674w4.GU39Hcg eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "OnSetReminderClicked(data=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements U080F {
        public final String eszJ2B0a;

        public HicDZW(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnSuggestedReminderCardClicked(deeplink=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements U080F {
        public final int aXYSYCVY;
        public final p674w4.LNd998w eszJ2B0a;

        public LNd998w(p674w4.LNd998w reminderData, int i10) {
            Intrinsics.checkNotNullParameter(reminderData, "reminderData");
            this.eszJ2B0a = reminderData;
            this.aXYSYCVY = i10;
        }

        public final p674w4.LNd998w aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "OnMarkAsPaidClicked(reminderData=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements U080F {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return -1723510537;
        }

        public String toString() {
            return "AllowNotificationPermission";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements U080F {
        public final p674w4.LNd998w aXYSYCVY;
        public final int eLbhX59K;
        public final View eszJ2B0a;

        public N1vNRFSd(View view, p674w4.LNd998w reminderData, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(reminderData, "reminderData");
            this.eszJ2B0a = view;
            this.aXYSYCVY = reminderData;
            this.eLbhX59K = i10;
        }

        public final p674w4.LNd998w aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final View eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "OnMenuClicked(view=" + this.eszJ2B0a + ", reminderData=" + this.aXYSYCVY + ", index=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements U080F {
        public final p615u4.MY3jR eszJ2B0a;

        public RFQ3AA8(p615u4.MY3jR ctaType) {
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            this.eszJ2B0a = ctaType;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
        }

        public final p615u4.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnCreateReminderClicked(ctaType=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements U080F {
        public final int aXYSYCVY;
        public final p674w4.LNd998w eszJ2B0a;

        public W7Cnq5(p674w4.LNd998w data, int i10) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
        }

        public final p674w4.LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "OnPayClicked(data=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements U080F {
        public final String eszJ2B0a;

        public XbU7b(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OnOptedReminderCardClicked(deeplink=" + this.eszJ2B0a + ")";
        }
    }
}
