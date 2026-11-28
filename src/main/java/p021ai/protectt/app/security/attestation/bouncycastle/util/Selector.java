package p021ai.protectt.app.security.attestation.bouncycastle.util;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface Selector<T> extends Cloneable {
    Object clone();

    boolean match(T t10);
}
