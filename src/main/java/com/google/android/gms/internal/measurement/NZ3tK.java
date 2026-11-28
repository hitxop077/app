package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NZ3tK extends QFe8e {
    public NZ3tK(WywG0aI wywG0aI, String str, Boolean bool, boolean z10) {
        super(wywG0aI, str, bool);
    }

    @Override // com.google.android.gms.internal.measurement.QFe8e
    public final /* synthetic */ Object oZ7qYn(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (VvllXs.eLbhX59K.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (VvllXs.zDWsfFRp.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        super.qLLw0g();
        String.valueOf(obj);
        return null;
    }
}
