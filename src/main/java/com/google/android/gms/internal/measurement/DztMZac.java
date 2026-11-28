package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DztMZac extends QFe8e {
    public DztMZac(WywG0aI wywG0aI, String str, Double d10, boolean z10) {
        super(wywG0aI, str, d10);
    }

    @Override // com.google.android.gms.internal.measurement.QFe8e
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final Double oZ7qYn(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        super.qLLw0g();
        String.valueOf(obj);
        return null;
    }
}
