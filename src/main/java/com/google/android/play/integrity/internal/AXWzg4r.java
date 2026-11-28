package com.google.android.play.integrity.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends NUIvmoc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AXWzg4r f771a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f772d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f774c;

    static {
        Object[] objArr = new Object[0];
        f772d = objArr;
        f771a = new AXWzg4r(objArr, 0, objArr, 0, 0);
    }

    public AXWzg4r(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f773b = objArr;
        this.f774c = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f773b, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f774c.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.NUIvmoc, com.google.android.play.integrity.internal.SFMiYa
    /* JADX INFO: renamed from: d */
    public final JmXmcSi iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final Object[] e() {
        return this.f773b;
    }

    @Override // com.google.android.play.integrity.internal.NUIvmoc
    public final Gyx10a g() {
        int i10 = Gyx10a.f776d;
        return O5Z56VT6.f778a;
    }

    @Override // com.google.android.play.integrity.internal.NUIvmoc, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.NUIvmoc
    public final boolean i() {
        return true;
    }

    @Override // com.google.android.play.integrity.internal.NUIvmoc, com.google.android.play.integrity.internal.SFMiYa, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
