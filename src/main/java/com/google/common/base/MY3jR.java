package com.google.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends U080F {
    static final MY3jR INSTANCE = new MY3jR();
    private static final long serialVersionUID = 0;

    private MY3jR() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> U080F withType() {
        return INSTANCE;
    }

    @Override // com.google.common.base.U080F
    public Set<Object> asSet() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.base.U080F
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.U080F
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.U080F
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.U080F
    public boolean isPresent() {
        return false;
    }

    @Override // com.google.common.base.U080F
    public Object or(Object obj) {
        return O5Z56VT6.yxejkub(obj, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.U080F
    public Object orNull() {
        return null;
    }

    @Override // com.google.common.base.U080F
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.U080F
    public <V> U080F transform(GU39Hcg gU39Hcg) {
        O5Z56VT6.uYRSwDm(gU39Hcg);
        return U080F.absent();
    }

    @Override // com.google.common.base.U080F
    public U080F or(U080F u080f) {
        return (U080F) O5Z56VT6.uYRSwDm(u080f);
    }

    @Override // com.google.common.base.U080F
    public Object or(RkdvoZ rkdvoZ) {
        return O5Z56VT6.yxejkub(rkdvoZ.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }
}
