package com.paytmbank.walletnew;

import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ak77mr0Z {
    public static Ak77mr0Z q1ORKN;
    public static final MY3jR qLLw0g = new MY3jR(null);
    public String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public CJPayMethodResponse eszJ2B0a;
    public PBRechargePayment ivfTYNl;
    public String oZ7qYn;
    public KUMoJVd osx7Pl0E;
    public String rjljd6i;
    public String zDWsfFRp;
    public double zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Ak77mr0Z eszJ2B0a() {
            if (Ak77mr0Z.q1ORKN == null) {
                Ak77mr0Z.q1ORKN = new Ak77mr0Z(null);
            }
            return Ak77mr0Z.q1ORKN;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Ak77mr0Z(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void aXYSYCVY(double d10) {
        this.zPJpxWz = d10;
    }

    public final void dUI84(String str, String orderId, String txnToken) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        this.aXYSYCVY = str;
        this.eLbhX59K = orderId;
        this.zDWsfFRp = txnToken;
    }

    public final void eLbhX59K(PBRechargePayment pBRechargePayment) {
        this.ivfTYNl = pBRechargePayment;
    }

    public final String jAM6dcNA() {
        return this.dUI84;
    }

    public final String mTWLV() {
        return this.rjljd6i;
    }

    public final void oZ7qYn() {
        this.ivfTYNl = null;
        this.eszJ2B0a = null;
        this.eLbhX59K = null;
        this.aXYSYCVY = null;
        this.zDWsfFRp = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
    }

    public final void osx7Pl0E(String str) {
        this.rjljd6i = str;
    }

    public final KUMoJVd q1ORKN() {
        return this.osx7Pl0E;
    }

    public final void qLLw0g(String str) {
        this.oZ7qYn = str;
    }

    public final String rJCQt16() {
        return this.zDWsfFRp;
    }

    public final void rjljd6i(String str) {
        this.dUI84 = str;
    }

    public final String rtsRj() {
        return this.oZ7qYn;
    }

    public final String uTIfLNK0() {
        return this.aXYSYCVY;
    }

    public final String uYRSwDm() {
        return this.eLbhX59K;
    }

    public final Double yxejkub() {
        return Double.valueOf(this.zPJpxWz);
    }

    public final void zDWsfFRp(KUMoJVd kUMoJVd) {
        this.osx7Pl0E = kUMoJVd;
    }

    public final PBRechargePayment zPJpxWz() {
        return this.ivfTYNl;
    }

    public Ak77mr0Z() {
        this.zPJpxWz = Double.MIN_VALUE;
    }
}
