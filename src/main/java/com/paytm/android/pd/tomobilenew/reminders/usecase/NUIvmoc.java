package com.paytm.android.pd.tomobilenew.reminders.usecase;

import java.util.Date;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(NUIvmoc nUIvmoc, Date date, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 1) != 0) {
                date = new Date();
            }
            return nUIvmoc.eszJ2B0a(date, continuation);
        }
    }

    Object eszJ2B0a(Date date, Continuation continuation);
}
