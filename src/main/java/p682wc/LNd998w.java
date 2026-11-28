package p682wc;

import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final String[] eszJ2B0a = {"", " Ten", " Twenty", " Thirty", " Forty", " Fifty", " Sixty", " Seventy", " Eighty", " Ninety"};
    public static final String[] aXYSYCVY = {"", " One", " Two", " Three", " Four", " Five", " Six", " Seven", " Eight", " Nine", " Ten", " Eleven", " Twelve", " Thirteen", " Fourteen", " Fifteen", " Sixteen", " Seventeen", " Eighteen", " Nineteen"};

    public static String eszJ2B0a(double d10) {
        return Lx1jI.jdF33N(d10, d10 - Math.floor(d10) != 0.0d ? "##,##,##,##,##0.00" : "##,##,##,##,##0.##");
    }
}
