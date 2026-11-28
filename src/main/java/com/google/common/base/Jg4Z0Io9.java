package com.google.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 extends U080F {
    private static final long serialVersionUID = 0;
    private final Object reference;

    public Jg4Z0Io9(Object obj) {
        this.reference = obj;
    }

    @Override // com.google.common.base.U080F
    public Set<Object> asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // com.google.common.base.U080F
    public boolean equals(Object obj) {
        if (obj instanceof Jg4Z0Io9) {
            return this.reference.equals(((Jg4Z0Io9) obj).reference);
        }
        return false;
    }

    @Override // com.google.common.base.U080F
    public Object get() {
        return this.reference;
    }

    @Override // com.google.common.base.U080F
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.U080F
    public boolean isPresent() {
        return true;
    }

    @Override // com.google.common.base.U080F
    public Object or(Object obj) {
        O5Z56VT6.yxejkub(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override // com.google.common.base.U080F
    public Object orNull() {
        return this.reference;
    }

    @Override // com.google.common.base.U080F
    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }

    @Override // com.google.common.base.U080F
    public <V> U080F transform(GU39Hcg gU39Hcg) {
        return new Jg4Z0Io9(O5Z56VT6.yxejkub(gU39Hcg.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }

    @Override // com.google.common.base.U080F
    public U080F or(U080F u080f) {
        O5Z56VT6.uYRSwDm(u080f);
        return this;
    }

    @Override // com.google.common.base.U080F
    public Object or(RkdvoZ rkdvoZ) {
        O5Z56VT6.uYRSwDm(rkdvoZ);
        return this.reference;
    }
}
