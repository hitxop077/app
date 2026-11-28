package com.google.gsonhtcfix;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends W7Cnq5 implements Iterable {
    public final List njNibPNp = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof N1vNRFSd) && ((N1vNRFSd) obj).njNibPNp.equals(this.njNibPNp);
        }
        return true;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.iterator();
    }

    public void yxejkub(W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            w7Cnq5 = HicDZW.njNibPNp;
        }
        this.njNibPNp.add(w7Cnq5);
    }
}
