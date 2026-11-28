package com.paytmbank.walletnew;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public Float aXYSYCVY;
    public String eLbhX59K;
    public Integer eszJ2B0a;
    public float ivfTYNl;
    public float zDWsfFRp;

    public XbU7b(Integer num, Float f10, String str, float f11, float f12) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = f10;
        this.eLbhX59K = str;
        this.zDWsfFRp = f11;
        this.ivfTYNl = f12;
    }

    public final Float aXYSYCVY(float f10) {
        Float f11 = this.aXYSYCVY;
        if (f11 != null) {
            return Float.valueOf((f11.floatValue() * 360) / f10);
        }
        return null;
    }

    public final float dUI84() {
        return this.zDWsfFRp;
    }

    public final Integer eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual((Object) this.aXYSYCVY, (Object) xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Float.compare(this.zDWsfFRp, xbU7b.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, xbU7b.ivfTYNl) == 0;
    }

    public final Float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f10 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str = this.eLbhX59K;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl);
    }

    public final float ivfTYNl() {
        return this.ivfTYNl;
    }

    public final void osx7Pl0E(float f10) {
        this.zDWsfFRp = f10;
    }

    public String toString() {
        return "GraphItem(colorCode=" + this.eszJ2B0a + ", amount=" + this.aXYSYCVY + ", tag=" + this.eLbhX59K + ", startCurveDegree=" + this.zDWsfFRp + ", endCurveDegree=" + this.ivfTYNl + ")";
    }

    public final void zDWsfFRp(float f10) {
        this.ivfTYNl = f10;
    }

    public /* synthetic */ XbU7b(Integer num, Float f10, String str, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, f10, (i10 & 4) != 0 ? "test" : str, (i10 & 8) != 0 ? 0.0f : f11, (i10 & 16) != 0 ? 0.0f : f12);
    }
}
