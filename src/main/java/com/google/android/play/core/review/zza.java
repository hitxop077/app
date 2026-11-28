package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class zza extends ReviewInfo {
    public final PendingIntent njNibPNp;
    public final boolean vo5p9AUA;

    public zza(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.njNibPNp = pendingIntent;
        this.vo5p9AUA = z10;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final boolean aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.njNibPNp.equals(reviewInfo.eszJ2B0a()) && this.vo5p9AUA == reviewInfo.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    public final PendingIntent eszJ2B0a() {
        return this.njNibPNp;
    }

    public final int hashCode() {
        return ((this.njNibPNp.hashCode() ^ 1000003) * 1000003) ^ (true != this.vo5p9AUA ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.njNibPNp.toString() + ", isNoOp=" + this.vo5p9AUA + "}";
    }
}
