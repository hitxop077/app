package com.paytm.utility.pds.eventflux;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW {
    public final M7.LNd998w aXYSYCVY;
    public final M7.LNd998w eLbhX59K;
    public final GU39Hcg eszJ2B0a;
    public final int ivfTYNl;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public HicDZW(GU39Hcg pdsEventType, M7.LNd998w lNd998w, M7.LNd998w lNd998w2, boolean z10, int i10, boolean z11) {
        Intrinsics.checkNotNullParameter(pdsEventType, "pdsEventType");
        this.eszJ2B0a = pdsEventType;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = lNd998w2;
        this.zDWsfFRp = z10;
        this.ivfTYNl = i10;
        this.osx7Pl0E = z11;
    }

    public final int aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final GU39Hcg eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public final M7.LNd998w ivfTYNl() {
        return this.eLbhX59K;
    }

    public final boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final M7.LNd998w zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ HicDZW(GU39Hcg gU39Hcg, M7.LNd998w lNd998w, M7.LNd998w lNd998w2, boolean z10, int i10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gU39Hcg, (i11 & 2) != 0 ? null : lNd998w, (i11 & 4) != 0 ? null : lNd998w2, z10, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? false : z11);
    }
}
