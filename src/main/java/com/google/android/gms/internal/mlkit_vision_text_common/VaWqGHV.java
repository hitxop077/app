package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VaWqGHV {
    public final String eszJ2B0a = "\n";

    public VaWqGHV(String str) {
    }

    public static final CharSequence eLbhX59K(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public static VaWqGHV eszJ2B0a(String str) {
        return new VaWqGHV("\n");
    }

    public final String aXYSYCVY(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        StringBuilder sb2 = new StringBuilder();
        try {
            if (it2.hasNext()) {
                sb2.append(eLbhX59K(it2.next()));
                while (it2.hasNext()) {
                    sb2.append((CharSequence) this.eszJ2B0a);
                    sb2.append(eLbhX59K(it2.next()));
                }
            }
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
