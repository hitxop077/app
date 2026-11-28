package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JjvEnYw implements Iterator {
    public int njNibPNp = 0;
    public final /* synthetic */ BB13E1gA vo5p9AUA;

    public JjvEnYw(BB13E1gA bB13E1gA) {
        this.vo5p9AUA = bB13E1gA;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.njNibPNp;
        BB13E1gA bB13E1gA = this.vo5p9AUA;
        return i10 < bB13E1gA.aXYSYCVY() - bB13E1gA.eLbhX59K();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.njNibPNp;
        BB13E1gA bB13E1gA = this.vo5p9AUA;
        if (i10 >= bB13E1gA.aXYSYCVY() - bB13E1gA.eLbhX59K()) {
            throw new NoSuchElementException();
        }
        BB13E1gA bB13E1gA2 = this.vo5p9AUA;
        Object obj = bB13E1gA2.vo5p9AUA.njNibPNp[bB13E1gA2.eLbhX59K() + i10];
        this.njNibPNp = i10 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
