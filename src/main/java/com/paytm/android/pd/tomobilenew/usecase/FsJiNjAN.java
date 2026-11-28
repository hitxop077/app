package com.paytm.android.pd.tomobilenew.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class FsJiNjAN {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public FsJiNjAN(boolean z10, boolean z11, boolean z12, long j10, long j11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
    }

    public final long aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FsJiNjAN)) {
            return false;
        }
        FsJiNjAN fsJiNjAN = (FsJiNjAN) obj;
        return this.eszJ2B0a == fsJiNjAN.eszJ2B0a && this.aXYSYCVY == fsJiNjAN.aXYSYCVY && this.eLbhX59K == fsJiNjAN.eLbhX59K && this.zDWsfFRp == fsJiNjAN.zDWsfFRp && this.ivfTYNl == fsJiNjAN.ivfTYNl;
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "ReminderState(showReminder=" + this.eszJ2B0a + ", animateReminder=" + this.aXYSYCVY + ", showTooltip=" + this.eLbhX59K + ", showAfterMillis=" + this.zDWsfFRp + ", autoDismissMills=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
