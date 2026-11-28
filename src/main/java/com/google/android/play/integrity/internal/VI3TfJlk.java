package com.google.android.play.integrity.internal;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends Gyx10a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Gyx10a f783c;

    public VI3TfJlk(Gyx10a gyx10a, int i10, int i11) {
        Objects.requireNonNull(gyx10a);
        this.f783c = gyx10a;
        this.f781a = i10;
        this.f782b = i11;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final int b() {
        return this.f783c.c() + this.f781a + this.f782b;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final int c() {
        return this.f783c.c() + this.f781a;
    }

    @Override // com.google.android.play.integrity.internal.SFMiYa
    public final Object[] e() {
        return this.f783c.e();
    }

    @Override // com.google.android.play.integrity.internal.Gyx10a
    /* JADX INFO: renamed from: f */
    public final Gyx10a subList(int i10, int i11) {
        Lx1jI.eLbhX59K(i10, i11, this.f782b);
        int i12 = this.f781a;
        return this.f783c.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Lx1jI.eszJ2B0a(i10, this.f782b, "index");
        return this.f783c.get(i10 + this.f781a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f782b;
    }

    @Override // com.google.android.play.integrity.internal.Gyx10a, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
