package com.google.gsonhtcfix.internal;

import java.io.IOException;
import java.io.Writer;
import p611u0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Writer implements AutoCloseable {
        public final Appendable njNibPNp;
        public final MY3jR vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements CharSequence {
            public char[] njNibPNp;

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.njNibPNp[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.njNibPNp.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.njNibPNp, i10, i11 - i10);
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            MY3jR mY3jR = this.vo5p9AUA;
            mY3jR.njNibPNp = cArr;
            this.njNibPNp.append(mY3jR, i10, i11 + i10);
        }

        public AAnYcst(Appendable appendable) {
            this.vo5p9AUA = new MY3jR();
            this.njNibPNp = appendable;
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.njNibPNp.append((char) i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    public static Writer aXYSYCVY(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new AAnYcst(appendable);
    }

    public static void eszJ2B0a(com.google.gsonhtcfix.W7Cnq5 w7Cnq5, p670w0.MY3jR mY3jR) {
        Lx1jI.fIz14cTt.aXYSYCVY(mY3jR, w7Cnq5);
    }
}
