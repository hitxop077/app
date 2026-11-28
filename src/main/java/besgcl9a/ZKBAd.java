package besgcl9a;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum ZKBAd {
    SUCCESS,
    SERVER_ERROR,
    NO_CONNECTIVITY,
    UNKNOWN_ERROR;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ZKBAd[] valuesCustom() {
        ZKBAd[] zKBAdArrValuesCustom = values();
        return (ZKBAd[]) Arrays.copyOf(zKBAdArrValuesCustom, zKBAdArrValuesCustom.length);
    }
}
