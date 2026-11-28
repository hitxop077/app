package com.paytm.android.chat.usecase;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(LNd998w lNd998w, com.paytm.android.chat.usecase.MY3jR mY3jR, String str, String str2, String str3, String str4, List list, CJRCommonNetworkCall.UserFacing userFacing, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performGroupOperation");
            }
            if ((i10 & 8) != 0) {
                str3 = "";
            }
            if ((i10 & 16) != 0) {
                str4 = "";
            }
            if ((i10 & 32) != 0) {
                list = null;
            }
            if ((i10 & 64) != 0) {
                userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
            }
            return lNd998w.eszJ2B0a(mY3jR, str, str2, str3, str4, list, userFacing, continuation);
        }
    }

    Object eszJ2B0a(com.paytm.android.chat.usecase.MY3jR mY3jR, String str, String str2, String str3, String str4, List list, CJRCommonNetworkCall.UserFacing userFacing, Continuation continuation);
}
