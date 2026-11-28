package com.paytm.android.chat.usecase.channel;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Qq2TyU2J {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(Qq2TyU2J qq2TyU2J, Long l10, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchChannelChangeLogByTimeStamp");
            }
            if ((i10 & 1) != 0) {
                l10 = null;
            }
            return qq2TyU2J.zDWsfFRp(l10, continuation);
        }
    }

    kotlinx.coroutines.flow.HicDZW aXYSYCVY();

    Object dUI84(String str, Continuation continuation);

    void eLbhX59K();

    void eszJ2B0a(String str);

    Object ivfTYNl(Continuation continuation);

    Object oZ7qYn(String str, Continuation continuation);

    String osx7Pl0E();

    Object pXVfQS(Continuation continuation);

    Object zDWsfFRp(Long l10, Continuation continuation);
}
