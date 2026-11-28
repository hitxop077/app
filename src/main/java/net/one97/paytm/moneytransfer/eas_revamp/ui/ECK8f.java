package net.one97.paytm.moneytransfer.eas_revamp.ui;

import android.content.Context;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ECK8f {
    public static final Kuh1mAB7 eszJ2B0a(Context context) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        UhFXwfhx uhFXwfhxQ1ORKN = UhFXwfhx.pOWyalWZ.q1ORKN();
        boolean z11 = false;
        boolean z12 = true;
        boolean z13 = uhFXwfhxQ1ORKN.fl0uGCpi(context);
        if (uhFXwfhxQ1ORKN.pWVfDNv(context)) {
            z11 = true;
        }
        if (!uhFXwfhxQ1ORKN.oBgel(context)) {
            z12 = z11;
        }
        if (uhFXwfhxQ1ORKN.vjNfR5j(context) == z12) {
            z11 = true;
            z10 = true;
        } else {
            z10 = z12;
        }
        Pair pair = new Pair(Boolean.valueOf(uhFXwfhxQ1ORKN.mC2esWGU()), p078cf.GU39Hcg.eszJ2B0a.oZ7qYn(uhFXwfhxQ1ORKN.s7zrvy2V()));
        boolean zCVesuPTl = uhFXwfhxQ1ORKN.cVesuPTl();
        boolean z14 = z10;
        boolean zZ8FYmQ = uhFXwfhxQ1ORKN.z8FYmQ();
        boolean zMWpOmnr5 = uhFXwfhxQ1ORKN.mWpOmnr5();
        if (uhFXwfhxQ1ORKN.mEx3H(context) != z14) {
            z14 = false;
        }
        return new Kuh1mAB7(z13, z11, z12, z11, pair, zCVesuPTl, zZ8FYmQ, zMWpOmnr5, z14);
    }
}
