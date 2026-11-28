package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ANa7XE {
    public static final ANa7XE eszJ2B0a = new MY3jR();
    public static final ANa7XE aXYSYCVY = new AAnYcst(-1);
    public static final ANa7XE eLbhX59K = new AAnYcst(1);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ANa7XE {
        public MY3jR() {
            super(null);
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE dUI84(Object obj, Object obj2, Comparator comparator) {
            return q1ORKN(comparator.compare(obj, obj2));
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE ivfTYNl(long j10, long j11) {
            return q1ORKN(Long.compare(j10, j11));
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE oZ7qYn(boolean z10, boolean z11) {
            return q1ORKN(Boolean.compare(z10, z11));
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE osx7Pl0E(Comparable comparable, Comparable comparable2) {
            return q1ORKN(comparable.compareTo(comparable2));
        }

        public ANa7XE q1ORKN(int i10) {
            if (i10 < 0) {
                return ANa7XE.aXYSYCVY;
            }
            return i10 > 0 ? ANa7XE.eLbhX59K : ANa7XE.eszJ2B0a;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE rjljd6i(boolean z10, boolean z11) {
            return q1ORKN(Boolean.compare(z11, z10));
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE zDWsfFRp(int i10, int i11) {
            return q1ORKN(Integer.compare(i10, i11));
        }

        @Override // com.google.common.collect.ANa7XE
        public int zPJpxWz() {
            return 0;
        }
    }

    public /* synthetic */ ANa7XE(MY3jR mY3jR) {
        this();
    }

    public static ANa7XE qLLw0g() {
        return eszJ2B0a;
    }

    public abstract ANa7XE dUI84(Object obj, Object obj2, Comparator comparator);

    public abstract ANa7XE ivfTYNl(long j10, long j11);

    public abstract ANa7XE oZ7qYn(boolean z10, boolean z11);

    public abstract ANa7XE osx7Pl0E(Comparable comparable, Comparable comparable2);

    public abstract ANa7XE rjljd6i(boolean z10, boolean z11);

    public abstract ANa7XE zDWsfFRp(int i10, int i11);

    public abstract int zPJpxWz();

    public ANa7XE() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ANa7XE {
        public final int zDWsfFRp;

        public AAnYcst(int i10) {
            super(null);
            this.zDWsfFRp = i10;
        }

        @Override // com.google.common.collect.ANa7XE
        public int zPJpxWz() {
            return this.zDWsfFRp;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE ivfTYNl(long j10, long j11) {
            return this;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE oZ7qYn(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE osx7Pl0E(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE rjljd6i(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE zDWsfFRp(int i10, int i11) {
            return this;
        }

        @Override // com.google.common.collect.ANa7XE
        public ANa7XE dUI84(Object obj, Object obj2, Comparator comparator) {
            return this;
        }
    }
}
