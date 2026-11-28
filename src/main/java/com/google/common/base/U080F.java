package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class U080F implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AAnYcst {
        public final Iterator gmzPK;
        public final /* synthetic */ Iterable zYD7SXW6;

        public MY3jR(Iterable iterable) {
            this.zYD7SXW6 = iterable;
            this.gmzPK = (Iterator) O5Z56VT6.uYRSwDm(iterable.iterator());
        }

        @Override // com.google.common.base.AAnYcst
        public Object eszJ2B0a() {
            while (this.gmzPK.hasNext()) {
                U080F u080f = (U080F) this.gmzPK.next();
                if (u080f.isPresent()) {
                    return u080f.get();
                }
            }
            return aXYSYCVY();
        }
    }

    public static <T> U080F absent() {
        return com.google.common.base.MY3jR.withType();
    }

    public static /* synthetic */ Iterator eszJ2B0a(Iterable iterable) {
        return new MY3jR(iterable);
    }

    public static <T> U080F fromJavaUtil(Optional<T> optional) {
        if (optional == null) {
            return null;
        }
        return fromNullable(optional.orElse(null));
    }

    public static <T> U080F fromNullable(T t10) {
        return t10 == null ? absent() : new Jg4Z0Io9(t10);
    }

    public static <T> U080F of(T t10) {
        return new Jg4Z0Io9(O5Z56VT6.uYRSwDm(t10));
    }

    public static <T> Iterable<T> presentInstances(final Iterable<? extends U080F> iterable) {
        O5Z56VT6.uYRSwDm(iterable);
        return new Iterable() { // from class: com.google.common.base.SFMiYa
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return U080F.eszJ2B0a(iterable);
            }
        };
    }

    public static <T> Optional<T> toJavaUtil(U080F u080f) {
        if (u080f == null) {
            return null;
        }
        return (Optional<T>) u080f.toJavaUtil();
    }

    public abstract Set<Object> asSet();

    public abstract boolean equals(Object obj);

    public abstract Object get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract U080F or(U080F u080f);

    public abstract Object or(RkdvoZ rkdvoZ);

    public abstract Object or(Object obj);

    public abstract Object orNull();

    public abstract String toString();

    public abstract <V> U080F transform(GU39Hcg gU39Hcg);

    public Optional<Object> toJavaUtil() {
        return Optional.ofNullable(orNull());
    }
}
