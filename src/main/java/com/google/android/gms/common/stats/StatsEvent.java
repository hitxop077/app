package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public abstract int q1ORKN();

    public abstract long qLLw0g();

    public final String toString() {
        long jQLLw0g = qLLw0g();
        int iQ1ORKN = q1ORKN();
        String strYxejkub = yxejkub();
        int length = String.valueOf(jQLLw0g).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(iQ1ORKN).length() + 3 + strYxejkub.length());
        sb2.append(jQLLw0g);
        sb2.append("\t");
        sb2.append(iQ1ORKN);
        sb2.append("\t-1");
        sb2.append(strYxejkub);
        return sb2.toString();
    }

    public abstract String yxejkub();
}
