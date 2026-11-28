package com.paytm.android.pd.tomobilenew.usecase;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class CWlPQz9u {
    public final Date aXYSYCVY;
    public final p584t4.MY3jR eszJ2B0a;

    public CWlPQz9u(p584t4.MY3jR reminderEntry, Date dueDate) {
        Intrinsics.checkNotNullParameter(reminderEntry, "reminderEntry");
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        this.eszJ2B0a = reminderEntry;
        this.aXYSYCVY = dueDate;
    }

    public final p584t4.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, cWlPQz9u.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, cWlPQz9u.aXYSYCVY);
    }

    public final Date eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ReminderEntryWithDueDate(reminderEntry=" + this.eszJ2B0a + ", dueDate=" + this.aXYSYCVY + ")";
    }
}
