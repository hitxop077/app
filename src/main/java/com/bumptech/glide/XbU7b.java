package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map eszJ2B0a = new HashMap();

        public XbU7b aXYSYCVY() {
            return new XbU7b(this);
        }
    }

    public XbU7b(MY3jR mY3jR) {
        this.eszJ2B0a = Collections.unmodifiableMap(new HashMap(mY3jR.eszJ2B0a));
    }

    public boolean eszJ2B0a(Class cls) {
        return this.eszJ2B0a.containsKey(cls);
    }
}
