package com.google.android.gms.internal.icing;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class UhFXwfhx {
    public final Unsafe eszJ2B0a;

    public UhFXwfhx(Unsafe unsafe) {
        this.eszJ2B0a = unsafe;
    }

    public abstract void aXYSYCVY(Object obj, long j10, boolean z10);

    public final long dUI84(Field field) {
        return this.eszJ2B0a.objectFieldOffset(field);
    }

    public abstract float eLbhX59K(Object obj, long j10);

    public abstract boolean eszJ2B0a(Object obj, long j10);

    public abstract double ivfTYNl(Object obj, long j10);

    public final int oZ7qYn(Class cls) {
        return this.eszJ2B0a.arrayBaseOffset(cls);
    }

    public abstract void osx7Pl0E(Object obj, long j10, double d10);

    public final long q1ORKN(Object obj, long j10) {
        return this.eszJ2B0a.getLong(obj, j10);
    }

    public final void qLLw0g(Object obj, long j10, int i10) {
        this.eszJ2B0a.putInt(obj, j10, i10);
    }

    public final int rjljd6i(Class cls) {
        return this.eszJ2B0a.arrayIndexScale(cls);
    }

    public final void uTIfLNK0(Object obj, long j10, long j11) {
        this.eszJ2B0a.putLong(obj, j10, j11);
    }

    public final Object uYRSwDm(Object obj, long j10) {
        return this.eszJ2B0a.getObject(obj, j10);
    }

    public final void yxejkub(Object obj, long j10, Object obj2) {
        this.eszJ2B0a.putObject(obj, j10, obj2);
    }

    public abstract void zDWsfFRp(Object obj, long j10, float f10);

    public final int zPJpxWz(Object obj, long j10) {
        return this.eszJ2B0a.getInt(obj, j10);
    }
}
