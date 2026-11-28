package com.google.android.gms.internal.time;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BB13E1gA extends AbstractSet {
    public final int njNibPNp;
    public final /* synthetic */ DVb0tc vo5p9AUA;

    public BB13E1gA(DVb0tc dVb0tc, int i10) {
        this.vo5p9AUA = dVb0tc;
        this.njNibPNp = i10;
    }

    public final int aXYSYCVY() {
        return this.vo5p9AUA.vo5p9AUA[this.njNibPNp + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.vo5p9AUA.njNibPNp, eLbhX59K(), aXYSYCVY(), obj, this.njNibPNp == -1 ? DVb0tc.fdmP9GD : Kzoay5.aXYSYCVY) >= 0;
    }

    public final int eLbhX59K() {
        int i10 = this.njNibPNp;
        if (i10 == -1) {
            return 0;
        }
        return this.vo5p9AUA.vo5p9AUA[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new JjvEnYw(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return aXYSYCVY() - eLbhX59K();
    }

    public final Object zDWsfFRp(int i10) {
        return this.vo5p9AUA.njNibPNp[eLbhX59K() + i10];
    }
}
