package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class BgOcqi {
    public final com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd aXYSYCVY;
    public final p584t4.MY3jR eszJ2B0a;

    public BgOcqi(p584t4.MY3jR reminderEntry, com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd status) {
        Intrinsics.checkNotNullParameter(reminderEntry, "reminderEntry");
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = reminderEntry;
        this.aXYSYCVY = status;
    }

    public final com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BgOcqi)) {
            return false;
        }
        BgOcqi bgOcqi = (BgOcqi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bgOcqi.eszJ2B0a) && this.aXYSYCVY == bgOcqi.aXYSYCVY;
    }

    public final p584t4.MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ReminderEntryWithStatus(reminderEntry=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ")";
    }
}
