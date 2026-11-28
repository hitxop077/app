package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public final Object eszJ2B0a;

    public W7Cnq5() {
        this.eszJ2B0a = null;
    }

    public static W7Cnq5 aXYSYCVY(Object obj) {
        return obj == null ? eszJ2B0a() : ivfTYNl(obj);
    }

    public static W7Cnq5 eszJ2B0a() {
        return new W7Cnq5();
    }

    public static W7Cnq5 ivfTYNl(Object obj) {
        return new W7Cnq5(obj);
    }

    public Object eLbhX59K() {
        Object obj = this.eszJ2B0a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a != null;
    }

    public W7Cnq5(Object obj) {
        if (obj != null) {
            this.eszJ2B0a = obj;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
