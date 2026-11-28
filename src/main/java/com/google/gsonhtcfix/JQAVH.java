package com.google.gsonhtcfix;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends W7Cnq5 {
    public final com.google.gsonhtcfix.internal.XbU7b njNibPNp = new com.google.gsonhtcfix.internal.XbU7b();

    public Set entrySet() {
        return this.njNibPNp.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JQAVH) && ((JQAVH) obj).njNibPNp.equals(this.njNibPNp);
        }
        return true;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public void yxejkub(String str, W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            w7Cnq5 = HicDZW.njNibPNp;
        }
        this.njNibPNp.put(str, w7Cnq5);
    }
}
