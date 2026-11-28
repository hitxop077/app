package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FUFQHvXg extends QFe8e {
    public FUFQHvXg(WywG0aI wywG0aI, String str, Long l10, boolean z10) {
        super(wywG0aI, str, l10);
    }

    @Override // com.google.android.gms.internal.measurement.QFe8e
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final Long oZ7qYn(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        super.qLLw0g();
        String.valueOf(obj);
        return null;
    }
}
