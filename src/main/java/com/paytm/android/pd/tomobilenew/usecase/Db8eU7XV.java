package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.coroutines.Continuation;
import p524r4.SuggestionExperiment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Db8eU7XV {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(Db8eU7XV db8eU7XV, String str, String str2, String str3, SuggestionExperiment suggestionExperiment, VX4rr vX4rr, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i10 & 16) != 0) {
                vX4rr = null;
            }
            return db8eU7XV.eszJ2B0a(str, str2, str3, suggestionExperiment, vX4rr, continuation);
        }
    }

    Object eszJ2B0a(String str, String str2, String str3, SuggestionExperiment suggestionExperiment, VX4rr vX4rr, Continuation continuation);
}
