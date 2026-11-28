package com.google.android.play.integrity.internal;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends Gyx10a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Gyx10a f778a = new O5Z56VT6(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f779b;

    public O5Z56VT6(Object[] objArr, int i10) {
        this.f779b = objArr;
    }

    @Override // com.google.android.play.integrity.internal.Gyx10a, com.google.android.play.integrity.internal.SFMiYa
    public final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f779b, 0, objArr, 0, 0);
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

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final Object[] e() {
        return this.f779b;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Lx1jI.eszJ2B0a(i10, 0, "index");
        Object obj = this.f779b[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
