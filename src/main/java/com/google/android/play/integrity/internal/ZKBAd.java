package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd extends EY5bX {
    public final long aXYSYCVY;
    public final int eszJ2B0a;

    public ZKBAd(int i10, long j10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = j10;
    }

    @Override // com.google.android.play.integrity.internal.EY5bX
    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX) {
            EY5bX eY5bX = (EY5bX) obj;
            if (this.eszJ2B0a == eY5bX.eszJ2B0a() && this.aXYSYCVY == eY5bX.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.integrity.internal.EY5bX
    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        long j10 = this.aXYSYCVY;
        return ((int) (j10 ^ (j10 >>> 32))) ^ ((this.eszJ2B0a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.eszJ2B0a + ", eventTimestamp=" + this.aXYSYCVY + "}";
    }
}
