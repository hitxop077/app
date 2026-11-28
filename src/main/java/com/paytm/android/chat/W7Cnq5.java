package com.paytm.android.chat;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(W7Cnq5 w7Cnq5, long j10, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateQuery");
            }
            if ((i10 & 1) != 0) {
                j10 = 300;
            }
            w7Cnq5.eszJ2B0a(j10, function1);
        }
    }

    kotlinx.coroutines.flow.HicDZW aXYSYCVY();

    kotlinx.coroutines.flow.HicDZW eLbhX59K();

    void eszJ2B0a(long j10, Function1 function1);
}
