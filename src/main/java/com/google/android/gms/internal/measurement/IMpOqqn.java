package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IMpOqqn {
    public final List eszJ2B0a = new ArrayList();

    public abstract O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list);

    public final O5Z56VT6 eszJ2B0a(String str) {
        if (!this.eszJ2B0a.contains(NkLCk.eLbhX59K(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: " + str);
    }
}
