package com.paytm.android.pd.tomobilenew.usecase;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(O5Z56VT6 o5z56vt6, String str, List list, int i10, String str2, String str3, Long l10, VX4rr vX4rr, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i11 & 32) != 0) {
                l10 = null;
            }
            if ((i11 & 64) != 0) {
                vX4rr = null;
            }
            return o5z56vt6.eszJ2B0a(str, list, i10, str2, str3, l10, vX4rr, continuation);
        }
    }

    Object eszJ2B0a(String str, List list, int i10, String str2, String str3, Long l10, VX4rr vX4rr, Continuation continuation);
}
