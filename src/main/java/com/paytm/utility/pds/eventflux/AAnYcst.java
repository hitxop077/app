package com.paytm.utility.pds.eventflux;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends com.paytm.eventflux.sdk.GU39Hcg {
    public final M7.LNd998w aXYSYCVY;
    public final int eLbhX59K;
    public final EventType eszJ2B0a;
    public final boolean zDWsfFRp;

    public /* synthetic */ AAnYcst(EventType eventType, M7.LNd998w lNd998w, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eventType, (i11 & 2) != 0 ? null : lNd998w, i10, (i11 & 8) != 0 ? false : z10);
    }

    public final boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final EventType eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final M7.LNd998w zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public AAnYcst(EventType pdsEventType, M7.LNd998w lNd998w, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(pdsEventType, "pdsEventType");
        this.eszJ2B0a = pdsEventType;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = i10;
        this.zDWsfFRp = z10;
    }
}
