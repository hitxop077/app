package p611u0;

import com.google.gsonhtcfix.Bv3FS;
import com.google.gsonhtcfix.HicDZW;
import com.google.gsonhtcfix.JQAVH;
import com.google.gsonhtcfix.N1vNRFSd;
import com.google.gsonhtcfix.W7Cnq5;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends p670w0.MY3jR {
    public static final Writer cOkM2 = new MY3jR();
    public static final Bv3FS sRtu3PUY = new Bv3FS("closed");
    public String bBHqyf;
    public final List ca3iT;
    public W7Cnq5 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Writer implements AutoCloseable {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public LNd998w() {
        super(cOkM2);
        this.ca3iT = new ArrayList();
        this.xnFvJEz = HicDZW.njNibPNp;
    }

    @Override // p670w0.MY3jR, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.ca3iT.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.ca3iT.add(sRtu3PUY);
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR dUI84() {
        JQAVH jqavh = new JQAVH();
        zlPyDfl(jqavh);
        this.ca3iT.add(jqavh);
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR egsKh(Number number) {
        if (number == null) {
            return rJCQt16();
        }
        if (!uTIfLNK0()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        zlPyDfl(new Bv3FS(number));
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR f4bPf(String str) {
        if (str == null) {
            return rJCQt16();
        }
        zlPyDfl(new Bv3FS(str));
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR fIz14cTt(boolean z10) {
        zlPyDfl(new Bv3FS(Boolean.valueOf(z10)));
        return this;
    }

    public W7Cnq5 gOqrBax() {
        if (this.ca3iT.isEmpty()) {
            return this.xnFvJEz;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.ca3iT);
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR osx7Pl0E() {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        zlPyDfl(n1vNRFSd);
        this.ca3iT.add(n1vNRFSd);
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR rJCQt16() {
        zlPyDfl(HicDZW.njNibPNp);
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR rjljd6i() {
        if (this.ca3iT.isEmpty() || this.bBHqyf != null) {
            throw new IllegalStateException();
        }
        if (!(wZvYQ() instanceof N1vNRFSd)) {
            throw new IllegalStateException();
        }
        List list = this.ca3iT;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR uYRSwDm(String str) {
        if (this.ca3iT.isEmpty() || this.bBHqyf != null) {
            throw new IllegalStateException();
        }
        if (!(wZvYQ() instanceof JQAVH)) {
            throw new IllegalStateException();
        }
        this.bBHqyf = str;
        return this;
    }

    public final W7Cnq5 wZvYQ() {
        List list = this.ca3iT;
        return (W7Cnq5) list.get(list.size() - 1);
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR z3luKc(long j10) {
        zlPyDfl(new Bv3FS(Long.valueOf(j10)));
        return this;
    }

    @Override // p670w0.MY3jR
    public p670w0.MY3jR zPJpxWz() {
        if (this.ca3iT.isEmpty() || this.bBHqyf != null) {
            throw new IllegalStateException();
        }
        if (!(wZvYQ() instanceof JQAVH)) {
            throw new IllegalStateException();
        }
        List list = this.ca3iT;
        list.remove(list.size() - 1);
        return this;
    }

    public final void zlPyDfl(W7Cnq5 w7Cnq5) {
        if (this.bBHqyf != null) {
            if (!w7Cnq5.dUI84() || qLLw0g()) {
                ((JQAVH) wZvYQ()).yxejkub(this.bBHqyf, w7Cnq5);
            }
            this.bBHqyf = null;
            return;
        }
        if (this.ca3iT.isEmpty()) {
            this.xnFvJEz = w7Cnq5;
            return;
        }
        W7Cnq5 w7Cnq5WZvYQ = wZvYQ();
        if (!(w7Cnq5WZvYQ instanceof N1vNRFSd)) {
            throw new IllegalStateException();
        }
        ((N1vNRFSd) w7Cnq5WZvYQ).yxejkub(w7Cnq5);
    }

    @Override // p670w0.MY3jR, java.io.Flushable
    public void flush() {
    }
}
