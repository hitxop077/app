package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements O5Z56VT6 {
    public final Double njNibPNp;

    public Lx1jI(Double d10) {
        if (d10 == null) {
            this.njNibPNp = Double.valueOf(Double.NaN);
        } else {
            this.njNibPNp = d10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.valueOf((Double.isNaN(this.njNibPNp.doubleValue()) || this.njNibPNp.doubleValue() == 0.0d) ? false : true);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        return this.njNibPNp;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Lx1jI) {
            return this.njNibPNp.equals(((Lx1jI) obj).njNibPNp);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return new Lx1jI(this.njNibPNp);
    }

    public final int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        if ("toString".equals(str)) {
            return new JmXmcSi(zDWsfFRp());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", zDWsfFRp(), str));
    }

    public final String toString() {
        return zDWsfFRp();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        if (Double.isNaN(this.njNibPNp.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.njNibPNp.doubleValue())) {
            return this.njNibPNp.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(this.njNibPNp.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : JQAVH.eszJ2B0a(bigDecimalValueOf);
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i10 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i10 >= 0 || i10 <= -7) && (i10 < 0 || i10 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return null;
    }
}
