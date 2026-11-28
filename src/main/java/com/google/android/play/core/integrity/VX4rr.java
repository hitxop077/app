package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr implements RFQ3AA8.LNd998w {
    public final /* synthetic */ long aXYSYCVY;
    public final /* synthetic */ int eLbhX59K;
    public final /* synthetic */ long eszJ2B0a;
    public final /* synthetic */ ZnYtB8l zDWsfFRp;

    public VX4rr(ZnYtB8l znYtB8l, long j10, long j11, int i10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = i10;
        Objects.requireNonNull(znYtB8l);
        this.zDWsfFRp = znYtB8l;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.LNd998w
    public final Task eszJ2B0a(RFQ3AA8.N1vNRFSd n1vNRFSd) {
        return this.zDWsfFRp.eszJ2B0a.zDWsfFRp(n1vNRFSd, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }
}
