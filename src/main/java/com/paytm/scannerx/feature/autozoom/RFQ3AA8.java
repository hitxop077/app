package com.paytm.scannerx.feature.autozoom;

import D0.LNd998w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements AAnYcst, LNd998w.AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final HicDZW aXYSYCVY;
    public final AliKj1I eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8() {
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
        this.eszJ2B0a = aliKj1IEszJ2B0a;
        this.aXYSYCVY = Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a);
    }

    @Override // D0.LNd998w.AAnYcst
    public boolean aXYSYCVY(float f10) {
        this.eszJ2B0a.eLbhX59K(Float.valueOf(f10));
        return true;
    }

    @Override // com.paytm.scannerx.feature.autozoom.AAnYcst
    public HicDZW eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
