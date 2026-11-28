package com.google.android.play.integrity.internal;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc extends SFMiYa implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Gyx10a f777a;

    public static NUIvmoc h() {
        return AXWzg4r.f771a;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: d */
    public abstract JmXmcSi iterator();

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NUIvmoc) {
            ((NUIvmoc) obj).i();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final Gyx10a f() {
        Gyx10a gyx10a = this.f777a;
        if (gyx10a != null) {
            return gyx10a;
        }
        Gyx10a gyx10aG = g();
        this.f777a = gyx10aG;
        return gyx10aG;
    }

    public Gyx10a g() {
        throw null;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it2 = iterator();
        int iHashCode = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public boolean i() {
        throw null;
    }
}
