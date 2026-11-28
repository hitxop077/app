package com.paytm.android.pd.tomobile.managers.contacts;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ HicDZW eszJ2B0a(AAnYcst aAnYcst, Integer num, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchContacts");
            }
            if ((i10 & 1) != 0) {
                num = null;
            }
            return aAnYcst.yxejkub(num);
        }
    }

    Object eszJ2B0a(String str, boolean z10, List list, String str2, Continuation continuation);

    HicDZW yxejkub(Integer num);
}
