package com.google.gsonhtcfix;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public N1vNRFSd aXYSYCVY() {
        if (ivfTYNl()) {
            return (N1vNRFSd) this;
        }
        throw new IllegalStateException("This is not a JSON Array.");
    }

    public boolean dUI84() {
        return this instanceof HicDZW;
    }

    public JQAVH eLbhX59K() {
        if (qLLw0g()) {
            return (JQAVH) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public boolean ivfTYNl() {
        return this instanceof N1vNRFSd;
    }

    public boolean q1ORKN() {
        return this instanceof Bv3FS;
    }

    public boolean qLLw0g() {
        return this instanceof JQAVH;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            p670w0.MY3jR mY3jR = new p670w0.MY3jR(stringWriter);
            mY3jR.eTQUrp(true);
            com.google.gsonhtcfix.internal.HicDZW.eszJ2B0a(this, mY3jR);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public Bv3FS zDWsfFRp() {
        if (q1ORKN()) {
            return (Bv3FS) this;
        }
        throw new IllegalStateException("This is not a JSON Primitive.");
    }
}
