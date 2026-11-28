package com.google.common.base;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ JQAVH eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, JQAVH jqavh2, String str) {
            super(jqavh2, null);
            this.aXYSYCVY = str;
            this.eLbhX59K = jqavh;
        }

        @Override // com.google.common.base.JQAVH
        public CharSequence oZ7qYn(Object obj) {
            return obj == null ? this.aXYSYCVY : this.eLbhX59K.oZ7qYn(obj);
        }

        @Override // com.google.common.base.JQAVH
        public JQAVH rjljd6i(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public /* synthetic */ JQAVH(JQAVH jqavh, MY3jR mY3jR) {
        this(jqavh);
    }

    public static JQAVH dUI84(String str) {
        return new JQAVH(str);
    }

    public static JQAVH osx7Pl0E(char c10) {
        return new JQAVH(String.valueOf(c10));
    }

    public final StringBuilder aXYSYCVY(StringBuilder sb2, Iterator it2) {
        try {
            eszJ2B0a(sb2, it2);
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public String eLbhX59K(Iterable iterable) {
        return zDWsfFRp(iterable.iterator());
    }

    public Appendable eszJ2B0a(Appendable appendable, Iterator it2) throws IOException {
        O5Z56VT6.uYRSwDm(appendable);
        if (it2.hasNext()) {
            appendable.append(oZ7qYn(it2.next()));
            while (it2.hasNext()) {
                appendable.append(this.eszJ2B0a);
                appendable.append(oZ7qYn(it2.next()));
            }
        }
        return appendable;
    }

    public final String ivfTYNl(Object[] objArr) {
        return eLbhX59K(Arrays.asList(objArr));
    }

    public CharSequence oZ7qYn(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public JQAVH rjljd6i(String str) {
        O5Z56VT6.uYRSwDm(str);
        return new MY3jR(this, this, str);
    }

    public final String zDWsfFRp(Iterator it2) {
        return aXYSYCVY(new StringBuilder(), it2).toString();
    }

    public JQAVH(String str) {
        this.eszJ2B0a = (String) O5Z56VT6.uYRSwDm(str);
    }

    public JQAVH(JQAVH jqavh) {
        this.eszJ2B0a = jqavh.eszJ2B0a;
    }
}
