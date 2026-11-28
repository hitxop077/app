package net.one97.paytm.phoenix.ui;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ctz0A {
    public final int aXYSYCVY;
    public final Intent eLbhX59K;
    public final int eszJ2B0a;

    public Ctz0A(int i10, int i11, Intent intent) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = intent;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ctz0A)) {
            return false;
        }
        Ctz0A ctz0A = (Ctz0A) obj;
        return this.eszJ2B0a == ctz0A.eszJ2B0a && this.aXYSYCVY == ctz0A.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, ctz0A.eLbhX59K);
    }

    public final Intent eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31;
        Intent intent = this.eLbhX59K;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public String toString() {
        return "PhoenixContainerActivityLevelResult(requestCode=" + this.eszJ2B0a + ", resultCode=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ")";
    }
}
