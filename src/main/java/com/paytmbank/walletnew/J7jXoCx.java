package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class J7jXoCx extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2532c;

    public /* synthetic */ J7jXoCx(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }

    public final boolean a() {
        return this.f2531b;
    }

    public final boolean b() {
        return this.f2530a;
    }

    public final boolean c() {
        return this.f2532c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J7jXoCx)) {
            return false;
        }
        J7jXoCx j7jXoCx = (J7jXoCx) obj;
        return this.f2530a == j7jXoCx.f2530a && this.f2531b == j7jXoCx.f2531b && this.f2532c == j7jXoCx.f2532c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f2530a) * 31) + Boolean.hashCode(this.f2531b)) * 31) + Boolean.hashCode(this.f2532c);
    }

    public String toString() {
        return "SfPulseImpressionLogItem(isEventLoggedForPaytmBalanceWidget=" + this.f2530a + ", isEventLoggedForAddMoneyWidget=" + this.f2531b + ", isEventLoggedForPaytmSubWallet=" + this.f2532c + ")";
    }

    public J7jXoCx(boolean z10, boolean z11, boolean z12) {
        this.f2530a = z10;
        this.f2531b = z11;
        this.f2532c = z12;
    }

    public final void a(boolean z10) {
        this.f2531b = z10;
    }

    public final void b(boolean z10) {
        this.f2530a = z10;
    }

    public final void c(boolean z10) {
        this.f2532c = z10;
    }
}
