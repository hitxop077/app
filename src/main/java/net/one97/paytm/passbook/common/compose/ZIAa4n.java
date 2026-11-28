package net.one97.paytm.passbook.common.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ZIAa4n {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;

    public /* synthetic */ ZIAa4n(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final long eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZIAa4n)) {
            return false;
        }
        ZIAa4n zIAa4n = (ZIAa4n) obj;
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eszJ2B0a, zIAa4n.eszJ2B0a) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.aXYSYCVY, zIAa4n.aXYSYCVY) && androidx.compose.ui.graphics.ANa7XE.yxejkub(this.eLbhX59K, zIAa4n.eLbhX59K);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.eLbhX59K);
    }

    public String toString() {
        return "SwipeActionPalette(bgColor=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.eszJ2B0a) + ", iconColor=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.aXYSYCVY) + ", textColor=" + androidx.compose.ui.graphics.ANa7XE.bsO5Vo(this.eLbhX59K) + ")";
    }

    public ZIAa4n(long j10, long j11, long j12) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
    }
}
