package com.google.gsonhtcfix;

import java.math.BigInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends W7Cnq5 {
    public static final Class[] vo5p9AUA = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    public Object njNibPNp;

    public Bv3FS(Boolean bool) {
        ceTXybVl(bool);
    }

    public static boolean fk0tr(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class cls2 : vo5p9AUA) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public static boolean nyeBEo(Bv3FS bv3FS) {
        Object obj = bv3FS.njNibPNp;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public String c1pvtY() {
        if (wtGiK9b()) {
            return sMxPLer().toString();
        }
        return eImdmIyv() ? mTWLV().toString() : (String) this.njNibPNp;
    }

    public void ceTXybVl(Object obj) {
        if (obj instanceof Character) {
            this.njNibPNp = String.valueOf(((Character) obj).charValue());
        } else {
            com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a((obj instanceof Number) || fk0tr(obj));
            this.njNibPNp = obj;
        }
    }

    public boolean eImdmIyv() {
        return this.njNibPNp instanceof Boolean;
    }

    public boolean egsKh() {
        return this.njNibPNp instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Bv3FS.class != obj.getClass()) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        if (this.njNibPNp == null) {
            return bv3FS.njNibPNp == null;
        }
        if (nyeBEo(this) && nyeBEo(bv3FS)) {
            return sMxPLer().longValue() == bv3FS.sMxPLer().longValue();
        }
        Object obj2 = this.njNibPNp;
        if (!(obj2 instanceof Number) || !(bv3FS.njNibPNp instanceof Number)) {
            return obj2.equals(bv3FS.njNibPNp);
        }
        double dDoubleValue = sMxPLer().doubleValue();
        double dDoubleValue2 = bv3FS.sMxPLer().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.njNibPNp == null) {
            return 31;
        }
        if (nyeBEo(this)) {
            jDoubleToLongBits = sMxPLer().longValue();
        } else {
            Object obj = this.njNibPNp;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(sMxPLer().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public Boolean mTWLV() {
        return (Boolean) this.njNibPNp;
    }

    public Number sMxPLer() {
        Object obj = this.njNibPNp;
        return obj instanceof String ? new com.google.gsonhtcfix.internal.N1vNRFSd((String) obj) : (Number) obj;
    }

    public boolean wtGiK9b() {
        return this.njNibPNp instanceof Number;
    }

    public boolean yxejkub() {
        return eImdmIyv() ? mTWLV().booleanValue() : Boolean.parseBoolean(c1pvtY());
    }

    public Bv3FS(Number number) {
        ceTXybVl(number);
    }

    public Bv3FS(String str) {
        ceTXybVl(str);
    }
}
