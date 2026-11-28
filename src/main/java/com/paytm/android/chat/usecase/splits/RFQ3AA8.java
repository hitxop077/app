package com.paytm.android.chat.usecase.splits;

import com.paytm.android.chat.data.models.messages.Jg4Z0Io9;
import java.util.HashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(RFQ3AA8 rfq3aa8, U080F u080f, Jg4Z0Io9 jg4Z0Io9, boolean z10, Set set, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                set = new HashSet();
            }
            return rfq3aa8.eszJ2B0a(u080f, jg4Z0Io9, z11, set, continuation);
        }
    }

    Object eszJ2B0a(U080F u080f, Jg4Z0Io9 jg4Z0Io9, boolean z10, Set set, Continuation continuation);
}
