package net.one97.paytm.scanner.fastscan;

import android.graphics.Point;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class I1KGSb0S {
    public final int aXYSYCVY;
    public Long dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final J6.AAnYcst.MY3jR ivfTYNl;
    public Long oZ7qYn;
    public boolean osx7Pl0E;
    public Float q1ORKN;
    public boolean qLLw0g;
    public long rjljd6i;
    public Point[] zDWsfFRp;
    public String zPJpxWz;

    public I1KGSb0S(String str, int i10, int i11, Point[] pointArr, J6.AAnYcst.MY3jR metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = pointArr;
        this.ivfTYNl = metadata;
        this.rjljd6i = System.currentTimeMillis();
    }

    public final Point[] aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int dUI84() {
        return this.aXYSYCVY;
    }

    public final J6.AAnYcst.MY3jR eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I1KGSb0S)) {
            return false;
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, i1KGSb0S.eszJ2B0a) && this.aXYSYCVY == i1KGSb0S.aXYSYCVY && this.eLbhX59K == i1KGSb0S.eLbhX59K;
    }

    public final Float eszJ2B0a() {
        return this.q1ORKN;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K;
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void jAM6dcNA(Long l10) {
        this.dUI84 = l10;
    }

    public final void mTWLV(Long l10) {
        this.oZ7qYn = l10;
    }

    public final Long oZ7qYn() {
        return this.dUI84;
    }

    public final Long osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final void q1ORKN(Float f10) {
        this.q1ORKN = f10;
    }

    public final String qLLw0g() {
        return this.zPJpxWz;
    }

    public final void rJCQt16(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final boolean rjljd6i() {
        return this.qLLw0g;
    }

    public final void rtsRj(String str) {
        this.zPJpxWz = str;
    }

    public final void uTIfLNK0(Point[] pointArr) {
        this.zDWsfFRp = pointArr;
    }

    public final void uYRSwDm(boolean z10) {
        this.qLLw0g = z10;
    }

    public final void yxejkub(long j10) {
        this.rjljd6i = j10;
    }

    public final long zDWsfFRp() {
        return this.rjljd6i;
    }

    public final boolean zPJpxWz() {
        return this.osx7Pl0E;
    }

    public String toString() {
        String string;
        String str = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        Point[] pointArr = this.zDWsfFRp;
        if (pointArr != null) {
            string = Arrays.toString(pointArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        return "qrId: " + str + ", scannedBy: " + i10 + ", source: " + i11 + AKXHYEfN.aCFDrEjo + string + ", metadata: " + this.ivfTYNl;
    }

    public /* synthetic */ I1KGSb0S(String str, int i10, int i11, Point[] pointArr, J6.AAnYcst.MY3jR mY3jR, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i12 & 8) != 0 ? null : pointArr, mY3jR);
    }
}
